/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FaultManageVO.java
 * Author       : 송백호
 * Created on 2025. 04. 15.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.fm.fs.vo;

import com.gcp.iot.web.cc.ComDefaultVO;
import lombok.Data;

import java.io.Serializable;

/**
 * [장애관리]장애 관리 VO 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 04. 15.</li>
 */
@Data
public class FaultManageVO extends ComDefaultVO implements Serializable {

    private static final long serialVersionUID = -1577489039434962928L;

    /**
     * 번호
     */
    private int rnum = 0;

    private String dsbltyId;

    private String dsbltySe;

    private String dsbltyCd;

    private String dsbltyCn;

    private String crspSttsSe;

    private String regDt;

    private String regId;

    private String srvcId;


    /**
     * 장애장비정보
     */
    private String dsbltyEqpmntId;

    private String eqpmntSeCd;

    private String eqpmntId;

    private String lastDataClctDt;

    private String dsbltyDt;


    private String searchSrvcId;

    private String srvcNm;

    private String searchBeginRegDt;

    private String searchEndRegDt;
}
