/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : VisitHistoryMapper
 * Author       : 윤재영
 * Created on   : 2025-02-18
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.am.mapper;

import java.util.List;
import java.util.Map;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import com.gcp.iot.web.ss.am.vo.HistoryVO;
import com.gcp.iot.web.ss.am.vo.VisitHistoryVO;

/**
 * [시스템 관리] 방문 로그 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-18</li>
 */
@Mapper
public interface VisitHistoryMapper {

	/**
	 * 메뉴별 방문 횟수를 조회한다.
	 * @param visitHistoryVO 페이지네이션, 검색이 적용된 VO
	 * @return 메뉴별 방문 횟수
	 */
	List<VisitHistoryVO> selectVisitHistoryCountList(VisitHistoryVO visitHistoryVO);

	/**
	 * 방문 로그 목록을 조회한다.
	 * @param visitHistoryVO 페이지네이션, 검색이 적용된 VO
	 * @return 방문로그 목록
	 */
	List<VisitHistoryVO> selectVisitHistoryList(VisitHistoryVO visitHistoryVO);

	/**
	 * 방문 로그 목록 총 개수를 조회한다.
	 * @param visitHistoryVO 페이지네이션, 검색이 적용된 VO
	 * @return 방문 로그 목록 총 개수
	 */
	int selectVisitHistoryListCnt(VisitHistoryVO visitHistoryVO);

	/**
	 * 방문 로그 목록을 엑셀 다운로드 유틸 파라미터 형식에 맞게 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 방문 로그 목록
	 */
	List<Map<String, Object>> selectVisitHistoryListExcel(HistoryVO historyVO);
}
