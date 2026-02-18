/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : KakaoMapService
 * Author       : 윤재영
 * Created on   : 2025-03-11
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.service;

import com.gcp.iot.web.cc.bp.vo.KakaoLocalVO;

/**
 * [공통] 카카오 맵 외부 API 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-11</li>
 */
public interface KakaoMapService {

	/**
	 * 주소를 기반으로 위도, 경도를 요청한다.
	 * @param address 주소
	 * @return 위도, 경도가 포함된 VO
	 */
	KakaoLocalVO selectLatLotByAddress(String address);
}
