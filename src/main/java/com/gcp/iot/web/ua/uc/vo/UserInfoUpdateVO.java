/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserInfoUpdateVO
 * Author       : 윤재영
 * Created on   : 2025-02-13
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.uc.vo;

import javax.validation.constraints.NotBlank;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * [사용자 접속] 사용자 정보 변경 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-13</li>
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class UserInfoUpdateVO {

	@NotBlank(message = "아이디는 공백일 수 없습니다.")
	private String userId;

	@NotBlank(message = "이름은 필수로 입력되어야 합니다.")
	private String name;

	private String phoneNumber;

	private String email;

	private String mdfcnId;
}
