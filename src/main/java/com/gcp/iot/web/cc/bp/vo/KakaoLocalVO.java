/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : KakaoLocalVO
 * Author       : 윤재영
 * Created on   : 2025-03-11
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import lombok.Data;

/**
 * [공통] 카카오 로컬 API 응답 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-11</li>
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
public class KakaoLocalVO {

	/**
	 * 주소
	 */
	private String addressName;

	/**
	 * 주소 타입
	 */
	private String addressType;

	/**
	 * 경도
	 */
	private String x;

	/**
	 * 위도
	 */
	private String y;
}
