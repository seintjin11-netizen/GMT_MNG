/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : MailSenderService
 * Author       : 윤재영
 * Created on   : 2025-04-18
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.service;

import javax.mail.internet.MimeMessage;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.gcp.iot.web.cc.bp.vo.NtcnVO;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [공통] 이메일 전송 서비스 클래스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-18</li>
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class MailSenderService {

	private final JavaMailSender javaMailSender;

	/**
	 * 메일을 비동기로 전송한다.
	 * @param ntcnVO 알림 VO
	 */
	@Async("mailExecutor")
	public void sendMail(NtcnVO ntcnVO) {
		MimeMessage mimeMessage = javaMailSender.createMimeMessage();
		MimeMessageHelper helper;
		try {
			helper = new MimeMessageHelper(mimeMessage, false, "utf-8");
			helper.setTo(ntcnVO.getEmail());
			helper.setSubject(ntcnVO.getSndngTtl());
			helper.setText(ntcnVO.getSndngCn(), true);
			javaMailSender.send(mimeMessage);
		} catch (Exception e) {
			log.info("[Send Mail Exception] userEmail={}\n [Trace] {}", ntcnVO.getEmail(), e.getMessage());
			throw new EyesBoxException(ErrorCode.MAIL_SEND_ERROR);
		}
		log.info("[Send Mail] userEmail={} subject={}", ntcnVO.getEmail(), ntcnVO.getSndngTtl());
	}
}
