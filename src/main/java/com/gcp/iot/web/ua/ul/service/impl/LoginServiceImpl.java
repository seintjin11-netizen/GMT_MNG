/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LoginServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-02-14
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.ul.service.impl;

import java.sql.SQLException;

import com.gcp.iot.web.cc.*;
import com.gcp.iot.web.ss.um.vo.UserManageVO;
import org.springframework.stereotype.Service;

import com.gcp.iot.web.cc.bp.service.NtcnService;
import com.gcp.iot.web.cc.bp.service.VerificationCodeManageService;
import com.gcp.iot.web.cc.bp.templates.MailTemplates;
import com.gcp.iot.web.cc.bp.vo.NtcnInfoVO;
import com.gcp.iot.web.cc.bp.vo.VerificationCodeVO;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.ua.uc.mapper.UserUpdateMapper;
import com.gcp.iot.web.ua.ul.mapper.LoginMapper;
import com.gcp.iot.web.ua.ul.service.LoginService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;

/**
 * [사용자 접속] 로그인 서비스 구현체 <br>
 * 로그인 관련 기능과 아이디, 비밀번호 찾기 기능을 처리한다. <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-14</li>
 */
@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

	private static final String ID_REGEX = "^[a-zA-Z][a-zA-Z0-9]{5,19}$";
	private static final String TELNO_REGEX = "\\d+";
	private static final int TELNO_MAX_LENGTH = 11;
	private static final String EMAIL_REGEX = "^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$";

	private final LoginMapper loginMapper;
	private final UserUpdateMapper userUpdateMapper;
	private final CryptoARIAUtil cryptoARIAUtil;

	private final NtcnService ntcnService;
	private final VerificationCodeManageService verificationCodeManageService;

	/**
	 * 이름, 연락처, 이메일을 서버에서 검증한다.
	 * @param loginVO 이름, 연락처, 이메일 정보가 담긴 VO
	 * @throws EyesBoxException 검증 과정에서 발생한 예외
	 */
	@Override
	public void selectValidateFindIdForm(LoginVO loginVO) {
		// 이름이 비어있으면 예외가 발생한다.
		if (EgovStringUtil.isEmpty(loginVO.getUserNm())) {
			throw new EyesBoxException(ErrorCode.USER_NAME_IS_EMPTY);
		}

		// 연락처가 비어있으면 예외가 발생한다.
		if (EgovStringUtil.isEmpty(loginVO.getPhoneNumber())) {
			throw new EyesBoxException(ErrorCode.TELNO_REQUIRED);
		}
		validatePhoneNumber(loginVO.getPhoneNumber());

		// 이메일이 비어있으면 예외가 발생한다.
		if (EgovStringUtil.isEmpty(loginVO.getEmail())) {
			throw new EyesBoxException(ErrorCode.EMAIL_REQUIRED);
		}
		validateEmail(loginVO.getEmail());
	}

	/**
	 * 아이디, 이름, 연락처, 이메일을 서버에서 검증한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 */
	@Override
	public void selectValidateFindPwForm(LoginVO loginVO) {
		validateAccountForm(loginVO);
	}

	/**
	 * 아이디, 이름, 이메일 형식과 사용자가 존재하는지 검증한다.
	 * @param loginVO 아이디, 이름, 이메일 정보가 담긴 VO
	 */
	@Override
	public void selectValidateUnlockAccountForm(LoginVO loginVO) {
		validateAccountForm(loginVO);

		loginVO.setTelnoEncpt(cryptoARIAUtil.encryptData(loginVO.getPhoneNumber()));
		loginVO.setEmlAddrEncpt(cryptoARIAUtil.encryptData(loginVO.getEmail()));
		LoginVO result = loginMapper.selectUserIdByUserInfo(loginVO);
		if (result == null) {
			throw new EyesBoxException(ErrorCode.USER_NOT_FOUND);
		}

		if (!Constants.USER_STS_LOCK.equals(result.getSttsCd())) {
			throw new EyesBoxException(ErrorCode.USER_ACCOUNT_NOT_LOCKED);
		}
	}

	/**
	 * 아이디, 이름, 연락처, 이메일을 서버에서 검증한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 */
	private void validateAccountForm(LoginVO loginVO) {
		// 아이디가 비어있으면 예외가 발생한다.
		if (EgovStringUtil.isEmpty(loginVO.getUserId())) {
			throw new EyesBoxException(ErrorCode.USER_ID_IS_EMPTY);
		}
		if (!loginVO.getUserId().matches(ID_REGEX)) {
			throw new EyesBoxException(ErrorCode.USER_ID_MISMATCH);
		}

		// 이름이 비어있으면 예외가 발생한다.
		if (EgovStringUtil.isEmpty(loginVO.getUserNm())) {
			throw new EyesBoxException(ErrorCode.USER_NAME_IS_EMPTY);
		}

		// 이메일이 비어있으면 예외가 발생한다.
		if (EgovStringUtil.isEmpty(loginVO.getEmail())) {
			throw new EyesBoxException(ErrorCode.EMAIL_REQUIRED);
		}
		validateEmail(loginVO.getEmail());
	}

	/**
	 * 사용자 정보 VO의 연락처 원문을 검증한다.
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
	 * 사용자 정보 VO의 이메일 원문을 검증한다.
	 * @param email 변경할 사용자 정보 VO의 email 필드
	 */
	private void validateEmail(String email) {
		// 이메일 형식에 맞지 않으면 예외가 발생한다.
		if (!email.matches(EMAIL_REGEX)) {
			throw new EyesBoxException(ErrorCode.EMAIL_MISMATCH);
		}
	}

	/**
	 * 이름, 연락처, 이메일로 아이디를 조회한다.
	 * @param loginVO 이름, 연락처, 이메일 정보가 담긴 VO
	 * @return 부분 비식별화 된 아이디가 담긴 VO
	 */
	@Override
	public LoginVO selectUserIdByUserInfo(LoginVO loginVO) {
		loginVO.setTelnoEncpt(cryptoARIAUtil.encryptData(loginVO.getPhoneNumber().replaceAll("-", "")));
		loginVO.setEmlAddrEncpt(cryptoARIAUtil.encryptData(loginVO.getEmail()));

		LoginVO result = loginMapper.selectUserIdByUserInfo(loginVO);
		if (result == null) {
			return null;
		}

		// 부분 비식별화한다.
		String userId = result.getUserId();
		int idLength = userId.length();

		// 아이디는 최소 6글자이기 때문에 NPE 가 발생하지 않는다.
		int divide = idLength / 2;
		int start = (idLength / 2) - 1;
		int end = start + divide;

		StringBuilder maskedPart = new StringBuilder();
		for (int i = 0; i < divide; i++) {
			maskedPart.append("*");
		}

		result.setUserId(userId.substring(0, start)
				+ maskedPart
				+ userId.substring(end));
		return result;
	}

	/**
	 * 임시 비밀번호를 생성 및 저장하고 메일로 전송한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 * @return loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 */
	@Override
	public LoginVO updateUserPwReset(LoginVO loginVO) {
		loginVO.setTelnoEncpt(cryptoARIAUtil.encryptData(loginVO.getPhoneNumber().replaceAll("-", "")));
		loginVO.setEmlAddrEncpt(cryptoARIAUtil.encryptData(loginVO.getEmail()));

		// 조회된 사용자가 없다면 null을 반환한다.
		LoginVO result = loginMapper.selectUserIdByUserInfo(loginVO);
		if (result == null) {
			return null;
		}

		// 프론트엔드에서 암호화 하지 않은 임시 비밀번호
		String initPassword = loginVO.getTempPswd();

		// 비밀번호를 암호화한다.
		result.setPswdEncpt(EgovFileScrty.encryptPassword(loginVO.getPswdEncpt(), result.getUserId()));
		result.setMdfcnId(result.getUserId());

		// 로그인 시 마이페이지 리다이렉트를 위해 사용자의 상태를 INIT 상태로 변경한다.
		result.setSttsCd(Constants.USER_STS_INIT);

		userUpdateMapper.updateUserPassword(result);

		// 알림 등록 및 메일을 전송한다.
		NtcnInfoVO ntcnInfoVO = new NtcnInfoVO();
		ntcnInfoVO.setNtcnTtl(MailTemplates.PASSWORD_INITIALIZE_SUBJECT);
		ntcnInfoVO.setNtcnCn(MailTemplates.getPasswordTemplate(loginVO.getUserNm(), initPassword));
		ntcnInfoVO.setSndngSe("FIND_PASSWORD");
		ntcnInfoVO.setRegId("SYSTEM");

		ntcnService.createEmailNtcn(ntcnInfoVO, loginVO);
		return loginVO;
	}

	/**
	 * 계정 잠김 해제 인증번호를 생성하고 메일로 전송한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 */
	@Override
	public void createUnlockAccountVerificationCd(LoginVO loginVO) {
		VerificationCodeVO verificationCodeVO = verificationCodeManageService.createVerificationCode(loginVO);

		// 알림 등록 및 메일을 전송한다.
		String mailCn = MailTemplates.getUnlockAccountTemplate();
		mailCn = mailCn.replace("${name}", loginVO.getUserNm());
		mailCn = mailCn.replace("${certCd}", verificationCodeVO.getCertCd());

		NtcnInfoVO ntcnInfoVO = new NtcnInfoVO();
		ntcnInfoVO.setNtcnTtl(MailTemplates.UNLOCK_ACCOUNT_VERIFICATION_SUBJECT);
		ntcnInfoVO.setNtcnCn(mailCn);
		ntcnInfoVO.setSndngSe("UNLOCK_ACCOUNT");
		ntcnInfoVO.setRegId("SYSTEM");

		ntcnService.createEmailNtcn(ntcnInfoVO, loginVO);
	}

	/**
	 * 사용자 계정 잠김을 해제한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 */
	@Override
	public void updateUnlockUserAccount(LoginVO loginVO) throws SQLException {
		VerificationCodeVO verificationCodeVO = new VerificationCodeVO();
		verificationCodeVO.setCertCd(loginVO.getCertCd());
		verificationCodeVO.setUserId(loginVO.getUserId());

		if (!verificationCodeManageService.selectVerificationCode(verificationCodeVO)) {
			throw new EyesBoxException(ErrorCode.VERIFICATION_FAIL);
		}

		loginVO.setSttsCd("CONFM");
		loginMapper.updateUserStts(loginVO);
	}

	@Override
	public LoginVO autoLogin(String userId) {
		LoginVO userManageVO = loginMapper.autoLogin(userId);
		return userManageVO;
	}
}
