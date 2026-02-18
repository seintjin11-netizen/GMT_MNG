/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FaultResponseHistoryVO.java
 * Author       : 송백호
 * Created on 2025. 04. 16.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.fm.fs.vo;

import com.gcp.iot.web.cc.ComDefaultVO;
import lombok.Data;

import java.io.Serializable;

/**
 * [장애관리]장애 대응 이력 VO 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 04. 16.</li>
 */
@Data
public class FaultResponseHistoryVO extends ComDefaultVO implements Serializable {

    private static final long serialVersionUID = -3389503657845748335L;

    private String dsbltyCrspHstryId;

    private String dsbltyId;

    private String actnPicId;

    private String actnCn;

    private String actnRslt;

    private String actnDt;

    private String regDt;

    private String regId;

    private String mdfcnDt;

    private String mdfcnId;

    private String dsbltyCsSe;

    private String dsbltyCs;


    private String dsbltyCsSeNm;

    private String actnRsltNm;
}
