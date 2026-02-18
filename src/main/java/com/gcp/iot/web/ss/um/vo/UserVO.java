package com.gcp.iot.web.ss.um.vo;

import java.io.Serializable;
import javax.validation.constraints.Pattern;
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
public class UserVO implements Serializable {

    private static final long serialVersionUID = -8274004534207618049L;

    /**
     * 사용자 아이디
     */
    private String userId;

    /**
     * 기관코드
     */
    private String instCd;

    /**
     * 부서코드
     */
    private String deptCd;

    /**
     * 비밀번호
     */
    @Pattern(regexp = "((?=.*[a-zA-Z])(?=.*[0-9@#$%]).{8,})", message = "비밀번호는 최소 9자에서 20자까지, 영문자, 숫자 및 특수 문자를 포함해야 합니다.")
    private String pswdEncpt;

    /**
     * 사용자 이름
     */
    private String userNm;

    /**
     * 전화번호
     */
    private String telNo;

    /**
     * 이메일 주소
     */
    @Pattern(regexp = "^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$", message = "올바르지 않은 이메일 형식입니다.")
    private String emlAddr;

    /**
     * 로그인 실패 횟수
     */
    private Integer lgnFailNmtm;

    /**
     * 최종 로그인 일시
     */
    private String lastLgnDt;

    /**
     * 비밀번호 변경 일시
     */
    private String pswdChgDt;

    /**
     * 사용 여부
     */
    private String useYN;

    /**
     * 등록 일시
     */
    private String regDt;

    /**
     * 등록 아이디
     */
    private String regId;

    /**
     * 수정 일시
     */
    private String mdfcnDt;

    /**
     * 수정 아이디
     */
    private String mdfcnId;

    /**
     * 등록 상태
     */
    private String regStts;

    /**
     * 권한 코드
     */
    private String authrtCd;

}
