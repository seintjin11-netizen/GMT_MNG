/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : VerificationCodeScheduler
 * Author       : 윤재영
 * Created on   : 2025-04-22
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.sc;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [공통] 인증코드 스케줄러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-22</li>
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class VerificationCodeScheduler {

//	private final VerificationCodeManageMapper verificationCodeManageMapper;
//
//	/**
//	 * 매 시, 만료된 인증코드를 삭제한다.
//	 */
//	@Scheduled(cron = "0 0 0/1 * * *")
//	public void deleteExpiredVerificationCode() {
//		log.info("[Verification Code Scheduler] delete expired verification code job run");
//		verificationCodeManageMapper.deleteExpiredVerificationCode();
//	}
}
