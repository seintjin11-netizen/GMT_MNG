package com.gcp.iot.web.lm.lm.vo;

import com.gcp.iot.web.cc.ComDefaultVO;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * [연계 시스템 관리]연계 시스템 API헤더 VO 클래스<br>
 * <br>
 * <li>@author 김영남</li>
 * <li>@date 2025. 03. 27.</li>
 */
@Data
public class LinkApiHdrVO extends ComDefaultVO implements Serializable {

    /**
     * 연계시스템아이디
     */
    private String linkApiId;

    /**
     * 키
     */
    private String hdrKey;

    /**
     * 필수입력여부
     */
    private String esntlInptYn;

    /**
     * 기본값
     */
    private String bscVl;

    /**
     * 설명
     */
    private String hdrExpln;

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
