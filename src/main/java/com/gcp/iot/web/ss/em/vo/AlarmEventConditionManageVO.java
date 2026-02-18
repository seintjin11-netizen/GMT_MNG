/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : AlarmEventConditionManageVO
 * Author       : 윤재영
 * Created on   : 2025-04-03
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.em.vo;

import java.io.Serializable;

import javax.validation.constraints.NotBlank;

import com.gcp.iot.web.cc.ComDefaultVO;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * [알람(이벤트) 관리] 알람(이벤트) 조건 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-03</li>
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class AlarmEventConditionManageVO extends ComDefaultVO implements Serializable {

	private static final long serialVersionUID = 3156796934632336234L;

	/**
	 * 번호
	 */
	private int rnum = 0;

	/**
	 * 알람(이벤트)조건아이디
	 */
	private String srvcNtcnCndId;

	/**
	 * 알람(이벤트)아이디
	 */
	private String srvcNtcnId;

	/**
	 * 데이터모델필드
	 */
	@NotBlank(message = "데이터 모델 필드는 필수로 입력되어야 합니다.")
	private String dataMdlFld;

	/**
	 * 논리연산
	 */
	private String lgcOptiCd;

	/**
	 * 연산순서
	 */
	private int optiSeq;

	/**
	 * 범위
	 */
	private String scpCd;

	/**
	 * 시작연산조건
	 */
	private String bgngOptiCndCd;

	/**
	 * 시작연산조건기호
	 */
	private String startCondOpNm;

	/**
	 * 시작기준값
	 */
	private String bgngCrtrVl;

	/**
	 * 종료연산조건
	 */
	private String endOptiCndCd;

	/**
	 * 종료연산조건기호
	 */
	private String endCondOpNm;

	/**
	 * 종료기준값
	 */
	private String endCrtrVl;

	/**
	 * 사용여부
	 */
	private String useYn;

	/**
	 * 등록일시
	 */
	private String regDt;

	/**
	 * 등록아이디
	 */
	private String regId;
}
