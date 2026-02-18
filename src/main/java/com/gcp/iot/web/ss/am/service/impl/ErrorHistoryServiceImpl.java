/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ErrorHistoryServiceImpl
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
import com.gcp.iot.web.ss.am.mapper.ErrorHistoryMapper;
import com.gcp.iot.web.ss.am.service.ErrorHistoryService;
import com.gcp.iot.web.ss.am.vo.HistoryVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [시스템 관리] 접속 통계 관리 - 에러 이력 서비스 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-17</li>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ErrorHistoryServiceImpl implements ErrorHistoryService {

	private final ErrorHistoryMapper errorHistoryMapper;

	/**
	 * 트랜잭션을 분리하여 서비스메소드 롤백 여부에 상관없이 로그를 저장한다.
	 * @param map 에러 로그 관련 필드가 저장되어 있는 map
	 */
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	@Override
	public void insertErrorHistory(Map<String, Object> map) {
		errorHistoryMapper.insertErrorHistory(map);
	}

	/**
	 * 에러 로그 컬럼 목록을 조회한다.
	 * @return 에러 로그 컬럼 key, value
	 */
	@Override
	public Map<String, Object> selectErrorHistoryColumns() {
		Map<String, Object> map = new LinkedHashMap<>();
		map.put("hstryId", "이력 아이디");
		map.put("dmndDt", "요청일시");
		map.put("srvcUrl", "서비스 URL");
		map.put("errCn", "오류내용");
		map.put("regIp", "아이피");
		return map;
	}

	/**
	 * 에러 로그 목록을 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 에러 로그 목록
	 */
	@Override
	public List<HistoryVO> selectErrorHistoryList(HistoryVO historyVO) {
		return errorHistoryMapper.selectErrorHistoryList(historyVO);
	}

	/**
	 * 에러 로그 목록 총 개수를 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 에러 로그 총 목록 개수
	 */
	@Override
	public int selectErrorHistoryListCnt(HistoryVO historyVO) {
		return errorHistoryMapper.selectErrorHistoryListCnt(historyVO);
	}

	/**
	 * 서비스URL별 오류 발생 횟수를 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @return 서비스URL별 오류 발생 횟수
	 */
	@Override
	public List<HistoryVO> selectErrorHistoryCountList(HistoryVO historyVO) {
		return errorHistoryMapper.selectErrorHistoryCountList(historyVO);
	}

	/**
	 * 에러 로그 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @param request request
	 * @param response response
	 */
	@Override
	public void downloadErrorHistoryListExcel(LoginVO loginVO, HistoryVO historyVO, HttpServletRequest request,
			HttpServletResponse response) {
		try {
			List<Map<String, Object>> errorHistoryList = errorHistoryMapper.selectErrorHistoryListExcel(historyVO);

			if (errorHistoryList.isEmpty()) {
				throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
			}

			String[] headerKey = {"hstryId", "dmndDt", "regIp", "srvcUrl", "errCn"};

			XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/error_history_list_template.xlsx"), headerKey, errorHistoryList);
			ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "에러_로그_목록");
		} catch (Exception e) {
			log.error("[Error History List Excel Download Exception Occur] ", e);
			throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
		}
	}
}
