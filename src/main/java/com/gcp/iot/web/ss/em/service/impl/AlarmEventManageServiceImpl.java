/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : AlarmEventManageServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-04-03
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.em.service.impl;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.gcp.iot.web.cc.bp.vo.NtcnInfoVO;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.ss.em.mapper.AlarmEventManageMapper;
import com.gcp.iot.web.ss.em.service.AlarmEventManageService;
import com.gcp.iot.web.ss.em.vo.AlarmEventDowVO;
import com.gcp.iot.web.ss.em.vo.AlarmEventManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [알람(이벤트) 관리] 알람(이벤트) 관리 서비스 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-03</li>
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AlarmEventManageServiceImpl implements AlarmEventManageService {

	private final AlarmEventManageMapper alarmEventManageMapper;

	/**
	 * 알람(이벤트) 목록을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 목록
	 */
	@Override
	public List<AlarmEventManageVO> selectAlarmEventList(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) {
		alarmEventManageVO.setLoginUserId(loginVO.getUserId());

		return alarmEventManageMapper.selectAlarmEventList(alarmEventManageVO);
	}

	/**
	 * 알람(이벤트) 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) VO
	 */
	@Override
	public AlarmEventManageVO selectAlarmEvent(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) {
		alarmEventManageVO.setLoginUserId(loginVO.getUserId());
		AlarmEventManageVO result = alarmEventManageMapper.selectAlarmEvent(alarmEventManageVO);

		if (result.getRcptnLmtYn().equals("Y")) {
			String rcptnLmtBgngHm = result.getRcptnLmtBgngHm();
			String rcptnLmtEndHm = result.getRcptnLmtEndHm();
			result.setRcptnLmtBgngHm(rcptnLmtBgngHm.substring(0, 2) + ":" + rcptnLmtBgngHm.substring(2));
			result.setRcptnLmtEndHm(rcptnLmtEndHm.substring(0, 2) + ":" + rcptnLmtEndHm.substring(2));
		}

		result.setAlarmEventTargetDeviceManageVOList(alarmEventManageMapper.selectTrgtDvcListByAlarmEventId(alarmEventManageVO));
		result.setAlarmEventConditionManageVOList(alarmEventManageMapper.selectConditionListByAlarmEventId(alarmEventManageVO));
		result.setAlarmEventTargetUserManageVOList(alarmEventManageMapper.selectTrgtUserListByAlarmEventId(alarmEventManageVO));

		if ("Y".equals(result.getUrlRcptnYn())) {
			result.setAlarmEventUrlVOList(alarmEventManageMapper.selectUrlListByAlarmEventId(alarmEventManageVO));
		}

		return result;
	}

	/**
	 * 알람(이벤트)을 등록한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 */
	@Override
	public void createAlarmEvent(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) {
		if (alarmEventManageVO.getPrdLmtYn().equals("Y")) {
			alarmEventManageVO.setBgngYmd(alarmEventManageVO.getBgngYmd().replace("-", ""));
			alarmEventManageVO.setEndYmd(alarmEventManageVO.getEndYmd().replace("-", ""));
		}

		if (alarmEventManageVO.getRcptnLmtYn().equals("Y")) {
			alarmEventManageVO.setRcptnLmtBgngHm(alarmEventManageVO.getRcptnLmtBgngHm().replace(":", ""));
			alarmEventManageVO.setRcptnLmtEndHm(alarmEventManageVO.getRcptnLmtEndHm().replace(":", ""));
		}

		alarmEventManageVO.setLoginUserId(loginVO.getUserId());
		alarmEventManageMapper.createAlarmEvent(alarmEventManageVO);
	}

	/**
	 * 알람(이벤트)를 수정한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 */
	@Override
	public void updateAlarmEvent(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) {
		if (alarmEventManageVO.getPrdLmtYn().equals("Y")) {
			alarmEventManageVO.setBgngYmd(alarmEventManageVO.getBgngYmd().replace("-", ""));
			alarmEventManageVO.setEndYmd(alarmEventManageVO.getEndYmd().replace("-", ""));
		}

		if (alarmEventManageVO.getRcptnLmtYn().equals("Y")) {
			alarmEventManageVO.setRcptnLmtBgngHm(alarmEventManageVO.getRcptnLmtBgngHm().replace(":", ""));
			alarmEventManageVO.setRcptnLmtEndHm(alarmEventManageVO.getRcptnLmtEndHm().replace(":", ""));
		}

		alarmEventManageVO.setLoginUserId(loginVO.getUserId());
		alarmEventManageMapper.updateAlarmEvent(alarmEventManageVO);
	}

	/**
	 * 알람(이벤트)을 삭제한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 */
	@Override
	public void deleteAlarmEvent(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) {
		alarmEventManageVO.setLoginUserId(loginVO.getUserId());
		alarmEventManageMapper.deleteAlarmEvent(alarmEventManageVO);
	}

	/**
	 * 알람(이벤트) 목록을 삭제한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVOList 알람(이벤트) 아이디 목록
	 */
	@Override
	public void deleteAlarmEventList(LoginVO loginVO, List<AlarmEventManageVO> alarmEventManageVOList) {
		if (alarmEventManageVOList.isEmpty()) {
			throw new EyesBoxException(ErrorCode.ALARM_EVENT_NOT_SELECTED);
		}

		alarmEventManageVOList.get(0).setLoginUserId(loginVO.getUserId());
		alarmEventManageMapper.deleteAlarmEventList(alarmEventManageVOList);
	}

	/**
	 * 알람(이벤트) 발생 이력 목록을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 발생 이력 목록
	 */
	@Override
	public List<NtcnInfoVO> selectAlarmEventHistoryList(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) {
		alarmEventManageVO.setLoginUserId(loginVO.getUserId());
		return alarmEventManageMapper.selectAlarmEventHistoryList(alarmEventManageVO);
	}

	/**
	 * 최근 발생한 알람(이벤트) 이력 5개를 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 발생 이력 목록
	 */
	@Override
	public List<NtcnInfoVO> selectTop5RecentAlarmEventHistoryList(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO) {
		alarmEventManageVO.setLoginUserId(loginVO.getUserId());
		return alarmEventManageMapper.selectTop5RecentAlarmEventHistoryList(alarmEventManageVO);
	}

	/**
	 * 알람(이벤트) 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @param request request
	 * @param response response
	 */
	@Override
	public void downloadAlarmEventExcel(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO,
			HttpServletRequest request, HttpServletResponse response) {
		try {
			alarmEventManageVO.setLoginUserId(loginVO.getUserId());

			List<Map<String, Object>> alarmEventManageVOList = alarmEventManageMapper.selectAlarmEventListExcel(alarmEventManageVO);
			if (alarmEventManageVOList.isEmpty()) {
				throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
			}

			for (int i = 0; i < alarmEventManageVOList.size(); i++) {
				Map<String, Object> map = alarmEventManageVOList.get(i);
				List<AlarmEventDowVO> dowVOList = alarmEventManageMapper.selectDowListByAlarmEventId(map.get("srvcNtcnId").toString());
				map.put("dowList", convertDowVOListToString(dowVOList));

				String prdLmtDate = "반복";
				if ("Y".equals(map.get("prdLmtYn"))) {
					prdLmtDate = map.get("bgngYmd").toString() + " ~ " + map.get("endYmd").toString();
				}

				map.put("prdLmtDate", prdLmtDate);
			}

			String[] headerKey = {"srvcNm", "ntcnNm", "dowList", "prdLmtDate", "regDt", "mdfcnDt"};

			XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/alarm_event_list_template.xlsx"), headerKey, alarmEventManageVOList);
			ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "알람(이벤트)_목록");
		} catch (Exception e) {
			log.error("[Alarm Event Excel Download Exception Occur] ", e);
			throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
		}
	}

	/**
	 * 요일 목록 VO를 문자열로 변환한다.
	 * @param dowVOList 요일 목록 VO
	 * @return 요일 문자열 e.g) 월요일, 화요일
	 */
	private String convertDowVOListToString(List<AlarmEventDowVO> dowVOList) {
		StringBuilder sb = new StringBuilder();
		for (AlarmEventDowVO dowVO : dowVOList) {
			sb.append(dowVO.getComCdNm()).append(", ");
		}

		return sb.substring(0, sb.length() - 2);
	}
}
