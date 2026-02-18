/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserUpdateMapper
 * Author       : 윤재영
 * Created on   : 2025-02-13
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.uc.mapper;

import java.util.Optional;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import com.gcp.iot.web.ua.ul.vo.LoginVO;

/**
 * [사용자 접속] 사용자 정보 수정 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-13</li>
 */
@Mapper
public interface UserUpdateMapper {

	/**
	 * 비밀번호를 변경한다.
	 */
	void updateUserPassword(LoginVO loginVO);

	/**
	 * 사용자 정보를 수정한다.
	 */
	void updateUserInfo(LoginVO loginVO);

	/**
	 * 아이디로 사용자 정보를 가져온다.
	 */
	Optional<LoginVO> selectUserByUserId(String userId);

	/**
	 * 계정을 탈퇴한다.
	 */
	void deleteUser(LoginVO loginVO);

	/**
	 * 사용자 계정 활성화 여부를 변경한다.
	 */
	void updateUserActivate(LoginVO loginVO);
}
