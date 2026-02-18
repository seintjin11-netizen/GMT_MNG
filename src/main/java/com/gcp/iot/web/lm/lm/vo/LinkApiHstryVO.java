package com.gcp.iot.web.lm.lm.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.gcp.iot.web.cc.ComDefaultVO;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * [연계 시스템 관리]연계 시스템 이력 VO 클래스<br>
 * <br>
 * <li>@author 김영남</li>
 * <li>@date 2025. 03. 27.</li>
 */
@Data
public class LinkApiHstryVO extends ComDefaultVO implements Serializable {

    /**
     * 연계시스템이력아이디
     */
    private String linkApiHstryId;

    /**
     * 연계시스템아이디
     */
    private String linkApiId;

    /**
     * 실행일시
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Seoul")
    private Date apiExcnDt;

    /**
     * 대상아이디
     */
    private String apiTrgtId;

    /**
     * 요청정보
     */
    private String apiDmndCn;

    /**
     * 응답코드
     */
    private String apiRspnsCd;

    /**
     * 결과
     */
    private String apiRslt;

    /**
     * 등록일시
     */
    private Date regDt;

    /**
     * 등록아이디
     */
    private String regId;

    /**
     * 검색 시작 날짜
     */
    private String searchBgnDt;

    /**
     * 검색 종료 날짜
     */
    private String searchEndDt;
}
