/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LinkedSystemManagementController.java
 * Author       : 김영남
 * Created on 2025. 03. 27.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.lm.lm.web;

import com.gcp.iot.web.cc.CommonUtils;
import com.gcp.iot.web.cc.PagingStringUtil;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.lm.lm.service.LinkedSystemManagementService;
import com.gcp.iot.web.lm.lm.vo.LinkApiHstryVO;
import com.gcp.iot.web.lm.lm.vo.LinkApiInfoVO;
import com.gcp.iot.web.ss.cm.service.CmmnCodeService;
import com.gcp.iot.web.ss.cm.vo.CmmnCodeVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * [연계 시스템 관리]연계 시스템 컨트롤러 클래스<br>
 * <br>
 * <li>@author 김영남</li>
 * <li>@date 2025. 03. 27.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/lm/lm")
public class LinkedSystemManagementController {

    /**
     * Logger
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(LinkedSystemManagementController.class);

    private final LinkedSystemManagementService linkedSystemManagementservice;

    private final CmmnCodeService cmmnCodeService;

    /**
     * 연계 시스템 관리 목록 조회 화면
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectLinkedSystemView.do")
    public ModelAndView selectLinkedSystemView(HttpServletRequest request, @ModelAttribute("searchVO") LinkApiInfoVO linkApiInfoVO, @LoginUser LoginVO loginVO) throws Exception {
        ModelAndView mv = new ModelAndView();

        mv.addObject("searchVO", linkApiInfoVO);
        mv.setViewName("lm/lm/selectLinkedSystemManagementListView");
        return mv;
    }

    /**
     * 연계 시스템 리스트 조회 AJAX
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectLinkedSystemListAjax.do")
    public ModelAndView selectLinkedSystemListAjax(@LoginUser LoginVO loginVO, @ModelAttribute LinkApiInfoVO linkApiInfoVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(linkApiInfoVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(linkApiInfoVO.getPageUnit());
        paginationInfo.setPageSize(linkApiInfoVO.getPageSize());

        linkApiInfoVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        linkApiInfoVO.setLastIndex(paginationInfo.getLastRecordIndex());
        linkApiInfoVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        List<LinkApiInfoVO> resultList = linkedSystemManagementservice.selectLinkedSystemList(linkApiInfoVO);
        int resultCnt = linkedSystemManagementservice.selectLinkedSystemListCnt(linkApiInfoVO);
        paginationInfo.setTotalRecordCount(resultCnt);

        mv.addObject("resultList", resultList);
        mv.addObject("resultCnt", resultCnt);
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));
        mv.setViewName("jsonView");

        return mv;
    }

    /**
     * 연계시스템 삭제 AJAX
     * @param loginVO
     * @param deleteServiceVOList
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/deleteLinkedSystemListAjax.do")
    public ModelAndView deleteLinkedSystemListAjax(@LoginUser LoginVO loginVO, @RequestBody List<LinkApiInfoVO> linkApiInfoVOList, HttpServletRequest request) {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");
        try {

            // 권한 확인
            if (!"admin".equals(loginVO.getAuthorCode())) {
                throw new EyesBoxException(ErrorCode.ACCESS_DENIED);
            }

            linkApiInfoVOList.forEach(linkApiInfoVO -> {
                linkApiInfoVO.setMdfcnId(loginVO.getUserId());
            });

            int result = linkedSystemManagementservice.deleteLinkedSystemList(linkApiInfoVOList);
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
     * 연계시스템 목록 엑셀 다운로드 AJAX
     * @param loginVO
     * @param linkApiInfoVOList
     * @param request
     * @param response
     * @exception Exception
     */
    @RequestMapping(value = "/downloadLinkedListExcelAjax.do")
    public void downloadLinkedListExcelAjax(@LoginUser LoginVO loginVO, LinkApiInfoVO linkApiInfoVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            linkedSystemManagementservice.downloadLinkedListExcel(loginVO, linkApiInfoVO, request, response);
        } catch (Exception e) {
            LOGGER.error("연계시스템 목록 엑셀 다운로드 처리 중 오류 발생: ", e);
            response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }

