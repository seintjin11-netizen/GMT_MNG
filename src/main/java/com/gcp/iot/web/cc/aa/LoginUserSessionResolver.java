/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LoginUserSessionResolver
 * Author       : 윤재영
 * Created on   : 2025-02-18
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.aa;

import org.springframework.core.MethodParameter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

import com.gcp.iot.web.cc.CryptoARIAUtil;
import com.gcp.iot.web.cc.EgovStringUtil;
import com.gcp.iot.web.cc.exception.CustomAuthenticationException;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * [공통사항] 로그인 사용자 커스텀 어노테이션 바인딩 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-18</li>
 */
@Component
@RequiredArgsConstructor
public class LoginUserSessionResolver implements HandlerMethodArgumentResolver {

	private static final String ANONYMOUS_USER = "anonymousUser";

	private final CryptoARIAUtil cryptoARIAUtil;

	@Override
	public boolean supportsParameter(MethodParameter parameter) {
		// @LoginUser 어노테이션과 LoginVO 타입인지 확인
		return parameter.getParameterAnnotation(LoginUser.class) != null &&
				parameter.getParameterType().equals(LoginVO.class);
	}

	@Override
	public LoginVO resolveArgument(@NonNull MethodParameter parameter, ModelAndViewContainer mavContainer,
			@NonNull NativeWebRequest webRequest, WebDataBinderFactory binderFactory) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		// ConfigSecurity의 exceptionHandling에서 처리한다.
		if (authentication == null || authentication.getPrincipal().equals(ANONYMOUS_USER)) {
			throw new CustomAuthenticationException(ErrorCode.SESSION_INVALID.getMessage());
		}

		LoginVO loginVO = (LoginVO)authentication.getDetails();
		if (EgovStringUtil.isNotEmpty(loginVO.getTelnoEncpt())) {
			loginVO.setPhoneNumber(cryptoARIAUtil.decryptData(loginVO.getTelnoEncpt()));
		} else {
			loginVO.setPhoneNumber("");
		}

		if (EgovStringUtil.isNotEmpty(loginVO.getEmlAddrEncpt())) {
			loginVO.setEmail(cryptoARIAUtil.decryptData(loginVO.getEmlAddrEncpt()));
		} else {
			loginVO.setEmail("");
		}

		return (LoginVO)authentication.getDetails();
	}
}
