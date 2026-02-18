/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FirmwereDvcVO.java
 * Author       : 정수지
 * Created on 2025. 03. 24.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.fm.vo;

import lombok.Data;
/**
 * [기기관리]펌웨어 작업 기기 VO 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 03. 24.</li>
 */
@Data
public class FirmwareDvcVO {

    /**
     * 펌웨어 버전 ID
     */
    private String frmwVerId;
    /**
     * 펌웨어 작업 기기ID
     */
    private String frwmJobDvcId;

    /**
     * 펌웨어 작업ID
     */
    private String frmwJobId;

    /**
     * 기기ID
     */
    private String dvcId;

    /**
     * 펌웨어 작업 결과
     */
    private String jobRslt;

    /**
     * 등록일
     */
    private String regDt;

    /**
     * 펌웨어 등록ID
     */
    private String regId;

    /**
     * 펌웨어 수정일
     */
    private String mdfcnDt;

    /**
     * 펌웨어 수정ID
     */
    private String mdfcnId;

    private String messageId;

}
