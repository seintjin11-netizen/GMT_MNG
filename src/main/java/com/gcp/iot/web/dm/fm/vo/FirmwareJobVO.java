/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FirmwreJobVO.java
 * Author       : 정수지
 * Created on 2025. 03. 24.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.fm.vo;

import lombok.Data;

import java.util.List;

/**
 * [기기관리]펌웨어 작업이력 VO 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 03. 24.</li>
 */
@Data
public class FirmwareJobVO {

    /**
     * 펌웨어 작업 ID
     */
    private String frmwJobId;

    /**
     * 펌웨어 버전 ID
     */
    private String frmwVerId;

    /**
     * 펌웨어 작업일시
     */
    private String jobDt;

    /**
     * 펌웨어 작업 상태 코드
     */
    private String jobStts;

    /**
     * 펌웨어 예약 수정 여부
     */
    private String rsvtMdfcnYn;

    /**
     * 펌웨어 전체 취소 여부
     */
    private String wholRtrcnYn;

    /**
     * 펌웨어 등록 일시
     */
    private String regDt;

    /**
     * 등록아이디
     */
    private String regId;

    /**
     * 수정일시
     */
    private String mdfcnDt;

    /**
     * 수정아이디
     */
    private String mdfcnId;

    /**
     * 펌웨어 기기 List
     */
    private List<FirmwareDvcVO> firmwareDvcList;

    /**
     * 펌웨어 기기 개수
     */
    private int dvcCnt;

}
