/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LoginHistoryService
 * Author       : 윤재영
 * Created on   : 2025-02-17
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.am.service;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.gcp.iot.web.ss.am.vo.LoginHistoryVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

/**
 * [시스템관리] 접속 통계 관리 - 로그인 이력 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-17</li>
 */
public interface LoginHistoryService {

	/**
	 * 로그인 이력 정보를 등록한다.
	 * @param request 요청한 사용자의 ServletRequest
	 * @param loginVO 사용자 정보 VO
	 */
	void createLoginHistory(HttpServletRequest request, LoginVO loginVO);

	/**
	 * 로그인 이력 목록을 조회한다.
	 * @param loginHistoryVO 로그인 이력 VO
	 * @return 로그인 이력 리스트
	 */
	List<LoginHistoryVO> selectLoginHistoryList(LoginHistoryVO loginHistoryVO);

	/**
	 * 로그인 이력 목록 총 개수를 조회한다.
	 * @param loginHistoryVO 로그인 이력 VO
	 * @return 목록 총 개수
	 */
	int selectLoginHistoryListCnt(LoginHistoryVO loginHistoryVO);
}
