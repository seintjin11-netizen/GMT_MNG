/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LoginMapper
 * Author       : 윤재영
 * Created on   : 2025-02-14
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.ul.mapper;

import com.gcp.iot.web.ss.um.vo.UserManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import java.sql.SQLException;

/**
 * [사용자 접속] 로그인 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-14</li>
 */
@Mapper
public interface LoginMapper {

	/**
	 * 로그인을 처리한다.
	 */
	LoginVO selectUserLogin(LoginVO vo) throws SQLException;

	/**
	 * 사용자 상태를 수정한다.
	 * @param loginVO 로그인 사용자 VO
	 * @throws SQLException sqlException
	 */
	void updateUserStts(LoginVO loginVO) throws SQLException;

	/**
	 * 로그인 실패 횟수를 증가시킨다.
	 */
	int updateLoginFailCnt(LoginVO vo) throws SQLException;

	/**
	 * 최종 로그인 일시 현재시간으로 수정한다.
	 */
	int updateLoginLastCntnDt(LoginVO vo) throws SQLException;

	/**
	 * 사용자 정보로 아이디를 조회한다.
	 */
	LoginVO selectUserIdByUserInfo(LoginVO loginVO);

	LoginVO autoLogin(String userId);
}
