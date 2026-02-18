/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : HistoryService
 * Author       : 윤재영
 * Created on   : 2025-04-18
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.am.service;

/**
 * [시스템 관리] 접속 통계 관리 - 공통 이력 서비스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-18</li>
 */
public interface HistoryService {

	/**
	 * 에러 발생시 시스템 로그와 공유 가능한 공통된 ID를 생성한다.
	 */
	String getHistoryId();

}
