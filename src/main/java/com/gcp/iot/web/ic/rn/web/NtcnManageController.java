/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : NtcnManageController
 * Author       : 윤재영
 * Created on   : 2025-04-23
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ic.rn.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.bp.vo.NtcnVO;
import com.gcp.iot.web.ic.rn.service.NtcnManageService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;

/**
 * [대시보드] 알림 관리 컨트롤러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-23</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ic/rn")
public class NtcnManageController {

	private final NtcnManageService ntcnManageService;

	/**
	 * 사용자가 수신한 시스템 알림 목록을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @return 알림 목록
	 */
	@RequestMapping("/selectSysNtcnListAjax.do")
	public ModelAndView selectSysNtcnListAjax(@LoginUser LoginVO loginVO) {
		ModelAndView mv = new ModelAndView();

		mv.addObject("resultList", ntcnManageService.selectSysNtcnList(loginVO));
		mv.addObject("unreadCount", ntcnManageService.selectUnreadSysNtcnListCnt(loginVO));

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 시스템 알림을 읽음 처리한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param ntcnVO 알림 VO
	 * @return 읽지 않은 알림 개수
	 */
	@RequestMapping("/updateReadSysNtcnAjax.do")
	public ModelAndView updateReadSysNtcnAjax(@LoginUser LoginVO loginVO, @RequestBody NtcnVO ntcnVO) {
		ModelAndView mv = new ModelAndView();

		ntcnManageService.updateReadSysNtcn(ntcnVO);

		mv.addObject("status", "SUCCESS");

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 시스템 알림을 삭제한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param ntcnVO 알림 VO
	 * @return status
	 */
	@RequestMapping("/deleteSysNtcnAjax.do")
	public ModelAndView deleteSysNtcnAjax(@LoginUser LoginVO loginVO, @RequestBody NtcnVO ntcnVO) {
		ModelAndView mv = new ModelAndView();

		ntcnManageService.deleteSysNtcn(ntcnVO);

		mv.addObject("status", "SUCCESS");

		mv.setViewName("jsonView");

		return mv;
	}
}
