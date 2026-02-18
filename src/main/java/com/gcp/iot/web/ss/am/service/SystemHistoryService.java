/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : SystemHistoryService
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
import com.gcp.iot.web.ua.ul.vo.LoginVO;

/**
 * [시스템 관리] 접속 통계 관리 - 시스템 이력 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-19</li>
 */
public interface SystemHistoryService {

	/**
	 * 시스템 로그를 등록한다.
	 * 로그를 생성하는 메소드는 로깅할 필요가 없기 때문에 prefix 를 insert 로 설정한다.
	 * @param map 시스템 로그 관련 필드가 저장되어 있는 map
	 */
	void insertSysHistory(Map<String, Object> map);

	/**
	 * 시스템 로그 컬럼 목록을 조회한다.
	 * @return 시스템 로그 컬럼 key, value
	 */
	Map<String, Object> selectSystemHistoryColumns();

	/**
	 * 시스템 로그 목록을 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 시스템 로그 목록
	 */
	List<HistoryVO> selectSystemHistoryList(HistoryVO historyVO);

	/**
	 * 시스템 로그 목록 총 개수를 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 시스템 로그 목록 총 개수
	 */
	int selectSystemHistoryListCnt(HistoryVO historyVO);

	/**
	 * 서비스별 호출 횟수를 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 서비스별 호출 횟수 목록
	 */
	List<HistoryVO> selectSystemHistoryCountList(HistoryVO historyVO);

	/**
	 * 시스템 로그 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @param request request
	 * @param response response
	 */
	void downloadSystemHistoryListExcel(LoginVO loginVO, HistoryVO historyVO, HttpServletRequest request, HttpServletResponse response);
}
