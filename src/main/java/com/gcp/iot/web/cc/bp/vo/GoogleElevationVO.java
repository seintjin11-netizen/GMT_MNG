/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : GoogleElevationVO
 * Author       : 윤재영
 * Created on   : 2025-03-11
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.vo;

import lombok.Data;

/**
 * [공통] 구글 고도 API 응답 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-11</li>
 */
@Data
public class GoogleElevationVO {

	/**
	 * 고도
	 */
	private Double elevation;

	/**
	 * 요청 정보
	 */
	private GoogleElevationLocationVO location;

	/**
	 * 보정 고도
	 */
	private Double resolution;
}

