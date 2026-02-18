/**
 * 사용자 인증 실패 핸들러
 *
 * IoT_Manager
 * com.gcp.iot.web.system.config.authentication
 * CustomAuthenticationFailureHandler.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 8. 19.
 */
package com.gcp.iot.web.cc.aa;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import lombok.extern.slf4j.Slf4j;

/**
 * @author wsjeong
 *
 */
@Slf4j
public class CustomAuthenticationFailureHandler implements AuthenticationFailureHandler {

    private final String defaultFailureUrl;

    public CustomAuthenticationFailureHandler(String defaultFailureUrl) {
        this.defaultFailureUrl = defaultFailureUrl;
    }

    @Override
    public void onAuthenticationFailure(HttpServletRequest request,
                                        HttpServletResponse response,
                                        AuthenticationException ex) throws IOException, ServletException {
		// 로그인 실패 로그를 남긴다
    	log.debug(">>>>>>>>>>>>>>>CustomAuthenticationFailureHandler onAuthenticationFailure");

    	String userId = request.getParameter("userId");
		String failureMessage = ex.getMessage();

		log.debug("[Login Failure] userId={}, message={}", userId, failureMessage);

		// 로그인 실패 메시지를 세션에 저장 후 로그인 페이지로 리다이렉트
		HttpSession session = request.getSession();
		session.setAttribute("message", failureMessage);
		response.sendRedirect(defaultFailureUrl);
    }
}
