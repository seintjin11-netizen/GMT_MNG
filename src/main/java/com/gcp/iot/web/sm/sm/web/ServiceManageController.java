/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ServiceManageController.java
 * Author       : 송백호
 * Created on 2025. 02. 11.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.sm.sm.web;

import com.gcp.iot.web.cc.*;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.sm.sm.vo.ServiceManageVO;
import com.gcp.iot.web.ss.cm.service.CmmnCodeService;
import com.gcp.iot.web.ss.cm.vo.CmmnCodeVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.util.*;

/**
 * [서비스관리]서비스 관리 컨트롤러 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 11.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/sm/sm")
public class ServiceManageController {

    /**
     * Logger
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(ServiceManageController.class);

    private final ServiceManageService serviceManageService;

    private final CmmnCodeService cmmnCodeService;

    /**
     * 서비스 관리 목록 조회 화면 (DataTabels js 사용)
     * @param serviceManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceListView.do")
    public ModelAndView selectServiceListView(@ModelAttribute("searchVO") ServiceManageVO serviceManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        mv.setViewName("sm/sm/selectServiceListView");
        return mv;
    }

    /**
     * 서비스 관리 목록 조회 Ajax
     * @param loginVO
     * @param serviceManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceListAjax.do")
    public ModelAndView selectServiceListAjax(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") ServiceManageVO serviceManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(serviceManageVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(serviceManageVO.getPageUnit());
        paginationInfo.setPageSize(serviceManageVO.getPageSize());

        serviceManageVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        serviceManageVO.setLastIndex(paginationInfo.getLastRecordIndex());
        serviceManageVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        // 화면에 출력할 서비스 목록 조회
        List<ServiceManageVO> resultList = serviceManageService.selectServiceList(serviceManageVO, loginVO);
        int totCnt = serviceManageService.selectServiceListCnt(serviceManageVO);
        paginationInfo.setTotalRecordCount(totCnt);

        mv.addObject("resultList", resultList);
        mv.addObject("resultCnt", totCnt);
        mv.addObject("paginationInfo", paginationInfo);
//        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));
        mv.setViewName("jsonView");

        return mv;
    }

    /**
     * 서비스 상세 조회 화면
     * @param loginVO
     * @param serviceManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceView.do")
    public ModelAndView selectServiceView(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") ServiceManageVO serviceManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        ServiceManageVO resultVO = serviceManageService.selectService(serviceManageVO, loginVO);

        // TODO: 기기 통계, 데이터 수집 통계, 제어 실행 통계 항목 조회 필요

        // 관리자가 아니며 서비스에 대한 권한이 없는 사용자인 경우 접근 금지
        if (CommonUtils.isEmpty(resultVO)) {
            mv.setViewName("redirect:/sm/sm/selectServiceListView.do");
        } else {
            mv.addObject("result", resultVO);
            mv.setViewName("sm/sm/selectServiceView");
        }

        return mv;
    }

    /**
     * 서비스 상세 조회 Ajax
     * @param loginVO
     * @param serviceManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectServiceAjax.do")
    public ModelAndView selectServiceAjax(@LoginUser LoginVO loginVO, @RequestBody ServiceManageVO serviceManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        ServiceManageVO resultVO = serviceManageService.selectService(serviceManageVO, loginVO);
        // TODO: 기기 통계, 데이터 수집 통계, 제어 실행 통계 항목 조회 필요

        mv.addObject("result", resultVO);

        return mv;
    }

    /**
     * 서비스 단일 삭제 Ajax
     * @param loginVO
     * @param serviceManageVO
     * @param request
     * @return ModelAndView
     */
    @RequestMapping(value = "/deleteServiceAjax.do")
    public ModelAndView deleteServiceAjax(@LoginUser LoginVO loginVO, ServiceManageVO serviceManageVO, HttpServletRequest request) {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        try {
            if (StringUtils.isNotEmpty(serviceManageVO.getRi())) {
                int result = serviceManageService.deleteService(serviceManageVO, loginVO);
                if (result > 0) {
                    mv.addObject("status", "SUCCESS");
                } else {
                    mv.addObject("status", "FAIL");
                    mv.addObject("message", ErrorCode.DELETE_SERVICE_FAIL.getMessage());
                }
            } else {
                mv.addObject("status", "FAIL");
                mv.addObject("message", ErrorCode.DELETE_SERVICE_FAIL.getMessage());
            }
        } catch (EyesBoxException e) {
            LOGGER.info("ERROR = {}", e.getMessage());
            mv.addObject("status", "FAIL");
            mv.addObject("message", e.getMessage());
        } catch (Exception e) {
            LOGGER.info("ERROR = {}", e.getMessage());
            mv.addObject("status", "FAIL");
            mv.addObject("message", ErrorCode.DELETE_SERVICE_FAIL.getMessage());
        }

        return mv;
    }

    /**
     * 서비스 다중 삭제 Ajax
     * @param loginVO
     * @param deleteServiceVOList
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/deleteServiceListAjax.do")
    public ModelAndView deleteServiceListAjax(@LoginUser LoginVO loginVO, @RequestBody List<ServiceManageVO> deleteServiceVOList, HttpServletRequest request) {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");
        try {
            int result = serviceManageService.deleteServiceList(deleteServiceVOList, loginVO);
            if (result > 0) {
                mv.addObject("status", "SUCCESS");
            } else {
                mv.addObject("status", "FAIL");
                mv.addObject("message", ErrorCode.DELETE_SERVICE_FAIL.getMessage());
            }
        } catch (EyesBoxException e) {
            LOGGER.info("ERROR = {}", e.getMessage());
            mv.addObject("status", "FAIL");
            mv.addObject("message", e.getMessage());
        } catch (Exception e) {
            LOGGER.info("ERROR = {}", e.getMessage());
            mv.addObject("status", "FAIL");
            mv.addObject("message", ErrorCode.DELETE_SERVICE_FAIL.getMessage());
        }

        return mv;
    }

    /**
     * 서비스 등록/수정 화면
     * @param loginVO
     * @param serviceManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/processServiceView.do")
    public ModelAndView processServiceView(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") ServiceManageVO serviceManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        ServiceManageVO resultVO = null;
        if (StringUtils.isNotEmpty(serviceManageVO.getRi())) { // 상태가 u or c인 경우
            resultVO = serviceManageService.selectService(serviceManageVO, loginVO);
        } else { // 상태가 cc인 경우
            resultVO = serviceManageVO;
        }

        if (CommonUtils.isEmpty(resultVO)) { // 상태가 u or c일 때 권한이 없거나 삭제된 경우 redirect
            mv.setViewName("redirect:/sm/sm/selectServiceListView.do");
            return mv;
        }

        String groupCd = "DATA_FRMT_SE_CD";
        List<CmmnCodeVO> cmmnCodeVOList = cmmnCodeService.selectCmmnCodeList(groupCd);

        mv.addObject("result", resultVO);
        mv.addObject("cmmnCodeList", cmmnCodeVOList);
        mv.setViewName("sm/sm/processServiceView");

        return mv;
    }

    /**
     * 서비스 항목 중복검사
     * @param checkDuplicateMap
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/checkDuplicateServiceAjax.do")
    public ModelAndView checkDuplicateServiceAjax(@RequestBody Map<String, String> checkDuplicateMap, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        int result = serviceManageService.checkDuplicateService(checkDuplicateMap);
        if (result > 0) {
            mv.addObject("status", "DUPLICATE");
        } else {
            mv.addObject("status", "SUCCESS");
        }

        return mv;
    }

    /**
     * 서비스 등록/수정
     * @param loginVO
     * @param serviceManageVO
     * @param request
     * @return ModelAndView
     */
    @RequestMapping(value = "/processServiceAjax.do")
    @ResponseBody
    public ModelAndView processServiceAjax(@LoginUser LoginVO loginVO, @RequestBody ServiceManageVO serviceManageVO, HttpServletRequest request) {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        String saveSe = serviceManageVO.getSaveSe();

        try {
            // 서비스 수정 시 해당 서비스의 권한이 있는지 확인
            if ("u".equals(saveSe)) {
                ServiceManageVO validVO = serviceManageService.selectService(serviceManageVO, loginVO);
                if (CommonUtils.isEmpty(validVO)) {
                    throw new EyesBoxException(ErrorCode.PROCESS_SERVICE_FAIL);
                }
            }
            // 서비스 등록/수정, 데이터 모델 등록/수정/삭제, 데이터 모델 필드 등록/수정/삭제
            ServiceManageVO result = serviceManageService.processService(serviceManageVO, loginVO);

            mv.addObject("status", "SUCCESS");
            mv.addObject("result", result);
        } catch (Exception e) {
            LOGGER.info("error = {}", e);
            mv.addObject("status", "FAIL");
            mv.addObject("message", ErrorCode.PROCESS_SERVICE_FAIL.getMessage());
        }

        return mv;
    }

    /**
     * 사용자가 이용 가능한 서비스 목록을 조회한다.
     * @param loginVO 로그인 사용자 VO
     * @return 서비스 목록
     * @throws Exception exception
     */
    @RequestMapping("/selectAssignedServiceListAjax.do")
    public ModelAndView selectAssignedServiceListAjax(@LoginUser LoginVO loginVO) throws Exception {
        ModelAndView mv = new ModelAndView();

        mv.addObject("status", "SUCCESS");
        mv.addObject("serviceList", serviceManageService.selectAssignedServiceList(loginVO));

        mv.setViewName("jsonView");
        return mv;
    }

    /**
     * 선택 서비스를 이용할 수 있는 유저 목록을 조회한다.
     * @param loginVO 로그인 사용자 VO
     * @param serviceManageVO 서비스 관리 VO
     * @return 사용자 목록
     * @throws Exception exception
     */
    @RequestMapping("/selectServiceUserListAjax.do")
    public ModelAndView selectServiceUserListAjax(@LoginUser LoginVO loginVO, ServiceManageVO serviceManageVO) throws Exception {
        ModelAndView mv = new ModelAndView();

        mv.addObject("status", "SUCCESS");
        mv.addObject("resultList", serviceManageService.selectServiceUserList(loginVO, serviceManageVO));

        mv.setViewName("jsonView");
        return mv;
    }

    /**
     * 서비스 목록을 엑셀로 변환하여 다운로드한다.
     * @param loginVO 로그인 사용자 Vo
     * @param serviceManageVO 서비스 관리 VO
     * @param request request
     * @param response response
     * @throws Exception exception
     */
    @RequestMapping("/downloadServiceListExcelAjax.do")
    public void downloadServiceListExcelAjax(@LoginUser LoginVO loginVO, ServiceManageVO serviceManageVO,
            HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            serviceManageService.downloadServiceListExcel(loginVO, serviceManageVO, request, response);
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }
}
