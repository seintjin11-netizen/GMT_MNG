/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : HistoryMapper
 * Author       : 윤재영
 * Created on   : 2025-02-17
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */

package com.gcp.iot.web.ss.am.mapper;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import com.gcp.iot.web.ss.am.vo.VisitHistoryVO;

/**
 * [시스템 관리] 시스템, 방문, 에러 로그 등록 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-17</li>
 */
@Mapper
public interface HistoryMapper {

	/**
	 * 방문 로그를 등록한다.
	 * @param visitHistoryVO 방문로그 VO
	 */
	void createVisitHistory(VisitHistoryVO visitHistoryVO);

	/**
	 * 에러 발생시 시스템 로그와 공유 가능한 공통된 ID를 생성한다.
	 */
	String createHistoryId();
}
