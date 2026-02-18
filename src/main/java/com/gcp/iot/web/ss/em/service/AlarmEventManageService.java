/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : AlarmEventManageService
 * Author       : 윤재영
 * Created on   : 2025-04-03
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.em.service;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.gcp.iot.web.cc.bp.vo.NtcnInfoVO;
import com.gcp.iot.web.ss.em.vo.AlarmEventManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

/**
 * [알람(이벤트) 관리] 알람(이벤트) 관리 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-03</li>
 */
public interface AlarmEventManageService {

	/**
	 * 알람(이벤트) 목록을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 목록
	 */
	List<AlarmEventManageVO> selectAlarmEventList(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트)을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트)
	 */
	AlarmEventManageVO selectAlarmEvent(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트)를 등록한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 */
	void createAlarmEvent(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트)를 수정한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 */
	void updateAlarmEvent(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트)을 삭제한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 */
	void deleteAlarmEvent(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트) 목록을 삭제한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVOList 알람(이벤트) 목록
	 */
	void deleteAlarmEventList(LoginVO loginVO, List<AlarmEventManageVO> alarmEventManageVOList);

	/**
	 * 알람(이벤트) 발생 이력 목록을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 발생 이력 목록
	 */
	List<NtcnInfoVO> selectAlarmEventHistoryList(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO);

	/**
	 * 최근 발생한 알람(이벤트) 이력 5개를 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 발생 이력 목록
	 */
	List<NtcnInfoVO> selectTop5RecentAlarmEventHistoryList(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트) 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @param request request
	 * @param response response
	 */
	void downloadAlarmEventExcel(LoginVO loginVO, AlarmEventManageVO alarmEventManageVO, HttpServletRequest request, HttpServletResponse response);
}
