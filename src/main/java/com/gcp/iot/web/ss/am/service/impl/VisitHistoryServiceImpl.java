/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : VisitHistoryServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-02-19
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.am.service.impl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.ss.am.mapper.VisitHistoryMapper;
import com.gcp.iot.web.ss.am.service.VisitHistoryService;
import com.gcp.iot.web.ss.am.vo.HistoryVO;
import com.gcp.iot.web.ss.am.vo.VisitHistoryVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [시스템 관리] 접속 통계 관리 - 방문 이력 서비스 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-19</li>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class VisitHistoryServiceImpl implements VisitHistoryService {

	private final VisitHistoryMapper visitHistoryMapper;

	/**
	 * 방문 로그 컬럼 목록을 조회한다.
	 * @return 메뉴별 방문 횟수 컬럼 key, value
	 */
	@Override
	public Map<String, Object> selectVisitHistoryColumns() {
		Map<String, Object> result = new LinkedHashMap<>();
		result.put("vstHstryId", "이력 아이디");
		result.put("vstYmd", "방문일자");
		result.put("menuNm", "메뉴명");
		result.put("menuUrl", "URL");
		return result;
	}

	/**
	 * 메뉴별 방문 횟수 목록을 조회한다.
	 * @param visitHistoryVO 페이지네이션, 검색이 적용된 VO
	 * @return 메뉴별 방문 횟수 목록
	 */
	@Override
	public List<VisitHistoryVO> selectVisitHistoryCountList(VisitHistoryVO visitHistoryVO) {
		return visitHistoryMapper.selectVisitHistoryCountList(visitHistoryVO);
	}

	/**
	 * 방문 로그 목록을 조회한다.
	 * @param visitHistoryVO 페이지네이션, 검색이 적용된 VO
	 * @return 방문 로그 목록
	 */
	@Override
	public List<VisitHistoryVO> selectVisitHistoryList(VisitHistoryVO visitHistoryVO) {
		return visitHistoryMapper.selectVisitHistoryList(visitHistoryVO);
	}

	/**
	 * 방문 로그 목록 총 개수를 조회한다.
	 * @param visitHistoryVO 페이지네이션, 검색이 적용된 VO
	 * @return 목록 총 개수
	 */
	@Override
	public int selectVisitHistoryListCnt(VisitHistoryVO visitHistoryVO) {
		return visitHistoryMapper.selectVisitHistoryListCnt(visitHistoryVO);
	}

	/**
	 * 방문 로그 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @param request request
	 * @param response response
	 */
	@Override
	public void downloadVisitHistoryListExcel(LoginVO loginVO, HistoryVO historyVO,
			HttpServletRequest request, HttpServletResponse response) {
		try {
			List<Map<String, Object>> visitHistoryList = visitHistoryMapper.selectVisitHistoryListExcel(historyVO);

			if (visitHistoryList.isEmpty()) {
				throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
			}

			String[] headerKey = {"vstHstryId", "vstYmd", "menuNm", "menuUrl", "regId", "regDt"};

			XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/visit_history_list_template.xlsx"), headerKey, visitHistoryList);
			ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "방문_로그_목록");
		} catch (Exception e) {
			log.error("[Visit History List Excel Download Exception Occur] ", e);
			throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
		}
	}
}
