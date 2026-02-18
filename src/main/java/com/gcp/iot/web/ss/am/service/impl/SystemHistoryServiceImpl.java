/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : SystemHistoryServiceImpl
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
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.ss.am.mapper.SystemHistoryMapper;
import com.gcp.iot.web.ss.am.service.SystemHistoryService;
import com.gcp.iot.web.ss.am.vo.HistoryVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [시스템 관리] 접속 통계 관리 - 시스템 이력 서비스 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-19</li>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SystemHistoryServiceImpl implements SystemHistoryService {

	private final SystemHistoryMapper systemHistoryMapper;

	/**
	 * 트랜잭션을 분리하여 서비스메소드 롤백 여부에 상관없이 로그를 저장한다.
	 * @param map 시스템 로그 관련 필드가 저장되어 있는 map
	 */
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	@Override
	public void insertSysHistory(Map<String, Object> map) {
		systemHistoryMapper.insertSysHistory(map);
	}

	/**
	 * 시스템 로그 컬럼 목록을 조회한다.
	 * @return 시스템 로그 컬럼 key, value
	 */
	@Override
	public Map<String, Object> selectSystemHistoryColumns() {
		Map<String, Object> map = new LinkedHashMap<>();
		map.put("hstryId", "이력 아이디");
		map.put("dmndDt", "요청일시");
		map.put("srvcUrl", "서비스 URL");
		map.put("srvcNm", "서비스명");
		map.put("mthdNm", "메소드명");
		map.put("prcsSeCd", "처리구분");
		map.put("prcsHr", "처리시간(ms)");
		map.put("prcsTrgt", "처리대상");
		map.put("regIp", "아이피");
		return map;
	}

	/**
	 * 시스템 로그 목록을 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 시스템 로그 목록
	 */
	@Override
	public List<HistoryVO> selectSystemHistoryList(HistoryVO historyVO) {
		return systemHistoryMapper.selectSystemHistoryList(historyVO);
	}

	/**
	 * 시스템 로그 목록 총 개수를 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 시스템 로그 목록 총 개수
	 */
	@Override
	public int selectSystemHistoryListCnt(HistoryVO historyVO) {
		return systemHistoryMapper.selectSystemHistoryListCnt(historyVO);
	}

	/**
	 * 서비스별 호출 횟수를 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 서비스별 호출 횟수
	 */
	@Override
	public List<HistoryVO> selectSystemHistoryCountList(HistoryVO historyVO) {
		return systemHistoryMapper.selectSystemHistoryCountList(historyVO);
	}

	/**
	 * 시스템 로그 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @param request request
	 * @param response response
	 */
	@Override
	public void downloadSystemHistoryListExcel(LoginVO loginVO, HistoryVO historyVO, HttpServletRequest request,
			HttpServletResponse response) {
		try {
			List<Map<String, Object>> systemHistoryList = systemHistoryMapper.selectSystemHistoryListExcel(historyVO);

			if (systemHistoryList.isEmpty()) {
				throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
			}

			String[] headerKey = {"hstryId", "dmndDt", "srvcUrl", "srvcNm", "mthdNm", "prcsSeCd", "prcsHr", "prcsTrgt", "regIp"};

			XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/system_history_list_template.xlsx"), headerKey, systemHistoryList);
			ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "시스템_로그_목록");
		} catch (Exception e) {
			log.error("[System History List Excel Download Exception Occur] ", e);
			throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
		}
	}
}
