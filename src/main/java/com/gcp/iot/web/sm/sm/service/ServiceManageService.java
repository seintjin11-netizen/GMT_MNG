/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ServiceManageService.java
 * Author       : 송백호
 * Created on 2025. 02. 11.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.sm.sm.service;

import com.gcp.iot.web.sm.sm.vo.ServiceManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import org.egovframe.rte.psl.dataaccess.util.EgovMap;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * [서비스관리]서비스 관리 서비스 인터페이스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 11.</li>
 */
public interface ServiceManageService {

    /**
     * 서비스 목록 총 개수 조회
     * @param searchVO
     * @return int
     * @exception SQLException
     */
    int selectServiceListCnt(ServiceManageVO searchVO) throws SQLException;

    /**
     * 서비스 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<ServiceManageVO>
     * @exception Exception
     */
    List<ServiceManageVO> selectServiceList(ServiceManageVO searchVO, LoginVO loginVO) throws Exception;

    /**
     * 서비스 상세 조회
     * @param searchVO
     * @param loginVO
     * @return ServiceManageVO
     */
    ServiceManageVO selectService(ServiceManageVO searchVO, LoginVO loginVO) throws Exception;

    /**
     * 사용자 서비스 목록 조회
     * @return  List<EgovMap>
     * @throws SQLException
     */
    List<EgovMap> selectUserServiceList() throws SQLException;

    /**
     * 사용자에게 부여된 서비스 목록을 조회한다.
     * @return
     * @throws SQLException
     */
    List<EgovMap> selectAssignedServiceList(LoginVO loginVO) throws SQLException;

    /**
     * 선택 서비스를 이용할 수 있는 유저 목록을 조회한다.
     * @param loginVO 로그인 사용자 VO
     * @param serviceManageVO 서비스 관리 VO
     * @return 사용자 목록
     * @throws Exception exception
     */
    List<EgovMap> selectServiceUserList(LoginVO loginVO, ServiceManageVO serviceManageVO) throws SQLException;

    /**
     * 서비스 단일 삭제
     * @param serviceManageVO
     * @param loginVO
     * @return int
     * @exception Exception
     */
    int deleteService(ServiceManageVO serviceManageVO, LoginVO loginVO) throws Exception;

    /**
     * 서비스 다중 삭제
     * @param deleteServiceVOList
     * @param loginVO
     * @return int
     * @exception Exception
     */
    int deleteServiceList(List<ServiceManageVO> deleteServiceVOList, LoginVO loginVO) throws Exception;

    /**
     * 서비스 항목 중복검사
     * @param checkDuplicateMap
     * @return int
     * @exception SQLException
     */
    int checkDuplicateService(Map<String, String> checkDuplicateMap) throws SQLException;

    /**
     * 서비스 등록/수정
     * @param loginVO
     * @param serviceManageVO
     * @return ServiceManageVO
     * @exception Exception
     */
    ServiceManageVO processService(ServiceManageVO serviceManageVO, LoginVO loginVO) throws Exception;

    /**
     * 데이터 모델 서비스 리스트 조회
     * @return List<ServiceManageVO>
     * @throws Exception
     */
    List<ServiceManageVO> selectServiceDataModelList() throws Exception;

    /**
     * 대시보드 서비스 리스트 조회
     * @param serviceManageVO
     * @param loginVO
     * @return List<ServiceManageVO>
     * @throws SQLException
     */
    List<ServiceManageVO> selectDashboardServiceList(ServiceManageVO serviceManageVO, LoginVO loginVO) throws SQLException;

    /**
     * 서비스 목록을 엑셀로 변환하여 다운로드한다.
     * @param loginVO 로그인 사용자 Vo
     * @param serviceManageVO 서비스 관리 VO
     * @param request request
     * @param response response
     * @throws Exception exception
     */
    void downloadServiceListExcel(LoginVO loginVO, ServiceManageVO serviceManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception;
}
