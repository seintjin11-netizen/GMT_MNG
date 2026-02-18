/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DataModelManageVO.java
 * Author       : 송백호
 * Created on 2025. 02. 12.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.mm.vo;

import com.gcp.iot.web.cc.ComDefaultVO;
import com.gcp.iot.web.vo.dvo.PlfDefaultVO;
import com.gcp.iot.web.vo.dvo.SubDVO;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * [데이터모델관리]데이터 모델 관리 VO 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 12.</li>
 */
@Data
@NoArgsConstructor
public class DataModelManageVO extends ComDefaultVO implements Serializable {

    private static final long serialVersionUID = 3168611440236358795L;

    /**
     * 서비스데이터모델아이디
     */
    private String srvcDataMdlId;

    /**
     * 서비스아이디
     */
    private String srvcId;

    /**
     * 데이터모델명
     */
    private String dataMdlNm;

    /**
     * 컨테이너명
     */
    private String cntanrNm;

    /**
     * 컨테이너 RI (기기 데이터 모델에서 사용)
     */
    private String ri;

    /**
     * 기본모델여부
     */
    private String bscMdlYn;

    /**
     * 기기데이터모델아이디
     */
    private String dvcDataMdlId;

    /**
     * 기기아이디
     */
    private String dvcId;

    /**
     * 서비스이름
     */
    private String srvcNm;

    /**
     * 데이터모델필드리스트
     */
    private List<DataModelFieldVO> modelFieldVOList = new ArrayList<DataModelFieldVO>();

    /**
     * 사용여부
     * 서비스 데이터 모델, 기기 데이터 모델 필드와 충돌이 일어나지 않게 유의
     */
    private String useYn;

    /**
     * 데이터 모델을 구독하고 있는 플랫폼 SUB VO
     */
    private List<SubDVO> subDVOList = new ArrayList<>();

    /**
     * 플랫폼 VO를 매니저 VO에 매핑하기 위한 생성자
     */
    public DataModelManageVO(PlfDefaultVO plfDefaultVO) {
        this.ri = plfDefaultVO.getRi();
    }


    private List<DataModelManageVO> dataModelManageVOList = new ArrayList<>();

    private List<String> delDataMdlIdList = new ArrayList<>();

    private List<String> delDataFldIdList = new ArrayList<>();

    private String bgngDt;

    private String endDt;

    private String searchSe;
}
