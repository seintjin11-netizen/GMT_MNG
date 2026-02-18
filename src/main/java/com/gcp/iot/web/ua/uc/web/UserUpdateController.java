/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserUpdateController
 * Author       : 윤재영
 * Created on   : 2025-02-13
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.uc.web;

import javax.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.ua.uc.service.UserUpdateService;
import com.gcp.iot.web.ua.uc.vo.UserInfoUpdateVO;
import com.gcp.iot.web.ua.uc.vo.UserPasswordUpdateVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;

/**
 * [사용자 접속] 사용자 정보 수정 컨트롤러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-13</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ua/uc")
public class UserUpdateController {

	private final UserUpdateService userUpdateService;
	private final ServiceManageService serviceManageService;

	/**
	 * 마이페이지로 이동한다.
	 * @param loginVO 로그인 된 사용자 정보 VO
	 * @return 마이페이지 jsp
	 */
	@GetMapping("/myPage.do")
	public ModelAndView selectMyPageView(@LoginUser LoginVO loginVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		mv.addObject("loginVO", loginVO);
		mv.addObject("serviceList", serviceManageService.selectAssignedServiceList(loginVO));

		mv.setViewName("ua/uc/myPage");
		return mv;
	}

	/**
	 * 사용자 비밀번호를 변경한다.
	 * @param loginVO 로그인 된 사용자 정보 VO
	 * @param passwordUpdateVO 변경할 사용자 비밀번호 정보 VO
	 * @return 변경에 성공하면 status와 message를 반환한다.
	 */
	@RequestMapping("/updatePassword.do")
	public ModelAndView updatePassword(@LoginUser LoginVO loginVO,
			@RequestBody @Valid UserPasswordUpdateVO passwordUpdateVO) {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		userUpdateService.updateUserPassword(loginVO, passwordUpdateVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "비밀번호가 변경되었습니다. 다시 로그인해 주세요.");
		return mv;
	}

	/**
	 * 사용자 정보를 변경한다.
	 * @param loginVO 로그인 된 사용자 정보 VO
	 * @param infoUpdateVO 변경할 사용자 정보 VO
	 * @return 수정에 성공하면 status와 message를 반환한다.
	 */
	@RequestMapping("/updateUserInfo.do")
	public ModelAndView updateUserInfo(@LoginUser LoginVO loginVO, @RequestBody @Valid UserInfoUpdateVO infoUpdateVO) {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		userUpdateService.updateUserInfo(loginVO, infoUpdateVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "정보가 수정되었습니다.");
		return mv;
	}

	/**
	 * 계정을 탈퇴한다.
	 * @param loginVO 로그인 된 사용자 정보 VO
	 * @param infoUpdateVO 탈퇴할 사용자 정보 VO
	 * @return 탈퇴에 성공하면 status와 message를 반환한다.
	 */
	@RequestMapping("/withdraw.do")
	public ModelAndView deleteUser(@LoginUser LoginVO loginVO, @RequestBody @Valid UserInfoUpdateVO infoUpdateVO) {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		userUpdateService.deleteUser(loginVO, infoUpdateVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "탈퇴가 완료되었습니다.");
		return mv;
	}

	/**
	 * 사용자 활성화 상태 여부를 변경한다.
	 * @param loginVO 로그인 된 사용자 정보 VO (관리자)
	 * @param infoUpdateVO 변경할 사용자 정보 VO
	 * @return 변경에 성공하면 status를 반환한다.
	 */
	@RequestMapping("/updateUserActivate.do")
	public ModelAndView updateUserActivate(@LoginUser LoginVO loginVO, @RequestBody @Valid UserInfoUpdateVO infoUpdateVO) {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		userUpdateService.updateUserActivate(loginVO, infoUpdateVO);

		mv.addObject("status", "SUCCESS");

		return mv;
	}
}
