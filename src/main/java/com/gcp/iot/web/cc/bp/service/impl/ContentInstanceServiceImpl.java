/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ContentInstanceServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-04-15
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.service.impl;

import java.sql.SQLException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.cc.JSONUtil;
import com.gcp.iot.web.cc.StringUtil;
import com.gcp.iot.web.cc.bp.mapper.MeasurementDataManageMapper;
import com.gcp.iot.web.cc.bp.service.ContentInstanceService;
import com.gcp.iot.web.cc.bp.service.NtcnService;
import com.gcp.iot.web.cc.bp.templates.MailTemplates;
import com.gcp.iot.web.cc.bp.vo.MeasurementDataManageVO;
import com.gcp.iot.web.cc.bp.vo.NtcnInfoVO;
import com.gcp.iot.web.dm.dm.mapper.DeviceManageMapper;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.mm.mapper.DataModelManageMapper;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;
import com.gcp.iot.web.ss.em.mapper.AlarmEventManageMapper;
import com.gcp.iot.web.ss.em.vo.AlarmEventConditionManageVO;
import com.gcp.iot.web.ss.em.vo.AlarmEventManageVO;
import com.gcp.iot.web.vo.dvo.CinDVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [공통] 플랫폼 구독 연계 CIN 서비스 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-15</li>
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ContentInstanceServiceImpl implements ContentInstanceService {

	private final AlarmEventManageMapper alarmEventManageMapper;
	private final DataModelManageMapper dataModelManageMapper;
	private final DeviceManageMapper deviceManageMapper;
	private final MeasurementDataManageMapper measurementDataManageMapper;

	private final NtcnService ntcnService;

	/**
	 * 구독중인 컨테이너의 CIN 값을 플랫폼으로 부터 수신하여 처리한다.
	 * @param cinDVO 플랫폼 CIN VO
	 */
	@Override
	@Transactional(rollbackFor = Exception.class)
	public void receiveCin(CinDVO cinDVO) throws SQLException {
		// 1. 플랫폼으로 부터 수신한 측정 데이터를 매니저의 측정 데이터 테이블에 저장한다.
		DeviceManageVO deviceManageVO = new DeviceManageVO();
		deviceManageVO.setRi(cinDVO.getPi().substring(0, cinDVO.getPi().lastIndexOf('/')));
		deviceManageVO = deviceManageMapper.selectDevice(deviceManageVO);

		MeasurementDataManageVO measurementDataManageVO = new MeasurementDataManageVO();
		measurementDataManageVO.setDvcId(deviceManageVO.getDvcId());
		measurementDataManageVO.setRi(cinDVO.getRi());
		measurementDataManageVO.setMsrmtVl(cinDVO.getCon());

		measurementDataManageMapper.saveMeasurementData(measurementDataManageVO);
		// 서버 부하 방지를 위해 로그를 저장하지 않고 콘솔에 출력한다.
		log.debug("[Save Content Instance To MeasurementData] measurementData = {}", measurementDataManageVO);

		// 2. 알람(이벤트)가 설정 되어있다면 알람(이벤트)를 생성한다.
		List<AlarmEventManageVO> alarmEventManageVOList = alarmEventManageMapper.selectAlarmEventListByDvcId(deviceManageVO);
		if (alarmEventManageVOList.isEmpty()) {
			return;
		}

		for (AlarmEventManageVO alarmEventElem : alarmEventManageVOList) {
			// 데이터 모델이 존재한다면, 기기 데이터모델을 조회하여 플랫폼으로 부터 수신한 CIN PI의 데이터 모델 ID와 비교한다.
			if (!StringUtil.isEmpty(alarmEventElem.getSrvcDataMdlId())) {
				DataModelManageVO dataModelManageVO = new DataModelManageVO();
				dataModelManageVO.setDvcDataMdlId(cinDVO.getPi().substring(cinDVO.getPi().lastIndexOf('/') + 1));
				dataModelManageVO = dataModelManageMapper.selectDvcDataModelByDvcDataMdlId(dataModelManageVO);

				// 기기 데이터모델이 존재하지 않거나 조회한 기기 데이터 모델의 기기 아이디, 서비스 데이터모델이 CIN 정보와 다르면 건너뛴다.
				if (dataModelManageVO == null || !dataModelManageVO.getDvcId().equals(deviceManageVO.getDvcId())
						|| !alarmEventElem.getSrvcDataMdlId().equals(dataModelManageVO.getSrvcDataMdlId())) {
					log.info("===== continue 조건 진입 =====");
					log.info("dataModelManageVO == null ? {}", (dataModelManageVO == null));

					if (dataModelManageVO != null) {
						log.info("dataModelManageVO.getDvcId() = {}", dataModelManageVO.getDvcId());
					} else {
						log.info("dataModelManageVO.getDvcId() = null (dataModelManageVO is null)");
					}

					log.info("deviceManageVO.getDvcId() = {}", deviceManageVO.getDvcId());
					log.info("alarmEventElem.getSrvcDataMdlId() = {}", alarmEventElem.getSrvcDataMdlId());

					if (dataModelManageVO != null) {
						log.info("dataModelManageVO.getSrvcDataMdlId() = {}", dataModelManageVO.getSrvcDataMdlId());
					} else {
						log.info("dataModelManageVO.getSrvcDataMdlId() = null (dataModelManageVO is null)");
					}
					continue;
				}
			}

			boolean hasAlarmEvent;

			// 사용 기간 제한이 없을 때
			if (alarmEventElem.getPrdLmtYn().equals("N")) {
				hasAlarmEvent = hasAlarmEventOccurred(alarmEventElem, cinDVO);
			} else {
				// 사용 기간 제한이 있을 때
				LocalDate nowDate = LocalDate.now();
				LocalDate bgngYmd = LocalDate.parse(alarmEventElem.getBgngYmd());
				LocalDate endYmd = LocalDate.parse(alarmEventElem.getEndYmd());

				boolean isWithinRange = !nowDate.isBefore(bgngYmd) && !nowDate.isAfter(endYmd);
				if (!isWithinRange) {
					continue;
				}

				hasAlarmEvent = hasAlarmEventOccurred(alarmEventElem, cinDVO);
			}
//			log.info("hasAlarmEvent 2222 = {}", hasAlarmEvent);
//			log.info("alarmEventElem  2222= {}", alarmEventElem);
			// TODO: 알림 전송 추가 e.g) 알림 전송 인터페이스 -> 시스템, 이메일, 문자 등 구현체
			if (hasAlarmEvent) {
				List<AlarmEventConditionManageVO> conditionManageVOList = alarmEventManageMapper.selectConditionListByAlarmEventId(alarmEventElem);
				alarmEventElem.setAlarmEventConditionManageVOList(conditionManageVOList);

				if ("Y".equals(alarmEventElem.getSysNtcnRcptnYn())) {
					NtcnInfoVO ntcnInfoVO = ofAlarmEventToSystemNotification(alarmEventElem, deviceManageVO, cinDVO);
					ntcnService.createSystemNtcn(ntcnInfoVO);
				}

				if ("Y".equals(alarmEventElem.getEmlRcptnYn())) {
					NtcnInfoVO ntcnInfoVO = ofAlarmEventToEmailNotification(alarmEventElem, deviceManageVO, cinDVO);
					ntcnService.createEmailNtcn(ntcnInfoVO, null);
				}
			}
		}
	}

	/**
	 * 알람(이벤트)의 발생 여부를 판단한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @param cinDVO 플랫폼으로 부터 수신한 CIN
	 * @return boolean
	 */
	private boolean hasAlarmEventOccurred(AlarmEventManageVO alarmEventManageVO, CinDVO cinDVO) {
		LocalDateTime now = LocalDateTime.now();
		DayOfWeek dayOfWeek = now.getDayOfWeek();
		String today = dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.US).toUpperCase();

		boolean hasDow = alarmEventManageVO.getAlarmEventDowVOList().stream()
				.anyMatch(vo -> today.equals(vo.getDowCd()));

		if (!hasDow) {
			return false;
		}

		List<AlarmEventConditionManageVO> conditionManageVOList = alarmEventManageMapper.selectConditionListByAlarmEventId(alarmEventManageVO);

		Map<String, Object> dataMap = JSONUtil.convertStringToMap(cinDVO.getCon());
		List<Boolean> orGroups = new ArrayList<>();
		List<AlarmEventConditionManageVO> currentAndGroup = new ArrayList<>();
		boolean hasAlarmEvent = false;
		for (int i = 0; i < conditionManageVOList.size(); i++) {
			AlarmEventConditionManageVO conditionManageVO = conditionManageVOList.get(i);

			currentAndGroup.add(conditionManageVO);
//			log.info("[조건검사22] currentAndGroup = {}", currentAndGroup);

			boolean isLast = (i == conditionManageVOList.size() - 1);
			boolean isOr = "OR".equals(conditionManageVO.getLgcOptiCd());

			if (isOr && isLast) {
				currentAndGroup.remove(currentAndGroup.size() - 1);
				boolean andResult = currentAndGroup.stream()
						.allMatch(cond -> evaluateSingleCondition(cond, dataMap));
				boolean orResult = evaluateSingleCondition(conditionManageVO, dataMap);



				hasAlarmEvent = andResult || orResult;
//				log.info("[조건검사] isOr && isLast 진입");
//				log.info("[조건검사] andResult = {}", andResult);
//				log.info("[조건검사] orResult = {}", orResult);
//				log.info("[조건검사] 최종 hasAlarmEvent = {}", hasAlarmEvent);
//				log.info("[조건검사] 최종 dataMap = {}", dataMap);

			} else if (isOr) {
				currentAndGroup.remove(currentAndGroup.size() - 1);
				boolean andResult = currentAndGroup.stream()
						.allMatch(cond -> evaluateSingleCondition(cond, dataMap));
				orGroups.add(andResult);
				currentAndGroup.clear();
				currentAndGroup.add(conditionManageVO);
			} else if (isLast) {
//				log.info("[조건검사] 최종 dataMap = {}", dataMap);
				boolean andResult = currentAndGroup.stream()
						.allMatch(cond -> evaluateSingleCondition(cond, dataMap));
				orGroups.add(andResult);

				hasAlarmEvent = orGroups.stream()
						.anyMatch(bool -> bool);
//				log.info("[조건검사] isLast 진입");
//				log.info("[조건검사] andResult = {}", andResult);
//				log.info("[조건검사] orGroups = {}", orGroups);
//				log.info("[조건검사] 최종 hasAlarmEvent = {}", hasAlarmEvent);
			}
		}

		return hasAlarmEvent;
	}

	/**
	 * CIN 데이터를 알람(이벤트) 조건과 비교한다.
	 * @param conditionManageVO 알람(이벤트) 조건 VO
	 * @param dataMap CIN 데이터 Map
	 * @return boolean
	 */
	private boolean evaluateSingleCondition(AlarmEventConditionManageVO conditionManageVO, Map<String, Object> dataMap) {
		Object value = dataMap.get(conditionManageVO.getDataMdlFld());
//		log.info("=== [조건 평가 시작] ======================================");
//		log.info("dataMdlFld = {}", conditionManageVO.getDataMdlFld());
//		log.info("dataMap에서 가져온 value = {}", value);
//		log.info("scpCd = {}", conditionManageVO.getScpCd());
//		log.info("bgngOptiCndCd = {}", conditionManageVO.getBgngOptiCndCd());
//		log.info("bgngCrtrVl = {}", conditionManageVO.getBgngCrtrVl());
//		log.info("endOptiCndCd = {}", conditionManageVO.getEndOptiCndCd());
//		log.info("endCrtrVl = {}", conditionManageVO.getEndCrtrVl());
		if (value == null) {
			return false;
		}

		double data;
		try {
			data = Double.parseDouble(value.toString());
		} catch (NumberFormatException e) {
			log.debug("[Evaluate Single Condition] Cannot evaluate condition: value is not a number data={}", value);
			return false;
		}
		boolean result = false;
		String scpCd = conditionManageVO.getScpCd();

		switch (scpCd) {
			case "EQL":
				result = compare(data, conditionManageVO.getEndOptiCndCd(), conditionManageVO.getEndCrtrVl());
				break;
			case "IN":
				result = compare(data, conditionManageVO.getBgngOptiCndCd(), conditionManageVO.getBgngCrtrVl())
						&& compare(data, conditionManageVO.getEndOptiCndCd(), conditionManageVO.getEndCrtrVl());
				break;
			case "OUT":
				result = compare(data, conditionManageVO.getBgngOptiCndCd(), conditionManageVO.getBgngCrtrVl())
						|| compare(data, conditionManageVO.getEndOptiCndCd(), conditionManageVO.getEndCrtrVl());
				break;
			default:
				result = false;
				break;
		}
		log.info("[조건 비교 결과] scpCd={}, data={}, 결과={}", scpCd, data, result);
		log.info("===========================================================");
		return result;
	}

	/**
	 * CIN의 값을 알람(이벤트) 조건의 연산자, 기준값과 비교한다.
	 * @param data CIN 값
	 * @param op 연산자
	 * @param baseVal 기준값
	 * @return boolean
	 */
	private boolean compare(double data, String op, String baseVal) {
		if (StringUtil.isEmpty(op) || StringUtil.isEmpty(baseVal)) {
			return false;
		}

		double val;
		try {
			val = Double.parseDouble(baseVal);
		} catch (NumberFormatException e) {
			return false;
		}

		switch (op) {
			case "EQ": return data == val;
			case "NE": return data != val;
			case "LE": return data <= val;
			case "LT": return data < val;
			case "GE": return data >= val;
			case "GT": return data > val;
			default: return false;
		}
	}

	/**
	 * 알람(이벤트)를 바탕으로 시스템 알림 정보 VO를 생성한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @param deviceManageVO 기기 VO
	 * @param cinDVO 플랫폼으로 부터 수신한 CIN
	 * @return 시스템 알림 정보 VO
	 */
	private NtcnInfoVO ofAlarmEventToSystemNotification(AlarmEventManageVO alarmEventManageVO, DeviceManageVO deviceManageVO, CinDVO cinDVO) {
		// TODO: 알람(이벤트)의 msgStng를 바탕으로 알림을 생성한다면 메소드 수정

		StringBuilder sb = new StringBuilder();
		sb.append(deviceManageVO.getDvcNm()).append("(").append(deviceManageVO.getDvcId()).append(")")
				.append("에서 알람(이벤트)이 발생했어요").append('\n').append('\n')
				.append("설정한 알람(이벤트) 조건").append('\n');

		List<AlarmEventConditionManageVO> conditionManageVOList = alarmEventManageVO.getAlarmEventConditionManageVOList();
		for (int i = 0; i < conditionManageVOList.size(); i++) {
			AlarmEventConditionManageVO conditionManageVO = conditionManageVOList.get(i);

			if (i != 0) {
				sb.append(conditionManageVO.getLgcOptiCd()).append(' ');
			}

			String dataFld = conditionManageVO.getDataMdlFld();
			String range = conditionManageVO.getScpCd();

			switch (range) {
				case "EQL":
					sb.append(dataFld).append("의 값 ")
							.append(conditionManageVO.getEndCondOpNm())
							.append(' ')
							.append(conditionManageVO.getEndCrtrVl())
							.append(' ');
					break;
				case "IN":
					sb.append(conditionManageVO.getBgngCrtrVl())
							.append(' ')
							.append(conditionManageVO.getStartCondOpNm())
							.append(' ')
							.append(dataFld).append("의 값 ")
							.append(conditionManageVO.getEndCondOpNm())
							.append(' ')
							.append(conditionManageVO.getEndCrtrVl())
							.append(' ');
					break;
				case "OUT":
					sb.append(dataFld).append("의 값 ")
							.append(conditionManageVO.getStartCondOpNm())
							.append(' ')
							.append(conditionManageVO.getBgngCrtrVl())
							.append(" 또는 ")
							.append(dataFld).append("의 값 ")
							.append(conditionManageVO.getEndCondOpNm())
							.append(' ')
							.append(conditionManageVO.getEndCrtrVl())
							.append(' ');
					break;
			}
		}
		sb.append('\n')
				.append('\n')
				.append("기기에서 수신한 값")
				.append('\n');

		Map<String, Object> dataMap = JSONUtil.convertStringToMap(cinDVO.getCon());
		List<String> dataKeySet = new ArrayList<>(dataMap.keySet());
		for (String key : dataKeySet) {
			sb.append(key).append("의 값 : ").append(dataMap.get(key)).append('\n');
		}

		NtcnInfoVO ntcnInfoVO = new NtcnInfoVO();
		ntcnInfoVO.setSrvcNtcnId(alarmEventManageVO.getSrvcNtcnId());
		ntcnInfoVO.setNtcnTtl(alarmEventManageVO.getNtcnNm());
		ntcnInfoVO.setNtcnCn(sb.toString());

		return ntcnInfoVO;
	}

	/**
	 * 알람(이벤트)를 바탕으로 이메일 알림 정보 VO를 생성한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @param deviceManageVO 기기 VO
	 * @param cinDVO 플랫폼으로 부터 수신한 CIN
	 * @return 이메일 알림 정보 VO
	 */
	private NtcnInfoVO ofAlarmEventToEmailNotification(AlarmEventManageVO alarmEventManageVO, DeviceManageVO deviceManageVO, CinDVO cinDVO) {
		// TODO: 알람(이벤트)의 msgStng를 바탕으로 알림을 생성한다면 메소드 수정

		String deviceInfo = deviceManageVO.getDvcNm() + "(" + deviceManageVO.getDvcId() + ")";

		StringBuilder sb = new StringBuilder();

		List<AlarmEventConditionManageVO> conditionManageVOList = alarmEventManageVO.getAlarmEventConditionManageVOList();
		for (int i = 0; i < conditionManageVOList.size(); i++) {
			AlarmEventConditionManageVO conditionManageVO = conditionManageVOList.get(i);

			if (i != 0) {
				sb.append(conditionManageVO.getLgcOptiCd()).append(' ');
			}

			String dataFld = conditionManageVO.getDataMdlFld();
			String range = conditionManageVO.getScpCd();

			switch (range) {
				case "EQL":
					sb.append(dataFld).append("의 값 ")
							.append(conditionManageVO.getEndCondOpNm())
							.append(' ')
							.append(conditionManageVO.getEndCrtrVl())
							.append(' ');
					break;
				case "IN":
					sb.append(conditionManageVO.getBgngCrtrVl())
							.append(' ')
							.append(conditionManageVO.getStartCondOpNm())
							.append(' ')
							.append(dataFld).append("의 값 ")
							.append(conditionManageVO.getEndCondOpNm())
							.append(' ')
							.append(conditionManageVO.getEndCrtrVl())
							.append(' ');
					break;
				case "OUT":
					sb.append(dataFld).append("의 값 ")
							.append(conditionManageVO.getStartCondOpNm())
							.append(' ')
							.append(conditionManageVO.getBgngCrtrVl())
							.append(" 또는 ")
							.append(dataFld).append("의 값 ")
							.append(conditionManageVO.getEndCondOpNm())
							.append(' ')
							.append(conditionManageVO.getEndCrtrVl())
							.append(' ');
					break;
			}
		}
		String condition = sb.toString();

		sb = new StringBuilder();
		Map<String, Object> dataMap = JSONUtil.convertStringToMap(cinDVO.getCon());
		List<String> dataKeySet = new ArrayList<>(dataMap.keySet());
		for (String key : dataKeySet) {
			sb.append(key).append("의 값 : ").append(dataMap.get(key)).append("<br/>");
		}
		String receiveData = sb.toString();

		NtcnInfoVO ntcnInfoVO = new NtcnInfoVO();
		ntcnInfoVO.setSrvcNtcnId(alarmEventManageVO.getSrvcNtcnId());
		ntcnInfoVO.setNtcnTtl("[아이스박스] " + alarmEventManageVO.getNtcnNm());
		ntcnInfoVO.setNtcnCn(MailTemplates.getAlarmEventTemplate(deviceInfo, condition, receiveData));

		return ntcnInfoVO;
	}
}
