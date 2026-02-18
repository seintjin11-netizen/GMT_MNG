/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserRegistMapper
 * Author       : 윤재영
 * Created on   : 2025-02-13
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.ur.mapper;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import com.gcp.iot.web.ua.ur.vo.UserRegistVO;

/**
 * [사용자 접속] 사용자 등록 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-13</li>
 */
@Mapper
public interface UserRegistMapper {

	/**
	 * 사용자 계정을 등록한다.
	 */
	void createUser(UserRegistVO userRegistVO);

	/**
	 * 아이디 중복 여부를 검사한다.
	 */
	int selectUserIdDuplicate(UserRegistVO userRegistVO);

	/**
	 * 사용자 권한을 등록한다.
	 */
	// TODO: 코드 관리 작업 이후 진행
}
