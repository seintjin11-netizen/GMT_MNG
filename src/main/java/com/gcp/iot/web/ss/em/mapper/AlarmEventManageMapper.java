/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : AlarmEventManageMapper
 * Author       : 윤재영
 * Created on   : 2025-04-03
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.em.mapper;

import java.util.List;
import java.util.Map;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import com.gcp.iot.web.cc.bp.vo.NtcnInfoVO;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.ss.em.vo.AlarmEventConditionManageVO;
import com.gcp.iot.web.ss.em.vo.AlarmEventDowVO;
import com.gcp.iot.web.ss.em.vo.AlarmEventManageVO;
import com.gcp.iot.web.ss.em.vo.AlarmEventUrlVO;
import com.gcp.iot.web.ss.um.vo.UserManageVO;

/**
 * [알람(이벤트) 관리] 알람(이벤트) 관리 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-03</li>
 */
@Mapper
public interface AlarmEventManageMapper {

	/**
	 * 알람(이벤트) 목록을 조회한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 목록
	 */
	List<AlarmEventManageVO> selectAlarmEventList(AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트) 목록을 기기 아이디로 조회한다.
	 * @param deviceManageVO 알람(이벤트) Vo
	 * @return 알람(이벤트) 목록
	 */
	List<AlarmEventManageVO> selectAlarmEventListByDvcId(DeviceManageVO deviceManageVO);

	/**
	 * 알람(이벤트)을 조회한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트)
	 */
	AlarmEventManageVO selectAlarmEvent(AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트)에서 설정한 요일 목록을 조회한다.
	 * @param srvcNtcnId 알람(이벤트) 아이디
	 * @return 알람(이벤트) 설정 요일 목록
	 */
	List<AlarmEventDowVO> selectDowListByAlarmEventId(String srvcNtcnId);

	/**
	 * 알람(이벤트)의 대상 기기 목록을 조회한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 대상 기기 목록
	 */
	List<DeviceManageVO> selectTrgtDvcListByAlarmEventId(AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트)의 조건 목록을 조회한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 조건 목록
	 */
	List<AlarmEventConditionManageVO> selectConditionListByAlarmEventId(AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트)의 대상 사용자 목록을 조회한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 대상 사용자 목록
	 */
	List<UserManageVO> selectTrgtUserListByAlarmEventId(AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트)의 수신 이메일 목록을 조회한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) url 목록
	 */
	List<AlarmEventUrlVO> selectUrlListByAlarmEventId(AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트)을 등록한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 */
	void createAlarmEvent(AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트)를 수정한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 */
	void updateAlarmEvent(AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트)을 삭제한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 */
	void deleteAlarmEvent(AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트) 목록을 삭제한다.
	 * @param alarmEventManageVOList 알람(이벤트) 아이디 목록
	 */
	void deleteAlarmEventList(List<AlarmEventManageVO> alarmEventManageVOList);

	/**
	 * 알람(이벤트) 발생 이력 목록을 조회한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 발생 이력 목록
	 */
	List<NtcnInfoVO> selectAlarmEventHistoryList(AlarmEventManageVO alarmEventManageVO);

	/**
	 * 최근 발생한 알람(이벤트) 이력 5개를 조회한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 발생 이력 목록
	 */
	List<NtcnInfoVO> selectTop5RecentAlarmEventHistoryList(AlarmEventManageVO alarmEventManageVO);

	/**
	 * 알람(이벤트) 목록을 엑셀 다운로드 유틸 파라미터 형식에 맞게 조회한다.
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알람(이벤트) 목록
	 */
	List<Map<String, Object>> selectAlarmEventListExcel(AlarmEventManageVO alarmEventManageVO);
}
