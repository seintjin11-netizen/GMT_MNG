/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LoginController
 * Author       : 윤재영
 * Created on   : 2025-02-14
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.ul.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.gcp.iot.web.cc.CommonUtils;
import com.gcp.iot.web.cc.StringUtil;
import com.gcp.iot.web.cc.aa.CustomAuthenticationManager;
import com.gcp.iot.web.ss.um.vo.UserManageVO;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.gcp.iot.web.cc.EgovUserDetailsHelper;
import com.gcp.iot.web.cc.bp.service.VerificationCodeManageService;
import com.gcp.iot.web.ua.ul.service.LoginService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;

/**
 * [사용자 접속] 로그인 및 아이디, 비밀번호 찾기 컨트롤러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-14</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ua/ul")
public class LoginController {

	private final LoginService loginService;
	private final VerificationCodeManageService verificationCodeManageService;
	private final CustomAuthenticationManager customAuthenticationManager;

	/**
	 * 로그인 폼으로 이동한다.
	 * @return 로그인 폼 jsp
	 */
	@RequestMapping("/loginForm.do")
	public ModelAndView selectLoginForm() {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("eyesbox-login");
		return mv;
	}

	/**
	 * 아이디 찾기 폼으로 이동한다.
	 * @return 아이디 찾기 폼 jsp
	 */
	@RequestMapping("/findIdForm.do")
	public ModelAndView selectFindIdForm() {
		ModelAndView mv = new ModelAndView();

		mv.setViewName("eyesbox-find-id-form");
		return mv;
	}

	/**
	 * 아이디 찾기를 호출하기 전 검증을한다.
	 * @param loginVO 이름, 연락처, 이메일 정보가 담긴 VO
	 * @return 예외가 발생하지 않았다면 status를 반환한다.
	 */
	@RequestMapping("/validateFindIdForm.do")
	public ModelAndView selectValidateFindIdForm(@RequestBody LoginVO loginVO) {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		loginService.selectValidateFindIdForm(loginVO);

		mv.addObject("status", "SUCCESS");

		return mv;
	}

	/**
	 * 아이디 찾기 결과로 이동한다.
	 * @param loginVO 이름, 연락처, 이메일 정보가 담긴 VO
	 * @return 아이디가 담긴 VO와 결과 페이지 jsp
	 */
	@RequestMapping("/findIdResult.do")
	public ModelAndView selectFindUserIdResult(@ModelAttribute LoginVO loginVO) {
		ModelAndView mv = new ModelAndView();

		LoginVO result = loginService.selectUserIdByUserInfo(loginVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("result", result);

		mv.setViewName("eyesbox-find-id-result");
		return mv;
	}

	/**
	 * 비밀번호 찾기 폼으로 이동한다.
	 * @return 비밀번호 찾기 폼 jsp
	 */
	@RequestMapping("/findPwForm.do")
	public ModelAndView selectFindPwForm() {
		ModelAndView mv = new ModelAndView();

		mv.setViewName("eyesbox-find-pw-form");
		return mv;
	}

	/**
	 * 비밀번호 찾기를 호출하기 전 검증을한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 * @return 예외가 발생하지 않았다면 status를 반환한다.
	 */
	@RequestMapping("/validateFindPwForm.do")
	public ModelAndView selectValidateFindPwForm(@RequestBody LoginVO loginVO) {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		loginService.selectValidateFindPwForm(loginVO);

		mv.addObject("status", "SUCCESS");

		return mv;
	}

	/**
	 * 비밀번호 찾기 결과로 이동한다.
	 * @param loginVO 이름, 연락처, 이메일 정보가 담긴 VO
	 * @return 이메일이 담긴 VO와 결과 페이지 jsp
	 */
	@RequestMapping("/findPwResult.do")
	public ModelAndView selectFindUserPwResult(@ModelAttribute LoginVO loginVO) {
		ModelAndView mv = new ModelAndView();

		LoginVO result = loginService.updateUserPwReset(loginVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("result", result);

		mv.setViewName("eyesbox-find-pw-result");
		return mv;
	}

	/**
	 * 계정 잠김 해제 페이지로 이동한다.
	 * @return 계정 잠김 해제 페이지 jsp
	 */
	@RequestMapping("/unlockAccountForm.do")
	public ModelAndView selectUnlockAccountForm() {
		ModelAndView mv = new ModelAndView();

		mv.setViewName("eyesbox-unlock-account-form");
		return mv;
	}

	/**
	 * 계정 잠김 해제를 호출하기 전 검증을한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 * @return 예외가 발생하지 않았다면 status를 반환한다.
	 */
	@RequestMapping("/validateUnlockAccountForm.do")
	public ModelAndView selectValidateUnlockAccountForm(@RequestBody LoginVO loginVO) {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		loginService.selectValidateUnlockAccountForm(loginVO);

		mv.addObject("status", "SUCCESS");

		return mv;
	}

	/**
	 * 계정 잠김 해제를 위한 인증 코드를 전송한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일 정보가 담긴 VO
	 * @return status
	 */
	@RequestMapping("/createUnlockVerificationCodeAjax.do")
	public ModelAndView createUnlockVerificationCodeAjax(@RequestBody LoginVO loginVO) {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		loginService.createUnlockAccountVerificationCd(loginVO);

		mv.addObject("status", "SUCCESS");

		return mv;
	}

	/**
	 * 사용자 계정 잠김을 해제한다.
	 * @param loginVO 아이디, 이름, 연락처, 이메일, 인증번호가 담긴 VO
	 * @return status
	 */
	@RequestMapping("/unlockAccountAjax.do")
	public ModelAndView updateUnlockAccountAjax(@RequestBody LoginVO loginVO) throws Exception {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		loginService.updateUnlockUserAccount(loginVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "계정 잠김이 해제되었습니다.");

		return mv;
	}

	/**
	 * 로그인 여부 체크
	 * @param HttpServletRequest request
	 * @param HttpServletResponse response
	 * @return 로그인 페이지 혹은 메인 페이지
	 * @exception Exception
	 */
	@RequestMapping(value = "/loginCheck.do")
	public ModelAndView loginCheck(HttpServletRequest request, HttpServletResponse response) throws Exception {

		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");
		// 로그인 사용자 체크
		if (!EgovUserDetailsHelper.isAuthenticated()) {
			mv.addObject("loginYn", "N");
			return mv;
		}
		mv.addObject("loginYn", "Y");
		return mv;
	}

	@RequestMapping(value = "/autoLogin.do")
	public ModelAndView autoLogin(HttpServletRequest request, @RequestParam("userId") String userId) {
		ModelAndView mv = new ModelAndView();
		LoginVO loginVO = loginService.autoLogin(userId);
		if (CommonUtils.isEmpty(loginVO) || StringUtil.isEmpty(loginVO.getUserId())) {
			mv.setViewName("redirect:/ua/ul/loginForm.do");
		} else {
			String[] arrAuthCode = new String[] {};
			if (loginVO.getAuthorCode() != null) {
				arrAuthCode = loginVO.getAuthorCode().split(",");
			}

			loginVO.setLinkLoginYn("Y");

			UserDetails userDetails = User.builder().username(loginVO.getUserId())
					.password("1q2w3e4r!")
					.roles(arrAuthCode)
					.build();

			UsernamePasswordAuthenticationToken authReq = new UsernamePasswordAuthenticationToken(userDetails.getUsername(), userDetails.getPassword(), userDetails.getAuthorities());
			Map<String, String> details = new HashMap<>();
			details.put("linkLoginYn", "Y");
			details.put("username", userDetails.getUsername());
			details.put("password", userDetails.getPassword());
			authReq.setDetails(details);

			Authentication auth = customAuthenticationManager.authenticate(authReq);

			SecurityContextHolder.getContext().setAuthentication(auth);

			request.getSession(true).setAttribute(
					HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
					SecurityContextHolder.getContext()
			);

			mv.setViewName("redirect:/index.do");
		}
		return mv;
	}
}
