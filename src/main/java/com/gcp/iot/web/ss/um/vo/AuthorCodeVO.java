/*
 * Project Name : 새만금 분양정보시스템
 * File Name      : AuthorCodeVO.java
 * Created on 2024. 7. 30.
 *
 */
package com.gcp.iot.web.ss.um.vo;

import lombok.Data;

/**
 * 권한 코드 VO 클래스<br>
 * <br>
 * <li>@author SDH</li>
 * <li>@date 2023. 4. 4.</li>
 */
@Data
public class AuthorCodeVO {

	/**
	 * 권한 코드
	 */
	private String authrtCd;

	/**
	 * 권한 명
	 */
	private String authrtNm;

	/**
	 * 권한 설명
	 */
	private String authrtExpln;

	/**
	 * 등록일시
	 */
	private String regDt;

	/**
	 * 삭제여부
	 */
	private String delYn;
}
