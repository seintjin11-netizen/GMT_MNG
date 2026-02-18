/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : NtcnManageServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-04-23
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ic.rn.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gcp.iot.web.cc.bp.vo.NtcnVO;
import com.gcp.iot.web.ic.rn.mapper.NtcnManageMapper;
import com.gcp.iot.web.ic.rn.service.NtcnManageService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;

/**
 * [대시보드] 알림 관리 서비스 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-23</li>
 */
@Service
@RequiredArgsConstructor
public class NtcnManageServiceImpl implements NtcnManageService {

	private final NtcnManageMapper ntcnManageMapper;

	/**
	 * 사용자가 수신한 시스템 알림 목록을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @return 알림 목록
	 */
	@Override
	public List<NtcnVO> selectSysNtcnList(LoginVO loginVO) {
		NtcnVO ntcnVO = new NtcnVO();
		ntcnVO.setSndngMthd("ALARM_SYS_NTCN");
		ntcnVO.setUserId(loginVO.getUserId());

		return ntcnManageMapper.selectSysNtcnList(ntcnVO);
	}

	/**
	 * 사용자가 수신한 시스템 알림 목록 중 읽지 않은 알림의 개수를 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @return 읽지 않은 알림 개수
	 */
	@Override
	public int selectUnreadSysNtcnListCnt(LoginVO loginVO) {
		NtcnVO ntcnVO = new NtcnVO();
		ntcnVO.setSndngMthd("ALARM_SYS_NTCN");
		ntcnVO.setUserId(loginVO.getUserId());

		return ntcnManageMapper.selectUnreadSysNtcnListCnt(ntcnVO);
	}

	/**
	 * 시스템 알림의 읽음 상태를 변경한다.
	 * @param ntcnVO 알림 VO
	 */
	@Override
	public void updateReadSysNtcn(NtcnVO ntcnVO) {
		ntcnManageMapper.updateReadSysNtcn(ntcnVO);
	}

	/**
	 * 시스템 알림을 삭제한다.
	 * @param ntcnVO 알림 VO
	 */
	@Override
	public void deleteSysNtcn(NtcnVO ntcnVO) {
		ntcnManageMapper.deleteSysNtcn(ntcnVO);
	}
}
