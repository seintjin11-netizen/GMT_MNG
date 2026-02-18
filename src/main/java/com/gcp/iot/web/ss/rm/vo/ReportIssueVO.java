package com.gcp.iot.web.ss.rm.vo;

import com.gcp.iot.web.cc.ComDefaultVO;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class ReportIssueVO extends ComDefaultVO {

    private Integer rnum = 0;

    /**
     * 보고서발급아이디
     */
    private String rprtIssuId;

    /**
     * 보고서서식아이디
     */
    private String rprtFrmId;

    /**
     * 보고서발급구분
     */
    private String rprtIssuSe;

    /**
     * 보고서발급파일아이디
     */
    private String rprtIssuFileId;

    /**
     * 보고서발급파일이름
     */
    private String rprtIssuFileNm;

    /**
     * 보고서발급소스
     */
    private String rprtIssuSrce;

    /**
     * 보고서발급여부
     */
    private String rprtPrtYn;

    /**
     * 사용여부
     */
    private String useYn;

    /**
     * 발급일시
     */
    private String regDt;

    /**
     * 발급아이디
     */
    private String regId;

    /**
     * 검색조건 시작일
     */
    private String searchBeginRegDt;

    /**
     * 검색조건 종료일
     */
    private String searchEndRegDt;
}
