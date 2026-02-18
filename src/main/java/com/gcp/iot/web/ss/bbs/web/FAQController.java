/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FAQController.java
 * Author       : 정수지
 * Created on 2025. 03. 14.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.bbs.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.dm.cm.web.DataCollectionManageController;
import com.gcp.iot.web.ss.bbs.service.BbsService;
import com.gcp.iot.web.ss.bbs.vo.BbsVO;
import com.gcp.iot.web.ss.cm.service.CmmnCodeService;
import com.gcp.iot.web.ss.cm.vo.CmmnCodeVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import java.util.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import lombok.RequiredArgsConstructor;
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
 * [시스템 관리]FAQ 관리 컨트롤러 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 03. 14.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ss/fm")
public class FAQController {

    private final BbsService bbsService;
    private final CmmnCodeService cmmnCodeService;
    private static final Logger LOGGER = LoggerFactory.getLogger(DataCollectionManageController.class);
    /**
     * 모든 FAQ 조회와 함께 관리페이지로 이동한다.
     */
    @GetMapping("/selectFAQManageList.do")
    public ModelAndView selectFAQManageList(@LoginUser LoginVO loginVO) throws Exception {

        ModelAndView mv = new ModelAndView();

        // 기존 새만금은 해당 뷰 진입시 JS 에서 /selectCntNoticeListAjax.do 를 호출함.
//        BbsVO bbsVO = new BbsVO();
//        List<BbsVO> questionList = bbsService.selectBbsList(bbsVO);
//        mv.addObject("questionList", questionList);
        CmmnCodeVO cmmnCodeVO = new CmmnCodeVO();
        cmmnCodeVO.setGroupCd("BBS_FM_DTL_SE");
        mv.addObject("bbsDtlSeList", cmmnCodeService.selectCmmnCodeComboList(cmmnCodeVO));
        mv.addObject("userAuthor", loginVO.getAuthorCode());
        mv.setViewName("/ss/fm/selectFAQListView");

        return mv;
    }
    /**
     * FAQ 목록을 조회한다.
     * @param loginVO
     * @param bbsVO
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value="/selectCntFAQListAjax.do", method = RequestMethod.POST)
    public ModelAndView selectCntFAQListAjax(@LoginUser LoginVO loginVO,@ModelAttribute("searchVO") BbsVO bbsVO, HttpServletRequest request) throws Exception {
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
        // FIXME: 이렇게 해도 괜찮은지 / 동적으로 받을 방법 없는지
        bbsVO.setBbsSe("SMFQ");
        bbsVO.setBbsDtlSe("BBS_FM_DTL_SE");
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
     * FAQ 상세를 조회한다.
     * @param loginVO
     * @param bbsInnb
     * @param bbsVO
     * @param request
     * @return
     * @throws Exception
     */
    // XXX: BbsVO는 활용하지 않고 ServletRequest 에서 파싱해서 사용중
    @RequestMapping("/selectFAQDetail.do")
    public ModelAndView selectFAQDetail(@LoginUser LoginVO loginVO, @RequestParam("bbsInnb") String bbsInnb, @ModelAttribute("searchVO") BbsVO bbsVO, HttpServletRequest request) throws Exception {

        ModelAndView mv = new ModelAndView();
        bbsVO.setBbsInnb(bbsInnb);
//        BbsVO 로 통합됨에 따라 request 에서 BbsSe 를 추가로 파싱 / 퍼블리싱 이후에 수정할 것
//        bbsVO.setBbsSe(request.getParameter("category"));
        bbsVO.setBbsInnb(bbsInnb);
        bbsVO.setBbsSe("SMFQ");
        bbsVO.setBbsDtlSe("BBS_FM_DTL_SE");
        Map<String, Object> result = bbsService.selectBbs(bbsVO);
        mv.addObject("result", result);
        mv.addObject("loginUser",loginVO);
        mv.setViewName("/ss/fm/selectFAQView");

        return mv;
    }

