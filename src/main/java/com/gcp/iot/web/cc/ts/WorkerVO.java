package com.gcp.iot.web.cc.ts;

import lombok.Data;

import java.util.Date;

@Data
public class WorkerVO {
    // info 해당 워커 DB 등록여부
    private String regYn;

    // 연결된 소켓워커번호
    private int workerNumber;

    // 비상벨 번호 ( 고유값 )
    private String PNDEV;

    // HOST ID
    private String HostId;

    // 연결된 소켓 포트
    private int socketPort;

    // 기기 아이디 ( hostId.groupId.deviceId )
    private String ID;

    // 최종 패킷 수신일시
    private Date lastDt;

    // 다음 소켓 연결시, 적용할 커맨드 플래그
    private String flag; // next cmd setting : wait, setup

    // 다음 소켓 연결시, 송신할 메세지 ( json string format )
    private String data; // response data
}
