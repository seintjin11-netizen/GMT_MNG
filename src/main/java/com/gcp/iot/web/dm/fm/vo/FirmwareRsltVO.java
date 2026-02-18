/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FirmwereRsltVO.java
 * Author       : 정수지
 * Created on 2025. 03. 24.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.fm.vo;

import com.gcp.iot.web.cc.ComDefaultVO;
import lombok.Data;

import java.io.Serializable;
/**
 * [기기관리]펌웨어 작업이력 결과 VO 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 03. 24.</li>
 */
@Data
public class FirmwareRsltVO extends ComDefaultVO implements Serializable {

    /**
     * 펌웨어 작업 ID
     */
    private String frmwJobId;

    /**
     * 기기ID
     */
    private String dvcId;

    /**
     * 기기 명
     */
    private String dvcNm;

    /**
     * 작업일시
     */
    private String jobDt;

    /**
     * 직업결과
     */
    private String jobRslt;
}
