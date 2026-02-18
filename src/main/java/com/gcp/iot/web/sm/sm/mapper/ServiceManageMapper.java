/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ServiceManageMapper.java
 * Author       : 송백호
 * Created on 2025. 02. 11.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.sm.sm.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;

import com.gcp.iot.web.sm.sm.vo.ServiceManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

/**
 * [서비스관리]서비스 관리 매퍼 인터페이스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 11.</li>
 */
@Mapper
public interface ServiceManageMapper {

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
     * @return List<ServiceManageVO>
     * @exception SQLException
     */
    List<ServiceManageVO> selectServiceList(ServiceManageVO searchVO) throws SQLException;

    /**
     * 서비스 상세 조회
     * @param searchVO
     * @return ServiceManageVO
     * @exception SQLException
     */
    ServiceManageVO selectService(ServiceManageVO searchVO) throws SQLException;

    /**
     * 사용자관리 서비스목록 조회
     * @return
     * @throws SQLException
     */
    List<EgovMap> selectUserServiceList() throws SQLException;

    /**
     * 사용자에게 부여된 서비스 목록을 조회한다.
     * @return 사용자에게 부여된 서비스 목록
     * @throws SQLException
     */
    List<EgovMap> selectAssignedServiceList(LoginVO loginVO) throws SQLException;

    /**
     * 선택 서비스를 이용할 수 있는 유저 목록을 조회한다.
     * @param serviceManageVO 서비스 관리 VO
     * @return 사용자 목록
     * @throws SQLException
     */
    List<EgovMap> selectServiceUserList(ServiceManageVO serviceManageVO) throws SQLException;

    /**
     * 서비스 단일 삭제
     * @param serviceManageVO
     * @return int
     * @exception SQLException
     */
    int deleteService(ServiceManageVO serviceManageVO) throws SQLException;

    /**
     * 서비스 다중 삭제
     * @param deleteServiceVOList
     * @return int
     * @exception SQLException
     */
    int deleteServiceList(List<ServiceManageVO> deleteServiceVOList) throws SQLException;

    /**
     * 서비스 항목 중복검사
     * @param checkDuplicateMap
     * @return int
     * @exception SQLException
     */
    int checkDuplicateService(Map<String, String> checkDuplicateMap) throws SQLException;

    /**
     * 서비스 등록/수정
     * @param serviceManageVO
     * @return int
     * @exception SQLException
     */
    int processService(ServiceManageVO serviceManageVO) throws SQLException;

    /**
     * 데이터 모델 서비스 리스트 조회
     * @return
     * @throws SQLException
     */
    List<ServiceManageVO> selectServiceDataModelList() throws SQLException;

    /**
     * 대시보드 서비스 리스트 조회
     * @param serviceManageVO
     * @return List<ServiceManageVO>
     * @throws SQLException
     */
    List<ServiceManageVO> selectDashboardServiceList(ServiceManageVO serviceManageVO) throws SQLException;

    /**
     * 서비스 목록을 엑셀 다운로드 형식에 맞게 조회한다.
     * @param serviceManageVO 서비스 관리 VO
     * @return list
     * @throws SQLException exception
     */
    List<Map<String, Object>> selectServiceListExcel(ServiceManageVO serviceManageVO) throws SQLException;
}
