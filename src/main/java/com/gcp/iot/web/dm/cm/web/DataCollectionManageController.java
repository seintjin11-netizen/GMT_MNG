/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DataCollectionManageController.java
 * Author       : 송백호
 * Created on 2025. 03. 25.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.cm.web;

import com.gcp.iot.web.cc.CommonUtils;
import com.gcp.iot.web.cc.PagingStringUtil;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.dm.cm.service.DataCollectionManageService;
import com.gcp.iot.web.dm.dm.vo.DeviceExcelVO;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.apache.commons.io.FilenameUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * [기기관리]데이터 관리 컨트롤러 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 03. 25.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/dm/cm")
public class DataCollectionManageController {

    /**
     * Logger
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(DataCollectionManageController.class);

    private final DataCollectionManageService dataCollectionManageService;

    private final ServiceManageService serviceManageService;

    /**
     * 데이터 관리 목록 조회 화면
     * @param loginVO
     * @param deviceManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectDataCollectionListView.do")
    public ModelAndView selectDataCollectionListView(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") DeviceManageVO deviceManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        mv.addObject("serviceList", serviceManageService.selectAssignedServiceList(loginVO));

        mv.setViewName("dm/cm/selectDataCollectionListView");
        return mv;
    }

    /**
     * 데이터 관리 기기 목록 조회
     * @param loginVO
     * @param deviceManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectDeviceListAjax.do")
    public ModelAndView selectDeviceListAjax(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") DeviceManageVO deviceManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(deviceManageVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(deviceManageVO.getPageUnit());
        paginationInfo.setPageSize(deviceManageVO.getPageSize());

        deviceManageVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        deviceManageVO.setLastIndex(paginationInfo.getLastRecordIndex());
        deviceManageVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        List<DeviceManageVO> resultList = dataCollectionManageService.selectDeviceList(deviceManageVO, loginVO);
        int totCnt = dataCollectionManageService.selectDeviceListCnt(deviceManageVO, loginVO);
        paginationInfo.setTotalRecordCount(totCnt);

        mv.addObject("resultList", resultList);
        mv.addObject("resultCnt", totCnt);
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));
        mv.setViewName("jsonView");

        return mv;
    }

    /**
     * 데이터 관리 상세 조회 화면
     * @param loginVO
     * @param deviceManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectDataCollectionView.do")
    public ModelAndView selectDataCollectionView(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") DeviceManageVO deviceManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        DeviceManageVO resultVO = dataCollectionManageService.selectDevice(deviceManageVO, loginVO);
        if (CommonUtils.isEmpty(resultVO)) {
            mv.setViewName("redirect:/dm/cm/selectDataCollectionListView.do");
        } else {
            mv.addObject("result", resultVO);
            mv.setViewName("dm/cm/selectDataCollectionView");
        }

        return mv;
    }

    /**
     * 필터된 데이터 목록 조회 AJAX
     * @param loginVO
     * @param dataModelManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectFilterDataCollectionListAjax.do")
    public ModelAndView selectFilterDataCollectionListAjax(@LoginUser LoginVO loginVO, DataModelManageVO dataModelManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        List<EgovMap> resultList = new ArrayList<EgovMap>();
        int totCnt = 0;
        List<String> columnList = new ArrayList<String>();

        try {
            resultList = dataCollectionManageService.selectFilterDataCollectionList(dataModelManageVO, loginVO);
            totCnt = (resultList.isEmpty() ? 0 : resultList.size());
            columnList = dataCollectionManageService.getFilterDataColumnList(resultList);
        } catch (EyesBoxException e) {
            LOGGER.info("ERROR = {}", e.getMessage());
            mv.addObject("status", "FAIL");
            mv.addObject("message", e.getMessage());
        } catch (Exception e) {
            LOGGER.info("ERROR = {}", e.getMessage());
            mv.addObject("status", "FAIL");
            mv.addObject("message", e.getMessage());
        }

        mv.addObject("resultList", resultList);
        mv.addObject("resultCnt", totCnt);
        mv.addObject("columnList", columnList);

        return mv;
    }

    /**
     * 원문 데이터 목록 조회 AJAX
     * @param loginVO
     * @param dataModelManageVO
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectOriginDataCollectionListAjax.do")
    public ModelAndView selectOriginDataCollectionListAjax(@LoginUser LoginVO loginVO, DataModelManageVO dataModelManageVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        List<EgovMap> resultList = new ArrayList<EgovMap>();
        int totCnt = 0;

        try {
            resultList = dataCollectionManageService.selectOriginDataCollectionList(dataModelManageVO, loginVO);
            totCnt = (resultList.isEmpty() ? 0 : resultList.size());
        } catch (EyesBoxException e) {
            LOGGER.info("ERROR = {}", e.getMessage());
            mv.addObject("status", "FAIL");
            mv.addObject("message", e.getMessage());
        } catch (Exception e) {
            LOGGER.info("ERROR = {}", e.getMessage());
            mv.addObject("status", "FAIL");
            mv.addObject("message", e.getMessage());
        }

        mv.addObject("resultList", resultList);
        mv.addObject("resultCnt", totCnt);

        return mv;
    }

    /**
     * 데이터 엑셀 파일 검증 AJAX
     * @param loginVO
     * @param file
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/validBulkDataCollectionAjax.do")
    public ModelAndView validBulkDataCollectionAjax(@LoginUser LoginVO loginVO, @RequestPart("file") MultipartFile file) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        String extension = FilenameUtils.getExtension(file.getOriginalFilename());
        if (!extension.equals("xlsx") && !extension.equals("xls")) {
            throw new EyesBoxException(ErrorCode.FILE_EXTENSION_INVALID);
        }

        Workbook wb;
        if (extension.equals("xlsx")) {
            wb = new XSSFWorkbook(file.getInputStream());
        } else {
            wb = new HSSFWorkbook(file.getInputStream());
        }

        DeviceExcelVO result = dataCollectionManageService.validBulkDataCollection(loginVO, wb);
        wb.close();
        if (result.getStatus().equals("FAIL")) {
            mv.addObject("status", "FAIL");
            mv.addObject("result", result);
        } else {
            mv.addObject("status", "SUCCESS");
        }

        return mv;
    }

    /**
     * 데이터 엑셀 파일 일괄 등록 AJAX
     * @param loginVO
     * @param file
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/createBulkDataCollectionAjax.do")
    public ModelAndView createBulkDataCollectionAjax(@LoginUser LoginVO loginVO, @RequestPart("file") MultipartFile file) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("jsonView");

        String extension = FilenameUtils.getExtension(file.getOriginalFilename());
        if (!extension.equals("xlsx") && !extension.equals("xls")) {
            throw new EyesBoxException(ErrorCode.FILE_EXTENSION_INVALID);
        }

        Workbook wb;
        if (extension.equals("xlsx")) {
            wb = new XSSFWorkbook(file.getInputStream());
        } else {
            wb = new HSSFWorkbook(file.getInputStream());
        }

        try {
            dataCollectionManageService.createBulkDataCollection(loginVO, wb);
            mv.addObject("status", "SUCCESS");
            mv.addObject("message", "데이터 저장에 성공했습니다.");
        } catch (EyesBoxException e) {
//            e.printStackTrace();
            mv.addObject("status", "FAIL");
            mv.addObject("message", ErrorCode.CREATE_DATA_COLLECTION_FAIL.getMessage());
        } catch (Exception e) {
//            e.printStackTrace();
            mv.addObject("status", "FAIL");
            mv.addObject("message", ErrorCode.CREATE_DATA_COLLECTION_FAIL.getMessage());
        }
        wb.close();

        return mv;
    }

    /**
     * 기기 목록 엑셀 다운로드 AJAX
     * @param loginVO
     * @param deviceManageVO
     * @param request
     * @param response
     * @exception Exception
     */
    @RequestMapping(value = "/downloadDeviceListExcelAjax.do")
    public void downloadDeviceListExcelAjax(@LoginUser LoginVO loginVO, DeviceManageVO deviceManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            dataCollectionManageService.downloadDeviceListExcel(loginVO, deviceManageVO, request, response);
        } catch (Exception e) {
            LOGGER.error("기기 목록 엑셀 다운로드 처리 중 오류 발생: ", e);
            response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }

