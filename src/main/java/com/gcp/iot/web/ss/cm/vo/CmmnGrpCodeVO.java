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
import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

import lombok.Data;

/**
 * 공통 그룹 코드 VO 클래스<br>
 * <br>
 * <li>@author SDH</li>
 * <li>@date 2023. 3. 21.</li>
 */
@Data
@SuppressWarnings("serial")
public class CmmnGrpCodeVO implements Serializable{

	/**
	 * row number
	 */
	private int rnum = 0;

	/**
	 * 그룹코드
	 */
	@NotBlank(message = "그룹코드 입력은 필수입니다.")
	@Size(min = 1, max = 20, message = "최대 20글자까지 입력 가능합니다.")
	private String groupCd;

	/**
	 * 코드명
	 */
	@NotEmpty(message = "그룹코드명 입력은 필수입니다.")
	@Size(min = 1, max = 30, message = "최대 30글자까지 입력 가능합니다.")
	private String groupCdNm;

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
	 * 공통코드리스트
	 */
	private List<CmmnCodeVO> cmmnCodeList;

	/**
	 * 검색 유형
	 */
	private String SearchType;
	/**
	 * 검색어
	 */
	private String searchKeyword;
}
