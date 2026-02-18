/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : GoogleMapService
 * Author       : 윤재영
 * Created on   : 2025-03-11
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.service;

import com.gcp.iot.web.cc.bp.vo.GoogleElevationVO;

/**
 * [공통] 구글 맵 외부 API 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-11</li>
 */
public interface GoogleMapService {

	/**
	 * 위도, 경도를 기반으로 고도를 요청한다.
	 * @param latLot 위도, 경도
	 * @return 위도, 경도, 요청 정보 VO
	 */
	GoogleElevationVO selectAltitudeByLatLot(String latLot);
}
