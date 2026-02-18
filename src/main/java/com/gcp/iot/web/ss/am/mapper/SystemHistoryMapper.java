/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : SystemHistoryMapper
 * Author       : 윤재영
 * Created on   : 2025-02-19
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.am.mapper;

import java.util.List;
import java.util.Map;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import com.gcp.iot.web.ss.am.vo.HistoryVO;

/**
 * [시스템 관리] 시스템 로그 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-19</li>
 */
@Mapper
public interface SystemHistoryMapper {

	/**
	 * 시스템 로그를 등록한다.
	 * 로그를 생성하는 메소드는 로깅할 필요가 없기 때문에 prefix 를 insert 로 설정한다.
	 * @param map 로그 관련 필드가 저장 되어있는 map
	 */
	void insertSysHistory(Map<String, Object> map);

	/**
	 * 시스템 로그 목록을 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 시스템로그 목록
	 */
	List<HistoryVO> selectSystemHistoryList(HistoryVO historyVO);

	/**
	 * 시스템 로그 목록의 개수를 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 시스템 로그 목록 개수
	 */
	int selectSystemHistoryListCnt(HistoryVO historyVO);

	/**
	 * 서비스별 호출 횟수를 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 서비스별 호출 횟수 목록
	 */
	List<HistoryVO> selectSystemHistoryCountList(HistoryVO historyVO);

	/**
	 * 시스템 로그 목록을 엑셀 다운로드 유틸 파라미터 형식에 맞게 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 시스템 로그 목록
	 */
	List<Map<String, Object>> selectSystemHistoryListExcel(HistoryVO historyVO);
}
