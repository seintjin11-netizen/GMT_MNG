/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FaultManageService.java
 * Author       : 송백호
 * Created on 2025. 04. 15.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.fm.fs.service;

import com.gcp.iot.web.fm.fs.vo.FaultManageVO;
import com.gcp.iot.web.fm.fs.vo.FaultResponseHistoryVO;
import com.gcp.iot.web.sm.sm.vo.ServiceManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.List;

/**
 * [장애관리]장애 관리 서비스 인터페이스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 04. 15.</li>
 */
public interface FaultManageService {

    /**
     * 장애 관리 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<FaultManageVO>
     * @exception SQLException
     */
    List<FaultManageVO> selectFaultList(FaultManageVO searchVO, LoginVO loginVO) throws SQLException;

    /**
     * 장애 관리 목록 총 개수 조회
     * @param searchVO
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    int selectFaultListCnt(FaultManageVO searchVO, LoginVO loginVO) throws SQLException;

    /**
     * 장애 목록 엑셀 다운로드
     * @param loginVO
     * @param faultManageVO
     * @param request
     * @param response
     * @exception Exception
     */
    void downloadFaultListExcel(LoginVO loginVO, FaultManageVO faultManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception;

    /**
     * 장애 데이터와 연관된 서비스 상세 조회
     * @param faultManageVO
     * @param loginVO
     * @return ServiceManageVO
     * @exception SQLException
     */
    ServiceManageVO selectService(FaultManageVO faultManageVO, LoginVO loginVO) throws SQLException;

    /**
     * 장애 장비 목록 조회
     * @param faultManageVO
     * @param loginVO
     * @return List<FaultManageVO>
     * @exception SQLException
     */
    List<FaultManageVO> selectFaultDeviceList(FaultManageVO faultManageVO, LoginVO loginVO) throws SQLException;

    /**
     * 장애 대응 이력 목록 조회
     * @param faultManageVO
     * @return List<FaultResponseHistoryVO>
     * @exception SQLException
     */
    List<FaultResponseHistoryVO> selectFaultResponseHistoryList(FaultManageVO faultManageVO) throws SQLException;

    /**
     * 장애현황 대응이력 등록
     * @param faultResponseHistoryVO
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    int createFaultResponseHistory(FaultResponseHistoryVO faultResponseHistoryVO, LoginVO loginVO) throws SQLException;

    /**
     * 장애현황 대응이력 엑셀 다운로드 AJAX
     * @param loginVO
     * @param faultManageVO
     * @param request
     * @param response
     * @exception Exception
     */
    void downloadFaultResponseHistoryListExcel(LoginVO loginVO, FaultManageVO faultManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception;
}
