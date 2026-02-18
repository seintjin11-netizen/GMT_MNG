package com.gcp.iot.web.cc.ts.util;

import org.springframework.stereotype.Component;

@Component
public class TcpServer {

//     private static final Logger LOGGER = LoggerFactory.getLogger(TcpServer.class);

//     private final int port;
//     private int workerCnt = 0;

//     private static CopyOnWriteArrayList<WorkerVO> workers = new CopyOnWriteArrayList<WorkerVO>();

//     public static List<WorkerVO> getWorkerList() {
//         return workers;
//     }

//     public TcpServer(@Value("${tcp.socket.port}") int port) {
//         this.port = port;
//     }

//     public void start() {
//         new Thread(()->{
//             try (ServerSocket serverSocket = new ServerSocket()){
//                 serverSocket.setReuseAddress(true);
//                 serverSocket.bind(new InetSocketAddress(port));
//                 LOGGER.info("[ TCP SERVER START ON PORT : {} ]",port);

//                 while(true) {
//                     Socket socket = serverSocket.accept();
//                     LOGGER.info("connected :{}", socket.getLocalPort());

//                     new Worker(socket).start();
//                 }
//             }catch(Exception e) {
//                 LOGGER.error("TCP SERVER ERROR ",e);
//             }
//         }).start();
//     }

//     private class Worker extends Thread {
//         private Socket socket;
//         /**
//          * info 상태 정보
//          * 	INIT: 최초 연결상태
//          * 	READY: GET 요청을 보낸상태
//          * 	WAIT: 해당 PNDEV 등록/수정 상태
//          * 	IDLE : 등록기기 ( GET 응답 정보 세팅 완료 상태 )
//          * 	TEMP : 미등록기기 ( GET 응답 정보 세팅 완료 상태 )
//          */
//         private String info = "INIT"; // workerVO.flag 로 대체 25-04-28
//         private String PNDEV;
//         private String ID;
//         private int tempWaitCnt = 5;
//         private int workerWaitCnt = 0;
//         // DB등록 여부 Y/N
//         private String regYn;
//         // DB등록된 단말 정보
//         private MachineVO machineInfoDB;


//         // 단말 정보 맵 - 이력 저장용
//         private Map<String,Object> deviceInfo;

//         private int workerNumber;
//         private WorkerVO workerVO;

//         public Worker(Socket sock) {
//             this.socket = sock;
//         }

//         // 이력 넣는부분
// //        private HistoryVO insertHistory(String jsonStr, String sender) {
// //
// //            HistoryVO historyVO = gson.fromJson(jsonStr, HistoryVO.class);
// //            historyVO.setSENDER(sender);
// //            if(!"ALIVE".equals(historyVO.getCMD())) {
// //                historyService.insertHistory(historyVO);
// //            }
// //            return historyVO;
// //        }

//         // thread 실행 로직
//         public void run() {
//             this.workerVO = new WorkerVO();
//             this.workerVO.setFlag("INIT");
//             boolean flag = true;
//             // try ~ catch ~ resource
//             try (
//                     Scanner s = new Scanner(new InputStreamReader(this.socket.getInputStream()));
//                     PrintWriter pw = new PrintWriter(this.socket.getOutputStream(),true);
//             )
//             {
//                 s.useDelimiter("</PFAP>");

//                 while(s.hasNext()) {
//                     String str = s.next() + "</PFAP>";
// //                    Map<String, Object> result = parseJson(str);
//                     if (result == null) break; // JSON 파싱 실패 시 연결 종료


//                     LOGGER.info("---------------- while - start >>>> info : {}",this.workerVO.getFlag());


//                     LOGGER.info("CLIENT >>>> {}",str);
// //                    HistoryVO insertHistoryResultVO =this.insertHistory(str,"CLIENT");
// //                    LOGGER.info("HistoryVO >>>> {}",insertHistoryResultVO.toString());


//                     this.PNDEV =  result.get("PNDEV").toString();
//                     this.ID =  result.get("ID").toString();
// //                    HistoryVO historyVO = gson.fromJson(str, HistoryVO.class);

//                     Map<String, Object> responseMap = new HashMap<String,Object>();
//                     responseMap.put("CMD", "GET");

//                     // ####### 알람 처리 - 시작 - 미등록 기기도 알람이 처리되어야하므로, 워커 상태와 별개로 alarms 관리
//                     if("ALARM".equals(result.get("CMD"))) {
//                         // 알람의 경우 - 우선 기기정보 확인 후, 메세지, 번호, 그룹정보, 단말정보, 현재시각 정보, 알람시퀀스를 맵에 담아서 추가한다.
//                         // 웹에서 사용자가 확인을 누르면 해당 알람시퀀스를 확인처리 한다. ( 알람 배열에서 제거 )

//                         AlarmVO alarmVO = new AlarmVO();
//                         alarmVO.setAlarmId(++alarmCnt);
//                         alarmVO.setAlarmDate(new Date());
//                         alarmVO.setPndev(result.get("PNDEV").toString());
//                         // 알람 DATA1, DATA2 에 대한 처리 로직은 수정이 용이한 화면 JS에서 진행
//                         alarmVO.setAlarmMsg(str);

//                         // 등록된 기기의 경우 machine정보 세팅
//                         MachineVO machineVO = new MachineVO();
//                         machineVO.setID(result.get("ID").toString());
//                         alarmVO.setMachineVO(machineService.machineDetailAjax(machineVO));

//                         alarms.add(alarmVO);

//                     }
//                     // ####### 알람 처리 - 끝


//                     if("INIT".equals(this.workerVO.getFlag())) {
//                         // 최초 커넥션의 경우.
//                         // 해당 기기 정보 획득을 위해 GET 요청을 보냄 [READY]
//                         // GET 요청응답을 받고 세팅완료되면 DB 등록여부를 확인하고 상태변경 [ IDLE / TEMP ]

//                         // this.info = "READY";
//                         this.workerVO.setFlag("READY");
//                         LOGGER.info("최초 GET CMD 송신.");
//                         this.workerNumber = ++workerCnt;
//                     }else if("READY".equals(this.workerVO.getFlag())){
//                         // GET 요청을 보내고 받기 전인 상태  ( READY )
//                         if(result.get("CMD") == null) {
//                             // CMD 가 없으면 GET의 응답으로 볼 수 있음. ( API명세상 명확한 플래그가 없음 )
//                             MachineVO machineVO = gson.fromJson(str, MachineVO.class);
//                             deviceInfo = gson.fromJson(str, Map.class);
//                             LOGGER.info("MachineVO >>>> {}",machineVO.toString());
//                             machineVO.setID(result.get("ID").toString());
//                             machineVO.setLastDate(new Date());

//                             workerVO.setWorkerNumber(this.workerNumber);
//                             workerVO.setPNDEV(this.PNDEV);
//                             workerVO.setID(this.ID);
//                             workerVO.setSocketPort(this.socket.getPort());
//                             workerVO.setLastDt(new Date());

//                             String[] idArray = this.ID.split("\\.");
//                             LOGGER.info("idArray >>>> {}",idArray);
//                             LOGGER.info("this.ID >>>> {}",this.ID);
//                             machineVO.setHostId(Integer.parseInt(idArray[0]));
//                             machineVO.setGroupId(Integer.parseInt(idArray[1]));
//                             machineVO.setDeviceId(Integer.parseInt(idArray[2]));
//                             workerVO.setMachineVO(machineVO);

//                             workers.add(workerVO);

//                             int regCnt = machineService.machineRegistCheckAjax(machineVO);
//                             if(regCnt > 0) {
//                                 // this.info = "IDLE";
//                                 this.workerVO.setFlag("IDLE");
//                                 workerVO.setRegYn("I");
//                                 workerVO.getMachineVO().setRegYn("I");
//                                 workerVO.getMachineVO().setLastDate(new Date());
//                                 machineService.machineUpdateLastDateAjax(workerVO.getMachineVO());

//                                 // 등록중 [요청/확인] 상태여부 확인
//                                 machineInfoDB = machineService.machineDetailAjax(machineVO);
//                                 if("SETUP-REQUEST".equals(machineInfoDB.getSETUP())){
//                                     // DB에서 등록/수정 요청한 사항이 남아있다면 SETUP-REQUEST  - SETUP응답을 받으면 바로 "N"으로 변경
//                                     workerVO.setFlag("SETUP-REQUEST");
//                                 }else if("SETUP-CHECK".equals(machineInfoDB.getSETUP())){
//                                     workerVO.setFlag("SETUP-CHECK");
//                                 } else {
//                                     workerVO.setRegYn("Y");
//                                     workerVO.getMachineVO().setRegYn("Y");
//                                 }

//                             } else {
//                                 // this.info = "TEMP";
//                                 this.workerVO.setFlag("TEMP");
//                                 workerVO.setRegYn("N");
//                                 workerVO.getMachineVO().setRegYn("N");
//                             }
//                             responseMap.put("CMD", "ALIVE");

//                         }else {
//                             LOGGER.info("CLIENT >>>> {}",str);
//                             LOGGER.info("SERVER >>> GET 응답 대기");
//                             continue;
//                         }
//                     } else if("TEMP".equals(this.workerVO.getFlag())) {
//                         // 미등록 상태 단말이 목록에 출력될 수 있도록 WAIT을 tempWaitCnt * 5초간 돌려준다.

//                         for(int i=workerWaitCnt; tempWaitCnt > i; i++) {
//                             workerVO.getMachineVO().setLastDate(new Date());


//                             responseMap.put("CMD", "WAIT");
//                             String responseMsg = gson.toJson(responseMap,Map.class);

//                             LOGGER.info("SERVER >>>> {}",responseMsg);
//                             insertHistoryResultVO = this.insertHistory(responseMsg,"SERVER");
//                             LOGGER.info("HistoryVO >>>> {}",insertHistoryResultVO.toString());
//                             pw.write(responseMsg);
//                             pw.flush();
//                             Thread.sleep(6000);
//                             if(!"TEMP".equals(this.workerVO.getFlag())) break;
//                         }
//                         // responseMap.put("CMD", "ALIVE");

//                     } else if("IDLE".equals(this.workerVO.getFlag())) {
//                         workerVO.getMachineVO().setLastDate(new Date());
//                         machineService.machineUpdateLastDateAjax(workerVO.getMachineVO());
//                         responseMap.put("CMD", "ALIVE");
//                         Thread.sleep(1000);

//                     } else if("SETUP-REQUEST".equals(this.workerVO.getFlag())) {
//                         // SETUP 요청 을 받은상태 - SETUP OK 응답을 받으면 SETUP-CHECK로 이동
//                         // - SETUP응답을 받기 전까진 계속 SETUP 보냄
//                         // SETUP 전문 만들어서 보내기
//                         if(result.get("CMD").equals("SETUP")) {
//                             // SETUP 완료 됬으니 worker list에서 제거 하고 추후 통신시/ DB에서 가져온 값으로 대체될 수 있도록 처리
//                             String setupResult = result.get("DATA1").toString();
//                             if("OK".equals(setupResult) ) {
//                                 // 등록/수정 완료
//                                 LOGGER.info("TCP MANGER >>>> 기기등록/수정 처리 완료 응답 확인");
//                                 LOGGER.info(result.toString());
//                             }else {
//                                 // 등록/수정 실패
//                                 LOGGER.error("worker 등록/수정 SETUP 실패");
//                                 LOGGER.error(result.toString());
//                             }
//                             // DB의 machine regYn 을 Y 로 변경
//                             // SETUP을 N 으로 변경
//                             MachineVO machineVO = gson.fromJson(str, MachineVO.class);
//                             machineVO.setRegYn("Y");
//                             machineVO.setSETUP("N");
//                             machineService.machineUpdateRegInfo(machineVO);
//                             break; // break 후 while에서 나가면 자동으로 finally 실행 후 종료 됨.

//                         } else {
//                             // SETUP 전문을 보내야함.
//                             MachineVO machineVO = gson.fromJson(str, MachineVO.class);
//                             String responseMsg = getSetupJsonStr(machineService.machineDetailAjax(machineVO));
//                             LOGGER.info("SERVER >>>> {}",responseMsg);



//                             insertHistoryResultVO = this.insertHistory(responseMsg,"SERVER");
//                             LOGGER.info("HistoryVO >>>> {}",insertHistoryResultVO.toString());
//                             pw.write(responseMsg);
//                             pw.flush();
//                             Thread.sleep(1000);
//                             continue;
//                         }

//                     } else if("SETUP-CHECK".equals(this.workerVO.getFlag())) {
//                         // check 결과 단말에 반영이 안된경우, 다시 REQUEST 로 이동
//                         // workerVO.getMachinVO 와 machineInfoDB 변경 체크


//                     } else {
//                         // GET요청의 응답을 받아서 세팅된 상태 ( TEMP / IDLE )
//                         responseMap.put("CMD", "WAIT");
//                         // GET 정보 확인하면 다시 보낼필요 없음. 정보만 세팅하고 대기 상태로 돌입.

//                     }
// 					/*
// 					workers.forEach((wrkr) -> {
//                 		LOGGER.info("\n------------------\nwrkr #"+wrkr.getWorkerNumber()+" \nsocket: "+wrkr.getSocketPort()
//                 			+"\nPNDEV: "+wrkr.getPNDEV()+"\nID: "+wrkr.getID()
//                 			+"\n------------------\n\n");});
// 					*/
//                     String responseMsg = gson.toJson(responseMap, Map.class);
//                     LOGGER.info("SERVER >>>> {}",responseMsg);
//                     LOGGER.info("WORKER VO >>>> {}",this.workerVO.toString());
//                     if(!this.workerVO.getFlag().equals("READY")) {
//                         insertHistoryResultVO = this.insertHistory(responseMsg,"SERVER");
//                         LOGGER.info("HistoryVO >>>> {}",insertHistoryResultVO.toString());
//                     }

//                     pw.write(responseMsg);
//                     pw.flush();
//                     Thread.sleep(1000);

//                     LOGGER.info("---------------- while - end >>>> info : {}",this.workerVO.getFlag());
//                 }
//                 // EOFException 발생 시
//             } catch (EOFException eofe) {
//                 //e.printStackTrace();
//                 flag = false;
//             } catch (Exception e) {
//                 e.printStackTrace();
//             } finally {
//                 try {
//                     if (this.socket != null) {
//                         LOGGER.info("[Tcp_Server] disconnected : {}",this.socket.getInetAddress().getHostAddress()+"/"+this.socket.getPort());
//                         this.socket.close();
//                     }
//                     LOGGER.info("연결 종료 워커 제거");
//                     workers.remove(workerVO);
//                     workers.forEach((wrkr) -> {
//                         LOGGER.info("\n------------------\nwrkr #"+wrkr.getWorkerNumber()+" \nsocket: "+wrkr.getSocketPort()
//                                 +"\nPNDEV: "+wrkr.getPNDEV()+"\nID: "+wrkr.getID()
//                                 +"\n------------------\n\n");});
//                 } catch(Exception e) {
//                     e.printStackTrace();
//                 }
//             }
//         }
//     }
}
