package com.gcp.iot.web.cc.ts.util;

import com.gcp.iot.web.cc.CommonUtils;
import com.gcp.iot.web.cc.EgovStringUtil;
import com.gcp.iot.web.cc.StringUtil;
import com.gcp.iot.web.cc.ts.*;
import com.gcp.iot.web.dm.dm.service.DeviceManageService;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.fm.service.FirmwareManageService;
import com.gcp.iot.web.dm.fm.vo.FirmwareDvcVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PreDestroy;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;

@Component
public class PfapTcpServer {
    private static final Logger LOGGER = LoggerFactory.getLogger(PfapTcpServer.class);
    private final int port;
    private static final PfapSessionRegistry registry = new PfapSessionRegistry();
    private final ExecutorService pool = Executors.newCachedThreadPool();
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
    private volatile boolean running;
    private ServerSocket serverSocket;

    @Autowired
    private DeviceManageService deviceManageService;
    @Autowired
    private FirmwareManageService firmwareManageService;
    // 아주 단순한 계정 저장소(실서비스에선 DB/암호화 사용)
    private final Map<String,String> accounts = new ConcurrentHashMap<>();

    public PfapTcpServer(@Value("${tcp.socket.port}") int port) {
        this.port = port;
    }

    public void start() throws IOException {
        running = true;
        try (ServerSocket ss = new ServerSocket(port, 2000)) {
            this.serverSocket = ss;
            List<DeviceManageVO> deviceManageVOList = deviceManageService.selectDeviceMqttInfoList();
            for (int i = 0; i < deviceManageVOList.size(); i++) {
                DeviceManageVO deviceManageVO = deviceManageVOList.get(i);
                accounts.put(deviceManageVO.getMqttId(), deviceManageVO.getMqttPswd());
            }

            while (running) {
                Socket s = ss.accept();
                s.setTcpNoDelay(true);
                s.setSoTimeout(180000);
                pool.submit(() -> handleClient(s));
            }
        } catch (IOException e) {
            LOGGER.debug("IOException error = {}", e.getMessage());
        }

        LOGGER.debug("[PFAP] server listening on " + port);
    }

