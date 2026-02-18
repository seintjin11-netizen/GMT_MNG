/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FirmwereManageVO.java
 * Author       : 정수지
 * Created on 2025. 03. 24.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.fm.vo;


import com.gcp.iot.web.cc.ComDefaultVO;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * [기기관리]펌웨어 관리 VO 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 03. 24.</li>
 */
@Data
public class FirmwareManageVO extends ComDefaultVO implements Serializable {

    /**
     * 펌웨어 아이디
     */
    private String frmwId;

    /**
     * 펌웨어 명
     */
    private String frmwNm;

    /**
     * 펌웨어 서비스 아이디
     */
    private String srvcId;

    /**
     * 서비스 명
     */
    private String srvcNm;

    /**
     * 펌웨어 버전 ID
     */
    private String frmwVerId;

    /**
     * 펌웨어 버전
     */
    private String frmwVer;

    /**
     * 펌웨어파일 ID
     */
    private String frmwFileId;

    /**
     * 펌웨어파일 명
     */
    private String frmwFileNm;

    /**
     * 펌웨어 설명
     */
    private String frmwExpln;

    /**
     * 펌웨어 사용여부
     */
    private String frmwUseYn;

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
     * 삭제여부
     */
    private String delYn;

    /**
     * 펌웨어 버전 List
     */
    private List<FirmwareManageVO> frmwVerList;

    /**
     * 펌웨어 작업 List
     */
    private List<FirmwareJobVO> firmwareJobList;

    /**
     * 검색조건 펌웨어 사용 여부
     */
    private String searchFrmwVerUseYn;

    /**
     * 검색조건 시작일
     */
    private String searchBeginRegDt;

    /**
     * 검색조건 종료일
     */
    private String searchEndRegDt;

    /**
     * 검색조건 펌웨어 버전
     */
    private String searchFrmwVer;

    /**
     * 검색조건 서비스 Id
     */
    private String searchSrvcId;

    /**
     * 검색조건 펌웨어 명
     */
    private String searchfrmwNm;



}
