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
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public class LoginHistoryVO extends ComDefaultVO implements Serializable {

	private static final long serialVersionUID = -3156796933699336234L;

	/**
	 * 번호
	 */
	private int rnum = 0;

	/**
	 * 로그인이력아이디
	 */
	private String lgnHstryId;

	/**
	 * 사용자 아이디
	 */
	private String userId;

	/**
	 * 로그인 아이피
	 */
	private String lgnIp;

	/**
	 * 로그인 브라우저
	 */
	private String lgnBrwsr;

	/**
	 * 로그인 일시
	 */
	private String lgnDt;

	/**
	 * 등록 일시
	 */
	private String regDt;
}