    private void handleClient(Socket s) {
        PfapSession session = null;
        String deviceId = null;
        String dvcId = null;
        ScheduledFuture<?> keepTask = null;
        DeviceManageVO deviceManageVO = null;

        try (DelimitedXmlStreamReader reader =
                     new DelimitedXmlStreamReader(new BufferedInputStream(s.getInputStream()))) {

            PfapParser parser = new PfapParser();

            // 1) 첫 메시지: ConnectionRequest
            String first = reader.nextMessage();
            if (first == null) return;
            Object msg = parser.parse(new ByteArrayInputStream(first.getBytes("UTF-8")));
            if (!(msg instanceof ConnectionRequest)) {
                s.close(); return;
            }
            ConnectionRequest cr = (ConnectionRequest) msg;

            LOGGER.debug("Connection Request = {} ", cr);

            // 2) 인증
            /*
             * 단말에서 전달받은 ip, id, pw를 이용하여 DB 내 장비정보를 조회 (단건)
             * SELECT * FROM DEVICE_INFO WHERE IP = '' AND ID = '' AND PASSWORD = '';
             * 장비 정보를 세션에 저장 (추후 연결 끊김으로 인해 메세지 누락 혹은 재 연결을 위한 조치)
             */
            DeviceManageVO searchVO = new DeviceManageVO();
            searchVO.setMqttId(cr.getId());
            searchVO.setMqttPswd(cr.getPassword());
            deviceManageVO = deviceManageService.selectDeviceByMqttInfo(searchVO);
            dvcId = (!CommonUtils.isEmpty(deviceManageVO) ? deviceManageVO.getDvcId() : null);
            LOGGER.debug("deviceManageVO = {}", deviceManageVO);
            LOGGER.debug("dvcId = {}", dvcId);
            boolean ok = authenticate(cr.getId(), cr.getPassword());
            // session key: 단말 SenderID 사용
            deviceId = cr.getSenderId() != null ? cr.getSenderId() : s.getRemoteSocketAddress().toString();

            // IP가 다른 경우 현행화
            if (!StringUtil.isEmpty(deviceId) && !CommonUtils.isEmpty(deviceManageVO) && !deviceId.equals(deviceManageVO.getDvcIpAddr())) {
                deviceManageVO.setDvcIpAddr(deviceId);
                deviceManageService.updateDeviceIpAddr(deviceManageVO);
            }

            // 3) 연결응답
            ConnectionResponse resp = new ConnectionResponse();
            resp.setMessageId(genMsgId('C'));
            resp.setSenderId(cr.getReceiverId()); // 서버 IP
            resp.setReceiverId(cr.getSenderId());
            resp.setSentTime(nowYYYYMMDDhhmmss());
            resp.setResult(ok ? "Success" : "Fail");
            resp.setId(cr.getId());
            resp.setPassword(cr.getPassword());

            String respXml = PfapXmlBuilder.buildConnectionResponse(resp);

            if (!(!StringUtil.isEmpty(dvcId) || ok)) { // 실패시 한 번 보내고 종료
                try (OutputStream out = s.getOutputStream()) {
                    out.write(respXml.getBytes("UTF-8"));
                    out.flush();
                }
                s.close();
                return;
            }

            // 성공 → 세션등록 + 응답전송 + KeepAlive 스케줄
            // TODO: 기존에 사용하던 세션에서 메시지를 보낼 항목이 남아있는 경우 세션 및 데이터 전송 필요
            session = new PfapSession(deviceId, dvcId, s);
            registry.register(session);
            session.send(respXml);

            LOGGER.debug("Connection Response = {} ", respXml);

            // KeepAlive 진행
            PfapSession finalSession = session;
            keepTask = scheduler.scheduleAtFixedRate(() -> {
                try {
                    KeepAlivePayload ka = new KeepAlivePayload();
                    ka.setMessageId(genMsgId('C'));
                    ka.setSenderId(resp.getSenderId());
                    ka.setReceiverId(resp.getReceiverId());
                    ka.setSentTime(nowYYYYMMDDhhmmss());
                    LOGGER.debug("keepAlive xml = " + PfapXmlBuilder.buildKeepAliveMessage(ka));
                    finalSession.send(PfapXmlBuilder.buildKeepAliveMessage(ka));
                    LOGGER.debug("KeepAlive Payload = {} ", ka);
                } catch (Exception ignore) {}
            }, 30, 30, TimeUnit.SECONDS);

            // 4) 이후 루프: KeepAliveAck, ReportTransmission 수신
            String xml;
            while ((xml = reader.nextMessage()) != null) {
                LOGGER.debug("xml = {}", xml);
                xml = clean(xml);
                Object in = parser.parse(new ByteArrayInputStream(xml.getBytes("UTF-8")));
                if (in instanceof KeepAliveMessage) {
                    KeepAliveMessage kam = (KeepAliveMessage) in;
                    LOGGER.debug("KeepAlive Message = {} ", kam);
                    // 필요 시 last-ack 시간 갱신/로그
                    deviceManageService.updateLastUpdtDt(dvcId);

                } else if (in instanceof ReportTransmission) {
                    ReportTransmission rt = (ReportTransmission) in;
                    LOGGER.debug("Report Transmission = {} ", rt);

                    ClmtyBrdcHstryVO clmtyBrdcHstryVO = new ClmtyBrdcHstryVO();
                    clmtyBrdcHstryVO.setDvcId(dvcId);
                    SimpleDateFormat tempDataFormat = new SimpleDateFormat("yyyyMMddHHmmss");
                    clmtyBrdcHstryVO.setRspnsRcptnDt(getDate(rt.getSentTime(), tempDataFormat).toString());
                    clmtyBrdcHstryVO.setAlertId(rt.getAlertId());
                    clmtyBrdcHstryVO.setBrdcRslt("Success".equals(rt.getAlertResult()) ? "SUCCESS" : "FAIL");

                    deviceManageService.updateBrdcRslt(clmtyBrdcHstryVO);
                    deviceManageService.sendAlertTransmissionAPI(clmtyBrdcHstryVO);

                    // 즉시 응답
                    ReportResponse rr = new ReportResponse();
                    rr.setMessageId(genMsgId('C'));
                    rr.setSenderId(resp.getSenderId());
                    rr.setReceiverId(resp.getReceiverId());
                    rr.setSentTime(nowYYYYMMDDhhmmss());
                    rr.setResult("Success");
                    rr.setResultDescription("");
                    session.send(PfapXmlBuilder.buildReportResponse(rr));

                    LOGGER.debug("Report Response = {} ", rr);

                    // rt.type / rt.alertId / rt.alertResult 로 내부 비즈니스 처리…
                } else if (in instanceof ConnectionRequest) {
                    // 재연결 시도 케이스가 같은 소켓에서 들어오면 재인증 처리 등…
                } else if (in instanceof ConfigurationReport) {
                    ConfigurationReport configurationReport = (ConfigurationReport) in;
                    LOGGER.debug("Configuration Report = {} ", configurationReport);

                    DeviceManageVO tempVO = new DeviceManageVO();
                    tempVO.setDvcId(dvcId);
                    String unknownStr = "Unknown";
                    for (ConfigurationReportProperty crp : configurationReport.getProperty()) {
                        if (EgovStringUtil.isNotEmpty(crp.getName()) && EgovStringUtil.isNotEmpty(crp.getValue())) {
                            if ("TELNo1".equals(crp.getName())) {
                                tempVO.setTelNo1((EgovStringUtil.isEmpty(crp.getValue()) || unknownStr.equals(crp.getValue())) ? null : crp.getValue());
                            } else if ("TELNo2".equals(crp.getName())) {
                                tempVO.setTelNo2((EgovStringUtil.isEmpty(crp.getValue()) || unknownStr.equals(crp.getValue())) ? null : crp.getValue());
                            } else if ("TELNo3".equals(crp.getName())) {
                                tempVO.setTelNo3((EgovStringUtil.isEmpty(crp.getValue()) || unknownStr.equals(crp.getValue())) ? null : crp.getValue());
                            } else if ("TELNo4".equals(crp.getName())) {
                                tempVO.setTelNo4((EgovStringUtil.isEmpty(crp.getValue()) || unknownStr.equals(crp.getValue())) ? null : crp.getValue());
                            } else if ("TELNo5".equals(crp.getName())) {
                                tempVO.setTelNo5((EgovStringUtil.isEmpty(crp.getValue()) || unknownStr.equals(crp.getValue())) ? null : crp.getValue());
                            } else if ("TELNo6".equals(crp.getName())) {
                                tempVO.setTelNo6((EgovStringUtil.isEmpty(crp.getValue()) || unknownStr.equals(crp.getValue())) ? null : crp.getValue());
                            } else if ("TELNo7".equals(crp.getName())) {
                                tempVO.setTelNo7((EgovStringUtil.isEmpty(crp.getValue()) || unknownStr.equals(crp.getValue())) ? null : crp.getValue());
                            } else if ("TELNo8".equals(crp.getName())) {
                                tempVO.setTelNo8((EgovStringUtil.isEmpty(crp.getValue()) || unknownStr.equals(crp.getValue())) ? null : crp.getValue());
                            } else if ("TELNo9".equals(crp.getName())) {
                                tempVO.setTelNo9((EgovStringUtil.isEmpty(crp.getValue()) || unknownStr.equals(crp.getValue())) ? null : crp.getValue());
                            } else if ("TELNo10".equals(crp.getName())) {
                                tempVO.setTelNo10((EgovStringUtil.isEmpty(crp.getValue()) || unknownStr.equals(crp.getValue())) ? null : crp.getValue());
                            }
                        }
                    }
                    deviceManageService.updateDeviceTelNo(tempVO);

                    // 즉시 응답
                    ConfigurationReportResponse confRepRes = new ConfigurationReportResponse();
                    confRepRes.setMessageId(genMsgId('C'));
                    confRepRes.setSenderId(resp.getSenderId());
                    confRepRes.setReceiverId(resp.getReceiverId());
                    confRepRes.setSentTime(nowYYYYMMDDhhmmss());
                    confRepRes.setResult("Success");
                    confRepRes.setResultDescription("");
                    session.send(PfapXmlBuilder.buildConfigurationReportResponse(confRepRes));
                    LOGGER.debug("Configuration Report Response = {} ", confRepRes);
                } else if (in instanceof ConfigurationResponse) {
                    ConfigurationResponse configurationResponse = (ConfigurationResponse) in;
                    LOGGER.debug("Configuration Response = {} ", configurationResponse);
                    FirmwareDvcVO firmwareDvcVO = firmwareManageService.selectFirmwareDvcInfoByMessageId(configurationResponse.getMessageId().replace("T", "C"));
                    if (firmwareDvcVO != null) {
                        firmwareDvcVO.setJobRslt("Success".equals(configurationResponse.getResult()) ? "SUCCESS" : "FAIL");
                        firmwareManageService.updateFrmwDvcInfo(firmwareDvcVO);
                    }

                } else {
                    LOGGER.debug("NOT MATCHING = {} ", in.toString());
                }
            }
        } catch (Exception e) {
            LOGGER.debug("Exception occured");
            LOGGER.debug("Exception = {}", e.getMessage());
            // 로그만
//             e.printStackTrace();
        } finally {
            if (keepTask != null) {
                LOGGER.debug("keepTask is not null");
                LOGGER.debug("keepTask = {}", keepTask);
                keepTask.cancel(true);
            }
            if (dvcId != null) {
                LOGGER.debug("dvcId is not null");
                LOGGER.debug("dvcId = {}", dvcId);
                registry.unregister(dvcId);
            }
            try {
                s.close();
            } catch (IOException ignore) {
//                ignore.printStackTrace();
                LOGGER.debug("ignore \n" + ignore);
            }
        }
    }

