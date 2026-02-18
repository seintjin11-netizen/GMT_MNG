/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : KakaoMapServiceImpl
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
import com.gcp.iot.web.cc.bp.service.KakaoMapService;
import com.gcp.iot.web.cc.bp.vo.KakaoLocalResponseVO;
import com.gcp.iot.web.cc.bp.vo.KakaoLocalVO;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;

import lombok.extern.slf4j.Slf4j;

/**
 * [공통] 카카오 맵 외부 API 서비스 구현체 <br>
 * 외부 API 는 별개의 트랜잭션으로 분리한다. <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-11</li>
 */
@Slf4j
@Service
@Transactional(propagation = Propagation.REQUIRES_NEW)
public class KakaoMapServiceImpl implements KakaoMapService {

	private static final String KAKAO_ADDRESS_API_URL = "https://dapi.kakao.com/v2/local/search/address.json?query=";
	private static final String KAKAO_KEYWORD_API_URL = "https://dapi.kakao.com/v2/local/search/keyword.json?query=";

	@Value("${kakao.rest.api.key}")
	private String KAKAO_API_KEY;

	/**
	 * 주소를 기반으로 위도, 경도를 요청한다. <br>
	 * ref. <a href="https://developers.kakao.com/docs/latest/ko/local/dev-guide">Kakao API Docs</a> <br>
	 * @param address 주소
	 * @return 위도, 경도가 포함된 VO <br>
	 */
	@Override
	public KakaoLocalVO selectLatLotByAddress(String address) {
		// 1차 시도: 주소 검색
		KakaoLocalVO result = searchByAddress(address);
		
		// 주소 검색 실패 시 키워드 검색으로 재시도
		if (result == null) {
			log.info("[Kakao API] 주소 검색 실패, 키워드 검색으로 재시도: {}", address);
			result = searchByKeyword(address);
		}
		
		if (result == null) {
			log.warn("[Kakao API] 주소를 찾을 수 없습니다. 사용자가 직접 좌표를 입력해야 합니다: {}", address);
			throw new EyesBoxException(ErrorCode.LOCATION_INVALID);
		}
		
		return result;
	}
	
	/**
	 * 주소 검색 API로 좌표를 조회한다.
	 * @param address 주소
	 * @return 위도, 경도가 포함된 VO (실패 시 null)
	 */
	private KakaoLocalVO searchByAddress(String address) {
		try {
			String url = KAKAO_ADDRESS_API_URL + address;
			log.debug("[Kakao Address API] 요청 URL: {}", url);
			
			HttpHeaders headers = new HttpHeaders();
			headers.set("Authorization", "KakaoAK " + KAKAO_API_KEY);
			Map<String, Object> data = new HashMap<>();
			HttpEntity<Map<String, Object>> request = new HttpEntity<>(data, headers);

			String jsonString = ApiUtil.apiGet(url, request);
			log.debug("[Kakao Address API] 응답: {}", jsonString);
			
			ObjectMapper objectMapper = new ObjectMapper();
			KakaoLocalResponseVO result = objectMapper.readValue(jsonString, KakaoLocalResponseVO.class);

			if (!result.getDocuments().isEmpty()) {
				log.info("[Kakao Address API] 검색 성공: {}", address);
				return result.getDocuments().get(0);
			} else {
				log.info("[Kakao Address API] 검색 결과 없음: {}", address);
			}
		} catch (Exception e) {
			log.warn("[Kakao Address API] 조회 실패 - 주소: {}, 에러: {}", address, e.getMessage());
		}
		return null;
	}
	
	/**
	 * 키워드 검색 API로 좌표를 조회한다.
	 * @param keyword 검색 키워드
	 * @return 위도, 경도가 포함된 VO (실패 시 null)
	 */
	private KakaoLocalVO searchByKeyword(String keyword) {
		try {
			String url = KAKAO_KEYWORD_API_URL + keyword;
			log.debug("[Kakao Keyword API] 요청 URL: {}", url);
			
			HttpHeaders headers = new HttpHeaders();
			headers.set("Authorization", "KakaoAK " + KAKAO_API_KEY);
			Map<String, Object> data = new HashMap<>();
			HttpEntity<Map<String, Object>> request = new HttpEntity<>(data, headers);

			String jsonString = ApiUtil.apiGet(url, request);
			log.debug("[Kakao Keyword API] 응답: {}", jsonString);
			
			ObjectMapper objectMapper = new ObjectMapper();
			KakaoLocalResponseVO result = objectMapper.readValue(jsonString, KakaoLocalResponseVO.class);

			if (!result.getDocuments().isEmpty()) {
				log.info("[Kakao Keyword API] 검색 성공: {}", keyword);
				return result.getDocuments().get(0);
			} else {
				log.info("[Kakao Keyword API] 검색 결과 없음: {}", keyword);
			}
		} catch (Exception e) {
			log.warn("[Kakao Keyword API] 조회 실패 - 키워드: {}, 에러: {}", keyword, e.getMessage());
		}
		return null;
	}
}
