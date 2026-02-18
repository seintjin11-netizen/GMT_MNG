/**
 * 사용자 인증 필터
 *
 * IoT_Manager
 * com.gcp.iot.web.system.config.authentication
 * CustomAuthenticationFilter.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 8. 19.
 */
package com.gcp.iot.web.cc.aa;

import com.gcp.iot.web.ua.ul.vo.LoginVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

/**
 * @author wsjeong
 *
 */
public class CustomAuthenticationFilter extends AbstractAuthenticationProcessingFilter {

	private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

	public CustomAuthenticationFilter(String defaultFilterProcessesUrl) {
		super(defaultFilterProcessesUrl);
	}

	@Override
	public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
			throws AuthenticationException {
		LOGGER.debug(">>>>>>>>>>>>>>>CustomAuthenticationFilter attemptAuthentication");

		String username = request.getParameter("userId");
		String password = request.getParameter("password");
		String instCd = request.getParameter("instCd");

		UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, password);

		Map<String, String> authDetailMap = new HashMap<>();
		authDetailMap.put("username", username);
		authDetailMap.put("password", password);
		authDetailMap.put("instCd", instCd);

		authToken.setDetails(authDetailMap);

		Authentication authentication = getAuthenticationManager().authenticate(authToken);

		LoginVO loginVO = (LoginVO)authentication.getDetails();
		request.getSession().setAttribute("loginVO", loginVO);

		return authentication;
	}

}
