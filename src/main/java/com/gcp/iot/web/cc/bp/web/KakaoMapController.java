/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : KakaoMapController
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

import com.gcp.iot.web.cc.bp.service.KakaoMapService;
import com.gcp.iot.web.cc.bp.vo.KakaoLocalVO;

import lombok.RequiredArgsConstructor;

/**
 * [공통] 카카오 맵 외부 API 컨트롤러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-11</li>
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/ext/kakao")
public class KakaoMapController {

	private final KakaoMapService kakaoMapService;

	/**
	 * 주소를 기반으로 위도와 경도를 요청한다.
	 * @param address 주소
	 * @return responseEntity
	 */
	@GetMapping("/selectLotLatByAddressAjax.do")
	public ResponseEntity<KakaoLocalVO> selectLotLatByAddressAjax(@RequestParam String address) {
		return ResponseEntity.ok(kakaoMapService.selectLatLotByAddress(address));
	}
}
