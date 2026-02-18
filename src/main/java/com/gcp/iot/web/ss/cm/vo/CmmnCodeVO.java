/*
 * Project Name : 선박 전자증서발급시스템
 * File Name      : UserManageVO.java
 * Author          : SDH
 * Created on 2023. 3. 21.
 *
 * COPYRIGHT 2023 GMT. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.cm.vo;

import java.io.Serializable;

import javax.validation.constraints.Max;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;

import lombok.Data;

/**
 * 공통 코드 VO 클래스<br>
 * <br>
 * <li>@author SDH</li>
 * <li>@date 2023. 3. 21.</li>
 */

@Data
@SuppressWarnings("serial")
public class CmmnCodeVO implements Serializable{
	/**
	 * row number
	 */
	private int rnum = 0;

	/**
	 * 공통코드
	 */
	@NotBlank(message = "상세코드 입력은 필수입니다.")
	@Size(min = 1, max = 20, message = "최대 20글자까지 입력 가능합니다.")
	private String comCd;

	/**
	 * 그룹코드
	 */
	private String groupCd;

	/**
	 * 공통코드명
	 */
	@NotBlank(message = "상세코드명 입력은 필수입니다.")
	@Size(min = 1, max = 30, message = "최대 30글자까지 입력 가능합니다.")
	private String comCdNm;

	/**
	 * 정렬순번
	 */
	//@NotNull(message = "정렬 순서 입력은 필수입니다.")
	@Max(value = 99, message = "99 이하의 숫자만 입력 가능합니다.")
	@Positive(message = "1 이상의 숫자만 입력 가능합니다.")
	private Integer sortSn;

	/**
	 * 코드내역
	 */
	@Size(max = 500, message = "최대 500글자까지 입력 가능합니다.")
	private String cdDsctn;

	/**
	 * 기타값
	 */
	@Size(max = 100, message = "최대 100글자까지 입력 가능합니다.")
	private String etcVl;

	/**
	 * 사용여부
	 */
	private String useYn;

	/**
	 * 사용여부명
	 */
	private String useYnNm;

	/**
	 * 등록아이디
	 */
	private String regId;

	/**
	 * 등록일시
	 */
	private String regDt;

	/**
	 * 수정아이디
	 */
	private String mdfcnId;

	/**
	 * 수정일시
	 */
	private String mdfcnDt;

	/**
	 * 저장구분
	 */
	private String saveSe;

	/**
	 * 코드
	 */
	private String cd;

	/**
	 * 코드명
	 */
	private String cdNm;

	public String groupCdNm;

	/**
	 * 코드 설명
	 */
	private String cdExpln;

}
