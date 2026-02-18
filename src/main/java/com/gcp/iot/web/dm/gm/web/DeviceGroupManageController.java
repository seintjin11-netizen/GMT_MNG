/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceGroupManageController.java
 * Author       : 송백호
 * Created on 2025. 03. 19.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.gm.web;

import com.gcp.iot.web.cc.CommonUtils;
import com.gcp.iot.web.cc.PagingStringUtil;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.gm.service.DeviceGroupManageService;
import com.gcp.iot.web.dm.gm.vo.DeviceGroupManageVO;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * [기기관리]기기 그룹 관리 컨트롤러 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 03. 19.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/dm/gm")
public class DeviceGroupManageController {

    /**
     * Logger
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(DeviceGroupManageController.class);

    private final DeviceGroupManageService deviceGroupManageService;

    private final ServiceManageService serviceManageService;

    /**
     * 기기 그룹 관리 목록 조회 화면
     * @param loginVO
     * @param deviceGroupManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectDeviceGroupListView.do")
    public ModelAndView selectDeviceGroupListView(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") DeviceGroupManageVO deviceGroupManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        mv.addObject("serviceList", serviceManageService.selectAssignedServiceList(loginVO));
        mv.setViewName("dm/gm/selectDeviceGroupListView");
        return mv;
    }

    /**
     * 기기 그룹 관리 목록 조회 AJAX
     * @param loginVO
     * @param deviceGroupManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectDeviceGroupListAjax.do")
    public ModelAndView selectDeviceGroupListAjax(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") DeviceGroupManageVO deviceGroupManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(deviceGroupManageVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(deviceGroupManageVO.getPageUnit());
        paginationInfo.setPageSize(deviceGroupManageVO.getPageSize());

        deviceGroupManageVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        deviceGroupManageVO.setLastIndex(paginationInfo.getLastRecordIndex());
        deviceGroupManageVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        List<DeviceGroupManageVO> resultList = deviceGroupManageService.selectDeviceGroupList(deviceGroupManageVO, loginVO);
        int totCnt = deviceGroupManageService.selectDeviceGroupListCnt(deviceGroupManageVO, loginVO);
        paginationInfo.setTotalRecordCount(totCnt);

        mv.addObject("resultList", resultList);
        mv.addObject("resultCnt", totCnt);
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnGrpPaging"));

        return mv;
    }

    /**
     * 기기 그룹 내 기기 목록 조회 AJAX
     * @param loginVO
     * @param deviceGroupManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectGroupDeviceListAjax.do")
    public ModelAndView selectGroupDeviceListAjax(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") DeviceGroupManageVO deviceGroupManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(deviceGroupManageVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(deviceGroupManageVO.getPageUnit());
        paginationInfo.setPageSize(deviceGroupManageVO.getPageSize());

        deviceGroupManageVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        deviceGroupManageVO.setLastIndex(paginationInfo.getLastRecordIndex());
        deviceGroupManageVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        List<DeviceManageVO> resultList = deviceGroupManageService.selectGroupDeviceList(deviceGroupManageVO, loginVO);
        int totCnt = deviceGroupManageService.selectGroupDeviceListCnt(deviceGroupManageVO, loginVO);
        paginationInfo.setTotalRecordCount(totCnt);

        mv.addObject("resultList", resultList);
        mv.addObject("resultCnt", totCnt);
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnDvcPaging"));

        return mv;
    }

    /**
     * 기기 그룹 상세 조회 AJAX
     * @param loginVO
     * @param deviceGroupManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectDeviceGroupAjax.do")
    public ModelAndView selectDeviceGroupAjax(@LoginUser LoginVO loginVO, @RequestBody DeviceGroupManageVO deviceGroupManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        DeviceGroupManageVO resultVO = deviceGroupManageService.selectDeviceGroup(deviceGroupManageVO, loginVO);
        if (CommonUtils.isEmpty(resultVO)) {
            mv.addObject("status", "FAIL");
            mv.addObject("message", ErrorCode.DEVICE_GROUP_NOT_FOUND.getMessage());
        } else {
            mv.addObject("status", "SUCCESS");
            mv.addObject("result", resultVO);
        }

        return mv;
    }

    /**
     * 기기 그룹 이름 중복 체크 AJAX
     * @param checkDuplicateMap
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/checkDuplicateAjax.do")
    public ModelAndView checkDuplicateAjax(@RequestBody Map<String, String> checkDuplicateMap, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        int result = deviceGroupManageService.checkDuplicateDvcGroupNm(checkDuplicateMap);
        if (result > 0) {
            mv.addObject("status", "DUPLICATE");
        } else {
            mv.addObject("status", "SUCCESS");
        }

        return mv;
    }

    /**
     * 기기 그룹 등록/수정 AJAX
     * @param loginVO
     * @param deviceGroupManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/processDeviceGroupAjax.do")
    public ModelAndView processDeviceGroupAjax(@LoginUser LoginVO loginVO, DeviceGroupManageVO deviceGroupManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        int result = deviceGroupManageService.processDeviceGroup(deviceGroupManageVO, loginVO);
        if (result > 0) {
            mv.addObject("status", "SUCCESS");
            mv.addObject("deviceGroupManageVO", deviceGroupManageVO);
        } else {
            mv.addObject("status", "FAIL");
            mv.addObject("message", ErrorCode.PROCESS_DEVICE_GROUP_FAIL.getMessage());
            mv.addObject("deviceGroupManageVO", deviceGroupManageVO);
        }

        return mv;
    }

    /**
     * 기기 그룹 리스트 삭제 AJAX
     * @param loginVO
     * @param deleteDeviceGroupVOList
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "deleteDeviceGroupListAjax.do")
    public ModelAndView deleteDeviceGroupListAjax(@LoginUser LoginVO loginVO, @RequestBody List<DeviceGroupManageVO> deleteDeviceGroupVOList, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        try {
            int result = deviceGroupManageService.deleteDeviceGroupList(deleteDeviceGroupVOList, loginVO);
            if (result > 0) {
                mv.addObject("status", "SUCCESS");
            } else {
                mv.addObject("status", "FAIL");
                mv.addObject("message", ErrorCode.DELETE_DEVICE_GROUP_FAIL);
            }
        } catch (EyesBoxException e) {
            LOGGER.info("ERROR = {}", e.getMessage());
            mv.addObject("status", "FAIL");
            mv.addObject("message", e.getMessage());
        } catch (Exception e) {
            LOGGER.info("ERROR = {}", e.getMessage());
            mv.addObject("status", "FAIL");
            mv.addObject("message", ErrorCode.DELETE_DEVICE_GROUP_FAIL);
        }

        return mv;
    }

    @RequestMapping(value = "/downloadDeviceGroupExcelAjax.do")
    public void downloadDeviceGroupExcelAjax (@LoginUser LoginVO loginVO, DeviceGroupManageVO deviceGroupManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try{
            deviceGroupManageService.downloadDeviceGroupExcelAjax(loginVO, deviceGroupManageVO, request, response);
        }catch (Exception e){
            LOGGER.error("보고서 목록 엑셀 다운로드 처리 중 오류 발생: ", e);
            response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }
}
