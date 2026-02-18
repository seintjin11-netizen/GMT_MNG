/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserUpdateServiceImpl.java
 * Author       : 윤재영
 * Created on   : 2025-02-13
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.uc.service.impl;

import org.springframework.stereotype.Service;

import com.gcp.iot.web.cc.Constants;
import com.gcp.iot.web.cc.CryptoARIAUtil;
import com.gcp.iot.web.cc.EgovFileScrty;
import com.gcp.iot.web.cc.EgovStringUtil;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.ua.uc.mapper.UserUpdateMapper;
import com.gcp.iot.web.ua.uc.service.UserUpdateService;
import com.gcp.iot.web.ua.uc.vo.UserInfoUpdateVO;
import com.gcp.iot.web.ua.uc.vo.UserPasswordUpdateVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;

/**
 * [사용자 접속] 사용자 정보 수정 서비스 구현체 <br>
 * 사용자 비밀번호, 정보 수정과 탈퇴를 처리한다.
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-13</li>
 */
@Service
@RequiredArgsConstructor
public class UserUpdateServiceImpl implements UserUpdateService {

	private static final String TELNO_REGEX = "\\d+";
	private static final int TELNO_MAX_LENGTH = 11;
	private static final String EMAIL_REGEX = "^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$";

	private final UserUpdateMapper userUpdateMapper;
	private final CryptoARIAUtil cryptoARIAUtil;

	/**
	 * 사용자 비밀번호를 변경한다.
	 * @param loginVO 로그인 된 사용자 VO
	 * @param passwordUpdateVO 변경할 비밀번호 정보 VO
	 */
	@Override
	public void updateUserPassword(LoginVO loginVO, UserPasswordUpdateVO passwordUpdateVO) {
		validatePassword(loginVO, passwordUpdateVO);
		// 비밀번호를 서버에서 재암호화한다.
		String encryptPassword = EgovFileScrty.encryptPassword(passwordUpdateVO.getChgPassword(), loginVO.getUserId());

		loginVO.setPswdEncpt(encryptPassword);
		loginVO.setMdfcnId(loginVO.getUserId());
		loginVO.setSttsCd(Constants.USER_STS_ACTIVATE);
		userUpdateMapper.updateUserPassword(loginVO);
	}

	/**
	 * 로그인 된 사용자 VO와 변경할 비밀번호 정보 VO 를 검증한다.
	 * @param loginVO 로그인 된 사용자 VO
	 * @param passwordUpdateVO 변경할 비밀번호 정보 VO
	 */
	private void validatePassword(LoginVO loginVO, UserPasswordUpdateVO passwordUpdateVO) {
		// 입력받은 현재 비밀번호가 일치하지 않다면 예외가 발생한다.
		if (!EgovFileScrty.checkPassword(passwordUpdateVO.getCurrentPassword(), loginVO.getPswdEncpt(),
				loginVO.getUserId().getBytes())) {
			throw new EyesBoxException(ErrorCode.CURRENT_PASSWORD_INVALID);
		}

		// 새 비밀번호가 현재 비밀번호와 같다면 예외가 발생한다.
		if (EgovFileScrty.checkPassword(passwordUpdateVO.getChgPassword(), loginVO.getPswdEncpt(),
				loginVO.getUserId().getBytes())) {
			throw new EyesBoxException(ErrorCode.CHANGE_PASSWORD_MISMATCH);
		}

		// 새 비밀번호가 새 비밀번호 확인과 일치하지 않다면 예외가 발생한다.
		if (!passwordUpdateVO.getChgPassword().equals(passwordUpdateVO.getCfmPassword())) {
			throw new EyesBoxException(ErrorCode.CFM_PASSWORD_MISMATCH);
		}
	}

	/**
	 * 사용자 정보를 수정한다.
	 * @param loginVO 로그인 된 사용자 VO
	 * @param infoUpdateVO 변경할 사용자 정보 VO (관리자가 사용자 정보를 수정할 때 mdfcnId 필드는 관리자의 userId)
	 */
	@Override
	public void updateUserInfo(LoginVO loginVO, UserInfoUpdateVO infoUpdateVO) {
		// 관리자가 사용자 정보를 변경할 수 있으므로 두 파라미터를 비교하여 LoginVO를 가져온다.
		LoginVO targetVO = selectTargetUser(loginVO, infoUpdateVO);

		if (loginVO.getUserId().equals(targetVO.getUserId())) {
			validateUserInfo(infoUpdateVO);
		}
		targetVO.setTelnoEncpt(cryptoARIAUtil.encryptData(infoUpdateVO.getPhoneNumber()));
		targetVO.setEmlAddrEncpt(cryptoARIAUtil.encryptData(infoUpdateVO.getEmail()));

		targetVO.setUserNm(infoUpdateVO.getName());
		targetVO.setMdfcnId(infoUpdateVO.getMdfcnId());
		targetVO.setSttsCd(Constants.USER_STS_ACTIVATE);
		userUpdateMapper.updateUserInfo(targetVO);
	}

