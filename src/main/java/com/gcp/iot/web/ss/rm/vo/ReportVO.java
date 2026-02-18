package com.gcp.iot.web.ss.rm.vo;

import com.gcp.iot.web.cc.ComDefaultVO;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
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
public class ReportVO extends ComDefaultVO {

    private Integer rnum = 0;

    /**
     * 보고서서식아이디
     */
    private String rprtFrmId;

    /**
     * 보고서서식제목
     */
    @NotBlank(message = "보고서 서식 제목 입력은 필수입니다.")
    @Size(min = 1, max = 300, message = "최대 300글자까지 입력 가능합니다.")
    private String rprtFrmTitle;

    /**
     * 보고서서식내용
     */
    @NotBlank(message = "보고서 서식 내용 입력은 필수입니다.")
    private String rprtFrmCn;

    /**
     * 보고서서식구분
     */
    @NotBlank(message = "보고서 서식 구분 선택은 필수입니다.")
    private String rprtFrmSe;

    /**
     * 보고서서식아이디
     */
    private String rprtFrmFileId;

    /**
     * 보고서서식소스(HTML)
     */
    private String rprtFrmSrce;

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
     * 검색조건 시작일
     */
    private String searchBeginRegDt;

    /**
     * 검색조건 종료일
     */
    private String searchEndRegDt;

    /**
     * 기존파일 업데이트시 분기를 위해 추가
     */
    private String fileExist;
}
