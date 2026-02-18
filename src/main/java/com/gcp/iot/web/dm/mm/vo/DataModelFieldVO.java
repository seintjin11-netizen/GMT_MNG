/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DataModelFieldVO.java
 * Author       : 송백호
 * Created on 2025. 02. 12.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.mm.vo;

import com.gcp.iot.web.cc.ComDefaultVO;
import lombok.Data;

import java.io.Serializable;

/**
 * [데이터모델관리]데이터 모델 필드 VO 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 12.</li>
 */
@Data
public class DataModelFieldVO extends ComDefaultVO implements Serializable {

    private static final long serialVersionUID = 7208462547388253347L;

    /**
     * 데이터모델필드아이디
     */
    private String dataMdlFldId;

    /**
     * 서비스데이터모델아이디
     */
    private String srvcDataMdlId;

    /**
     * 데이터필드
     */
    private String dataFld;

    /**
     * 데이터필드명
     */
    private String dataFldNm;

    /**
     * 데이터포맷구분코드
     */
    private String dataFrmtSeCd;
}
