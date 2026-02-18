package com.gcp.iot.web.ss.am.vo;

import java.io.Serializable;

import com.gcp.iot.web.cc.ComDefaultVO;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class VisitHistoryVO extends ComDefaultVO implements Serializable {

	private static final long serialVersionUID = -3156796933699336234L;

	/**
	 * 번호
	 */
	private Integer rnum = 0;

	/**
	 * 이력아이디
	 */
	private String vstHstryId;

	/**
	 * 방문일자
	 */
	private String vstYmd;

	/**
	 * 주제영역구분
	 */
	private String tpcRlmSe;

	/**
	 * 메뉴아이디
	 */
	private String menuId;

	/**
	 * 메뉴명
	 */
	private String menuNm;

	/**
	 * 메뉴URL
	 */
	private String menuUrl;

	/**
	 * 개수
	 */
	private String cnt;

	/**
	 * 등록일시
	 */
	private String regDt;

	/**
	 * 등록아이디
	 */
	private String regId;

	/**
	 * 검색조건시작일시
	 */
	private String searchBeginRegDt;

	/**
	 * 검색조건종료일시
	 */
	private String searchEndRegDt;
}
