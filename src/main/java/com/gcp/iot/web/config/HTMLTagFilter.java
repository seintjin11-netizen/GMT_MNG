/**
 * Request에서 HTML Tag를 제거하기 위한 필터
 *
 * IoT_Manager
 * com.gcp.iot.web.system.config
 * HTMLTagFilter.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 8. 2.
 */
package com.gcp.iot.web.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.*;
import java.io.IOException;

/**
 * HTMLTagFilter
 * @author wsjeong
 * @since 2024.08.20.
 * @version 1.0
 *
 * <pre>
 * == 개정이력(Modification Information)==
 * 수정일                 수정자          수정내용
 * -------      -------   ----------------------------
 * 2024.08.20   wsjeong   최초 작성
 *
 * </pre>
 */
public class HTMLTagFilter implements Filter {

	private static final Logger LOGGER = LoggerFactory.getLogger(HTMLTagFilter.class);

	@Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // 초기화 작업이 필요하면 여기에 작성
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

//    	LOGGER.debug("HTMLTagFilter called...");

        // 요청 파라미터에서 HTML 태그를 제거하는 로직 구현
        request.getParameterMap().forEach((key, values) -> {
            for (int i = 0; i < values.length; i++) {
                values[i] = values[i].replaceAll("<.*?>", ""); // HTML 태그 제거
            }
        });

        // 다음 필터 또는 최종 리소스를 호출
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // 정리 작업이 필요하면 여기에 작성
    }

}