    private boolean authenticate(String id, String pw) {
        return id != null && pw != null && pw.equals(accounts.get(id));
    }

    public static String nowYYYYMMDDhhmmss() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    }

    public static String nowYYYYMMDDhhmmssSSS() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
    }

    public static String genMsgId(char prefix) {
        return prefix + nowYYYYMMDDhhmmssSSS();
    }

    public static String nowKstIsoOffset() {
        DateTimeFormatter isoOffsetNoMillis = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssXXX");
        ZoneId kst = ZoneId.of("Asia/Seoul");

        return ZonedDateTime.now(kst).format(isoOffsetNoMillis);
    }

    public static String clean(String xml) {
        if (xml == null) return null;
        xml = xml.replace("\uFEFF", "");

        int start = xml.indexOf('<');
        if (start > 0) xml = xml.substring(start);

        // 필요하면 끝쪽도 정리
        int lastClose = xml.lastIndexOf('>');
        if (lastClose > 0 && lastClose < xml.length() - 1) {
            xml = xml.substring(0, lastClose + 1);
        }
        return xml;
    }

    public static Date getDate(String dateStr, SimpleDateFormat dateFormat) throws Exception {
        Date date = new Date();
        try {
            date = dateFormat.parse(dateStr);
        } catch (Exception e) {
            LOGGER.debug("getDate 오류");
        }
        return date;
    }

    public static void sendAlertXmlTo(String dvcId, String alertXml) {
        LOGGER.debug("sendAlertXmlTo 진입");
        try {
            PfapSession s = registry.get(dvcId);
            if (s == null) throw new IllegalStateException("offline: "+dvcId);
            s.send(alertXml);
            LOGGER.debug("sendAlertXmlTo 완료");
        } catch (Exception e) {
            LOGGER.debug("sendAlertXmlTo ERROR = {}", e.getMessage());
            LOGGER.debug("sendAlertXmlTo 실패");
        }
    }

    public static boolean sendConfigurationXmlTo(String dvcId, String configurationXml) {
        LOGGER.debug("sendConfigurationXmlTo 진입");
        try {
            PfapSession s = registry.get(dvcId);
            if (s == null) throw new IllegalStateException("offline: "+dvcId);
            s.send(configurationXml);
            LOGGER.debug("sendConfigurationXmlTo 완료");
            return true;
        } catch (Exception e) {
            LOGGER.debug("sendConfigurationXmlTo ERROR = {}", e.getMessage());
            LOGGER.debug("sendConfigurationXmlTo 실패");
            return false;
        }
    }

    @PreDestroy
    public void stop() {
        running = false;
        try { if (serverSocket != null) serverSocket.close(); } catch (IOException ignore) {}
        pool.shutdownNow();
    }
}
