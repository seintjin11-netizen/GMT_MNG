/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : CmmnMenuService.java
 * Author       : 정수지
 * Created on 2025. 02 05.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.mm.service;

import java.util.List;
import java.util.Map;

import com.gcp.iot.web.ss.mm.vo.MenuVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;

/**
 * 업무별 메뉴 관리 서비스 인터페이스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 2. 05.</li>
 */
public interface CmmnMenuService {

	/**
	 * 메뉴 목록 조회
	 * @param
	 * @return
	 */
	List<EgovMap> selectCmmnMenuList() throws Exception;

	/**
	 * 메뉴 관리 목록 조회
	 * @return
	 * @throws Exception
	 */
	List<MenuVO> selectCmmnMenuManageList() throws Exception;

	/**
	 * 메뉴관리 상세 조회
	 * @param menuId
	 * @return
	 */
	EgovMap selectMenuDetail(String menuId);

	/**
	 * 메뉴 등록 및 수정
	 * @param map
	 * @return
	 * @throws Exception
	 */
	Map<String, Object> processCmmnMenu(Map<String, Object> map) throws Exception;

	/**
	 * 메뉴 아이디 생성
	 * @param upMenuId
	 * @return
	 * @throws Exception
	 */
	String selectCmmnMenuId(String upMenuId) throws Exception;

	/**
	 * 권한별 메뉴 url 목록
	 * @return
	 * @throws Exception
	 */
	List<EgovMap> selectAuthMenuList() throws Exception;


	/**
	 * 메뉴 일괄 삭제
	 * @param map
	 * @throws Exception
	 */
	void deleteCmmnMenuList(Map<String, Object> map) throws Exception;

	/**
	 * 타일즈 내 메뉴 목록 조회
	 * @param loginVO
	 * @return List<MenuVO>
	 * @throws Exception
	 */
	List<MenuVO> setMenuListAtTiles(LoginVO loginVO) throws Exception;

	/**
	 * 메뉴 저장
	 * @param list
	 */
	//void processCmmnMenu(List<Map<String, Object>> list) throws Exception;

}
