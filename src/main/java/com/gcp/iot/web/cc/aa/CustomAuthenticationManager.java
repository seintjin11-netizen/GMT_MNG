/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : CustomAuthenticationManager
 * Author       : wsjeong 윤재영
 * Created on   : 2024-08-20
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.aa;

import java.sql.SQLException;
import java.util.Map;

import com.gcp.iot.web.cc.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import com.gcp.iot.web.cc.Constants;
import com.gcp.iot.web.cc.EgovFileScrty;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.ua.ul.mapper.LoginMapper;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.extern.slf4j.Slf4j;

/**
 * 사용자 인증을 처리한다. <br>
 * <br>
 * <li>@author wsjeong</li>
 * <li>@author YJY</li>
 * <li>@date   2024-08-20</li>
 */
@Slf4j
public class CustomAuthenticationManager implements AuthenticationManager {

	@Autowired
	private LoginMapper loginMapper;

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {

		log.debug("[CustomAuthenticationManager authenticate] principal={}", authentication.getPrincipal().toString());
		log.debug(authentication.getCredentials().toString());

		UsernamePasswordAuthenticationToken authToken = null;

		@SuppressWarnings("unchecked")
		Map<String, String> authDetailMap = (Map<String, String>)authentication.getDetails();

		String username = authentication.getPrincipal().toString();
		String password = authentication.getCredentials().toString();
		String instCd = authDetailMap.get("instCd");

		LoginVO loginVO = new LoginVO();
		loginVO.setUserId(username);

		String encryptPassword = EgovFileScrty.encryptPassword(password, username);
		loginVO.setPswdEncpt(encryptPassword);
		if (StringUtils.isNotEmpty(instCd)) {
			loginVO.setInstCd(instCd);
		}

		try {
			log.debug("authentication = {}", authentication);
			if (!StringUtil.isEmpty(authDetailMap.get("linkLoginYn")) && "Y".equals(authDetailMap.get("linkLoginYn"))) {
				loginVO = loginMapper.autoLogin(authentication.getPrincipal().toString());
			} else {
				loginVO = loginMapper.selectUserLogin(loginVO);
			}

			if (loginVO != null && loginVO.getUserId() != null && !loginVO.getUserId().isEmpty()) {

				// 탈퇴한 사용자라면 예외가 발생한다.
				if (loginVO.getSttsCd().equals(Constants.USER_STS_DEL)
						|| loginVO.getUseYn().equals(Constants.NOT_USE)) {
					throw new BadCredentialsException(ErrorCode.USER_DEL.getMessage());
				}

				// 6개월 장기 미접속자라면 계정 잠김 처리 후 예외가 발생한다.
				if (loginVO.getInorgNoLoginYn().equals("Y")) {
					loginVO.setSttsCd(Constants.USER_STS_LOCK);
					loginMapper.updateUserStts(loginVO);
					throw new BadCredentialsException(ErrorCode.USER_INACTIVE_6_MONTH.getMessage());
				}

				int loginFailCnt = Integer.parseInt(loginVO.getLgnFailNmtm() != null ? loginVO.getLgnFailNmtm() : "0");
				// 5회 이상 로그인에 실패하면 예외가 발생한다.
				if (loginFailCnt >= 5) {
					throw new BadCredentialsException(ErrorCode.USER_LOGIN_FAIL_COUNT_OVER.getMessage());
				}

				// 마지막 접속일자 갱신 및 로그인 실패 횟수 초기화
				loginMapper.updateLoginLastCntnDt(loginVO);

				// 사용자 권한코드 부여
				String[] arrAuthCode = new String[] {};
				if (loginVO.getAuthorCode() != null) {
					arrAuthCode = loginVO.getAuthorCode().split(",");
				}

				UserDetails userDetails = User.builder().username(username)
						.password(password)
						.roles(arrAuthCode)
						.build();

				// 인증토큰 생성
				authToken = new UsernamePasswordAuthenticationToken(username, password, userDetails.getAuthorities());
				authToken.setDetails(loginVO);

			} else {
				// 로그인 실패 횟수 카운트 증가
				LoginVO loginFailCntVO = new LoginVO();
				loginFailCntVO.setUserId(username);
				loginMapper.updateLoginFailCnt(loginFailCntVO);
				throw new BadCredentialsException(ErrorCode.USER_LOGIN_INVALID.getMessage());
			}

		} catch (SQLException e) {
			throw new BadCredentialsException(ErrorCode.DATABASE_ERROR.getMessage());
		}

		return authToken;
	}
}