    /**
     * 연계시스템 상세 조회 화면
     * @param loginVO
     * @param linkApiInfoVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectLinkedDetailView.do")
    public ModelAndView selectLinkedDetailView(LinkApiInfoVO linkApiInfoVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.addObject("searchVO", linkApiInfoVO);

        LinkApiInfoVO resultVO = linkedSystemManagementservice.selectLinkedDetailView(linkApiInfoVO);

        if (CommonUtils.isEmpty(resultVO)) {
            mv.setViewName("redirect:/lm/lm/selectLinkedSystemView.do");
        } else {
            mv.addObject("result", resultVO);
            mv.setViewName("lm/lm/selectLinkedDetailView");
        }

        return mv;
    }

    /**
     * 연계 시스템 테스트이력 리스트 조회 AJAX
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectLinkedHistoryListAjax.do")
    public ModelAndView selectLinkedHistoryListAjax(@LoginUser LoginVO loginVO, @ModelAttribute LinkApiHstryVO linkApiHstryVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        // 로그인 id 필터
        linkApiHstryVO.setLoginUserId(loginVO.getUserId());
        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(linkApiHstryVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(linkApiHstryVO.getPageUnit());
        paginationInfo.setPageSize(linkApiHstryVO.getPageSize());

        linkApiHstryVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        linkApiHstryVO.setLastIndex(paginationInfo.getLastRecordIndex());
        linkApiHstryVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        List<LinkApiHstryVO> resultList = linkedSystemManagementservice.selectLinkedHistoryList(linkApiHstryVO);
        int resultCnt = linkedSystemManagementservice.selectLinkedHistoryListCnt(linkApiHstryVO);
        paginationInfo.setTotalRecordCount(resultCnt);

        mv.addObject("resultList", resultList);
        mv.addObject("resultCnt", resultCnt);
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));
        mv.setViewName("jsonView");

        return mv;
    }

    /**
     * 연계시스템 테스트이력 목록 엑셀 다운로드 AJAX
     * @param loginVO
     * @param linkApiHstryVOList
     * @param request
     * @param response
     * @exception Exception
     */
    @RequestMapping(value = "/downloadLinkedHistoryListExcelAjax.do")
    public void downloadLinkedHistoryListExcelAjax(@LoginUser LoginVO loginVO, LinkApiHstryVO linkApiHstryVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            linkedSystemManagementservice.downloadLinkedHistoryListExcel(loginVO, linkApiHstryVO, request, response);
        } catch (Exception e) {
            LOGGER.error("연계시스템 목록 엑셀 다운로드 처리 중 오류 발생: ", e);
            response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }

    /**
     * 연계시스템 등록/수정 화면
     * @param loginVO
     * @param linkApiInfoVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/processLinkedView.do")
    public ModelAndView processLinkedView(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") LinkApiInfoVO linkApiInfoVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        LinkApiInfoVO resultVO = null;

        // 수정이면
        if (StringUtils.isNotEmpty(linkApiInfoVO.getLinkApiId())) {
            resultVO = linkedSystemManagementservice.selectLinkedDetailView(linkApiInfoVO);

            if (CommonUtils.isEmpty(resultVO)) {
                mv.setViewName("redirect:/lm/lm/selectLinkedSystemView.do");
                return mv;
            }
        }

        String groupCd = "LS_MTHD_SE_CD";
        List<CmmnCodeVO> mthdCodeVOList = cmmnCodeService.selectCmmnCodeList(groupCd);
               groupCd = "LS_TYPE_SE_CD";
        List<CmmnCodeVO> typeCodeVOList = cmmnCodeService.selectCmmnCodeList(groupCd);

        mv.addObject("result", resultVO);
        mv.addObject("searchVO", linkApiInfoVO);
        mv.addObject("mthdCodeVOList", mthdCodeVOList);
        mv.addObject("typeCodeVOList", typeCodeVOList);
        mv.setViewName("lm/lm/processLinkedView");

        return mv;
    }

    /**
     * 연계시스템 등록/수정
     * @param loginVO
     * @param linkApiInfoVO
     * @param request
     * @return ModelAndView
     */
    @RequestMapping(value = "/processLinkedSystemAjax.do")
    @ResponseBody
    public ModelAndView processLinkedSystemAjax(@LoginUser LoginVO loginVO, @RequestBody LinkApiInfoVO linkApiInfoVO, HttpServletRequest request) {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        linkApiInfoVO.setLoginUserId(loginVO.getUserId());
        String saveSe = linkApiInfoVO.getSaveSe();

        try {

            // 권한 확인
            if (!"admin".equals(loginVO.getAuthorCode())) {
                throw new EyesBoxException(ErrorCode.ACCESS_DENIED);
            }

            LinkApiInfoVO result = null;
            // 연계 시스템 등록
            if ("c".equals(saveSe)) {
                result = linkedSystemManagementservice.processLinkedSystem(linkApiInfoVO);
                // 연계 시스템 수정
            } else if ("u".equals(saveSe)) {
                result = linkedSystemManagementservice.updateLinkedSystem(linkApiInfoVO);
            }

            mv.addObject("status", "SUCCESS");
            mv.addObject("result", result);

        } catch (EyesBoxException e){
            LOGGER.info("error = {}", e);
            mv.addObject("status", "FAIL");
            mv.addObject("message", e.getMessage());

        } catch (Exception e) {
            LOGGER.info("error = {}", e);
            mv.addObject("status", "FAIL");
            mv.addObject("message", "연계시스템 저장에 실패했습니다.");
        }

        return mv;
    }

