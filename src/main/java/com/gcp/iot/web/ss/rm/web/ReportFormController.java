/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ReportFormController.java
 * Author       : 정수지
 * Created on 2025. 04. 21.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.rm.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gcp.iot.web.cc.Constants;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fm.vo.DetailFileVO;
import com.gcp.iot.web.dm.cm.web.DataCollectionManageController;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.ss.bbs.service.BbsService;
import com.gcp.iot.web.ss.bbs.vo.BbsVO;
import com.gcp.iot.web.ss.cm.service.CmmnCodeService;
import com.gcp.iot.web.ss.cm.vo.CmmnCodeVO;
import com.gcp.iot.web.ss.rm.service.ReportFormService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import java.util.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

/**
 * [시스템 관리]보고서서식 관리 컨트롤러 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 04. 21.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ss/rm")
public class ReportFormController {
    private final BbsService bbsService;
    private final CmmnCodeService cmmnCodeService;
    private final ReportFormService reportFormService;
    private static final Logger LOGGER = LoggerFactory.getLogger(DataCollectionManageController.class);
    private final ServiceManageService serviceManageService;

    /**
     * 보고서 서식 관리페이지로 이동한다.
     * @param loginVO
     * @return
     * @throws Exception
     */
    @RequestMapping("/selectReportFormManageList.do")
    public ModelAndView selectReportFormManageView(@LoginUser LoginVO loginVO) throws Exception {
        ModelAndView mv = new ModelAndView();
        CmmnCodeVO cmmnCodeVO = new CmmnCodeVO();
        cmmnCodeVO.setGroupCd("BBS_RT_DTL_SE");
        List<EgovMap> srvcList = serviceManageService.selectAssignedServiceList(loginVO);
        mv.addObject("srvcList", srvcList);
        mv.addObject("bbsDtlSeList", cmmnCodeService.selectCmmnCodeComboList(cmmnCodeVO));
        mv.addObject("userAuthor", loginVO.getAuthorCode());
        mv.setViewName("/ss/rm/selectReportFormListView");
        return mv;
    }

    /**
     * 보고서 서식을 검색, 조회한다.
     * @param loginVO
     * @param bbsVO
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/selectReportFormListAjax.do")
    public ModelAndView selectReportFormListAjax(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") BbsVO bbsVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        // 페이징 처리 : S
        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(bbsVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(bbsVO.getPageUnit());
        paginationInfo.setPageSize(bbsVO.getPageSize());

        bbsVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        bbsVO.setLastIndex(paginationInfo.getLastRecordIndex());
        bbsVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());
        // 페이징 처리 : E
        bbsVO.setBbsSe("SMRT");
        bbsVO.setBbsDtlSe("BBS_RT_DTL_SE");
        bbsVO.setLoginUserId(loginVO.getUserId());
        List<BbsVO> reultList = bbsService.selectBbsList(bbsVO);
        int totCnt = bbsService.selectBbsCnt(bbsVO);

        paginationInfo.setTotalRecordCount(totCnt);
        mv.addObject("resultList", reultList);
        mv.addObject("resultCnt", totCnt);
        mv.addObject("userAuthor", loginVO.getAuthorCode());
        mv.addObject("paginationInfo", paginationInfo);
        //mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

        mv.setViewName("jsonView");

        return mv;
    }

    /**
     * 보고서 서식 상세를 조회한다.
     * @param loginVO
     * @param bbsInnb
     * @param bbsVO
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("/selectReportFormDetail.do")
    public ModelAndView selectReportFormDetailView(@LoginUser LoginVO loginVO, @RequestParam("bbsInnb") String bbsInnb, @ModelAttribute("searchVO") BbsVO bbsVO, HttpServletRequest request) throws Exception {

        ModelAndView mv = new ModelAndView();

        bbsVO.setBbsInnb(bbsInnb);
        bbsVO.setBbsSe("SMRT");
        bbsVO.setBbsDtlSe("BBS_RT_DTL_SE");
        Map<String, Object> result = bbsService.selectBbs(bbsVO);
        List<DetailFileVO> fileList = bbsService.selectFileInfoList(bbsVO);
        mv.addObject("result", result);
        mv.addObject("fileList", fileList);
        mv.addObject("loginUser",loginVO);
        mv.setViewName("/ss/rm/selectReportFormView");

        return mv;
    }


    /**
     * 보고서 서식 등록/수정 페이지
     * @param bbsVO
     * @param loginVO
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("/processBbsView.do")
    public ModelAndView processBbsView(@ModelAttribute("searchVO") BbsVO bbsVO,@LoginUser LoginVO loginVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        Map<String, Object> result = new HashMap<>();
        List<DetailFileVO> fileList = new ArrayList<>();

        if (bbsVO == null || bbsVO.getBbsInnb() == null) {
            result.put("bbsVO", new BbsVO());
        } else {
            bbsVO.setBbsSe("SMRT");
            result = bbsService.selectBbs(bbsVO);
            fileList = bbsService.selectFileInfoList(bbsVO);
        }

        if (result == null) {
            result = new HashMap<>();
        }
        if (fileList == null) {
            fileList = new ArrayList<>();
        }
        CmmnCodeVO cmmnCodeVO = new CmmnCodeVO();
        cmmnCodeVO.setGroupCd("BBS_RT_DTL_SE");


        List<EgovMap> srvcList = serviceManageService.selectUserServiceList();
        mv.addObject("result", result);
        mv.addObject("srvcList", srvcList);
        mv.addObject("fileList", fileList);
        mv.addObject("loginVO", loginVO);
        mv.addObject("bbsDtlSeList", cmmnCodeService.selectCmmnCodeComboList(cmmnCodeVO));
        mv.addObject("now", new Date());
        mv.setViewName("/ss/rm/processReportFormView");

        return mv;
    }

    /**
     * 보고서 서식을 등록한다.
     * @param loginVO
     * @param bbsVO
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/insertReportForm.do", method = RequestMethod.POST, produces = "application/json; charset=UTF-8")
    @ResponseBody
    public ModelAndView insertReportForm(@LoginUser LoginVO loginVO, @ModelAttribute BbsVO bbsVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");
        // FIXME: 위와 동일
        bbsVO.setBbsSe("SMRT");
        // 데이터 저장 로직
        HashMap<String, Object> result = bbsService.insertBbs(bbsVO, request);

        if (result.get("code") != Constants.SUCCESS_CODE) {
            throw new EyesBoxException(ErrorCode.DATABASE_ERROR);
        }

        mv.addObject("status", "SUCCESS");
        mv.addObject("message", "보고서 서식이 등록되었습니다.");
        return mv;
    }

    /**
     * 보고서 서식을 수정한다.
     * @param loginVO
     * @param bbsVO
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/updateReportForm.do", method = RequestMethod.POST, produces = "application/json; charset=UTF-8")
    @ResponseBody
    public ModelAndView updateReportForm(@LoginUser LoginVO loginVO, @ModelAttribute BbsVO bbsVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");
        // 로그인 사용자 정보
        /*SecurityContext securityContext = SecurityContextHolder.getContext();
        Authentication authentication = securityContext.getAuthentication();
        String user = "";

        if (authentication != null) {
            LoginVO loginVO = (LoginVO)authentication.getDetails();
            user = loginVO.getUserId();
            reportVO.setMdfcnId(user);
        }*/
        bbsVO.setBbsSe("SMRT");
        HashMap<String, Object> result = bbsService.updateBbsWithFile(bbsVO, request);

        if (result.get("code") != Constants.SUCCESS_CODE) {
            throw new EyesBoxException(ErrorCode.DATABASE_ERROR);
        }

        mv.addObject("status", "SUCCESS");
        mv.addObject("message", "보고서 서식이 수정되었습니다.");

        return mv;
    }

    /**
     * 보고서 서식을 삭제한다.
     * @param loginVO
     * @param bbsVO
     * @return
     * @throws Exception
     */
    @RequestMapping("/deleteReportForm.do")
    public ModelAndView deleteReportForm(@LoginUser LoginVO loginVO,@RequestBody BbsVO bbsVO) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        bbsVO.setMdfcnId(loginVO.getUserId());

        bbsService.deleteBbs(bbsVO);

        mv.addObject("status", "SUCCESS");
        mv.addObject("message", "삭제되었습니다.");
        return mv;
    }

    /**
     * 보고서 서식 다중 삭제
     * @param deletebbsArr
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/deleteBbsInnbListAjax.do")
    public ModelAndView deleteBbsInnbListAjax(@RequestBody String deletebbsArr) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        JSONParser jp = new JSONParser();

        JSONArray ja = (JSONArray) jp.parse(deletebbsArr);
        List<Map<String, Object>> deletebbsList = getListMapFromJsonArray(ja);
        int result = bbsService.deleteBbsList(deletebbsList);
        if (result > 0) {
            mv.addObject("status", "SUCCESS");
        } else {
            mv.addObject("status", "FAIL");
            mv.addObject("message", ErrorCode.DELETE_SERVICE_FAIL.getMessage());
        }
        return mv;
    }

    /**
     * 보고서서식 엑셀 다운로드
     * @param loginVO
     * @param bbsVO
     * @param request
     * @param response
     * @throws Exception
     */
    @RequestMapping(value = "/downloadReportFormExcelAjax.do")
    public void downloadReportFormExcelAjax(@LoginUser LoginVO loginVO, BbsVO bbsVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            bbsVO.setBbsSe("SMRT");
            bbsVO.setBbsDtlSe("BBS_RT_DTL_SE");
            bbsService.downloadBbsExcel(loginVO, bbsVO, request, response);
        } catch (Exception e) {
            LOGGER.error("Q&A목록 엑셀 다운로드 처리 중 오류 발생: ", e);
            response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }
    /**
     * JSONObject를 Map<String, String>으로 변환
     *
     * @param jsonObject
     * @return Map<String, Object>
     */
    @SuppressWarnings("unchecked")
    public Map<String, Object> getMapFromJsonObject(JSONObject jsonObject) throws Exception {
        Map<String, Object> map = null;
        map = new ObjectMapper().readValue(jsonObject.toJSONString(), Map.class);

        return map;
    }
    /**
     * JSONArray를 List<Map<String, Object>>으로 변환
     *
     * @param jsonArray
     * @return List<Map<String, Object>>
     */
    public List<Map<String, Object>> getListMapFromJsonArray(JSONArray jsonArray) throws Exception {
        List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();

        if (jsonArray != null) {
            int jsonSize = jsonArray.size();

            for (int i = 0; i < jsonSize; i++) {
                Map<String, Object> map = getMapFromJsonObject((JSONObject)jsonArray.get(i));
                list.add(map);
            }
        }

        return list;
    }
}
