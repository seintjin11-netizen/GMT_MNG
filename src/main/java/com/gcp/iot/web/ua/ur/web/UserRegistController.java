/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserRegistController
 * Author       : 윤재영
 * Created on   : 2025-02-13
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.ur.web;

import javax.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.ua.ur.service.UserRegistService;
import com.gcp.iot.web.ua.ur.vo.UserRegistVO;

import lombok.RequiredArgsConstructor;

import java.util.Objects;

/**
 * [사용자 접속] 사용자 계정 등록 관련 컨트롤러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-13</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ua/ur")
public class UserRegistController {

	private final UserRegistService userRegistService;

	/**
	 * 회원가입 페이지로 이동한다.
	 * @return 회원가입 jsp
	 */
	@RequestMapping("/joinForm.do")
	public ModelAndView selectJoinFormView() {
		ModelAndView mv = new ModelAndView();

		mv.setViewName("eyesbox-join");
		return mv;
	}

	/**
	 * 회원가입 요청을 처리한다.
	 * @param userRegistVO 회원가입 VO
	 * @return 가입에 성공하면 status와 message를 반환한다.
	 */
	@RequestMapping("/registration.do")
	public ModelAndView createUser(@RequestBody @Valid UserRegistVO userRegistVO) {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		userRegistService.createUser(userRegistVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "회원가입이 완료되었습니다.");
		return mv;
	}

	/**
	 * 사용자 아이디 중복 여부 요청을 처리한다.
	 * @param userRegistVO 회원가입 VO
	 * @return 중복된 값 여부에 따라 status와 message를 반환한다.
	 */
	@RequestMapping("/checkId.do")
	public ModelAndView selectUserIdDuplicate(@Validated @RequestBody UserRegistVO userRegistVO, BindingResult bindingResult) {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		if(bindingResult.hasFieldErrors("userId")) {
			mv.addObject("status", "FAIL");
			mv.addObject("message", Objects.requireNonNull(bindingResult.getFieldError("userId")).getDefaultMessage());
			return mv;
		}
		// 알림으로 표시한다면 throw 하도록 변경
		if (userRegistService.selectUserIdDuplicate(userRegistVO) != 0) {
			throw new EyesBoxException(ErrorCode.USER_ID_INVALID);
		}

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "사용 가능한 아이디입니다.");
		return mv;
	}
}
