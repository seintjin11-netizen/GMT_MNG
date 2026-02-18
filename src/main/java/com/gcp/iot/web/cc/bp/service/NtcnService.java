/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : NtcnService
 * Author       : 윤재영
 * Created on   : 2025-04-17
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.service;

import com.gcp.iot.web.cc.bp.vo.NtcnInfoVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

/**
 * [공통] 알림 관련 기능 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-17</li>
 */
public interface NtcnService {

	/**
	 * 시스템 알림 정보를 등록 및 알림을 전송한다.
	 * @param ntcnInfoVO 알림 정보 VO
	 */
	void createSystemNtcn(NtcnInfoVO ntcnInfoVO);

	/**
	 * 이메일 알림 정보를 등록 및 이메일을 전송한다.
	 * @param ntcnInfoVO 알림 정보 VO
	 * @param loginVO 로그인 사용자 VO
	 */
	void createEmailNtcn(NtcnInfoVO ntcnInfoVO, LoginVO loginVO);
}
