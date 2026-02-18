/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : NtcnInfoVO
 * Author       : 윤재영
 * Created on   : 2025-04-17
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.vo;

import com.gcp.iot.web.cc.ComDefaultVO;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * [공통] 알림 정보 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-17</li>
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class NtcnInfoVO extends ComDefaultVO {

    /**
     * row number
     */
    private int rnum = 0;

    /**
     * 알림아이디
     */
    private String ntcnId;

    /**
     * 알림발송방법
     */
    private String sndngMthd;

    /**
     * 알림발송방법명
     */
    private String sndngMthdNm;

    /**
     * 알림발송구분
     */
    private String sndngSe;

    /**
     * 서비스알림아이디
     */
    private String srvcNtcnId;

    /**
     * 알림발송구분명
     */
    private String sndngSeNm;

    /**
     * 알림제목
     */
    private String ntcnTtl;

    /**
     * 알림내용
     */
    private String ntcnCn;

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
     * 알림사용여부 검색
     */
    private String searchUseYn;
}
