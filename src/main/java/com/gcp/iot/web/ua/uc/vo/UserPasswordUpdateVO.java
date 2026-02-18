/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserPasswordUpdateVO
 * Author       : 윤재영
 * Created on   : 2025-02-13
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.uc.vo;

import javax.validation.constraints.Pattern;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * [사용자 접속] 사용자 비밀번호 변경 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-13</li>
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class UserPasswordUpdateVO {

	/**
	 * 현재비밀번호
	 */
	@Pattern(regexp = "((?=.*[a-zA-Z])(?=.*[0-9!@#$%]).{8,})",
			message = "비밀번호는 영문자, 숫자 또는 특수문자를 포함한 8글자 이상이어야 합니다.")
	private String currentPassword;

	/**
	 * 변경할비밀번호
	 */
	@Pattern(regexp = "((?=.*[a-zA-Z])(?=.*[0-9!@#$%]).{8,})",
			message = "비밀번호는 영문자, 숫자 또는 특수문자를 포함한 8글자 이상이어야 합니다.")
	private String chgPassword;

	/**
	 * 비밀번호확인
	 */
	@Pattern(regexp = "((?=.*[a-zA-Z])(?=.*[0-9!@#$%]).{8,})",
			message = "비밀번호는 영문자, 숫자 또는 특수문자를 포함한 8글자 이상이어야 합니다.")
	private String cfmPassword;
}
