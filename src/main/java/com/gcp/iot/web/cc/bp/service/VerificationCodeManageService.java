/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : VerificationManageService
 * Author       : 윤재영
 * Created on   : 2025-04-22
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.service;

import com.gcp.iot.web.cc.bp.vo.VerificationCodeVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

/**
 * [공통] 인증코드 관리 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-22</li>
 */
public interface VerificationCodeManageService {

	/**
	 * 인증코드를 생성한다.
	 * @param loginVO 사용자 VO
	 */
	VerificationCodeVO createVerificationCode(LoginVO loginVO);

	/**
	 * 인증코드를 조회한다.
	 * @param verificationCodeVO 인증코드 VO
	 * @return boolean
	 */
	boolean selectVerificationCode(VerificationCodeVO verificationCodeVO);
}
