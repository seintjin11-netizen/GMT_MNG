/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : NoticeController.java
 * Author       : 정수지
 * Created on 2025. 04. 14.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.bbs.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gcp.iot.web.cc.PagingStringUtil;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.ss.bbs.service.BbsService;
import com.gcp.iot.web.ss.bbs.vo.BbsVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import java.util.*;
import javax.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

/**
 * [시스템 관리] 공지사항 컨트롤러 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 04. 14.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ss/nm")
public class NoticeController {

    private final BbsService bbsService;
    private final ServiceManageService serviceManageService;

    /**
     * 공지사항 페이지로 이동한다.
     * @param loginVO
     * @return
     * @throws Exception
     */
    @RequestMapping("/selectNtcnList.do")
    public ModelAndView selectNtcnManageListView(@LoginUser LoginVO loginVO) throws Exception {

        ModelAndView mv = new ModelAndView();
        mv.addObject("userAuthor", loginVO.getAuthorCode());
        mv.setViewName("/ss/nm/selectNoticeListView");

        return mv;
    }

    /**
     * 공지사항 목록을 조회한다.
     * @param loginVO
     * @param bbsVO
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/selectCntNoticeListAjax.do", method = RequestMethod.POST)
    public ModelAndView selectCntQuestionListAjax(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") BbsVO bbsVO, HttpServletRequest request) throws Exception {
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
        bbsVO.setBbsSe("SMNM");
        bbsVO.setLoginUserId(loginVO.getUserId());
        List<BbsVO> reultList = bbsService.selectBbsList(bbsVO);
        int totCnt = bbsService.selectBbsCnt(bbsVO);
        paginationInfo.setTotalRecordCount(totCnt);
        mv.addObject("resultList", reultList);
        mv.addObject("resultCnt", totCnt);
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

        mv.setViewName("jsonView");

        return mv;
    }

    /**
     * 공지사항 등록/수정 페이지 이동한다.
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

        List<EgovMap> srvcList = serviceManageService.selectUserServiceList();
        mv.addObject("result", result);
        mv.addObject("srvcList", srvcList);
        mv.addObject("loginVO", loginVO);
        mv.addObject("now", new Date());
        mv.setViewName("/ss/nm/processNoticeView");

        return mv;
    }

    /**
     * 공지사항 상세 조회한다.
     * @param loginVO
     * @param bbsVO
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping("/selectNoticeDetail.do")
    public ModelAndView selectNoticeDetailView(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") BbsVO bbsVO, HttpServletRequest request) throws Exception {

        ModelAndView mv = new ModelAndView();
        Map<String, Object> result = bbsService.selectBbs(bbsVO);

        mv.addObject("result", result);
        mv.addObject("loginUser",loginVO);
        mv.setViewName("/ss/nm/selectNoticeView");

        return mv;
    }

    /**
     * 공지사항을 수정한다.
     * @param loginVO
     * @param bbsVO
     * @param request
     * @param multipartRequest
     * @return
     * @throws Exception
     */
    @RequestMapping(value ="/updateNoticeManageForm.do" , method = RequestMethod.POST, produces="application/json; charset=UTF-8")
    @ResponseBody
    public ModelAndView updateNoticeManageForm(@LoginUser LoginVO loginVO,@ModelAttribute("noticeManageVO") BbsVO bbsVO, HttpServletRequest request, MultipartHttpServletRequest multipartRequest) throws Exception {

        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        bbsVO.setMdfcnId(loginVO.getUserId());
        bbsService.updateBbs(bbsVO);

        mv.addObject("status", "SUCCESS");
        mv.addObject("message", "공지사항이 수정되었습니다.");
        return mv;
    }

    /**
     * 공지사항을 등록한다.
     * @param bbsVO
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value ="/insertNoticeManageForm.do", method = RequestMethod.POST, produces="application/json; charset=UTF-8")
    @ResponseBody
    public ModelAndView insertNoticeManageForm(@ModelAttribute("noticeManageVO") BbsVO bbsVO, HttpServletRequest request) throws Exception {

        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        // FIXME: 위와 동일
        bbsVO.setBbsSe("SMNM");

        HashMap<String, Object> result = bbsService.insertBbs(bbsVO);

        mv.addObject("status", "SUCCESS");
        mv.addObject("message", "공지사항이 등록되었습니다.");
        return mv;
    }

    /**
     * 공지사항을 삭제한다.
     * @param loginVO
     * @param bbsVO
     * @return
     * @throws Exception
     */
    @RequestMapping("/deleteNoticeManageForm.do")
    public ModelAndView deleteNoticeManageForm(@LoginUser LoginVO loginVO,@RequestBody BbsVO bbsVO) throws Exception {

        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        bbsVO.setMdfcnId(loginVO.getUserId());

        bbsService.deleteBbs(bbsVO);

        mv.addObject("status", "SUCCESS");
        mv.addObject("message", "삭제되었습니다.");
        return mv;
    }

    /**
     * 공지사항 다중 삭제한다.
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
