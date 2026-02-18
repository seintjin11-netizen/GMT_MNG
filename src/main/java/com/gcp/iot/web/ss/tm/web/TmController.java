package com.gcp.iot.web.ss.tm.web;

import com.gcp.iot.web.cc.ts.AlertMessage;
import com.gcp.iot.web.cc.ts.AlertPayload;
import com.gcp.iot.web.cc.ts.CapEventCode;
import com.gcp.iot.web.cc.ts.CapParameter;
import com.gcp.iot.web.cc.ts.util.PfapParser;
import com.gcp.iot.web.cc.ts.util.PfapTcpServer;
import com.gcp.iot.web.cc.ts.util.PfapXmlBuilder;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

@Controller
@RequiredArgsConstructor
@RequestMapping("/ss/tm")
public class TmController {

    private static final Logger LOGGER = LoggerFactory.getLogger(TmController.class);

    @RequestMapping("/tcpTestView.do")
    public ModelAndView tcpTestView() throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("/ss/tm/testView");
        return mv;
    }

    @RequestMapping("/xmlParsingTest.do")
    public ModelAndView xmlParsingTest() throws Exception {
        ModelAndView mv = new ModelAndView();

        String pfapStr = "<PFAP>\n" +
                "    <AlertTransmission>\n" +
                "        <MessageID>C25020616270400</MessageID>\n" +
                "        <SenderID>20.112.1.100</SenderID>\n" +
                "        <ReceiverID>30.112.5.1</ReceiverID>\n" +
                "        <SentTime>20250206162704</SentTime>\n" +
                "        <Data>\n" +
                "            <cap:alert xmlns:cap=\"urn:oasis:names:tc:emergency:cap:1.2\">\n" +
                "                <cap:identifier>20250206162704</cap:identifier>\n" +
                "                <cap:sender>20.112.1.100</cap:sender>\n" +
                "                <cap:sent>2025-02-06T16:27:04+09:00</cap:sent>\n" +
                "                <cap:status>Test</cap:status>\n" +
                "                <cap:msgType>Alert</cap:msgType>\n" +
                "                <cap:source>20.112.1.100</cap:source>\n" +
                "                <cap:scope>Private</cap:scope>\n" +
                "                <cap:addresses>30.112.5.1</cap:addresses>\n" +
                "                <cap:code>대한민국정부1.1</cap:code>\n" +
                "                <cap:note>TCP</cap:note>\n" +
                "                <cap:language>ko-KR</cap:language>\n" +
                "                <cap:references>사용 안함</cap:references>\n" +
                "                <cap:info>\n" +
                "                    <cap:category>Security</cap:category>\n" +
                "                    <cap:event>민방위 경보 해제</cap:event>\n" +
                "                    <cap:urgency>Unknown</cap:urgency>\n" +
                "                    <cap:severity>Unknown</cap:severity>\n" +
                "                    <cap:certainty>Unknown</cap:certainty>\n" +
                "                    <cap:eventCode>\n" +
                "                        <cap:valueName>KRDSTCode</cap:valueName>\n" +
                "                        <cap:value>CLR</cap:value>\n" +
                "                    </cap:eventCode>\n" +
                "                    <cap:senderName>20.112.1.100</cap:senderName>\n" +
                "                    <cap:headline>2025-02-06 16:27:04 [시험][민방위 경보 해제] 발령</cap:headline>\n" +
                "                    <cap:parameter>\n" +
                "                        <cap:valueName>BoardText</cap:valueName>\n" +
                "                        <cap:value>시험 해제. 이 경보는 시험경보입니다.\n" +
                "                                       이 방송은 장비 점검을 위한 민방위경보가 해제 시험 입니다.</cap:value>\n" +
                "                    </cap:parameter>\n" +
                "                    <cap:parameter>\n" +
                "                        <cap:valueName>TTSText</cap:valueName>\n" +
                "                        <cap:value>시험 해제. 이 방송은 시험방송입니다.\n" +
                "                                       이 방송은 장비 점검을 위한 민방위경보가 해제 시험 입니다.</cap:value>\n" +
                "                    </cap:parameter>\n" +
                "                    <cap:parameter>\n" +
                "                        <cap:valueName>IssueMedia</cap:valueName>\n" +
                "                        <cap:value>TTS</cap:value>\n" +
                "                    </cap:parameter>\n" +
                "                    <cap:parameter>\n" +
                "                        <cap:valueName>resourceDesc</cap:valueName>\n" +
                "                        <cap:value>사용안함</cap:value>\n" +
                "                    </cap:parameter>\n" +
                "                    <cap:parameter>\n" +
                "                        <cap:valueName>mimeType</cap:valueName>\n" +
                "                        <cap:value>사용안함</cap:value>\n" +
                "                    </cap:parameter>\n" +
                "                    <cap:parameter>\n" +
                "                        <cap:valueName>areaDesc</cap:valueName>\n" +
                "                        <cap:value>대한민국</cap:value>\n" +
                "                    </cap:parameter>\n" +
                "                </cap:info>\n" +
                "            </cap:alert>\n" +
                "        </Data>\n" +
                "    </AlertTransmission>\n" +
                "</PFAP>";

        InputStream is = new ByteArrayInputStream(pfapStr.getBytes());
        AlertMessage msg = (AlertMessage) PfapParser.parse(is);
        LOGGER.debug("msg = {}", msg);

        mv.setViewName("jsonView");
        return mv;
    }

    @RequestMapping("/xmlBuilderTest.do")
    public ModelAndView xmlBuilderTest() throws Exception {
        ModelAndView mv = new ModelAndView();

        AlertPayload ap = new AlertPayload();

        // --- PFAP Header ---
        ap.setMessageId("C25020616270400");
        ap.setSenderId("20.112.1.100");
        ap.setReceiverId("30.112.5.1");
        ap.setSentTime("20250206162704");

        // --- CAP alert core ---
        ap.setIdentifier("20250206162704");
        ap.setSender("20.112.1.100");
        ap.setSentIso("2025-02-06T16:27:04+09:00");
        ap.setStatus("Test");
        ap.setMsgType("Alert");
        ap.setSource("20.112.1.100");
        ap.setScope("Private");
        ap.setAddresses("30.112.5.1");
        ap.setCode("대한민국정부1.1");
        ap.setNote("TCP");
        ap.setLanguage("ko-KR");
        ap.setReferences("사용 안함");

        // --- CAP info ---
        ap.setCategory("Security");
        ap.setEvent("민방위 경보 해제");
        ap.setUrgency("Unknown");
        ap.setSeverity("Unknown");
        ap.setCertainty("Unknown");

        // eventCode 1개
        ap.getEventCodes().add(new CapEventCode("KRDSTCode", "CLR"));

        ap.setSenderName("20.112.1.100");
        ap.setHeadline("2025-02-06 16:27:04 [시험][민방위 경보 해제] 발령");

        // parameters (여러 개)
        ap.getParameters().add(new CapParameter(
                "BoardText",
                "시험 해제. 이 경보는 시험경보입니다.\n이 방송은 장비 점검을 위한 민방위경보가 해제 시험 입니다."
        ));
        ap.getParameters().add(new CapParameter(
                "TTSText",
                "시험 해제. 이 방송은 시험방송입니다.\n이 방송은 장비 점검을 위한 민방위경보가 해제 시험 입니다."
        ));
        ap.getParameters().add(new CapParameter("IssueMedia",   "TTS"));
        ap.getParameters().add(new CapParameter("resourceDesc", "사용안함"));
        ap.getParameters().add(new CapParameter("mimeType",     "사용안함"));
        ap.getParameters().add(new CapParameter("areaDesc",     "대한민국"));

        String xml = PfapXmlBuilder.buildAlertTransmission(ap);

        LOGGER.debug("xml = {}", xml);

        mv.setViewName("jsonView");
        mv.addObject("xml", xml);

        return mv;
    }

    @RequestMapping(value = "/sendAlertTest.do", method = RequestMethod.POST)
    public ModelAndView sendAlertTest() throws Exception {
        LOGGER.debug("sendAlertTest 진입");
        ModelAndView mv = new ModelAndView();

        // TODO: deviceId, dvcId 별도
        String deviceId = "172.168.1.153";
        String serverIp = "172.168.1.102";
        String nowYYYYMMDDhhmmss = PfapTcpServer.nowYYYYMMDDhhmmss();
        String nowKstIso = PfapTcpServer.nowKstIsoOffset();
        AlertPayload ap = new AlertPayload();

        // --- PFAP Header ---
        ap.setMessageId(PfapTcpServer.genMsgId('C'));
        ap.setSenderId(serverIp);
        ap.setReceiverId(deviceId);
        ap.setSentTime(nowYYYYMMDDhhmmss);

        // --- CAP alert core ---
        ap.setIdentifier(nowYYYYMMDDhhmmss);
        ap.setSender(serverIp);
        ap.setSentIso(nowKstIso);
        ap.setSource(serverIp);
        ap.setAddresses(deviceId);

        // --- CAP info ---

        // eventCode 1개
        ap.getEventCodes().add(new CapEventCode("KRDSTCode", "AL3"));

        ap.setSenderName(serverIp);
        ap.setHeadline("2025-02-06 16:27:04 [실제][재난경보] 발령");

        // parameters (여러 개)
        ap.getParameters().add(new CapParameter(
                "BoardText",
                "시험 해제. 이 경보는 시험경보입니다.\n이 방송은 장비 점검을 위한 민방위경보가 해제 시험 입니다."
        ));
        ap.getParameters().add(new CapParameter(
                "TTSText",
                "시험 해제. 이 방송은 시험방송입니다.\n이 방송은 장비 점검을 위한 민방위경보가 해제 시험 입니다."
        ));
        ap.getParameters().add(new CapParameter("IssueMedia",   "TTS"));
        ap.getParameters().add(new CapParameter("resourceDesc", "사용안함"));
        ap.getParameters().add(new CapParameter("mimeType",     "사용안함"));
        ap.getParameters().add(new CapParameter("areaDesc",     "대한민국"));

        String xml = PfapXmlBuilder.buildAlertTransmission(ap);

        LOGGER.debug("xml = {}", xml);
        LOGGER.debug("AlertPayload = {}", ap);
        LOGGER.debug("AlertPayload 발송 전");

        PfapTcpServer.sendAlertXmlTo(deviceId, xml);
        LOGGER.debug("AlertPayload 발송 후");

        mv.setViewName("jsonView");
        return mv;
    }
}
