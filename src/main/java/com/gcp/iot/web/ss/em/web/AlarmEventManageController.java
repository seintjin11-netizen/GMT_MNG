/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : AlarmEventManageController
 * Author       : 윤재영
 * Created on   : 2025-03-25
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.em.web;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.gcp.iot.web.cc.DayOfWeekEnum;
import com.gcp.iot.web.cc.StringUtil;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.bp.vo.NtcnInfoVO;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.ss.cm.service.CmmnCodeService;
import com.gcp.iot.web.ss.em.service.AlarmEventManageService;
import com.gcp.iot.web.ss.em.vo.AlarmEventManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [알람(이벤트) 관리] 알람(이벤트) 관리 컨트롤러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-25</li>
 */
@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/ss/em")
public class AlarmEventManageController {

	private final AlarmEventManageService alarmEventManageService;
	private final ServiceManageService serviceManageService;
	private final CmmnCodeService cmmnCodeService;

	/**
	 * 알람(이벤트) 관리 페이지로 이동한다.
	 * @return 알람(이벤트) 관리 페이지 jsp
	 */
	@RequestMapping("/selectAlarmEventListView.do")
	public ModelAndView selectAlarmEventListView() {
		ModelAndView mv = new ModelAndView();

		mv.setViewName("ss/em/selectAlarmEventListView");
		return mv;
	}

	/**
	 * 알람(이벤트) 목록을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 목록
	 */
	@RequestMapping("/selectAlarmEventListAjax.do")
	public ModelAndView selectAlarmEventListAjax(@LoginUser LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) {
		ModelAndView mv = new ModelAndView();

		List<AlarmEventManageVO> resultList = alarmEventManageService.selectAlarmEventList(loginVO, alarmEventManageVO);
		mv.addObject("resultList", resultList);
		mv.addObject("resultCnt", resultList.size());

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 알람(이벤트) 조회 페이지로 이동한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 조회 페이지 jsp
	 */
	@RequestMapping("/selectAlarmEventView.do")
	public ModelAndView selectAlarmEventView(@LoginUser LoginVO loginVO, @ModelAttribute AlarmEventManageVO alarmEventManageVO) {
		ModelAndView mv = new ModelAndView();

		mv.addObject("result", alarmEventManageService.selectAlarmEvent(loginVO, alarmEventManageVO));

		mv.setViewName("ss/em/selectAlarmEventView");

		return mv;
	}

	/**
	 * 알람(이벤트)를 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트)
	 */
	@RequestMapping("/selectAlarmEventAjax.do")
	public ModelAndView selectAlarmEventAjax(@LoginUser LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) {
		ModelAndView mv = new ModelAndView();

		mv.addObject("result", alarmEventManageService.selectAlarmEvent(loginVO,alarmEventManageVO));

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 알람(이벤트) 등록/수정 페이지로 이동한다.
	 * @return 알람(이벤트) 등록/수정 페이지 jsp
	 */
	@RequestMapping("/processAlarmEventView.do")
	public ModelAndView processAlarmEventView(@LoginUser LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		AlarmEventManageVO resultVO = null;
		if (!StringUtil.isEmpty(alarmEventManageVO.getSrvcNtcnId())) {
			resultVO = alarmEventManageService.selectAlarmEvent(loginVO, alarmEventManageVO);
		}
		mv.addObject("result", resultVO);
		mv.addObject("serviceList", serviceManageService.selectAssignedServiceList(loginVO));
		mv.addObject("dowList", cmmnCodeService.selectCmmnCodeList(DayOfWeekEnum.DAY_OF_WEEK_CD.getName()));
		mv.addObject("rangeScopeList", cmmnCodeService.selectCmmnCodeList("RANGE_SCOPE_SE_CD"));
		mv.addObject("condOpList", cmmnCodeService.selectCmmnCodeList("COND_OP_SE_CD"));
		mv.addObject("rcptnList", cmmnCodeService.selectCmmnCodeList("RCPTN_SE_CD"));

		mv.setViewName("ss/em/processAlarmEventView");
		return mv;
	}

	/**
	 * 알람(이벤트)을 등록한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return status with message
	 */
	@RequestMapping("/createAlarmEventAjax.do")
	public ModelAndView createAlarmEventAjax(@LoginUser LoginVO loginVO, @RequestBody @Valid AlarmEventManageVO alarmEventManageVO) {
		ModelAndView mv = new ModelAndView();

		alarmEventManageService.createAlarmEvent(loginVO, alarmEventManageVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "알람(이벤트)가 등록되었습니다.");

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 알람(이벤트)를 수정한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return status with message
	 */
	@RequestMapping("/updateAlarmEventAjax.do")
	public ModelAndView updateAlarmEventAjax(@LoginUser LoginVO loginVO, @RequestBody @Valid AlarmEventManageVO alarmEventManageVO) {
		ModelAndView mv = new ModelAndView();

		alarmEventManageService.updateAlarmEvent(loginVO, alarmEventManageVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "알람(이벤트)가 수정되었습니다.");

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 단일 알람(이벤트)을 삭제한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return status with message
	 */
	@RequestMapping("/deleteAlarmEventAjax.do")
	public ModelAndView deleteAlarmEventAjax(@LoginUser LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) {
		ModelAndView mv = new ModelAndView();

		alarmEventManageService.deleteAlarmEvent(loginVO, alarmEventManageVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "알람(이벤트)이 삭제되었습니다.");

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 알람(이벤트) 목록을 삭제한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVOList 알람(이벤트) 목록
	 * @return status with message
	 */
	@RequestMapping("/deleteAlarmEventListAjax.do")
	public ModelAndView deleteAlarmEventListAjax(@LoginUser LoginVO loginVO, @RequestBody List<AlarmEventManageVO> alarmEventManageVOList) {
		ModelAndView mv = new ModelAndView();

		alarmEventManageService.deleteAlarmEventList(loginVO, alarmEventManageVOList);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "선택한 알람(이벤트)이 삭제되었습니다.");

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 알람(이벤트) 발생 이력 목록을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 발생 이력 목록
	 */
	@RequestMapping("/selectAlarmEventHistoryListAjax.do")
	public ModelAndView selectAlarmEventHistoryListAjax(@LoginUser LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) {
		ModelAndView mv = new ModelAndView();

		List<NtcnInfoVO> resultList = alarmEventManageService.selectAlarmEventHistoryList(loginVO, alarmEventManageVO);
		mv.addObject("resultList", resultList);
		mv.addObject("resultCnt", resultList.size());

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 최근 발생한 알람(이벤트) 이력 5개를 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 발생 이력 목록
	 */
	@RequestMapping("/selectTop5AlarmEventHistoryListAjax.do")
	public ModelAndView selectTop5AlarmEventHistoryListAjax(@LoginUser LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) {
		ModelAndView mv = new ModelAndView();

		List<NtcnInfoVO> resultList = alarmEventManageService.selectTop5RecentAlarmEventHistoryList(loginVO, alarmEventManageVO);
		mv.addObject("resultList", resultList);

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 알람(이벤트) 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @param request request
	 * @param response response
	 * @throws Exception exception
	 */
	@RequestMapping("/downloadAlarmEventExcelAjax.do")
	public void downloadAlarmEventExcelAjax(@LoginUser LoginVO loginVO, AlarmEventManageVO alarmEventManageVO,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			alarmEventManageService.downloadAlarmEventExcel(loginVO, alarmEventManageVO, request, response);
		} catch (Exception e) {
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
		}
	}
}
