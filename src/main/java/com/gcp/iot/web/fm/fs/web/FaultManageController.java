/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FaultManageController.java
 * Author       : 송백호
 * Created on 2025. 04. 15.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.fm.fs.web;

import com.gcp.iot.web.cc.CommonUtils;
import com.gcp.iot.web.cc.PagingStringUtil;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.fm.fs.service.FaultManageService;
import com.gcp.iot.web.fm.fs.vo.FaultManageVO;
import com.gcp.iot.web.fm.fs.vo.FaultResponseHistoryVO;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.sm.sm.vo.ServiceManageVO;
import com.gcp.iot.web.ss.cm.service.CmmnCodeService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * [장애관리]장애 관리 컨트롤러 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 04. 15.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/fm/fs")
public class FaultManageController {

    private static final Logger LOGGER = LoggerFactory.getLogger(FaultManageController.class);

    private final FaultManageService faultManageService;

    private final CmmnCodeService cmmnCodeService;

    private final ServiceManageService serviceManageService;

    /**
     * 장애 관리 목록 조회 화면
     * @param loginVO
     * @param faultManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectFaultListView.do")
    public ModelAndView selectFaultListView(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") FaultManageVO faultManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        mv.addObject("dsbltySeList", cmmnCodeService.selectCmmnCodeList("DSBLTY_SE_CD"));
        mv.addObject("dsbltyCdList", cmmnCodeService.selectCmmnCodeList("DSBLTY_CD"));
        mv.addObject("serviceList", serviceManageService.selectAssignedServiceList(loginVO));
        mv.setViewName("fm/fs/selectFaultListView");
        return mv;
    }

    /**
     * 장애 관리 목록 조회 AJAX
     * @param loginVO
     * @param faultManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectFaultListAjax.do")
    public ModelAndView selectFaultListAjax(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") FaultManageVO faultManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(faultManageVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(faultManageVO.getPageUnit());
        paginationInfo.setPageSize(faultManageVO.getPageSize());

        faultManageVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        faultManageVO.setLastIndex(paginationInfo.getLastRecordIndex());
        faultManageVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        List<FaultManageVO> resultList = faultManageService.selectFaultList(faultManageVO, loginVO);
        int totCnt = faultManageService.selectFaultListCnt(faultManageVO, loginVO);
        paginationInfo.setTotalRecordCount(totCnt);

        mv.addObject("resultList", resultList);
        mv.addObject("resultCnt", totCnt);
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));
        mv.setViewName("jsonView");

        return mv;
    }

    /**
     * 장애 목록 엑셀 다운로드 AJAX
     * @param loginVO
     * @param faultManageVO
     * @param request
     * @param response
     * @exception Exception
     */
    @RequestMapping(value = "/downloadFaultListExcelAjax.do")
    public void downloadFaultListExcelAjax(@LoginUser LoginVO loginVO, FaultManageVO faultManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            faultManageService.downloadFaultListExcel(loginVO, faultManageVO, request, response);
        } catch (Exception e) {
            LOGGER.error("장애 목록 엑셀 다운로드 처리 중 오류 발생: ", e);
            response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }

    /**
     * 장애 상세 조회 화면
     * @param loginVO
     * @param faultManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectFaultView.do")
    public ModelAndView selectFaultView(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") FaultManageVO faultManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        ServiceManageVO serviceManageVO = faultManageService.selectService(faultManageVO, loginVO);
        if (CommonUtils.isEmpty(serviceManageVO)) {
            mv.setViewName("redirect:/fm/fs/selectFaultListView.do");
        } else {
            List<FaultManageVO> faultDeviceList = faultManageService.selectFaultDeviceList(faultManageVO, loginVO);
            List<FaultResponseHistoryVO> faultResponseHistoryList = faultManageService.selectFaultResponseHistoryList(faultManageVO);

            mv.addObject("serviceInfo", serviceManageVO);
            mv.addObject("faultDeviceList",faultDeviceList);
            mv.addObject("dsbltyCsSeList", cmmnCodeService.selectCmmnCodeList("DSBLTY_CS_SE_CD"));
            mv.addObject("actnRsltSeList", cmmnCodeService.selectCmmnCodeList("ACTN_RSLT_SE_CD"));
            mv.addObject("faultResponseHistoryList", faultResponseHistoryList);
            mv.setViewName("fm/fs/selectFaultView");
        }

        return mv;
    }

    /**
     * 장애현황 대응이력 등록 AJAX
     * @param loginVO
     * @param faultResponseHistoryVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/createFaultResponseHistoryAjax.do")
    public ModelAndView createFaultResponseHistoryAjax(@LoginUser LoginVO loginVO, FaultResponseHistoryVO faultResponseHistoryVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        int result = faultManageService.createFaultResponseHistory(faultResponseHistoryVO, loginVO);
        if (result > 0) {
            mv.addObject("status", "SUCCESS");
        } else {
            mv.addObject("status", "FAIL");
            mv.addObject("message", ErrorCode.CREATE_FAULT_RESPONSE_HISTORY_FAIL.getMessage());
        }

        return mv;
    }

    /**
     * 장애현황 대응이력 엑셀 다운로드 AJAX
     * @param loginVO
     * @param faultManageVO
     * @param request
     * @param response
     * @exception Exception
     */
    @RequestMapping(value = "downloadFaultResponseHistoryListExcelAjax.do")
    public void downloadFaultResponseHistoryListExcelAjax(@LoginUser LoginVO loginVO, FaultManageVO faultManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            faultManageService.downloadFaultResponseHistoryListExcel(loginVO, faultManageVO, request, response);
        } catch (Exception e) {
            LOGGER.error("장애현황 대응이력 목록 엑셀 다운로드 처리 중 오류 발생: ", e);
            response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }

}
