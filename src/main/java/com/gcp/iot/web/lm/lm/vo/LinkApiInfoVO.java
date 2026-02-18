package com.gcp.iot.web.lm.lm.vo;

import com.gcp.iot.web.cc.ComDefaultVO;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * [연계 시스템 관리]연계 시스템 정보 VO 클래스<br>
 * <br>
 * <li>@author 김영남</li>
 * <li>@date 2025. 03. 27.</li>
 */
@Data
public class LinkApiInfoVO extends ComDefaultVO implements Serializable {

    /**
     * 연계시스템 API 헤더
     */
    private List<LinkApiHdrVO> linkApiHdrList;

    /**
     * 연계시스템 이력
     */
    private List<LinkApiHstryVO> linkApiHstryList;

    /**
     * 번호
     */
    private int rnum = 0;

    /**
     * 연계시스템아이디
     */
    private String linkApiId;

    /**
     * API명
     */
    private String linkApiNm;

    /**
     * 유형구분코드
     */
    private String linkApiTypeSeCd;

    /**
     * 유형구분
     */
    private String linkApiTypeSeNm;

    /**
     * 메소드구분코드
     */
    private String linkApiMthdSeCd;

    /**
     * 메소드구분
     */
    private String linkApiMthdSeNm;

    /**
     * 설명
     */
    private String linkApiExpln;

    /**
     * URL형식
     */
    private String linkApiUrl;

    /**
     * 바디여부
     */
    private String linkApiBodyYn;

    /**
     * 바디값
     */
    private String linkApiBodyVl;

    /**
     * 사용여부
     */
    private String useYn;

    /**
     * 등록일시
     */
    private Date regDt;

    /**
     * 등록아이디
     */
    private String regId;

    /**
     * 수정일시
     */
    private Date mdfcnDt;

    /**
     * 수정아이디
     */
    private String mdfcnId;
}
