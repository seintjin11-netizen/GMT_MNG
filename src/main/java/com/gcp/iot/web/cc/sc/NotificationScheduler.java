/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : NotificationScheduler
 * Author       : 윤재영
 * Created on   : 2025-04-21
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.sc;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.gcp.iot.web.cc.CryptoARIAUtil;
import com.gcp.iot.web.cc.bp.mapper.NtcnMapper;
import com.gcp.iot.web.cc.bp.service.MailSenderService;
import com.gcp.iot.web.ic.rn.mapper.NtcnManageMapper;
import com.gcp.iot.web.ss.um.mapper.UserManageMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [공통] 알림 스케줄러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-21</li>
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class NotificationScheduler {

	private final CryptoARIAUtil cryptoARIAUtil;

	private final NtcnMapper ntcnMapper;
	private final NtcnManageMapper ntcnManageMapper;
	private final UserManageMapper userManageMapper;

	private final MailSenderService mailSenderService;

	/**
	 * 매 분, 전송되지 않은 이메일이 있다면 이메일을 전송한다.
	 */
	@Scheduled(cron = "0 0/1 * * * *")
	public void sendEmailNotification() {
//		log.info("[Notification Scheduler] send email notification job run");
//		NtcnVO ntcnVO = new NtcnVO();
//		ntcnVO.setSndngMthd("ALARM_EMAIL");
//		ntcnVO.setSndngDt(LocalDateTime.now().toString());
//		List<NtcnVO> pendingNtcnList = ntcnManageMapper.selectPendingNtcnList(ntcnVO);
//
//		for (NtcnVO pendingNtcn : pendingNtcnList) {
//			UserManageVO userManageVO = new UserManageVO();
//			userManageVO.setUserId(pendingNtcn.getUserId());
//			UserManageVO user = userManageMapper.selectUserManageDetail(userManageVO);
//
//			pendingNtcn.setSndngDt(LocalDateTime.now().toString());
//			pendingNtcn.setSndngYn("Y");
//			ntcnMapper.updateNtcnSendResult(pendingNtcn);
//
//			// 사용자 이메일이 존재하지 않는다면 발송여부를 Y로 바꾸고 메일을 전송하지 않는다.
//			if (StringUtil.isEmpty(user.getEmlAddrEncpt())) {
//				continue;
//			}
//
//			pendingNtcn.setEmail(cryptoARIAUtil.decryptData(user.getEmlAddrEncpt()));
//			mailSenderService.sendMail(pendingNtcn);
//		}
	}
}
