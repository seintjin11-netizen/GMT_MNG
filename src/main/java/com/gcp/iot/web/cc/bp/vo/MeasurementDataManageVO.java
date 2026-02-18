/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : MeasurementDataManageVO
 * Author       : 윤재영
 * Created on   : 2025-04-15
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.vo;

import java.io.Serializable;

import com.gcp.iot.web.cc.ComDefaultVO;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * [공통] 측정 데이터 관리 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-15</li>
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MeasurementDataManageVO extends ComDefaultVO implements Serializable {

	private static final long serialVersionUID = 3156796932315335433L;

	/**
	 * 번호
	 */
	private int rnum = 0;

	/**
	 * 측정데이터아이디
	 */
	private String msrmtDataId;

	/**
	 * 기기아이디
	 */
	private String dvcId;

	/**
	 * cin ri
	 */
	private String ri;

	/**
	 * 측정값
	 */
	private String msrmtVl;

	/**
	 * 보정종류
	 */
	private String crctKnd;

	/**
	 * 보정적용값
	 */
	private String crctAplcnVl;

	/**
	 * 측정데이터장애여부
	 */
	private String msrmtDataDsbltyYn;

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

	/**
	 * 수정일시
	 */
	private String mdfcnDt;

	/**
	 * 수정아이디
	 */
	private String mdfcnId;

}
