/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceStatusService
 * Author       : 윤재영
 * Created on   : 2025-04-29
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ic.ps.service;

import com.gcp.iot.web.ic.ps.vo.DeviceStatusVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

/**
 * [대시보드] 전체 / 특정 서비스 기기 현황 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-29</li>
 */
public interface DeviceStatusService {

	/**
	 * 기기 현황 정보를 조회한다.
	 * @param deviceStatusVO 기기현황 VO
	 * @param loginVO 로그인 사용자 VO
	 * @return 기기현황 VO
	 */
	DeviceStatusVO selectServiceDeviceStatus(DeviceStatusVO deviceStatusVO, LoginVO loginVO) throws Exception;

}
