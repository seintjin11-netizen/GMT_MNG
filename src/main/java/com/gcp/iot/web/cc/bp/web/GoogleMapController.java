/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : GoogleMapController
 * Author       : 윤재영
 * Created on   : 2025-03-11
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gcp.iot.web.cc.bp.service.GoogleMapService;
import com.gcp.iot.web.cc.bp.vo.GoogleElevationVO;

import lombok.RequiredArgsConstructor;

/**
 * [공통] 구글 맵 외부 API 컨트롤러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-11</li>
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/ext/google")
public class GoogleMapController {

	private final GoogleMapService googleMapService;

	/**
	 * 위도, 경도를 기반으로 고도를 요청한다.
	 * @param latLot 위도, 경도
	 * @return responseEntity
	 */
	@GetMapping("/selectElevationByLatLotAjax.do")
	public ResponseEntity<GoogleElevationVO> selectElevationByLatLotAjax(@RequestParam String latLot) {
		return ResponseEntity.ok(googleMapService.selectAltitudeByLatLot(latLot));
	}
}
