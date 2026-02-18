/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ConfigSecurity
 * Author       : wsjeong 윤재영
 * Created on   : 2024-08-01
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */

package com.gcp.iot.web.config;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer.FrameOptionsConfig;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import com.gcp.iot.web.cc.aa.CustomAuthenticationFailureHandler;
import com.gcp.iot.web.cc.aa.CustomAuthenticationFilter;
import com.gcp.iot.web.cc.aa.CustomAuthenticationManager;
import com.gcp.iot.web.cc.aa.CustomAuthenticationSuccessHandler;
import com.gcp.iot.web.cc.exception.CustomAccessDeniedHandler;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.ss.mm.mapper.CmmnMenuMapper;

import lombok.RequiredArgsConstructor;

/**
 * [공통사항] Spring Security 관련 설정, 로그인, 로그아웃, 핸들러 등 설정 <br>
 * <br>
 * <li>@author wsjeong</li>
 * <li>@author YJY</li>
 * <li>@date   2024-08-20</li>
 */
@Configuration
@EnableWebSecurity(debug = false)
@RequiredArgsConstructor
public class ConfigSecurity {

	private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());
	private final CmmnMenuMapper cmmnMenuMapper;
	private final CustomAccessDeniedHandler customAccessDeniedHandler;
	private final CustomAuthenticationSuccessHandler customAuthenticationSuccessHandler;

	/**
	 * web static 리소스는 security 제외 처리
	 *
	 * @return WebSecurityCustomizer
	 */
	@Bean
	WebSecurityCustomizer webSecurityCustomizer() {
		return (web) -> web.ignoring()
				.requestMatchers(PathRequest.toStaticResources().atCommonLocations())
				.antMatchers("/static/**");
	}

	/**
	 * filterChain 설정
	 *
	 * @param http
	 * @return SecurityFilterChain
	 * @throws Exception
	 */
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http
				.csrf(AbstractHttpConfigurer::disable)
				.headers((headerConfig) ->
						headerConfig.frameOptions(FrameOptionsConfig::disable))
				// 크로스 도메인 설정
				.cors(corsConfig ->
						corsConfig.configurationSource(corsConfigurationSource()))
				//html tag 제거 필터
				.addFilterAfter(new HTMLTagFilter(), CorsFilter.class)
				//권한별 허용
				.authorizeHttpRequests(authorizeRequests ->
						{
							// 로그인화면, 로그인요청, 회원가입화면, 아이디중복확인, 회원가입요청, ID/PW 찾기는 모든권한에 허용
							authorizeRequests
									.antMatchers(
											"/ua/ul/loginForm.do",
											"/ua/ul/actionLogin.do",
											"/ua/ur/joinForm.do",
											"/ua/ur/checkId.do",
											"/ua/ur/registration.do",
											"/ua/ul/findIdForm.do",
											"/ua/ul/validateFindIdForm.do",
											"/ua/ul/findIdResult.do",
											"/ua/ul/findPwForm.do",
											"/ua/ul/validateFindPwForm.do",
											"/ua/ul/findPwResult.do",
											"/ua/ul/unlockAccountForm.do",
											"/ua/ul/validateUnlockAccountForm.do",
											"/ua/ul/createUnlockVerificationCodeAjax.do",
											"/ua/ul/unlockAccountAjax.do",
											"/validator.do",
											"/cc/bp/**",
											"/ss/tm/**",
											"/dm/dm/sendAlertApi.do",
											"/dm/dm/sendTTSSettingApi.do",
											"/cc/fm/downloadFile.do*",
											"/ua/ul/autoLogin.do"
									).permitAll();
//									.anyRequest().permitAll();

							//로그인 처리 및 로그인 성공 시 이동할 페이지 설정
							authorizeRequests
									.anyRequest().authenticated()
									.and()
									.addFilterBefore(customAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
						}
				)
				//세션관련 예외발생 시 처리
				.exceptionHandling(configurer -> {
					configurer.authenticationEntryPoint((request, response, authException) -> {
						HttpSession session = request.getSession();
						session.setAttribute("message", ErrorCode.SESSION_INVALID.getMessage());
						response.sendRedirect("/ua/ul/loginForm.do");
					});
					configurer.accessDeniedHandler(customAccessDeniedHandler);
				})
				.formLogin((loginConfig) ->
						loginConfig
								.loginPage("/ua/ul/loginForm.do")
								.loginProcessingUrl("/ua/ul/actionLogin.do")
								.successForwardUrl("/index.do")
				)
				//로그아웃 시 이동할 페이지
				.logout((logoutConfig) ->
						logoutConfig
								.logoutUrl("/ua/ul/actionLogout.do")
								.logoutSuccessUrl("/ua/ul/loginForm.do")
								.invalidateHttpSession(true)
				)
				//최대 세션 1개 허용, 세션 만료 시 로그인 페이지로 이동, 동일 사용자 로그인 시 기존 사용자 세션 종료
				.sessionManagement(management ->
						management
								.sessionFixation().changeSessionId()
								.maximumSessions(1)
								.expiredUrl("/ua/ul/loginForm.do")
								.maxSessionsPreventsLogin(false)
				)
		;

		return http.build();
	}

	/**
	 * 커스텀 사용자 인증 필터
	 *
	 * @return CustomAuthenticationFilter
	 */
	@Bean
	CustomAuthenticationFilter customAuthenticationFilter() {
		CustomAuthenticationFilter filter = new CustomAuthenticationFilter("/ua/ul/actionLogin.do");
		filter.setAuthenticationManager(customAuthenticationManager());
		filter.setAuthenticationFailureHandler(new CustomAuthenticationFailureHandler("/ua/ul/loginForm.do"));
		filter.setAuthenticationSuccessHandler(customAuthenticationSuccessHandler);
		return filter;
	}

	/**
	 * 커스텀 사용자 인증 처리
	 *
	 * @return CustomAuthenticationManager
	 */
	@Bean
	CustomAuthenticationManager customAuthenticationManager() {
		return new CustomAuthenticationManager();
	}

	/**
	 * 크로스 도메인 설정
	 *
	 * @return CorsConfigurationSource
	 */
	@Bean
	CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();

		configuration.addAllowedOriginPattern("*");
		configuration.addAllowedHeader("*");
		configuration.addAllowedMethod(HttpMethod.POST);
		configuration.addAllowedMethod(HttpMethod.GET);
		configuration.addAllowedMethod(HttpMethod.OPTIONS);
		configuration.addAllowedMethod(HttpMethod.DELETE);
		configuration.addAllowedMethod(HttpMethod.PUT);
		configuration.addAllowedMethod(HttpMethod.PATCH);
		configuration.setAllowCredentials(true);
		configuration.setMaxAge(3600L);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);

		return source;
	}

	/**
	 * 기본 패스워드 암호화 도구
	 *
	 * @return PasswordEncoder
	 */
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	/**
	 * AccessDeniedException Handling
	 */
	@Bean
	public AccessDeniedHandler accessDeniedHandler() {

		return new CustomAccessDeniedHandler();
	}
}
