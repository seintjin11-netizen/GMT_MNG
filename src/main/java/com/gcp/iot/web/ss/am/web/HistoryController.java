/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : HistoryController
 * Author       : 윤재영
 * Created on   : 2025-02-18
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.am.web;

import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.gcp.iot.web.cc.PagingStringUtil;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.ss.am.service.ErrorHistoryService;
import com.gcp.iot.web.ss.am.service.SystemHistoryService;
import com.gcp.iot.web.ss.am.service.VisitHistoryService;
import com.gcp.iot.web.ss.am.vo.HistoryVO;
import com.gcp.iot.web.ss.am.vo.VisitHistoryVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;

/**
 * [시스템 관리] 접속통계 조회, 다운로드, 검색 컨트롤러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-18</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ss/am")
public class HistoryController {

	private final VisitHistoryService visitHistoryService;
	private final SystemHistoryService systemHistoryService;
	private final ErrorHistoryService errorHistoryService;

	/**
	 * 접속 통계 관리 페이지로 이동한다.
	 * @return 접속 통계 관리 페이지 jsp
	 */
	@RequestMapping("/selectHistoryListView.do")
	public ModelAndView selectHistoryListView() {
		ModelAndView mv = new ModelAndView();

		mv.setViewName("ss/am/selectHistoryListView");
		return mv;
	}

	/**
	 * 방문 로그를 조회한다.
	 * @param visitHistoryVO 페이지네이션, 검색이 적용된 VO
	 * @param request request
	 * @return 방문 로그 목록 json
	 */
	@RequestMapping("/selectVisitHistoryListAjax.do")
	public ModelAndView selectVisitHistoryListAjax(@RequestBody VisitHistoryVO visitHistoryVO,
			HttpServletRequest request) {
		ModelAndView mv = new ModelAndView();

		PaginationInfo paginationInfo = new PaginationInfo();

		paginationInfo.setCurrentPageNo(visitHistoryVO.getPageIndex());
		paginationInfo.setRecordCountPerPage(visitHistoryVO.getPageUnit());
		paginationInfo.setPageSize(visitHistoryVO.getPageSize());

		visitHistoryVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
		visitHistoryVO.setLastIndex(paginationInfo.getLastRecordIndex());
		visitHistoryVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

		List<VisitHistoryVO> graphList = visitHistoryService.selectVisitHistoryCountList(visitHistoryVO);
		List<String> labels = graphList.stream()
				.map(VisitHistoryVO::getMenuNm)
				.distinct()
				.collect(Collectors.toList());
		List<VisitHistoryVO> resultList = visitHistoryService.selectVisitHistoryList(visitHistoryVO);
		int totCnt = visitHistoryService.selectVisitHistoryListCnt(visitHistoryVO);

		paginationInfo.setTotalRecordCount(totCnt);

		mv.addObject("columns", visitHistoryService.selectVisitHistoryColumns());
		mv.addObject("labels", labels);
		mv.addObject("graphList", graphList);
		mv.addObject("resultList", resultList);
		mv.addObject("resultCnt", totCnt);
		mv.addObject("paginationInfo", paginationInfo);
		mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

		mv.setViewName("jsonView");
		return mv;
	}

	/**
	 * 시스템 로그를 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @param request request
	 * @return 시스템 로그 목록 json
	 */
	@RequestMapping("/selectSystemHistoryListAjax.do")
	public ModelAndView selectSystemHistoryListAjax(@RequestBody HistoryVO historyVO,
			HttpServletRequest request) {
		ModelAndView mv = new ModelAndView();

		PaginationInfo paginationInfo = new PaginationInfo();

		paginationInfo.setCurrentPageNo(historyVO.getPageIndex());
		paginationInfo.setRecordCountPerPage(historyVO.getPageUnit());
		paginationInfo.setPageSize(historyVO.getPageSize());

		historyVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
		historyVO.setLastIndex(paginationInfo.getLastRecordIndex());
		historyVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

		List<HistoryVO> graphList = systemHistoryService.selectSystemHistoryCountList(historyVO);
		List<String> labels = graphList.stream()
				.map(HistoryVO::getSrvcNm)
				.distinct()
				.collect(Collectors.toList());
		List<HistoryVO> resultList = systemHistoryService.selectSystemHistoryList(historyVO);
		int totCnt = systemHistoryService.selectSystemHistoryListCnt(historyVO);

		paginationInfo.setTotalRecordCount(totCnt);

		mv.addObject("columns", systemHistoryService.selectSystemHistoryColumns());
		mv.addObject("labels", labels);
		mv.addObject("graphList", graphList);
		mv.addObject("resultList", resultList);
		mv.addObject("resultCnt", totCnt);
		mv.addObject("paginationInfo", paginationInfo);
		mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

		mv.setViewName("jsonView");
		return mv;
	}

	/**
	 * 에러 로그를 조회한다.
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @param request request
	 * @return 에러 로그 목록 json
	 */
	@RequestMapping("/selectErrorHistoryListAjax.do")
	public ModelAndView selectErrorHistoryListAjax(@RequestBody HistoryVO historyVO,
			HttpServletRequest request) {
		ModelAndView mv = new ModelAndView();

		PaginationInfo paginationInfo = new PaginationInfo();

		paginationInfo.setCurrentPageNo(historyVO.getPageIndex());
		paginationInfo.setRecordCountPerPage(historyVO.getPageUnit());
		paginationInfo.setPageSize(historyVO.getPageSize());

		historyVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
		historyVO.setLastIndex(paginationInfo.getLastRecordIndex());
		historyVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

		List<HistoryVO> graphList = errorHistoryService.selectErrorHistoryCountList(historyVO);
		List<String> labels = graphList.stream()
				.map(HistoryVO::getSrvcUrl)
				.distinct()
				.collect(Collectors.toList());
		List<HistoryVO> resultList = errorHistoryService.selectErrorHistoryList(historyVO);
		int totCnt = errorHistoryService.selectErrorHistoryListCnt(historyVO);

		paginationInfo.setTotalRecordCount(totCnt);

		mv.addObject("columns", errorHistoryService.selectErrorHistoryColumns());
		mv.addObject("labels", labels);
		mv.addObject("graphList", graphList);
		mv.addObject("resultList", resultList);
		mv.addObject("resultCnt", totCnt);
		mv.addObject("paginationInfo", paginationInfo);
		mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

		mv.setViewName("jsonView");
		return mv;
	}

	/**
	 * 로그 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param type 로그 타입 e.g) visit, system, error
	 * @param historyVO 페이지네이션, 검색이 적용된 VO
	 * @param request request
	 * @param response response
	 * @throws Exception exception
	 */
	@RequestMapping("/downloadHistoryListExcelAjax.do")
	public void downloadHistoryListExcelAjax(@LoginUser LoginVO loginVO, @RequestParam String type, HistoryVO historyVO,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			switch (type) {
				case "visit":
					visitHistoryService.downloadVisitHistoryListExcel(loginVO, historyVO, request, response);
					break;
				case "system":
					systemHistoryService.downloadSystemHistoryListExcel(loginVO, historyVO, request, response);
					break;
				case "error":
					errorHistoryService.downloadErrorHistoryListExcel(loginVO, historyVO, request, response);
					break;
				default:
					response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
					response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
			}
		} catch (Exception e) {
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
		}
	}
}
