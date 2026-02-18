/*
 * Project Name : 새만금 분양정보시스템
 * File Name      : UserManageVO.java
 * Created on 2024. 7. 30.
 *
 */
package com.gcp.iot.web.ss.bbs.vo;

import java.io.Serializable;

import com.gcp.iot.web.cc.ComDefaultVO;
import org.springframework.stereotype.Component;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 공지사항 관리 VO 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 02. 28.</li>
 */
@Data
@Component
@EqualsAndHashCode(callSuper = true)
@SuppressWarnings("serial")
public class BbsVO extends ComDefaultVO implements Serializable{

	private int rnum = 0;

	/**
	 * 게시판 고유번호
	 */
	private String bbsInnb;

	/**
	 * 게시판 구분
	 */
	private String bbsSe;

	/**
	 * 게시판 상세 분류
	 */
	private String bbsDtlSe;
	/**
	 * 게시판 상세 분류명
	 */
	private String bbsDtlSeNm;

	/**
	 * 제목
	 */
	private String bbsTtl;

	/**
	 * 내용
	 */
	private String bbsCn;

	/**
	 * 답변
	 */
	private String bbsAns;

	/**
	 * 사용 여부
	 */
	private String useYn;

	/**
	 * 파일 ID
	 */
	private String fileId;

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
	 * 서비스ID
	 */
	private String bbsSrvcId;

	/**
	 * 서비스명
	 */
	private String bbsSrvcNm;
	/**
	 * 검색조건 시작일
	 */
	private String searchBeginRegDt;

	/**
	 * 검색조건 종료일
	 */
	private String searchEndRegDt;

	/**
	 * 기존파일 업데이트시 분기를 위해 추가
	 */
	private String fileExist;

	/**
	 * 검색조건 문의상태
	 */
	private String searchAnse;

	/**
	 * 검색조건 구분
	 */
	private String searchBbsDtlSe;

	/**
	 * 검색조건 서비스
	 */
	private String searchBbsSrvcId;
}