    /**
     * 게시글 등록 수정 폼으로 이동한다.
     * @param bbsVO
     * @param loginVO
     * @return
     * @throws Exception
     */
    @RequestMapping(path = "/processBbsView.do", method = RequestMethod.POST)
    public ModelAndView processBbsView(@ModelAttribute("searchVO") BbsVO bbsVO,@LoginUser LoginVO loginVO) throws Exception {
        ModelAndView mv = new ModelAndView();
        Map<String, Object> result = new HashMap<>();

        if (bbsVO == null || bbsVO.getBbsInnb() == null) {
            result.put("bbsVO", new BbsVO());
        } else {
            result = bbsService.selectBbs(bbsVO);
        }

        if (result == null) {
            result = new HashMap<>();
        }
        CmmnCodeVO cmmnCodeVO = new CmmnCodeVO();
        cmmnCodeVO.setGroupCd("BBS_FM_DTL_SE");

        mv.addObject("result", result);
        mv.addObject("loginVO", loginVO);
        mv.addObject("bbsDtlSeList", cmmnCodeService.selectCmmnCodeComboList(cmmnCodeVO));
        mv.addObject("now", new Date());
        mv.setViewName("/ss/fm/processFAQView"); // 경로 확인 필요

        return mv;
    }

    /**
     * FAQ 를 수정한다.
     * @param bbsVO
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value ="/updateFAQManageForm.do" , method = RequestMethod.POST, produces="application/json; charset=UTF-8")
    @ResponseBody
    public ModelAndView updateFAQManageForm(@ModelAttribute("faqManageVO") BbsVO bbsVO, HttpServletRequest request) throws Exception {

        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        // 로그인 사용자 정보
//        SecurityContext securityContext = SecurityContextHolder.getContext();
//        Authentication authentication = securityContext.getAuthentication();
//        String user = "";

        /*if (authentication != null) {
            LoginVO loginVO = (LoginVO)authentication.getDetails();
            user = loginVO.getUserId();
            bbsVO.setMdfcnId(user);
        }*/

        bbsService.updateBbs(bbsVO);

        /*if (result.get("code") != Constants.SUCCESS_CODE) {
            throw new EyesBoxException(ErrorCode.DATABASE_ERROR);
        }*/

        mv.addObject("status", "SUCCESS");
        mv.addObject("message", "FAQ가 수정되었습니다.");
        return mv;
    }


    /**
     * FAQ 를 등록한다.
     * @param bbsVO
     * @return
     * @throws Exception
     */
    @RequestMapping(value ="/insertFAQManageForm.do", method = RequestMethod.POST)
    public ModelAndView insertFAQManageForm(@ModelAttribute BbsVO bbsVO) throws Exception {

        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");
        // 로그인 사용자 정보
        /*SecurityContext securityContext = SecurityContextHolder.getContext();
        Authentication authentication = securityContext.getAuthentication();
        String user = "";

        if (authentication != null) {
            LoginVO loginVO = (LoginVO)authentication.getDetails();
            user = loginVO.getUserId();
            bbsVO.setRegId(user);
            bbsVO.setMdfcnId(user);
        }*/

        // FIXME: 위와 동일
        bbsVO.setBbsSe("SMFQ");

        //// 여기부터추가
        HashMap<String, Object> result = bbsService.insertBbs(bbsVO);

        mv.addObject("status", "SUCCESS");
        mv.addObject("message", "FAQ가 등록되었습니다.");
        return mv;
    }

    /**
     * FAQ 를 삭제한다.
     * @param loginVO
     * @param bbsVO
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/deleteFAQManageForm.do", method = RequestMethod.POST)
    public ModelAndView deleteFAQManageForm(@LoginUser LoginVO loginVO, @RequestBody BbsVO bbsVO) throws Exception {

        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        bbsVO.setMdfcnId(loginVO.getUserId());
        bbsService.deleteBbs(bbsVO);

        mv.addObject("status", "SUCCESS");
        mv.addObject("message", "삭제되었습니다.");

        return mv;
    }

    /**
     * 게시글 다중 삭제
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
     * FAQ 엑셀 다운로드
     * @param loginVO
     * @param bbsVO
     * @param request
     * @param response
     * @throws Exception
     */
    @RequestMapping(value = "/downloadFAQExcelAjax.do")
    public void downloadFAQExcelAjax(@LoginUser LoginVO loginVO, BbsVO bbsVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            bbsVO.setBbsSe("SMFQ");
            bbsVO.setBbsDtlSe("BBS_FM_DTL_SE");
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
