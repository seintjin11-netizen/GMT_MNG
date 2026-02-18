/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserManageService.java
 * Author       : 정수지
 * Created on 2025. 02. 10.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.um.service;

import java.util.List;
import java.util.Map;

import com.gcp.iot.web.ss.um.vo.AuthorCodeVO;
import com.gcp.iot.web.ss.um.vo.UserManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


/**
 * 사용자 관리 서비스 인터페이스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 2. 10.</li>
 */
public interface UserManageService {

	/**
	 * 사용자 관리 목록을 조회
	 * @param userManageVO
	 * @return List<UserManageVO>
	 */
	List<UserManageVO> selectUserManageList(UserManageVO userManageVO) throws Exception;

	/**
	 * 사용자 관리 목록 갯수를 조회
	 * @param userManageVO
	 * @return Integer
	 */
	int selectUserManageListCnt(UserManageVO userManageVO) throws Exception;

	/**
	 * 사용자 관리 상세를 조회한다.
	 * @param userManageVO
	 * @return
	 */
	UserManageVO selectUserManageDetail(UserManageVO userManageVO) throws Exception;

	/**
	 * 사용자 비밀번호를 초기화한다.
	 * @param userManageVO
	 */
	void updateUserPasswordInitl(UserManageVO userManageVO) throws Exception;

	/**
	 * 권한 코드 목록을 조회한다.
	 *
	 * @return
	 */
	List<AuthorCodeVO> selectAuthorCodeList() throws Exception;

	/**
	 * 사용자 권한을 수정한다.
	 * @param userManageVO
	 * @throws Exception
	 */
	// void updateUserAuthorCode(UserManageVO userManageVO) throws Exception;

	UserManageVO selectClientUserManageDetail(UserManageVO userManageVO) throws Exception;

	void updateClientUserPasswordInitl(UserManageVO userManageVO) throws Exception;

	/**
	 * 관리자 사용자 정보 수정
	 * @param userManageVO
	 */
	void ManageUpdateUserInfo(LoginVO loginVO,UserManageVO userManageVO);

	/**
	 * 사용자 서비스 변경
	 * @param userManageVO
	 */
	void updateUserSrvc(UserManageVO userManageVO);

	/**
	 * 관리자 사용자 비밀번호 변경
	 * @param loginVO
	 * @param userManageVO
	 */
	void ManageUpdateUserPassword(LoginVO loginVO, UserManageVO userManageVO);

	/**
	 * 관리자 사용자 등록
	 * @param loginVO
	 * @param userManageVO
	 */
	void creatreUser(LoginVO loginVO, UserManageVO userManageVO);

	/**
	 * 사용자 일괄 삭제
	 * @param deleteUserList
	 * @throws Exception
	 */
	int deleteUserAll(List<Map<String, Object>> deleteUserList) throws Exception;

	/**
	 * 사용자관리 목록 엑셀 다운로드
	 * @param loginVO
	 * @param userManageVO
	 * @param request
	 * @param response
	 * @throws Exception
	 */
	void downloadUserExcel(LoginVO loginVO, UserManageVO userManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception;
}
