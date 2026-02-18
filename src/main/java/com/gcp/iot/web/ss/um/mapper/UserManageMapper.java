/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserManageMapper.java
 * Author       : 정수지
 * Created on 2025. 02. 10.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.um.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.gcp.iot.web.sm.sm.vo.ServiceManageVO;
import com.gcp.iot.web.ss.um.vo.AuthorCodeVO;
import com.gcp.iot.web.ss.um.vo.UserManageVO;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

/**
 * 사용자 관리 매퍼 인터페이스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 2. 10.</li>
 */
@Mapper("userManageMapper")
public interface UserManageMapper {

	/**
	 * 사용자 관리 목록을 조회
	 * @param userManageVO
	 * @return
	 */
	List<UserManageVO> selectUserManageList(UserManageVO userManageVO);

	/**
	 * 사용자 관리 목록 갯수를 조회
	 * @param userManageVO
	 * @return
	 */
	int selectUserManageListCnt(UserManageVO userManageVO);

	/**
	 * 사용자 관리 상세를 조회한다.
	 * @param userManageVO
	 * @return
	 */
	UserManageVO selectUserManageDetail(UserManageVO userManageVO);

	/**
	 * 사용자 비밀번호를 초기화한다.
	 * @param userManageVO
	 */
	void updateUserPasswordInitl(UserManageVO userManageVO);

	/**
	 * 권한코드목록을 조회한다.
	 *
	 * @return
	 */
	List<AuthorCodeVO> selectAuthorCodeList();


	UserManageVO selectClientUserManageDetail(UserManageVO userManageVO);

	/**
	 * 사용자 비밀번호 초기화 (현재 사용 x)
	 * @param userManageVO
	 */
	void updateClientUserPasswordInitl(UserManageVO userManageVO);

	/**
	 * 서비스가 등록된 경우 관리자 한정으로 서비스 권한 전체 부여
	 * @param serviceManageVO
	 * @exception SQLException
	 */
    void createServiceAdminUserList(ServiceManageVO serviceManageVO) throws SQLException;

	/**
	 * 관리자 사용자 정보 수정
	 * @param userManageVO
	 */
    void ManageUpdateUserInfo(UserManageVO userManageVO);

	/**
	 * 사용자 서비스 삭제
	 * @param userManageVO
	 */
	void deleteUserSrvc(UserManageVO userManageVO);

	/**
	 * 사용자 서비스 등록
	 * @param userManageVO
	 */
	void insertUserSrvc(UserManageVO userManageVO);

	/**
	 * 관리자 사용자 비밀번호 변경
	 * @param userManageVO
	 */
	void ManageUpdateUserPassword(UserManageVO userManageVO);

	/**
	 * 관리자 사용자 등록
	 * @param userManageVO
	 */
	void creatreUser(UserManageVO userManageVO);

	/**
	 * 관리자 사용자 권한 등록
	 * @param userManageVO
	 */
	void insertUserAuth(UserManageVO userManageVO);

	/**
	 * 시영지 일괄 삭제
	 * @param deleteUserList
	 * @throws Exception
	 */
	int deleteUserAll(List<Map<String, Object>> deleteUserList) throws Exception;

	/**
	 * 사용자관리 목록 엑셀 다운로드
	 * @param userManageVO
	 * @return
	 * @throws SQLException
	 */
	List<Map<String, Object>> selectUserListExcel(UserManageVO userManageVO) throws SQLException;
}
