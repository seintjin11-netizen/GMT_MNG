/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : HistoryVO
 * Author       : 윤재영
 * Created on   : 2025-02-18
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.am.vo;

import java.io.Serializable;

import com.gcp.iot.web.cc.ComDefaultVO;

import lombok.Data;

/**
 * [접속통계] 접속통계 관련 정보가 담긴 VO <br>
 * 시스템로그, 에러로그
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-18</li>
 */
@Data
public class HistoryVO extends ComDefaultVO implements Serializable {

    private static final long serialVersionUID = -3156796933699336234L;

    /**
     * 번호
     */
    private Integer rnum = 0;

    /**
     * 이력아이디
     */
    private String hstryId;

    /**
     * 기관코드
     */
    private String instCd;

    /**
     * 요청일시
     */
    private String dmndDt;

    /**
     * 서비스URL
     */
    private String srvcUrl;

    /**
     * 서비스명
     */
    private String srvcNm;

    /**
     * 메소드명
     */
    private String mthdNm;

    /**
     * 처리구분코드
     */
    private String prcsSeCd;

    /**
     * 처리시간
     */
    private Long prcsHr;

    /**
     * 처리대상
     */
    private String prcsTrgt;

    /**
     * 등록아이피
     */
    private String regIp;

    /**
     * 오류내용
     */
    private String errCn;

    /**
     * 등록일시
     */
    private String regDt;

    /**
     * 등록아이디
     */
    private String regId;

    /**
     * 개수
     */
    private String cnt;

    /**
     * 검색조건 시작일
     */
    private String searchBeginRegDt;

    /**
     * 검색조건 종료일
     */
    private String searchEndRegDt;
}
