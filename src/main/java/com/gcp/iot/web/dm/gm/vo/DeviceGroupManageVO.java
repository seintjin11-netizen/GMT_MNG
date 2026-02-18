/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceGroupManageVO.java
 * Author       : 송백호
 * Created on 2025. 03. 19.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.gm.vo;

import com.gcp.iot.web.cc.ComDefaultVO;
import lombok.Data;

import java.io.Serializable;

/**
 * [기기관리]기기 그룹 관리 VO 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 03. 19.</li>
 */
@Data
public class DeviceGroupManageVO extends ComDefaultVO implements Serializable {

    private static final long serialVersionUID = 7387589493823347102L;

    /**
     * 기기그룹아이디
     */
    private String dvcGroupId;

    /**
     * 서비스아이디
     */
    private String srvcId;

    /**
     * ri
     */
    private String ri;

    /**
     * 기기그룹명
     */
    private String dvcGroupNm;

    /**
     * 사용여부
     */
    private String useYn;

    /**
     * 등록일시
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
     * 기본여부
     */
    private String bscGroupYn;


    /**
     * 서비스이름
     */
    private String srvcNm;

    /**
     * 기기 개수
     */
    private int dvcCnt;
}
