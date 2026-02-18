/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FirmwereManageController.java
 * Author       : 정수지
 * Created on 2025. 03. 24.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.fm.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gcp.iot.web.cc.PagingStringUtil;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.dm.fm.service.FirmwareManageService;
import com.gcp.iot.web.dm.fm.vo.FirmwareManageVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareRsltVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareJobVO;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.sm.sm.web.ServiceManageController;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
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

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping("/dm/fm")
public class FirmwareManageController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ServiceManageController.class);
    private final FirmwareManageService firmwareManageService;
    private final ServiceManageService serviceManageService;

    /**
     * 펌웨어 관리 목록 조회 화면
     * @param loginVO
     * @param firmwareManageVO
     * @return ModelAndView
     * @throws Exception
     */
    @RequestMapping(value = "/selectFirmwereListView.do")
    public ModelAndView selectFirmwereListView(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") FirmwareManageVO firmwareManageVO) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.addObject("serviceList", serviceManageService.selectAssignedServiceList(loginVO));
        mv.addObject("userAuthor", loginVO.getAuthorCode());
        mv.setViewName("dm/fm/selectFirmwareListView");
        return mv;
    }
    /**
     * 펌웨어 관리 목록 조회
     * @param loginVO
     * @param firmwareManageVO
     * @param request
     * @return ModelAndView
     * @throws Exception
     */
    @RequestMapping(value = "/selectFirmwereListAjax.do")
    public ModelAndView selectFirmwereListAjax(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") FirmwareManageVO firmwareManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(firmwareManageVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(firmwareManageVO.getPageUnit());
        paginationInfo.setPageSize(firmwareManageVO.getPageSize());

        firmwareManageVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        firmwareManageVO.setLastIndex(paginationInfo.getLastRecordIndex());
        firmwareManageVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        firmwareManageVO.setLoginUserId(loginVO.getUserId());
        List<FirmwareManageVO> resultList =firmwareManageService.selectFrameworList(firmwareManageVO);
        int totCnt = firmwareManageService.selectFrameworListCnt(firmwareManageVO);

        paginationInfo.setTotalRecordCount(totCnt);

        mv.addObject("resultList", resultList);
        mv.addObject("resultCnt", totCnt);

        mv.addObject("paginationInfo", paginationInfo);
        //mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

        mv.setViewName("jsonView");
        return mv;
    }

    /**
     * 펌웨어 관리 상세 조회 화면
     * @param loginVO
     * @param firmwareManageVO
     * @return ModelAndView
     * @throws Exception
     */
    @RequestMapping(value = "/selectFirmwereDetailView.do")
    public ModelAndView selectFirmwereDetailAjaxView(@LoginUser LoginVO loginVO,@ModelAttribute("searchVO") FirmwareManageVO firmwareManageVO) throws Exception {
        ModelAndView mv = new ModelAndView();
        List<FirmwareManageVO> frmwVerList = firmwareManageService.selectFrmwVerList(firmwareManageVO);
        FirmwareManageVO result = firmwareManageService.selectFrmwDetail(firmwareManageVO);

        mv.addObject("result", result);
        mv.addObject("frmwVerList", frmwVerList);
        mv.setViewName("dm/fm/selectFirmwareView");
        return mv;
    }

    /**
     * 펌웨어 작업 결과 목록 조회
     * @param firmwareRsltVO
     * @param request
     * @return ModelAndView
     * @throws Exception
     */
    @RequestMapping(value = "/selectJobRsltList.do",method = RequestMethod.POST)
    public ModelAndView selectJobRsltList(@ModelAttribute("searchVO") FirmwareRsltVO firmwareRsltVO, HttpServletRequest request) throws Exception{
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(firmwareRsltVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(firmwareRsltVO.getPageUnit());
        paginationInfo.setPageSize(firmwareRsltVO.getPageSize());

        firmwareRsltVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        firmwareRsltVO.setLastIndex(paginationInfo.getLastRecordIndex());
        firmwareRsltVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        int totCnt = firmwareManageService.selectJobRsltListCnt(firmwareRsltVO);

        mv.addObject("resultList", firmwareManageService.selectJobRsltList(firmwareRsltVO));
        mv.addObject("resultCnt", totCnt);
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

        return mv;
    }

    /**
     * 펌웨어 사용여부 수정
     * @param loginVO
     * @param firmwareManageVO
     * @return ModelAndView
     * @throws Exception
     */
    @RequestMapping(value = "/updateFrmwYn.do")
    public ModelAndView updateFrmwYn(@LoginUser LoginVO loginVO,@ModelAttribute("searchVO") FirmwareManageVO firmwareManageVO) throws Exception {
        ModelAndView mv = new ModelAndView();
        firmwareManageVO.setLoginUserId(loginVO.getUserId());
        try {
            firmwareManageService.updateFrmwYn(firmwareManageVO);
            mv.addObject("status", "SUCCESS");

        } catch (Exception e) {
            mv.addObject("status", "FAIL");

        }
        mv.setViewName("jsonView");
        return mv;
    }

    /**
     * 펌웨어 업드레이드 화면
     * @param loginVO
     * @param firmwareManageVO
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/upGradView.do")
    public ModelAndView upGradView(@LoginUser LoginVO loginVO,@ModelAttribute("searchVO") FirmwareManageVO firmwareManageVO) throws Exception {
        ModelAndView mv = new ModelAndView();
        FirmwareManageVO result = firmwareManageService.selectFrmwDetail(firmwareManageVO);

        mv.addObject("result", result);
        mv.setViewName("dm/fm/processFirmwareView");
        return mv;
    }

    /**
     * 펌웨어 업그레이드 대상 기기 목록 조회
     * @param firmwareManageVO
     * @param request
     * @return ModelAndView
     * @throws Exception
     */
    @RequestMapping(value = "/selectUpgradeDvcList.do",method = RequestMethod.POST)
    public ModelAndView selectUpgradeDvcList (@ModelAttribute("searchVO") FirmwareManageVO firmwareManageVO, HttpServletRequest request) throws Exception{
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(firmwareManageVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(firmwareManageVO.getPageUnit());
        paginationInfo.setPageSize(firmwareManageVO.getPageSize());

        firmwareManageVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        firmwareManageVO.setLastIndex(paginationInfo.getLastRecordIndex());
        firmwareManageVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        int totCnt = firmwareManageService.selectUpgradeDvcListCnt(firmwareManageVO);

        paginationInfo.setTotalRecordCount(totCnt);

        mv.addObject("resultList", firmwareManageService.selectUpgradeDvcList(firmwareManageVO));
        mv.addObject("resultCnt", totCnt);
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

        return mv;
    }

    /**
     * 펌웨어 업그레이드 작업 등록
     * @param loginVO
     * @param firmwreJobVO
     * @return ModelAndView
     * @throws Exception
     */
    @RequestMapping(value = "/upGradFrmwJob.do")
    public ModelAndView upGradFrmwJob(@LoginUser LoginVO loginVO,@RequestBody FirmwareJobVO firmwreJobVO) throws Exception {
        ModelAndView mv = new ModelAndView();
        firmwreJobVO.setRegId(loginVO.getUserId());
        try {
            firmwareManageService.insertupGradFrmwJob(firmwreJobVO);
            mv.addObject("status", "success");

        } catch (Exception e) {
            mv.addObject("status", "fail");
            LOGGER.error("error: {}", e.getMessage());
        }
        mv.setViewName("jsonView");
        return mv;
    }

    /**
     * 펌웨어 이름 목록 조회
     * @param firmwareManageVO
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/selectFrmwNmList.do")
    public ModelAndView selectFrmwNmList(@ModelAttribute("searchVO") FirmwareManageVO firmwareManageVO) throws Exception {
        ModelAndView mv = new ModelAndView();
        List<FirmwareManageVO> resultList = firmwareManageService.selectFrmwNmList(firmwareManageVO);
        mv.addObject("frmwNmList", resultList);

        mv.setViewName("jsonView");
        return mv;
    }

    /**
     * 펌웨어 max 버전울 조회한다.
     * @param firmwareManageVO
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/selectFrmwMaxVerAjax.do")
    public ModelAndView selectFrmwMaxVerAjax(@ModelAttribute("searchVO") FirmwareManageVO firmwareManageVO) throws Exception {
        ModelAndView mv = new ModelAndView();
        FirmwareManageVO result = firmwareManageService.selectFrmwMaxVerAjax(firmwareManageVO);
        mv.addObject("result", result);

        mv.setViewName("jsonView");
        return mv;
    }

    /**
     * 펌웨어 이름 중복 체크
     * @param firmwareManageVO
     * @return int
     * @throws Exception
     */
    @ResponseBody
    @RequestMapping(value = "/frmwNmDuplicate.do")
    public int frmwNmDuplicate(@ModelAttribute("searchVO") FirmwareManageVO firmwareManageVO) throws Exception {

        return firmwareManageService.selectFrmwNmDuplicate(firmwareManageVO);
    }

    /**
     * 펌웨어 정보를 등록한다.
     * @param flag
     * @param loginVO
     * @param firmwareManageVO
     * @param request
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/insertFrmwere.do")
    public ModelAndView insertFrmwere(@RequestParam("flag") String flag, @LoginUser LoginVO loginVO, @ModelAttribute("searchVO") FirmwareManageVO firmwareManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");
        firmwareManageVO.setRegId(loginVO.getUserId());
        HashMap<String, Object> result = firmwareManageService.insertFrmwInfo(firmwareManageVO, request,flag);

        mv.addObject("status", "SUCCESS");
        mv.addObject("message", "등록이 완료되었습니다.");
        return mv;
    }

    /**
     * 펌웨어 업그레이드 작업 수정
     * @param loginVO
     * @param firmwreJobVO
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/updateUpGradFrmwJob.do")
    public ModelAndView updateUpGradFrmwJob(@LoginUser LoginVO loginVO,@RequestBody FirmwareJobVO firmwreJobVO) throws Exception {
        ModelAndView mv = new ModelAndView();
        firmwreJobVO.setRegId(loginVO.getUserId());
        try {
            firmwareManageService.updateUpGradFrmwJob(firmwreJobVO);
            mv.addObject("status", "success");

        } catch (Exception e) {
            mv.addObject("status", "fail");

        }
        mv.setViewName("jsonView");
        return mv;
    }

    /**
     * 펌웨어 관리 단일 삭제
     * @param loginVO
     * @param firmwareManageVO
     * @return ModelAndView
     * @throws Exception
     */
    @RequestMapping(value = "/deleteFrmw.do" , method = RequestMethod.POST)
    public ModelAndView deleteFrmw(@LoginUser LoginVO loginVO,@RequestBody FirmwareManageVO firmwareManageVO) throws Exception {

        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        firmwareManageVO.setMdfcnId(loginVO.getUserId());
        firmwareManageService.deleteFrmw(firmwareManageVO);

        mv.addObject("status", "SUCCESS");
        mv.addObject("message", "삭제되었습니다.");
        return mv;
    }

    /**
     * 펌웨어 관리 다중 삭제
     * @param deleteFrmwArr
     * @return ModelAndView
     * @throws Exception
     */
    @RequestMapping(value = "/deleteFrmwListAjax.do")
    public ModelAndView deleteFrmwListAjax(@RequestBody String deleteFrmwArr) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        JSONParser jp = new JSONParser();

        JSONArray ja = (JSONArray) jp.parse(deleteFrmwArr);
        List<Map<String, Object>> deletebbsList = getListMapFromJsonArray(ja);


        int result = firmwareManageService.deleteFrmwList(deletebbsList);
        if (result > 0) {
            mv.addObject("status", "SUCCESS");
        } else {
            mv.addObject("status", "FAIL");
            mv.addObject("message", ErrorCode.DELETE_SERVICE_FAIL.getMessage());
        }
        return mv;
    }

    /**
     * 펌웨어관리 엑셀다운로드
     * @param loginVO
     * @param firmwareManageVO
     * @param request
     * @param response
     * @throws Exception
     */
    @RequestMapping(value = "/downloadFrmwExcelAjax.do")
    public void downloadFAQExcelAjax(@LoginUser LoginVO loginVO, FirmwareManageVO firmwareManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {

            firmwareManageService.downloadFrmwExcel(loginVO, firmwareManageVO, request, response);
        } catch (Exception e) {
            LOGGER.error("펌웨어관리 엑셀 다운로드 처리 중 오류 발생: ", e);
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
