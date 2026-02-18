/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserRegistVO
 * Author       : 윤재영
 * Created on   : 2025-02-13
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.ur.vo;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

import lombok.*;

/**
 * [사용자 접속] 회원가입 VO <br>
 * 회원가입, 관리자의 사용자 등록에 사용된다. <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-12</li>
 */
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class UserRegistVO {

	/**
	 * 사용자 아이디
	 */
	@NotBlank(message = "아이디는 공백이 입력될 수 없습니다.")
	@Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9]{5,19}$",
			message = "아이디는 영문자로 시작하는 6~20자의 영문자 또는 숫자여야 합니다.")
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
	 * 암호화 된 비밀번호
	 */
	@Pattern(regexp = "((?=.*[a-zA-Z])(?=.*[0-9!@#$%]).{8,})",
			message = "비밀번호는 영문자, 숫자 또는 특수문자를 포함한 8글자 이상이어야 합니다.")
	private String pswdEncpt;

	/**
	 * 비밀번호확인
	 */
	@Pattern(regexp = "((?=.*[a-zA-Z])(?=.*[0-9!@#$%]).{8,})",
			message = "비밀번호는 영문자, 숫자 또는 특수문자를 포함한 8글자 이상이어야 합니다.")
	private String cfmPassword;

	/**
	 * 사용자 이름
	 */
	@NotBlank(message = "이름은 필수로 입력되어야 합니다.")
	private String userNm;

	/**
	 * 암호화 된 연락처
	 */
	private String telnoEncpt;

	/**
	 * 암호화 된 이메일
	 */
	private String emlAddrEncpt;

	/**
	 * 등록아이디
	 */
	private String regId;

	/**
	 * 수정아이디
	 */
	private String mdfcnId;

	/**
	 * 사용자 등록 상태
	 */
	private String sttsCd;

	/**
	 * 권한코드
	 */
	private String authorCode;

	/**
	 * 연락처 원문
	 */
	private String phoneNumber;

	/**
	 * 이메일 원문
	 */
	private String email;

	// TODO: 서비스 관련 필드 추가
}
