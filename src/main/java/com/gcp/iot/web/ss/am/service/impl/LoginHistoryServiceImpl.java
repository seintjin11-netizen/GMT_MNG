/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LoginHistoryServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-02-17
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.am.service.impl;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Service;

import com.gcp.iot.web.ss.am.mapper.LoginHistoryMapper;
import com.gcp.iot.web.ss.am.service.LoginHistoryService;
import com.gcp.iot.web.ss.am.vo.LoginHistoryVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [시스템 관리] 접속 통계 관리 - 로그인 이력 서비스 구현체  <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-17</li>
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class LoginHistoryServiceImpl implements LoginHistoryService {

	private final LoginHistoryMapper loginHistoryMapper;

	/**
	 * 로그인 이력을 파싱 및 등록한다.
	 * @param request 요청한 사용자의 ServletRequest
	 * @param loginVO 사용자 정보 VO
	 */
	@Override
	public void createLoginHistory(HttpServletRequest request, LoginVO loginVO) {
		String lgnIp = request.getRemoteAddr();

		// 프록시 환경에서의 접속일 경우 실제 클라이언트 아이피를 파싱한다.
		String forwardedFor = request.getHeader("X-Forwarded-For");
		if (forwardedFor != null && !forwardedFor.isEmpty()) {
			lgnIp = forwardedFor.split(",")[0].trim();
		}

		// User-Agent 헤더의 브라우저 정보를 파싱한다.
		String browser = request.getHeader("User-Agent");
		if (browser.contains("Trident")) {
			browser = "IE";
		} else if (browser.contains("Edge")) {
			browser = "Edge";
		} else if (browser.contains("Whale")) {
			browser = "Whale";
		} else if (browser.contains("Safari") && !browser.contains("Chrome")) {
			browser = "Safari";
		} else if (browser.contains("Chrome")) {
			browser = "Chrome";
		} else {
			browser = "Unknown";
		}

		LoginHistoryVO loginHistoryVO = LoginHistoryVO.builder()
				.userId(loginVO.getUserId())
				.lgnIp(lgnIp)
				.lgnBrwsr(browser)
				.build();

		loginHistoryMapper.createLoginHistory(loginHistoryVO);
		log.info("[Login User Access Info] userId={} ip={} browser={}", loginVO.getUserId(), lgnIp, browser);
	}

	/**
	 * 로그인 이력 목록을 조회한다.
	 * @param loginHistoryVO 사용자 아이디와 페이징 설정이 담긴 로그인 이력 VO
	 * @return 로그인 이력 목록
	 */
	@Override
	public List<LoginHistoryVO> selectLoginHistoryList(LoginHistoryVO loginHistoryVO) {
		return loginHistoryMapper.selectLoginHistoryList(loginHistoryVO);
	}

	/**
	 * 로그인 이력 목록 개수를 조회한다.
	 * @param loginHistoryVO 사용자 아이디와 페이징 설정이 담긴 로그인 이력 VO
	 * @return 로그인 이력 목록 개수
	 */
	@Override
	public int selectLoginHistoryListCnt(LoginHistoryVO loginHistoryVO) {
		return loginHistoryMapper.selectLoginHistoryListCnt(loginHistoryVO);
	}
}
