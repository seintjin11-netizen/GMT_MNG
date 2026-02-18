/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : VisitHistoryService
 * Author       : 윤재영
 * Created on   : 2025-02-19
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.am.service;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.gcp.iot.web.ss.am.vo.HistoryVO;
import com.gcp.iot.web.ss.am.vo.VisitHistoryVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

/**
 * [시스템 관리] 접속 통계 관리 - 방문 이력 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-19</li>
 */
public interface VisitHistoryService {

	/**
	 * 방문 로그 컬럼 목록을 조회한다.
	 * @return 메뉴별 방문 횟수 컬럼 key, value
	 */
	Map<String, Object> selectVisitHistoryColumns();

	/**
	 * 메뉴별 방문 횟수 목록을 조회한다.
	 * @param visitHistoryVO 페이지네이션, 검색이 적용된 VO
	 * @return 메뉴별 방문 횟수 목록
	 */
	List<VisitHistoryVO> selectVisitHistoryCountList(VisitHistoryVO visitHistoryVO);

	/**
	 * 방문 로그 목록을 조회한다.
	 * @param visitHistoryVO 페이지네이션, 검색이 적용된 VO
	 * @return 방문 로그 목록
	 */
	List<VisitHistoryVO> selectVisitHistoryList(VisitHistoryVO visitHistoryVO);

	/**
	 * 방문 로그 목록 총 개수를 조회한다.
	 * @param visitHistoryVO 페이지네이션, 검색이 적용된 VO
	 * @return 목록 총 개수
	 */
	int selectVisitHistoryListCnt(VisitHistoryVO visitHistoryVO);

	/**
	 * 방문 로그 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @param request request
	 * @param response response
	 */
	void downloadVisitHistoryListExcel(LoginVO loginVO, HistoryVO historyVO, HttpServletRequest request, HttpServletResponse response);
}
