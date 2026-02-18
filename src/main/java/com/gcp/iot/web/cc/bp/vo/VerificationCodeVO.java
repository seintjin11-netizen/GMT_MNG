/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : VerificationCodeVO
 * Author       : 윤재영
 * Created on   : 2025-04-22
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.vo;

import lombok.Data;

/**
 * [공통] 인증코드 관리 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-22</li>
 */
@Data
public class VerificationCodeVO {

	/**
	 * 고유번호
	 */
	private String innb;

	/**
	 * 인증코드
	 */
	private String certCd;

	/**
	 * 사용자아이디
	 */
	private String userId;

	/**
	 * 만료일시
	 */
	private String expryDt;
}
