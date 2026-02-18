/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LoginHistoryMapper
 * Author       : 윤재영
 * Created on   : 2025-02-17
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.am.mapper;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import com.gcp.iot.web.ss.am.vo.LoginHistoryVO;

/**
 * [시스템 관리] 접속 통계 관리 - 로그인 이력 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-17</li>
 */
@Mapper
public interface LoginHistoryMapper {

	/**
	 * 로그인 이력을 등록한다. (로그인 시 SuccessHandler에서 호출)
	 * @param loginHistoryVO 로그인 이력 VO
	 */
	void createLoginHistory(LoginHistoryVO loginHistoryVO);

	/**
	 * 로그인 이력 목록을 조회한다.
	 * @param loginHistoryVO 로그인 이력 VO
	 * @return 로그인 이력 리스트
	 */
	List<LoginHistoryVO> selectLoginHistoryList(LoginHistoryVO loginHistoryVO);

	/**
	 * 로그인 이력 목록 총 개수를 조회한다.
	 * @param loginHistoryVO 로그인 이력 VO
	 * @return 목록 총 개수
	 */
	int selectLoginHistoryListCnt(LoginHistoryVO loginHistoryVO);
}
