/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : HistoryServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-04-18
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.am.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.ss.am.mapper.HistoryMapper;
import com.gcp.iot.web.ss.am.service.HistoryService;

import lombok.RequiredArgsConstructor;

/**
 * [시스템 관리] 접속 통계 관리 - 공통 이력 서비스 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-18</li>
 */
@Service
@RequiredArgsConstructor
public class HistoryServiceImpl implements HistoryService {

	private final HistoryMapper historyMapper;

	/**
	 * 에러 발생시 시스템 로그와 공유 가능한 공통된 ID를 생성한다.
	 * 트랜잭션을 분리하여 서비스에서 서비스를 호출하더라도 Duplicated Key Exception 을 방지한다.
	 */
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	@Override
	public String getHistoryId() {
		return historyMapper.createHistoryId();
	}
}