    /**
     * 연계시스템 테스트 이력 등록
     * @param loginVO
     * @param linkApiHstryVO
     * @param request
     * @return ModelAndView
     */
    @RequestMapping(value = "/processLinkedSystemHstryAjax.do")
    @ResponseBody
    public ModelAndView processLinkedSystemHstryAjax(@LoginUser LoginVO loginVO, @RequestBody LinkApiHstryVO linkApiHstryVO, HttpServletRequest request) {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");
        linkApiHstryVO.setLoginUserId(loginVO.getUserId());

        try {
            linkedSystemManagementservice.processLinkedSystemHstry(linkApiHstryVO);
            mv.addObject("status", "SUCCESS");
        } catch (Exception e) {
            LOGGER.info("error = {}", e);
            mv.addObject("status", "FAIL");
            mv.addObject("message", "연계 시스템 테스트 결과 저장에 실패했습니다.");
        }

        return mv;
    }

    /**
     * 연계 시스템 테스트이력 디테일 조회 AJAX
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectLinkedHistoryDetailAjax.do")
    public ModelAndView selectLinkedHistoryDetailAjax(@LoginUser LoginVO loginVO, @RequestBody LinkApiHstryVO linkApiHstryVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        // 로그인 id 필터
        linkApiHstryVO.setLoginUserId(loginVO.getUserId());

        LinkApiHstryVO result = linkedSystemManagementservice.selectLinkedHistoryDetail(linkApiHstryVO);

        mv.addObject("result", result);
        mv.setViewName("jsonView");

        return mv;
    }

    /**
     * 외부 API 호출 프록시 (CORS 우회)
     * @param request
     * @return ModelAndView
     */
    @RequestMapping(value = "/callExternalApiProxyAjax.do")
    @ResponseBody
    public ModelAndView callExternalApiProxyAjax(@LoginUser LoginVO loginVO, HttpServletRequest request) {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        String targetUrl = request.getParameter("targetUrl");
        String method = request.getParameter("method");

        if (StringUtils.isEmpty(targetUrl)) {
            mv.addObject("status", "FAIL");
            mv.addObject("message", "targetUrl is required");
            return mv;
        }

        if (StringUtils.isEmpty(method)) {
            method = "GET";
        }

        try {
            URL url = new URL(targetUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod(method);
            conn.setConnectTimeout(10000);
            conn.setReadTimeout(10000);

            int responseCode = conn.getResponseCode();

            // 응답 읽기
            BufferedReader in;
            if (responseCode >= 200 && responseCode < 300) {
                in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            } else {
                in = new BufferedReader(new InputStreamReader(conn.getErrorStream(), "UTF-8"));
            }

            StringBuilder response = new StringBuilder();
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // 응답 헤더 수집
            Map<String, String> headers = new HashMap<>();
            conn.getHeaderFields().forEach((key, value) -> {
                if (key != null) {
                    headers.put(key, String.join(", ", value));
                }
            });

            mv.addObject("status", "SUCCESS");
            mv.addObject("responseCode", responseCode);
            mv.addObject("responseBody", response.toString());
            mv.addObject("responseHeaders", headers);

        } catch (Exception e) {
            LOGGER.error("외부 API 호출 중 오류 발생: ", e);
            mv.addObject("status", "FAIL");
            mv.addObject("message", e.getMessage());
        }

        return mv;
    }
}
