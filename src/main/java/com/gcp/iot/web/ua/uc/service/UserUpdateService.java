/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserUpdateService
 * Author       : 윤재영
 * Created on   : 2025-02-13
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.uc.service;

import com.gcp.iot.web.ua.uc.vo.UserInfoUpdateVO;
import com.gcp.iot.web.ua.uc.vo.UserPasswordUpdateVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

/**
 * [사용자 접속] 사용자 정보 수정 서비스 인터페이스<br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-13</li>
 */
public interface UserUpdateService {

	/**
	 * 비밀번호를 변경한다.
	 * @param loginVO 로그인 된 사용자 VO
	 * @param passwordUpdateVO 변경할 비밀번호 정보 VO
	 */
	void updateUserPassword(LoginVO loginVO, UserPasswordUpdateVO passwordUpdateVO);

	/**
	 * 사용자 정보를 수정한다.
	 * @param loginVO 로그인 된 사용자 VO
	 * @param infoUpdateVO 변경할 사용자 정보 VO
	 */
	void updateUserInfo(LoginVO loginVO, UserInfoUpdateVO infoUpdateVO);

	/**
	 * 계정을 탈퇴한다. (soft delete 를 위해 실제 삭제가 아닌 useYn과 sttsCd를 변경한다.)
	 * @param loginVO  로그인 된 사용자 정보
	 * @param infoUpdateVO 탈퇴할 사용자 정보 VO
	 */
	void deleteUser(LoginVO loginVO, UserInfoUpdateVO infoUpdateVO);

	/**
	 * 사용자 계정 활성화 여부를 변경한다. (관리자 기능)
	 * @param loginVO 로그인 된 사용자 정보
	 * @param infoUpdateVO 변경할 사용자 정보 VO
	 */
	void updateUserActivate(LoginVO loginVO, UserInfoUpdateVO infoUpdateVO);
}
