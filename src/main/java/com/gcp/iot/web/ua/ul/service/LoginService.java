/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LoginService
 * Author       : 윤재영
 * Created on   : 2025-02-14
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.ul.service;

import java.sql.SQLException;

import com.gcp.iot.web.ss.um.vo.UserManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

/**
 * [사용자 접속] 사용자 로그인 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-14</li>
 */
public interface LoginService {

	/**
	 * 이름, 연락처, 이메일을 서버에서 검증한다.
	 * @param loginVO 이름, 연락처, 이메일 정보가 담긴 VO
	 */
	void selectValidateFindIdForm(LoginVO loginVO);

	/**
	 * 이름, 연락처, 이메일로 아이디를 조회한다.
	 * @param loginVO 이름, 연락처, 이메일 정보가 담긴 VO
	 * @return 부분 비식별화 된 아이디가 담긴 VO
	 */
	LoginVO selectUserIdByUserInfo(LoginVO loginVO);

	/**
	 * 아이디, 이름, 연락처, 이메일을 서버에서 검증한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 */
	void selectValidateFindPwForm(LoginVO loginVO);

	/**
	 * 아이디, 이름, 이메일을 서버에서 검증한다.
	 * @param loginVO 아이디, 이름, 이메일 정보가 담긴 VO
	 */
	void selectValidateUnlockAccountForm(LoginVO loginVO);

	/**
	 * 임시 비밀번호를 생성하고 메일로 전송한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 */
	LoginVO updateUserPwReset(LoginVO loginVO);

	/**
	 * 계정 잠김 해제 인증번호를 생성하고 메일로 전송한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 */
	void createUnlockAccountVerificationCd(LoginVO loginVO);

	/**
	 * 사용자 계정 잠김을 해제한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 */
	void updateUnlockUserAccount(LoginVO loginVO) throws SQLException;

	LoginVO autoLogin(String userId);
}
