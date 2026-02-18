/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : NtcnManageMapper
 * Author       : 윤재영
 * Created on   : 2025-04-21
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ic.rn.mapper;

import java.util.List;

import com.gcp.iot.web.cc.bp.vo.NtcnVO;

/**
 * [대시보드] 알림 관리 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-21</li>
 */
public interface NtcnManageMapper {

	/**
	 * 전송되지 않은(예약 혹은 수신 제한 기간 이후) 알림 목록을 조회한다.
	 * @param ntcnVO 알림 VO
	 * @return 알림 목록
	 */
	List<NtcnVO> selectPendingNtcnList(NtcnVO ntcnVO);

	/**
	 * 사용자가 수신한 시스템 알림 목록을 조회한다.
	 * @param ntcnVO 알림 VO
	 * @return 알림 목록
	 */
	List<NtcnVO> selectSysNtcnList(NtcnVO ntcnVO);

	/**
	 * 사용자가 수신한 시스템 알림 목록 중 읽지 않은 알림의 개수를 조회한다.
	 * @param ntcnVO 알림 VO
	 * @return 읽지 않은 알림 개수
	 */
	int selectUnreadSysNtcnListCnt(NtcnVO ntcnVO);

	/**
	 * 시스템 알림의 읽음 상태를 변경한다.
	 * @param ntcnVO 알림 VO
	 */
	void updateReadSysNtcn(NtcnVO ntcnVO);

	/**
	 * 시스템 알림을 삭제한다.
	 * @param ntcnVO 알림 VO
	 */
	void deleteSysNtcn(NtcnVO ntcnVO);
}
