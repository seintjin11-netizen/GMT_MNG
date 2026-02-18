/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ServiceManageVO.java
 * Author       : 송백호
 * Created on 2025. 02. 11.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.sm.sm.vo;

import com.gcp.iot.web.cc.ComDefaultVO;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * [서비스관리]서비스 관리 VO 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 11.</li>
 */
@Data
public class ServiceManageVO extends ComDefaultVO implements Serializable {

    /**
     * 기본 생성자
     */
    public ServiceManageVO() {}

    /**
     * Platform DB에만 존재하는 서비스의 경우 사용하는 생성자
     */
    public ServiceManageVO(String ri) {
        this.ri = ri;
    }

    private static final long serialVersionUID = -3156796933699336234L;

    /**
     * 번호
     */
    private int rnum = 0;

    /**
     * 서비스아이디
     */
    private String srvcId;

    /**
     * CB_RI
     */
    private String ri;

    /**
     * 서비스명
     */
    private String srvcNm;

    /**
     * 데이터수집주기구분코드
     */
    private String dataClctCyclSeCd;

    /**
     * 데이터수집주기
     */
    private String dataClctCycl;

    /**
     * 디바이스등록정책구분
     */
    private String dvcRegPlcySe;

    /**
     * 서비스접근키사용여부
     */
    private String srvcAcsKeyUseYn;

    /**
     * 서비스접근키
     */
    private String srvcAcsKey;

    /**
     * MQTT사용여부
     */
    private String mqttUseYn;

    /**
     * MQTT아이디
     */
    private String mqttId;

    /**
     * MQTT비밀번호
     */
    private String mqttPswd;

    /**
     * 주기보고여부
     */
    private String cyclRptYn;

    /**
     * 주기보고주소
     */
    private String cyclRptAddr;

    /**
     * 단말등록여부
     */
    private String trmnlRegYn;

    /**
     * 단말등록주소
     */
    private String trmnlRegAddr;

    /**
     * 제어결과여부
     */
    private String cntrlRsltYn;

    /**
     * 제어결과주소
     */
    private String cntrlRsltAddr;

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
     * 데이터수집총건수
     */
    private String dataCollectTotCnt;

    /**
     * 데이터수집성공건수
     */
    private String dataCollectSuccessCnt;

    /**
     * 데이터수집실패건수
     */
    private String dataCollectFailCnt;

    /**
     * 제어총건수
     */
    private String controlTotCnt;

    /**
     * 제어성공건수
     */
    private String controlSuccessCnt;

    /**
     * 제어실패건수
     */
    private String controlFailCnt;

    /**
     * 제어실행건수
     */
    private String controlExcnCnt;

    /**
     * 데이터사용량
     */
    private String dataUse;

    /**
     * 데이터사용율
     */
    private String dataUseRt;

    /**
     * 디바이스 총 개수
     */
    private String dvcCnt;

    /**
     * 활성화된 디바이스 개수
     */
    private String activated;

    /**
     * 비활성화된 디바이스 개수
     */
    private String deactivated;

    /**
     * Platform DB에서 조회한 RI 리스트
     */
    private List<String> srvcRiList = new ArrayList<String>();

    /**
     * 서비스 내 존재하는 데이터 모델 리스트
     */
    private List<DataModelManageVO> dataModelManageVOList = new ArrayList<DataModelManageVO>();

    /**
     * 삭제할 데이터 모델 아이디 리스트
     */
    private List<String> delDataMdlIdList = new ArrayList<String>();

    /**
     * 삭제할 데이터 모델 필드 아이디 리스트
     */
    private List<String> delDataFldIdList = new ArrayList<String>();
}
