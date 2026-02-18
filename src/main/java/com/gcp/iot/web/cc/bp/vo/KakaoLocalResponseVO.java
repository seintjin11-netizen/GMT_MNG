/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : KakaoLocalResponseVO
 * Author       : 윤재영
 * Created on   : 2025-03-11
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.vo;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

/**
 * [공통] 카카오 로컬 API 응답 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-11</li>
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class KakaoLocalResponseVO {

	/**
	 * 카카오 API 응답 documents 리스트 필드
	 */
	@JsonProperty("documents")
	private List<KakaoLocalVO> documents;
}