    /**
     * 원문 데이터 목록 엑셀 다운로드 AJAX
     * @param loginVO
     * @param originDataInfo
     * @param request
     * @param response
     * @exception Exception
     */
    @RequestMapping(value = "/downloadOriginDataCollectionListExcelAjax.do")
    public void downloadOriginDataCollectionListExcelAjax(@LoginUser LoginVO loginVO, @RequestBody EgovMap originDataInfo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            LOGGER.debug("originDataList = {}", originDataInfo);
            dataCollectionManageService.downloadOriginDataCollectionListExcel(loginVO, originDataInfo, request, response);
        } catch (EyesBoxException e) {
            LOGGER.error("원문 데이터 목록 엑셀 다운로드 처리 중 EyesBoxException 오류 발생: ", e);
            response.setStatus((int) e.getErrorCode().getCode());
            response.getWriter().write(e.getErrorCode().getMessage());
        } catch (Exception e) {
            LOGGER.error("원문 데이터 목록 엑셀 다운로드 처리 중 오류 발생: ", e);
            response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }

    /**
     * 필터 데이터 목록 엑셀 다운로드 AJAX
     * @param loginVO
     * @param filterDataInfo
     * @param request
     * @param response
     * @exception Exception
     */
    @RequestMapping(value = "/downloadFilterDataCollectionListExcelAjax.do")
    public void downloadFilterDataCollectionListExcelAjax(@LoginUser LoginVO loginVO, @RequestBody EgovMap filterDataInfo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            LOGGER.debug("filterDataInfo = {}", filterDataInfo);
            dataCollectionManageService.downloadFilterDataCollectionListExcel(loginVO, filterDataInfo, request, response);
        } catch (EyesBoxException e) {
            LOGGER.error("필터 데이터 목록 엑셀 다운로드 처리 중 EyesBoxException 오류 발생: ", e);
            response.setStatus((int) e.getErrorCode().getCode());
            response.getWriter().write(e.getErrorCode().getMessage());
        } catch (Exception e) {
            LOGGER.error("필터 데이터 목록 엑셀 다운로드 처리 중 오류 발생: ", e);
            response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
            response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
        }
    }
}
