/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ServiceStatisticsService.java
 * Author       : 송백호
 * Created on 2025. 04. 21.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.sm.ss.service;

import com.gcp.iot.web.ua.ul.vo.LoginVO;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * [서비스관리]서비스 통계 서비스 인터페이스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 04. 21.</li>
 */
public interface ServiceStatisticsService {

    /**
     * 서비스 이름 조회
     * @param searchMap
     * @return String
     * @exception SQLException
     */
    String selectSrvcNmById(Map<String, Object> searchMap) throws SQLException;

    /**
     * 서비스 데이터 통계 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    List<EgovMap> selectServiceDataStatisticsList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException;

    /**
     * 서비스 데이터 통계 총 개수 조회
     * @param searchMap
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    int selectServiceDataStatisticsListCnt(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException;

    /**
     * 서비스 차트 데이터 통계 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    List<EgovMap> selectServiceDataStatisticsChartList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException;

    /**
     * 서비스 데이터 수집 목록 건수 엑셀 다운로드
     * @param loginVO
     * @param searchMap
     * @param request
     * @param response
     * @exception Exception
     */
    void downloadServiceDataStatisticsExcel(LoginVO loginVO, Map<String, Object> searchMap, HttpServletRequest request, HttpServletResponse response) throws Exception;

    /**
     * 서비스 알람(이벤트) 통계 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    List<EgovMap> selectServiceAlarmStatisticsList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException;

    /**
     * 서비스 알람(이벤트) 통계 조회
     * @param loginVO
     * @param searchMap
     * @return int
     * @exception SQLException
     */
    int selectServiceAlarmStatisticsListCnt(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException;

    /**
     * 서비스 차트 알람(이벤트) 통계 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    List<EgovMap> selectServiceAlarmStatisticsChartList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException;

    /**
     * 서비스 알람(이벤트) 발송 목록 건수 엑셀 다운로드
     * @param loginVO
     * @param searchMap
     * @param request
     * @param response
     * @exception Exception
     */
    void downloadServiceAlarmStatisticsExcel(LoginVO loginVO, Map<String, Object> searchMap, HttpServletRequest request, HttpServletResponse response) throws Exception;

    /**
     * 서비스 제어 실행 통계 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    List<EgovMap> selectServiceControlStatisticsList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException;

    /**
     * 서비스 제어 실행 통계 조회
     * @param loginVO
     * @param searchMap
     * @return int
     * @exception SQLException
     */
    int selectServiceControlStatisticsListCnt(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException;

    /**
     * 서비스 차트 제어 실행 통계 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    List<EgovMap> selectServiceControlStatisticsChartList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException;

    /**
     * 서비스 제어 실행 목록 건수 엑셀 다운로드
     * @param loginVO
     * @param searchMap
     * @param request
     * @param response
     * @exception Exception
     */
    void downloadServiceControlStatisticsExcel(LoginVO loginVO, Map<String, Object> searchMap, HttpServletRequest request, HttpServletResponse response) throws Exception;

    /**
     * 대시보드 서비스 데이터 통계 차트 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    List<EgovMap> selectDashboardServiceDataStatisticsChartList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException;

    /**
     * 대시보드 서비스 제어 실행 현황 차트 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    List<EgovMap> selectDashboardServiceControlStatisticsChartList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException;

}
