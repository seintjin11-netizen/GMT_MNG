/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ServiceStatisticsController.java
 * Author       : 송백호
 * Created on 2025. 04. 21.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.sm.ss.web;

import com.gcp.iot.web.cc.CommonUtils;
import com.gcp.iot.web.cc.PagingStringUtil;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.sm.ss.service.ServiceStatisticsService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Map;

/**
 * [서비스관리]서비스 통계 컨트롤러 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 04. 21.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/sm/ss")
public class ServiceStatisticsController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ServiceStatisticsController.class);

    private final ServiceStatisticsService serviceStatisticsService;

    private final ServiceManageService serviceManageService;

    /**
     * 서비스 데이터 통계 조회 화면
     * @param loginVO
     * @param searchMap
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceDataStatisticsView.do")
    public ModelAndView selectServiceDataStatisticsView(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        mv.addObject("serviceList", serviceManageService.selectAssignedServiceList(loginVO));
        mv.addObject("searchMap", searchMap);
        mv.setViewName("sm/ss/selectServiceDataStatisticsView");

        return mv;
    }

    /**
     * 서비스 데이터 통계 조회 AJAX
     * @param loginVO
     * @param searchMap
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceDataStatisticsAjax.do")
    public ModelAndView selectServiceDataStatisticsAjax(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        if (searchMap.containsKey("srvcId") && !CommonUtils.isEmpty(searchMap.get("srvcId"))) {
            searchMap.put("loginUserId", loginVO.getUserId());
            mv.addObject("srvcNm", serviceStatisticsService.selectSrvcNmById(searchMap));
        } else {
            mv.addObject("srvcNm", "서비스 전체");
        }
        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(Integer.parseInt(String.valueOf(searchMap.get("pageIndex"))));
        paginationInfo.setRecordCountPerPage(Integer.parseInt(String.valueOf(searchMap.get("pageUnit"))));
        paginationInfo.setPageSize(Integer.parseInt(String.valueOf(searchMap.get("pageUnit"))));

        searchMap.put("firstIndex", paginationInfo.getFirstRecordIndex());
        searchMap.put("lastIndex", paginationInfo.getLastRecordIndex());
        searchMap.put("recordCountPerPage", paginationInfo.getRecordCountPerPage());

        int totCnt = serviceStatisticsService.selectServiceDataStatisticsListCnt(searchMap, loginVO);
        paginationInfo.setTotalRecordCount(totCnt);

        mv.addObject("resultList", serviceStatisticsService.selectServiceDataStatisticsList(searchMap, loginVO));
        mv.addObject("resultCnt", totCnt);
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

        return mv;
    }

    /**
     * 서비스 차트 데이터 통계 조회 AJAX
     * @param loginVO
     * @param searchMap
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceDataStatisticsChartListAjax.do")
    public ModelAndView selectServiceDataStatisticsChartListAjax(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        if (searchMap.containsKey("srvcId") && !CommonUtils.isEmpty(searchMap.get("srvcId"))) {
            searchMap.put("loginUserId", loginVO.getUserId());
            mv.addObject("srvcNm", serviceStatisticsService.selectSrvcNmById(searchMap));
        } else {
            mv.addObject("srvcNm", "서비스 전체");
        }

        mv.addObject("resultList", serviceStatisticsService.selectServiceDataStatisticsChartList(searchMap, loginVO));

        return mv;
    }

    /**
     * 서비스 데이터 수집 목록 건수 엑셀 다운로드 AJAX
     * @param loginVO
     * @param searchMap
     * @param request
     * @param response
     * @exception Exception
     */
    @RequestMapping(value = "/downloadServiceDataStatisticsExcelAjax.do")
    public void downloadServiceDataStatisticsExcelAjax(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            serviceStatisticsService.downloadServiceDataStatisticsExcel(loginVO, searchMap, request, response);
        } catch (Exception e) {
            LOGGER.error("서비스 데이터 수집 목록 건수 엑셀 다운로드 처리 중 오류 발생: ", e);
            response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }

    /**
     * 서비스 알람(이벤트) 통계 조회 화면
     * @param loginVO
     * @param searchMap
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceAlarmStatisticsView.do")
    public ModelAndView selectServiceAlarmStatisticsView(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        mv.addObject("serviceList", serviceManageService.selectAssignedServiceList(loginVO));
        mv.addObject("searchMap", searchMap);
        mv.setViewName("sm/ss/selectServiceAlarmStatisticsView");

        return mv;
    }

    /**
     * 서비스 알람(이벤트) 통계 조회 AJAX
     * @param loginVO
     * @param searchMap
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceAlarmStatisticsAjax.do")
    public ModelAndView selectServiceAlarmStatisticsAjax(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        if (searchMap.containsKey("srvcId") && !CommonUtils.isEmpty(searchMap.get("srvcId"))) {
            searchMap.put("loginUserId", loginVO.getUserId());
            mv.addObject("srvcNm", serviceStatisticsService.selectSrvcNmById(searchMap));
        } else {
            mv.addObject("srvcNm", "서비스 전체");
        }
        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(Integer.parseInt(String.valueOf(searchMap.get("pageIndex"))));
        paginationInfo.setRecordCountPerPage(Integer.parseInt(String.valueOf(searchMap.get("pageUnit"))));
        paginationInfo.setPageSize(Integer.parseInt(String.valueOf(searchMap.get("pageUnit"))));

        searchMap.put("firstIndex", paginationInfo.getFirstRecordIndex());
        searchMap.put("lastIndex", paginationInfo.getLastRecordIndex());
        searchMap.put("recordCountPerPage", paginationInfo.getRecordCountPerPage());

        int totCnt = serviceStatisticsService.selectServiceAlarmStatisticsListCnt(searchMap, loginVO);
        paginationInfo.setTotalRecordCount(totCnt);

        mv.addObject("resultList", serviceStatisticsService.selectServiceAlarmStatisticsList(searchMap, loginVO));
        mv.addObject("resultCnt", totCnt);
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

        return mv;
    }

    /**
     * 서비스 차트 알람(이벤트) 통계 조회 AJAX
     * @param loginVO
     * @param searchMap
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceAlarmStatisticsChartListAjax.do")
    public ModelAndView selectServiceAlarmStatisticsChartListAjax(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        if (searchMap.containsKey("srvcId") && !CommonUtils.isEmpty(searchMap.get("srvcId"))) {
            searchMap.put("loginUserId", loginVO.getUserId());
            mv.addObject("srvcNm", serviceStatisticsService.selectSrvcNmById(searchMap));
        } else {
            mv.addObject("srvcNm", "서비스 전체");
        }

        mv.addObject("resultList", serviceStatisticsService.selectServiceAlarmStatisticsChartList(searchMap, loginVO));

        return mv;
    }

    /**
     * 서비스 알람(이벤트) 발송 목록 건수 엑셀 다운로드 AJAX
     * @param loginVO
     * @param searchMap
     * @param request
     * @param response
     * @exception Exception
     */
    @RequestMapping(value = "/downloadServiceAlarmStatisticsExcelAjax.do")
    public void downloadServiceAlarmStatisticsExcelAjax(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            serviceStatisticsService.downloadServiceAlarmStatisticsExcel(loginVO, searchMap, request, response);
        } catch (Exception e) {
            LOGGER.error("서비스 알람(이벤트) 발송 목록 건수 엑셀 다운로드 처리 중 오류 발생: ", e);
            response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }

    /**
     * 서비스 제어 실행 통계 조회 화면
     * @param loginVO
     * @param searchMap
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceControlStatisticsView.do")
    public ModelAndView selectServiceControlStatisticsView(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        mv.addObject("serviceList", serviceManageService.selectAssignedServiceList(loginVO));
        mv.addObject("searchMap", searchMap);
        mv.setViewName("sm/ss/selectServiceControlStatisticsView");

        return mv;
    }

    /**
     * 서비스 제어 실행 통계 조회 AJAX
     * @param loginVO
     * @param searchMap
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceControlStatisticsAjax.do")
    public ModelAndView selectServiceControlStatisticsAjax(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        if (searchMap.containsKey("srvcId") && !CommonUtils.isEmpty(searchMap.get("srvcId"))) {
            searchMap.put("loginUserId", loginVO.getUserId());
            mv.addObject("srvcNm", serviceStatisticsService.selectSrvcNmById(searchMap));
        } else {
            mv.addObject("srvcNm", "서비스 전체");
        }
        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(Integer.parseInt(String.valueOf(searchMap.get("pageIndex"))));
        paginationInfo.setRecordCountPerPage(Integer.parseInt(String.valueOf(searchMap.get("pageUnit"))));
        paginationInfo.setPageSize(Integer.parseInt(String.valueOf(searchMap.get("pageUnit"))));

        searchMap.put("firstIndex", paginationInfo.getFirstRecordIndex());
        searchMap.put("lastIndex", paginationInfo.getLastRecordIndex());
        searchMap.put("recordCountPerPage", paginationInfo.getRecordCountPerPage());

        int totCnt = serviceStatisticsService.selectServiceControlStatisticsListCnt(searchMap, loginVO);
        paginationInfo.setTotalRecordCount(totCnt);

        mv.addObject("resultList", serviceStatisticsService.selectServiceControlStatisticsList(searchMap, loginVO));
        mv.addObject("resultCnt", totCnt);
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

        return mv;
    }

    /**
     * 서비스 차트 제어 실행 통계 조회 AJAX
     * @param loginVO
     * @param searchMap
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceControlStatisticsChartListAjax.do")
    public ModelAndView selectServiceControlStatisticsChartListAjax(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        if (searchMap.containsKey("srvcId") && !CommonUtils.isEmpty(searchMap.get("srvcId"))) {
            searchMap.put("loginUserId", loginVO.getUserId());
            mv.addObject("srvcNm", serviceStatisticsService.selectSrvcNmById(searchMap));
        } else {
            mv.addObject("srvcNm", "서비스 전체");
        }

        mv.addObject("resultList", serviceStatisticsService.selectServiceControlStatisticsChartList(searchMap, loginVO));

        return mv;
    }

    /**
     * 서비스 제어 실행 목록 건수 엑셀 다운로드 AJAX
     * @param loginVO
     * @param searchMap
     * @param request
     * @param response
     * @exception Exception
     */
    @RequestMapping(value = "/downloadServiceControlStatisticsExcelAjax.do")
    public void downloadServiceControlStatisticsExcelAjax(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            serviceStatisticsService.downloadServiceControlStatisticsExcel(loginVO, searchMap, request, response);
        } catch (Exception e) {
            LOGGER.error("서비스 제어 실행 목록 건수 엑셀 다운로드 처리 중 오류 발생: ", e);
            response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }

}
