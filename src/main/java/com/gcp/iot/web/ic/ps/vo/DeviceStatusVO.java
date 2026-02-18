/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceStatusVO
 * Author       : 윤재영
 * Created on   : 2025-04-29
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ic.ps.vo;

import com.gcp.iot.web.cc.ComDefaultVO;

import lombok.Data;

/**
 * [대시보드] 전체 / 특정 서비스 기기 현황 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-29</li>
 */
@Data
public class DeviceStatusVO extends ComDefaultVO {

	/**
	 * 서비스아이디
	 */
	private String srvcId;

	/**
	 * 서비스 RI
	 */
	private String srvcRi;

	/**
	 * 전체 기기 수
	 */
	private String dvcCount;

	/**
	 * 최근 30일 등록 기기 수
	 */
	private String regLast30Days;

	/**
	 * 최근 30일 활성화 기기 수
	 */
	private String activatedLast30Days;

	/**
	 * 최근 30일 삭제 기기 수
	 */
	private String delLast30Days;

	/**
	 * 사용만료 기기 수
	 */
	private String expired;

	/**
	 * 사용만료 30일 미만 기기 수
	 */
	private String expryWithin30Days;

	/**
	 * 활성화 기기 수
	 */
	private String activated;

	/**
	 * 비활성화 기기 수
	 */
	private String deactivated;

	/**
	 * 미사용 기기 수 (플랫폼에만 등록되어 있는 기기)
	 */
	private String notUsed;

	/**
	 * 주기보고 상태 정상 기기 수
	 */
	private String prdRptNormal;

	/**
	 * 주기보고 상태 비정상 기기 수
	 */
	private String prdRptAbnormal;
}
