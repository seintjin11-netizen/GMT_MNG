/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : CmmnMenuMapper.java
 * Author       : 정수지
 * Created on 2025. 02. 05.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.mm.mapper;

import com.gcp.iot.web.ss.mm.vo.MenuVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 업무별 메뉴 관리 매퍼 인터페이스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 2. 05.</li>
 */
@Mapper("cmmnMenuMapper")
public interface CmmnMenuMapper {

	/**
	 * 메뉴 목록 조회
	 * @return
	 * @throws Exception
	 */
	List<EgovMap> selectCmmnMenuList() throws Exception;

	/**
	 * 메뉴관리 목록 조회
	 * @return
	 * @throws Exception
	 */
	List<MenuVO> selectCmmnMenuManageList() throws Exception;


	/**
	 * 메뉴관리 디테일 조회
	 * @param menuId
	 * @return Exception
	 */
	EgovMap selectMenuDetail(String menuId);

	/**
	 * 메뉴 아이디 생성
	 * @return
	 * @throws Exception
	 */
	String selectCmmnMenuId(String upMenuId) throws Exception;


	/**
	 * 권한별 메뉴 url 목록
	 *
	 * @return
	 * @throws Exception
	 */
	List<EgovMap> selectAuthMenuList() throws Exception;

	/**
	 * 메뉴 일괄 삭제여부 처리
	 * @param param
	 */
	void deleteCmmnMenuList(Map<String, Object> param) throws Exception;

	/**
	 * 메뉴 권한 삭제`
	 * @param param
	 */
	void deleteCmmnMenuAllAuthorCode(Map<String, Object> param) throws Exception;
	/**
	 * 권한역할매핑관리 일괄 삭제
	 * @param param
	 */
	void deleteCmmnAuthorRoleMapngManageList(HashMap<String, Object> param) throws Exception;

	/**
	 * 역할관리 일괄 삭제
	 * @param param
	 */
	void deleteCmmnRoleManageList(HashMap<String, Object> param) throws Exception;

	/**
	 * 메뉴 저장
	 * @param
	 */
	void processCmmnMenu(Map<String, Object> map) throws Exception;

	/**
	 * 메뉴 권한 저장
	 * @param map
	 */
	void processCmmnMenuAuthorCode(Map<String, Object> map) throws Exception;

	/**
	 * 역할 관리 저장
	 * @param map
	 */
	void processCmmnRoleManage(Map<String, Object> map) throws Exception;

	/**
	 * 권한역할매핑 관리 저장
	 * @param map
	 */
	void processCmmnAuthorRoleMapngManage(Map<String, Object> map) throws Exception;

	/**
	 * 메뉴 권한 코드 삭제
	 * @param map
	 */
	void deleteCmmnMenuAuthorCode(Map<String, Object> map) throws Exception;

	/**
	 * 권한 역할 매핑 관리 삭제
	 * @param map
	 */
	void deleteCmmnAuthorRoleMapngManage(Map<String, Object> map) throws Exception;

	/**
	 * 메뉴 URL로 메뉴ID를 조회한다.
	 */
	String selectTopMenuIdByMenuUrl(String menuUrl) throws Exception;

	/**
	 * 타일즈 내 메뉴 목록 조회
	 * @param loginVO
	 * @return List<MenuVO>
	 * @throws Exception
	 */
	List<MenuVO> setMenuListAtTiles(LoginVO loginVO) throws Exception;
}
