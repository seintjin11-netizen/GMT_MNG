/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ContentInstanceService
 * Author       : 윤재영
 * Created on   : 2025-04-15
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.service;

import java.sql.SQLException;

import com.gcp.iot.web.vo.dvo.CinDVO;

/**
 * [공통] 플랫폼 구독 연계 CIN 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-15</li>
 */
public interface ContentInstanceService {

	/**
	 * 구독중인 컨테이너의 CIN 값을 플랫폼으로 부터 수신하여 처리한다.
	 * @param cinDVO 플랫폼 CIN VO
	 */
	void receiveCin(CinDVO cinDVO) throws SQLException;
}
