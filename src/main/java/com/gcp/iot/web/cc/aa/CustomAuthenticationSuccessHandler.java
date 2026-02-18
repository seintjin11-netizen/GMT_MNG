/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : CustomAuthenticationSuccessHandler
 * Author       : wsjeong 윤재영
 * Created on   : 2024-08-20
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.aa;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.gcp.iot.web.cc.Constants;
import com.gcp.iot.web.cc.EgovStringUtil;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.ss.am.service.LoginHistoryService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 사용자 인증 성공 핸들러 <br>
 * <br>
 * <li>@author wsjeong</li>
 * <li>@author JYJ</li>
 * <li>@date   2024-08-20</li>
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

	// 세션객체 생성
	private static final ConcurrentHashMap<String, HttpSession> activeSessions = new ConcurrentHashMap<>();
	private static final int PASSWORD_CHANGE_REQUIRED_DAYS = 90;
	private static final String DEFAULT_REDIRECT_URL = "/index.do";

	private final LoginHistoryService loginHistoryService;

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		log.info("[Login Success] userId={}", authentication.getName());
		String username = authentication.getPrincipal().toString();

		//중복 로그인 방지 처리
		if (checkUserAlreadyLoggedIn(username)) {
			invalidatePreviousSessions(request, response, username);
		}

		activeSessions.put(username, request.getSession());

		LoginVO loginVO = (LoginVO)authentication.getDetails();
		HttpSession session = request.getSession();

		// 로그인 이력을 저장한다.
		loginHistoryService.createLoginHistory(request, loginVO);

		// 초기 비밀번호로 로그인 했을 경우 로그인 시 마이페이지로 이동한다.
		if (loginVO.getSttsCd().equals(Constants.USER_STS_INIT)) {
			redirectToMyPage(session, response, ErrorCode.INITIAL_PASSWORD_CHANGE_REQUIRED.getMessage());
			return;
		}

		// 비밀번호 변경 후 90일이 지났을 경우 로그인 시 마이페이지로 이동한다.
		if (loginVO.getPswdChangeDd() >= PASSWORD_CHANGE_REQUIRED_DAYS) {
			redirectToMyPage(session, response, ErrorCode.USER_PASSWORD_CHANGE_REQUIRED.getMessage());
			return;
		}

		// 연락처, 이메일이 없을 경우 로그인 시 마이페이지로 이동한다.
		if (EgovStringUtil.isEmpty(loginVO.getTelnoEncpt()) || EgovStringUtil.isEmpty(loginVO.getEmlAddrEncpt())) {
			redirectToMyPage(session, response, ErrorCode.TELNO_EMAIL_IS_EMPTY.getMessage());
			return;
		}

		response.sendRedirect(DEFAULT_REDIRECT_URL);
	}

	// 사용자가 이미 로그인되어 있는지 확인
	private boolean checkUserAlreadyLoggedIn(String username) {
		for (String loggedInUser : activeSessions.keySet()) {
			if (loggedInUser.equals(username)) {
				return true;
			}
		}
		return false;
	}

	// 기존 세션 무효화
	private void invalidatePreviousSessions(HttpServletRequest req, HttpServletResponse res, String username) {
		// 현재 사용자의 모든 세션 무효화
		Iterator<Map.Entry<String, HttpSession>> iterator = activeSessions.entrySet().iterator();
		while (iterator.hasNext()) {
			Map.Entry<String, HttpSession> entry = iterator.next();
			if (entry.getKey().equals(username) && !entry.getValue().getId().equals(req.getSession().getId())) {
				HttpSession session = entry.getValue();
				try {
					session.invalidate();
					log.info("기존 세션 로그아웃: {}", username);
				} catch (IllegalStateException e) {
					// 세션이 이미 무효화된 경우에 대한 예외 처리
					log.error("세션 무효화 중 예외 발생: {}", e.getMessage());
				}
				iterator.remove();
				break; // 루프 종료
			}
		}
	}

	private void redirectToMyPage(HttpSession session, HttpServletResponse response, String message) throws
			IOException {
		session.setAttribute("message", message);
		response.sendRedirect("/ua/uc/myPage.do");
	}
}
