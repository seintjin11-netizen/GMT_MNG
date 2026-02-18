package com.gcp.iot.web.cc.fm.vo;

import lombok.Data;

@Data
public class DetailFileVO {

	/**
	 * 파일ID
	 */
	private String fileId;

	/**
	 * 파일순번
	 */
	private String fileSn;

	/**
	 * 파일경로
	 */
	private String filePath;

	/**
	 * 첨부파일명
	 */
	private String atchFileNm;

	/**
	 * 파일사이즈
	 */
	private Long fileSz;

	/**
	 * 파일상태
	 */
	private String fileStts;

	/**
	 * 파일확장자
	 */
	private String fileExtn;

	/**
	 * 사용여부
	 */
	private String useYn;

	/**
	 * 등록일시
	 */
	private String regDt;

	/**
	 * 등록자
	 */
	private String regId;

	/**
	 * 수정일시
	 */
	private String mdfcnDt;

	/**
	 * 수정자
	 */
	private String mdfcnId;

	/**
	 * 비고
	 */
	private String rmrk;

	/**
	 * 접근권한
	 */
	private String acsAuthrt;

	/**
	 * 수정권한
	 */
	private String mdfcnAuthrt;
}
