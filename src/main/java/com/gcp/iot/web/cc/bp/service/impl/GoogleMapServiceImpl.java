/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : GoogleMapServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-03-11
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.service.impl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gcp.iot.web.cc.ApiUtil;
import com.gcp.iot.web.cc.bp.service.GoogleMapService;
import com.gcp.iot.web.cc.bp.vo.GoogleElevationResponseVO;
import com.gcp.iot.web.cc.bp.vo.GoogleElevationVO;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;

import lombok.extern.slf4j.Slf4j;

/**
 * [공통] 구글 맵 외부 API 서비스 구현체 <br>
 * 외부 API 는 별개의 트랜잭션으로 분리한다. <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-11</li>
 */
@Slf4j
@Service
@Transactional(propagation = Propagation.REQUIRES_NEW)
public class GoogleMapServiceImpl implements GoogleMapService {

	private static final String GOOGLE_ELEVATION_API_URL = "https://maps.googleapis.com/maps/api/elevation/json?locations=";

	@Value("${google.rest.api.key}")
	private String GOOGLE_API_KEY;

	/**
	 * 위도, 경도를 기반으로 고도를 요청한다. <br>
	 * ref. <a href="https://developers.google.com/maps/documentation/elevation/overview">Google API Docs</a> <br>
	 * @param latLot 위도, 경도
	 * @return 위도, 경도, 요청 정보 VO
	 */
	@Override
	public GoogleElevationVO selectAltitudeByLatLot(String latLot) {
		StringBuilder url = new StringBuilder(GOOGLE_ELEVATION_API_URL);
		url.append(latLot);
		url.append("&key=").append(GOOGLE_API_KEY);

		HttpHeaders headers = new HttpHeaders();
		Map<String, Object> data = new HashMap<>();
		HttpEntity<Map<String, Object>> request = new HttpEntity<>(data, headers);

		String jsonString = ApiUtil.apiGet(url.toString(), request);

		ObjectMapper objectMapper = new ObjectMapper();

		GoogleElevationResponseVO result;
		try {
			result = objectMapper.readValue(jsonString, GoogleElevationResponseVO.class);
		} catch (Exception e) {
			log.info("[Google API Exception Occur] {}", e.getMessage());
			throw new EyesBoxException(ErrorCode.GOOGLE_ELEVATION_PASRSE_FAIL);
		}

		return result.getResults().get(0);
	}
}
