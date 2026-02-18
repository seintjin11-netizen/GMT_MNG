/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : NtcnServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-04-17
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.service.impl;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;

import com.gcp.iot.web.cc.CryptoARIAUtil;
import com.gcp.iot.web.cc.StringUtil;
import com.gcp.iot.web.cc.bp.mapper.NtcnMapper;
import com.gcp.iot.web.cc.bp.service.MailSenderService;
import com.gcp.iot.web.cc.bp.service.NtcnService;
import com.gcp.iot.web.cc.bp.vo.NtcnInfoVO;
import com.gcp.iot.web.cc.bp.vo.NtcnVO;
import com.gcp.iot.web.ss.em.mapper.AlarmEventManageMapper;
import com.gcp.iot.web.ss.em.vo.AlarmEventManageVO;
import com.gcp.iot.web.ss.um.mapper.UserManageMapper;
import com.gcp.iot.web.ss.um.vo.UserManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [공통] 알림 관련 기능 서비스 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-17</li>
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class NtcnServiceImpl implements NtcnService {

	private final CryptoARIAUtil cryptoARIAUtil;

	private final NtcnMapper ntcnMapper;
	private final AlarmEventManageMapper alarmEventManageMapper;
	private final UserManageMapper userManageMapper;

	private final MailSenderService mailSenderService;

	/**
	 * 시스템 알림 정보를 등록 및 전송한다.
	 * @param ntcnInfoVO 알림 정보 VO
	 */
	@Override
	public void createSystemNtcn(NtcnInfoVO ntcnInfoVO) {
		// TODO: 발송방법, 발송구분 등 구체화 필요
		ntcnInfoVO.setSndngMthd("ALARM_SYS_NTCN");

		// 알람(이벤트)의 경우 발송구분을 지정하고 대상을 불러와 알림을 전송한다.
		if (!StringUtil.isEmpty(ntcnInfoVO.getSrvcNtcnId())) {
			ntcnInfoVO.setSndngSe("ALARM_EVENT");
			ntcnInfoVO.setRegId("SYSTEM");

			// 알림 정보를 저장한다.
			ntcnMapper.createNtcn(ntcnInfoVO);

			AlarmEventManageVO alarmEventManageVO = new AlarmEventManageVO();
			alarmEventManageVO.setSrvcNtcnId(ntcnInfoVO.getSrvcNtcnId());
			alarmEventManageVO = alarmEventManageMapper.selectAlarmEvent(alarmEventManageVO);
			alarmEventManageVO.setAlarmEventTargetUserManageVOList(alarmEventManageMapper.selectTrgtUserListByAlarmEventId(alarmEventManageVO));

			LocalDateTime sndngDt = LocalDateTime.now();

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
			LocalTime now = LocalTime.parse(LocalTime.now().format(formatter));

			// 수신 제한 설정 여부를 확인한다.
			if ("Y".equals(alarmEventManageVO.getRcptnLmtYn())) {
				String rcptnLmtBgngHm = alarmEventManageVO.getRcptnLmtBgngHm();
				String rcptnLmtEndHm = alarmEventManageVO.getRcptnLmtEndHm();
				rcptnLmtBgngHm = rcptnLmtBgngHm.substring(0, 2) + ":" + rcptnLmtBgngHm.substring(2);
				rcptnLmtEndHm = rcptnLmtEndHm.substring(0, 2) + ":" + rcptnLmtEndHm.substring(2);

				LocalTime lmtBgngHm = LocalTime.parse(rcptnLmtBgngHm, formatter);
				LocalTime lmtEndHm = LocalTime.parse(rcptnLmtEndHm, formatter);

				boolean isWithinRange = !now.isBefore(lmtBgngHm) && !now.isAfter(lmtEndHm);

				// 수신 제한 시간에 발생한 알람(이벤트)이라면 발송일시를 종료 시간 1초 후로 설정한다.
				if (isWithinRange) {
					sndngDt = sndngDt.withHour(lmtEndHm.getHour())
							.withMinute(lmtEndHm.getMinute())
							.withSecond(1);
				}
			}

			NtcnVO ntcnVO = NtcnVO.of(ntcnInfoVO, sndngDt.toString());

			List<UserManageVO> targetUserManageVOList = alarmEventManageVO.getAlarmEventTargetUserManageVOList();
			for (UserManageVO userManageVO : targetUserManageVOList) {
				ntcnVO.setUserId(userManageVO.getUserId());
				ntcnVO.setSndngYn("Y");

				ntcnMapper.createNtcnSendResult(ntcnVO);
				log.info("[Send System Notification] send alarm event to [{}] ntcn={}", ntcnVO.getUserId(), ntcnVO);
			}

			return;
		}

		ntcnInfoVO.setSndngSe("SYSTEM");
		ntcnMapper.createNtcn(ntcnInfoVO);

		NtcnVO ntcnVO = NtcnVO.of(ntcnInfoVO, LocalDateTime.now().toString());

		// TODO: 알림 전송 구체화 이후 조건에 따른 알림 대상 조회
		UserManageVO userManageVO = new UserManageVO();
		userManageVO.setFirstIndex(1);
		userManageVO.setRecordCountPerPage(99999);
		List<UserManageVO> userManageVOList = userManageMapper.selectUserManageList(userManageVO);
		for (UserManageVO user : userManageVOList) {
			ntcnVO.setUserId(user.getUserId());
			ntcnVO.setSndngYn("Y");

			ntcnMapper.createNtcnSendResult(ntcnVO);
			log.info("[Send System Notification] send system notification to [{}] ntcn={}", ntcnVO.getUserId(), ntcnVO);
		}
	}

	/**
	 * 이메일 알림 정보를 등록 및 이메일을 전송한다.
	 * @param ntcnInfoVO 알림 정보 VO
	 * @param loginVO 로그인 사용자 VO
	 */
	@Override
	public void createEmailNtcn(NtcnInfoVO ntcnInfoVO, LoginVO loginVO) {
		ntcnInfoVO.setSndngMthd("ALARM_EMAIL");

		// 알람(이벤트)의 경우 발송구분을 지정하고 대상을 불러와 이메일을 전송한다.
		if (!StringUtil.isEmpty(ntcnInfoVO.getSrvcNtcnId())) {
			ntcnInfoVO.setSndngSe("ALARM_EVENT");
			ntcnInfoVO.setRegId("SYSTEM");

			ntcnMapper.createNtcn(ntcnInfoVO);

			AlarmEventManageVO alarmEventManageVO = new AlarmEventManageVO();
			alarmEventManageVO.setSrvcNtcnId(ntcnInfoVO.getSrvcNtcnId());
			alarmEventManageVO = alarmEventManageMapper.selectAlarmEvent(alarmEventManageVO);
			alarmEventManageVO.setAlarmEventTargetUserManageVOList(alarmEventManageMapper.selectTrgtUserListByAlarmEventId(alarmEventManageVO));

			LocalDateTime sndngDt = LocalDateTime.now();

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
			LocalTime now = LocalTime.parse(LocalTime.now().format(formatter));

			// 수신 제한 설정 여부를 확인한다.
			boolean isWithinRange = false;
			if ("Y".equals(alarmEventManageVO.getRcptnLmtYn())) {
				LocalTime lmtBgngHm = LocalTime.parse(alarmEventManageVO.getRcptnLmtBgngHm(), formatter);
				LocalTime lmtEndHm = LocalTime.parse(alarmEventManageVO.getRcptnLmtEndHm(), formatter);

				isWithinRange = !now.isBefore(lmtBgngHm) && !now.isAfter(lmtEndHm);

				// 수신 제한 시간에 발생한 알람(이벤트)이라면 발송일시를 종료 시간 1초 후로 설정한다.
				if (isWithinRange) {
					sndngDt = sndngDt.withHour(lmtEndHm.getHour())
							.withMinute(lmtEndHm.getMinute())
							.withSecond(1);
				}
			}

			List<UserManageVO> targetUserManageVOList = alarmEventManageVO.getAlarmEventTargetUserManageVOList();
			for (UserManageVO userManageVO : targetUserManageVOList) {
				NtcnVO ntcnVO = NtcnVO.of(ntcnInfoVO, sndngDt.toString());
				ntcnVO.setUserId(userManageVO.getUserId());
				// 이메일 전송 시 읽음 여부를 Y로 설정한다.
				ntcnVO.setIdntyYn("Y");

				// 사용자 이메일이 존재하지 않는다면 하위 로직을 건너뛴다.
				if (StringUtil.isEmpty(userManageVO.getEmlAddrEncpt())) {
					log.info("[Send Email Notification] skipped sending alarm event: user email is empty userId={}", ntcnVO.getUserId());
					continue;
				}
				ntcnVO.setEmail(cryptoARIAUtil.decryptData(userManageVO.getEmlAddrEncpt()));
				ntcnVO.setSndngCn(ntcnVO.getSndngCn().replace("${name}", userManageVO.getUserNm()));

				if (!isWithinRange) {
					ntcnVO.setSndngYn("Y");
					ntcnMapper.createNtcnSendResult(ntcnVO);

					mailSenderService.sendMail(ntcnVO);
				} else {
					ntcnVO.setSndngYn("N");
					ntcnMapper.createNtcnSendResult(ntcnVO);
				}
			}

			return;
		}

		ntcnMapper.createNtcn(ntcnInfoVO);

		NtcnVO ntcnVO = NtcnVO.of(ntcnInfoVO, LocalDateTime.now().toString());
		ntcnVO.setUserId(loginVO.getUserId());

		// 사용자 이메일이 존재하지 않는다면 하위 로직을 건너뛴다.
		if (StringUtil.isEmpty(loginVO.getEmail())) {
			log.info("[Send Email Notification] skipped sending email notification: user email is empty userId={}", ntcnVO.getUserId());
			return;
		}

		ntcnVO.setEmail(loginVO.getEmail());
		ntcnVO.setSndngYn("Y");
		// 이메일 전송 시 읽음 여부를 Y로 설정한다.
		ntcnVO.setIdntyYn("Y");
		ntcnMapper.createNtcnSendResult(ntcnVO);

		mailSenderService.sendMail(ntcnVO);
	}
}
