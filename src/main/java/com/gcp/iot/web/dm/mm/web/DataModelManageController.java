/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DataModelManageController
 * Author       : 윤재영
 * Created on   : 2025-03-07
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.mm.web;

import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.ss.cm.service.CmmnCodeService;
import com.gcp.iot.web.ss.cm.vo.CmmnCodeVO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.dm.mm.service.DataModelManageService;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Comparator;
import java.util.List;

/**
 * [데이터모델관리] 데이터 모델 관리 컨트롤러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-07</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/dm/mm")
public class DataModelManageController {

	private final DataModelManageService dataModelManageService;

	private final ServiceManageService serviceManageService;

	private final CmmnCodeService cmmnCodeService;


	/**
	 * 기기 아이디로 기기 데이터 모델 목록을 조회한다.
	 * @param loginVO
	 * @param dataModelManageVO
	 * @return
	 * @throws Exception
	 */
	@RequestMapping("/selectDvcDataModelListAjax.do")
	public ModelAndView selectDvcDataModelListAjax(@LoginUser LoginVO loginVO,
			@RequestBody DataModelManageVO dataModelManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		mv.addObject("resultList", dataModelManageService.selectDvcDataModelList(dataModelManageVO));

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 데이터 모델 목록 화면으로 이동
	 * @param dataModelManageVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/selectDataModelList.do")
	public ModelAndView selectDataModelListView(@ModelAttribute("searchVO") DataModelManageVO dataModelManageVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();
		String groupCd = "DATA_FRMT_SE_CD";
		List<CmmnCodeVO> cmmnCodeVOList = cmmnCodeService.selectCmmnCodeList(groupCd);
		cmmnCodeVOList.sort(Comparator.comparingInt(code -> {
			switch (code.getComCd()) {
				case "STRING": return 1;
				case "INTEGER": return 2;
				case "FLOAT": return 3;
				case "BOOLEAN": return 4;
				default: return Integer.MAX_VALUE;
			}
		}));
		mv.addObject("cmmnCodeList", cmmnCodeVOList);
		mv.addObject("serviceList", serviceManageService.selectServiceDataModelList());
		mv.setViewName("dm/mm/selectDataModelList");
		return mv;
	}


	@RequestMapping("/downloadDataModelListExcelAjax.do")
	public void downloadDeviceListExcelAjax(@LoginUser LoginVO loginVO, DeviceManageVO deviceManageVO,
											HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			dataModelManageService.downloadDataModelListExcel(loginVO, request, response);
		} catch (Exception e) {
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
		}
	}



	/**
	 * 데이터 모델을 조회 한다.
	 * @param loginVO
	 * @param
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/selectDataModelListAjax.do")
	public ModelAndView selectDataModelListAjax(@LoginUser LoginVO loginVO,@ModelAttribute("searchVO") DataModelManageVO dataModelManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");
		mv.addObject("dataModelList", dataModelManageService.selectDataModelList(dataModelManageVO));

		return mv;
	}

	/**
	 * 데이터 모델을 등록/수정 한다.
	 * @param loginVO
	 * @param dataModelManageVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/processDataModelAjax.do")
	@ResponseBody
	public ModelAndView processDataModelAjax(@LoginUser LoginVO loginVO, @RequestBody DataModelManageVO dataModelManageVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");
		dataModelManageService.processDataModelAndFieldList(dataModelManageVO);
		mv.addObject("status", "SUCCESS");
		return mv;
	}

	/**
	 * 데이터 모델을 삭제 한다.
	 * @param loginVO
	 * @param dataModelManageVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/deleteDataMdlListAjax.do")
	@ResponseBody
	public ModelAndView deleteDataMdlListAjax(@LoginUser LoginVO loginVO, @RequestBody DataModelManageVO dataModelManageVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");
		dataModelManageService.deleteDataModelListById(dataModelManageVO);
		mv.addObject("status", "SUCCESS");
		return mv;
	}

	/**
	 * 데이터 모델 필드를 등록 수정 삭제 한다.
	 * @param loginVO
	 * @param dataModelManageVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/processDataModelFldAjax.do")
	@ResponseBody
	public ModelAndView processDataModelFldAjax(@LoginUser LoginVO loginVO, @RequestBody DataModelManageVO dataModelManageVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");
		dataModelManageService.processDataModelFldAjax(dataModelManageVO);
		mv.addObject("status", "SUCCESS");
		return mv;
	}
}