	/**
	 * 사용자가 직접 수정 할 때는 연락처와 이메일을 입력받고 검증한다.
	 * @param userInfoUpdateVO - 회원가입 VO
	 */
	private void validateUserInfo(UserInfoUpdateVO userInfoUpdateVO) {
		// 연락처가 비어있으면 예외가 발생한다.
		if (EgovStringUtil.isEmpty(userInfoUpdateVO.getPhoneNumber())) {
			throw new EyesBoxException(ErrorCode.TELNO_REQUIRED);
		}
		validatePhoneNumber(userInfoUpdateVO.getPhoneNumber());

		// 이메일이 비어있으면 예외가 발생한다.
		if (EgovStringUtil.isEmpty(userInfoUpdateVO.getEmail())) {
			throw new EyesBoxException(ErrorCode.EMAIL_REQUIRED);
		}
		validateEmail(userInfoUpdateVO.getEmail());
	}

	/**
	 * 변경할 사용자 정보 VO의 연락처 원문을 검증한다.
	 * @param telno 변경할 사용자 정보 VO의 phoneNumber 필드
	 */
	private void validatePhoneNumber(String telno) {
		// 연락처 형식에 맞지 않으면 예외가 발생한다.
		if (!telno.matches(TELNO_REGEX)) {
			throw new EyesBoxException(ErrorCode.TELNO_MISMATCH);
		}

		// 연락처가 11자를 초과하면 예외가 발생한다.
		if (telno.length() > TELNO_MAX_LENGTH) {
			throw new EyesBoxException(ErrorCode.TELNO_LENGTH_INVALID);
		}
	}

	/**
	 * 변경할 사용자 정보 VO의 이메일 원문을 검증한다.
	 * @param email 변경할 사용자 정보 VO의 email 필드
	 */
	private void validateEmail(String email) {
		// 이메일 형식에 맞지 않으면 예외가 발생한다.
		if (!email.matches(EMAIL_REGEX)) {
			throw new EyesBoxException(ErrorCode.EMAIL_MISMATCH);
		}
	}

	/**
	 * 계정을 탈퇴한다. (soft delete 를 위해 실제 삭제가 아닌 useYn과 sttsCd를 변경한다.)
	 * @param loginVO  로그인 된 사용자 정보
	 * @param infoUpdateVO 탈퇴할 사용자 ID가 매핑된 VO
	 */
	@Override
	public void deleteUser(LoginVO loginVO, UserInfoUpdateVO infoUpdateVO) {
		// 관리자가 사용자 계정을 탈퇴할 수 있으므로 두 파라미터를 비교하여 LoginVO를 가져온다.
		LoginVO targetVO = selectTargetUser(loginVO, infoUpdateVO);

		targetVO.setUseYn(Constants.NOT_USE);
		targetVO.setSttsCd(Constants.USER_STS_DEL);
		targetVO.setMdfcnId(infoUpdateVO.getMdfcnId());
		userUpdateMapper.deleteUser(targetVO);
	}

	/**
	 * 사용자 계정 활성화 여부를 변경한다. (관리자 기능)
	 * @param loginVO 로그인 된 사용자 정보
	 * @param infoUpdateVO 탈퇴할 사용자 ID와 상태 코드가 매핑된 VO
	 */
	@Override
	public void updateUserActivate(LoginVO loginVO, UserInfoUpdateVO infoUpdateVO) {
		LoginVO targetVO = selectTargetUser(loginVO, infoUpdateVO);

		targetVO.setMdfcnId(infoUpdateVO.getMdfcnId());

		if (targetVO.getSttsCd().equals(Constants.USER_STS_ACTIVATE)) {
			targetVO.setSttsCd(Constants.USER_STS_DEACTIVATE);
			userUpdateMapper.updateUserActivate(targetVO);
			return;
		}

		targetVO.setSttsCd(Constants.USER_STS_ACTIVATE);
		userUpdateMapper.updateUserActivate(targetVO);
	}

	/**
	 * 로그인 한 사용자와 변경할 사용자 정보를 비교하여 LoginVo를 반환한다.
	 * @param loginVO 로그인 한 사용자 정보 VO
	 * @param infoUpdateVO 변경할 사용자 정보 VO
	 * @return 사용자 정보 VO
	 */
	private LoginVO selectTargetUser(LoginVO loginVO, UserInfoUpdateVO infoUpdateVO) {
		if (!loginVO.getUserId().equals(infoUpdateVO.getUserId())) {
			return userUpdateMapper.selectUserByUserId(infoUpdateVO.getUserId())
					.orElseThrow(() -> new EyesBoxException(ErrorCode.USER_NOT_FOUND));
		}

		return loginVO;
	}
}
