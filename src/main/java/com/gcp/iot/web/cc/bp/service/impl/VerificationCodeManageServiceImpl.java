/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : VerificationManageServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-04-22
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */

package com.gcp.iot.web.cc.bp.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;

import com.gcp.iot.web.cc.bp.mapper.VerificationCodeManageMapper;
import com.gcp.iot.web.cc.bp.service.VerificationCodeManageService;
import com.gcp.iot.web.cc.bp.vo.VerificationCodeVO;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [공통] 인코드 관리 서비스 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-22</li>
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class VerificationCodeManageServiceImpl implements VerificationCodeManageService {

	private final VerificationCodeManageMapper verificationCodeManageMapper;

	/**
	 * 인증코드를 생성한다.
	 * @param loginVO 사용자 VO
	 */
	@Override
	public VerificationCodeVO createVerificationCode(LoginVO loginVO) {
		StringBuilder code = new StringBuilder();
		// 6자리 인증번호를 생성한다.
		for (int i = 0; i < 6; i++) {
			code.append((int)(Math.random() * 10));
		}

		VerificationCodeVO verificationCodeVO = new VerificationCodeVO();
		verificationCodeVO.setCertCd(code.toString());
		verificationCodeVO.setUserId(loginVO.getUserId());
		verificationCodeVO.setExpryDt(LocalDateTime.now().plusMinutes(3).toString());

		verificationCodeManageMapper.createVerificationCode(verificationCodeVO);

		return verificationCodeVO;
	}

	/**
	 * 인증코드를 조회한다.
	 * @param verificationCodeVO 인증코드 VO
	 * @return boolean
	 */
	public boolean selectVerificationCode(VerificationCodeVO verificationCodeVO) {
		VerificationCodeVO result = verificationCodeManageMapper.selectVerificationCode(verificationCodeVO);

		if (result == null) {
			return false;
		}

		LocalDateTime now = LocalDateTime.now();

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		LocalDateTime expryDt = LocalDateTime.parse(result.getExpryDt(), formatter);

		if (expryDt.isBefore(now)) {
			throw new EyesBoxException(ErrorCode.VERIFICATION_CODE_IS_EXPIRED);
		}

		return true;
	}
}
