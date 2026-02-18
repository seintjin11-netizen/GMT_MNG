/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : NtcnMapper
 * Author       : 윤재영
 * Created on   : 2025-04-17
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.mapper;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import com.gcp.iot.web.cc.bp.vo.NtcnInfoVO;
import com.gcp.iot.web.cc.bp.vo.NtcnVO;

/**
 * [공통] 알림 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-17</li>
 */
@Mapper
public interface NtcnMapper {

	/**
	 * 시스템 알림 정보를 등록한다.
	 * @param ntcnInfoVO 알림 정보 VO
	 */
	void createNtcn(NtcnInfoVO ntcnInfoVO);

	/**
	 * 발송결과내역과 알림발송자정보를 등록한다.
	 * @param ntcnVO 알림 VO
	 */
	void createNtcnSendResult(NtcnVO ntcnVO);

	/**
	 * 발송결과내역을 변경한다.
	 * @param ntcnVO 알림 VO
	 */
	void updateNtcnSendResult(NtcnVO ntcnVO);
}
