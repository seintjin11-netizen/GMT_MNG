/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserRegistServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-02-13
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.ur.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.cc.Constants;
import com.gcp.iot.web.cc.CryptoARIAUtil;
import com.gcp.iot.web.cc.EgovFileScrty;
import com.gcp.iot.web.cc.EgovStringUtil;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.ss.um.mapper.UserManageMapper;
import com.gcp.iot.web.ss.um.vo.UserManageVO;
import com.gcp.iot.web.ua.ur.mapper.UserRegistMapper;
import com.gcp.iot.web.ua.ur.service.UserRegistService;
import com.gcp.iot.web.ua.ur.vo.UserRegistVO;

import lombok.RequiredArgsConstructor;

/**
 * [사용자 접속] 사용자 회원가입 서비스 구현체 <br>
 * 사용자 계정 등록 및 아이디 중복 여부를 검사한다. <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-13</li>
 */
@Service
@RequiredArgsConstructor
public class UserRegistServiceImpl implements UserRegistService {

	private static final String TELNO_REGEX = "\\d+";
	private static final int TELNO_MAX_LENGTH = 11;
	private static final String EMAIL_REGEX = "^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$";

	private final UserManageMapper userManageMapper;
	private final UserRegistMapper userRegistMapper;
	private final CryptoARIAUtil cryptoARIAUtil;

	/**
	 * 사용자 계정을 등록한다.
	 * @param userRegistVO 회원가입 VO (관리자가 사용자를 등록할 시 regId 필드는 관리자의 userId)
	 */
	@Override
	public void createUser(UserRegistVO userRegistVO) {
		// API를 직접 호출하는 경우를 대비하여 아이디 중복 여부를 다시 검사한다.
		if (userRegistMapper.selectUserIdDuplicate(userRegistVO) != 0) {
			throw new EyesBoxException(ErrorCode.USER_ID_INVALID);
		}

		if (userRegistVO.getUserId().equals(userRegistVO.getRegId())) {
			validateUserReg(userRegistVO);
			userRegistVO.setSttsCd(Constants.USER_STS_ACTIVATE);
		}
		userRegistVO.setTelnoEncpt(cryptoARIAUtil.encryptData(userRegistVO.getPhoneNumber()));
		userRegistVO.setEmlAddrEncpt(cryptoARIAUtil.encryptData(userRegistVO.getEmail()));

		if (!userRegistVO.getUserId().equals(userRegistVO.getRegId())) {
			userRegistVO.setSttsCd(Constants.USER_STS_INIT);
		}
		// 비밀번호를 서버에서 재암호화한다.
		String encryptPassword = EgovFileScrty.encryptPassword(userRegistVO.getPswdEncpt(), userRegistVO.getUserId());
		userRegistVO.setPswdEncpt(encryptPassword);

		UserManageVO userManageVO = new UserManageVO();
		userManageVO.setUserId(userRegistVO.getUserId());
		userManageVO.setAuthrtCd("user");

		userRegistMapper.createUser(userRegistVO);
		userManageMapper.insertUserAuth(userManageVO);
	}

	/**
	 * 사용자가 직접 회원가입을 할 때는 연락처와 이메일을 입력받고 검증한다.
	 * @param userRegistVO - 회원가입 VO
	 */
	private void validateUserReg(UserRegistVO userRegistVO) {
		// 연락처가 비어있으면 예외가 발생한다.
		if (EgovStringUtil.isEmpty(userRegistVO.getPhoneNumber())) {
			throw new EyesBoxException(ErrorCode.TELNO_REQUIRED);
		}
		validatePhoneNumber(userRegistVO.getPhoneNumber());

		// 이메일이 비어있으면 예외가 발생한다.
		if (EgovStringUtil.isEmpty(userRegistVO.getEmail())) {
			throw new EyesBoxException(ErrorCode.EMAIL_REQUIRED);
		}
		validateEmail(userRegistVO.getEmail());
	}

	/**
	 * 연락처의 형식과 길이를 검증한다.
	 * @param telno 회원가입 VO의 phoneNumber 필드
	 */
	private void validatePhoneNumber(String telno) {
		// 연락처 형식에 맞지 않으면 예외가 발생한다.
		if (!telno.matches(TELNO_REGEX)) {
			throw new EyesBoxException(ErrorCode.TELNO_MISMATCH);
		}

		// 연락처의 길이가 최대 길이보다 길면 예외가 발생한다.
		if (telno.length() > TELNO_MAX_LENGTH) {
			throw new EyesBoxException(ErrorCode.TELNO_LENGTH_INVALID);
		}
	}

	/**
	 * 이메일 형식을 검증한다.
	 * @param email 회원가입 VO의 email 필드
	 */
	private void validateEmail(String email) {
		if (!email.matches(EMAIL_REGEX)) {
			throw new EyesBoxException(ErrorCode.EMAIL_MISMATCH);
		}
	}

	/**
	 * 아이디 중복 여부를 검사한다.
	 * @param userRegistVO 회원가입 VO
	 * @return 중복된 값이 존재할 경우 1을 반환한다.
	 */
	@Override
	@Transactional(readOnly = true)
	public int selectUserIdDuplicate(UserRegistVO userRegistVO) {
		return userRegistMapper.selectUserIdDuplicate(userRegistVO);
	}
}
