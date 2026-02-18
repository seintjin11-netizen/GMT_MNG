/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : GoogleElevationResponseVO
 * Author       : 윤재영
 * Created on   : 2025-03-11
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.vo;

import java.util.List;

import lombok.Data;

/**
 * [공통] 구글 고도 API 응답 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-11</li>
 */
@Data
public class GoogleElevationResponseVO {

	/**
	 * 결과
	 */
	private String status;

	/**
	 * API 응답
	 */
	private List<GoogleElevationVO> results;

}
