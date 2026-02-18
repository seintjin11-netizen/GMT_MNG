/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FaultManageMapper.java
 * Author       : 송백호
 * Created on 2025. 04. 15.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.fm.fs.mapper;

import com.gcp.iot.web.fm.fs.vo.FaultManageVO;
import com.gcp.iot.web.fm.fs.vo.FaultResponseHistoryVO;
import com.gcp.iot.web.sm.sm.vo.ServiceManageVO;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * [장애관리]장애 관리 매퍼 인터페이스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 04. 15.</li>
 */
@Mapper
public interface FaultManageMapper {

    /**
     * 장애 관리 목록 조회
     * @param searchVO
     * @return List<FaultManageVO>
     * @exception SQLException
     */
    List<FaultManageVO> selectFaultList(FaultManageVO searchVO) throws SQLException;

    /**
     * 장애 관리 목록 총 개수 조회
     * @param searchVO
     * @return int
     * @exception SQLException
     */
    int selectFaultListCnt(FaultManageVO searchVO) throws SQLException;

    /**
     * 엑셀 다운로드를 위한 장애 목록 조회
     * @param faultManageVO
     * @exception SQLException
     */
    List<Map<String, Object>> selectFaultListExcel(FaultManageVO faultManageVO) throws SQLException;

    /**
     * 장애 데이터와 연관된 서비스 상세 조회
     * @param faultManageVO
     * @return ServiceManageVO
     * @exception SQLException
     */
    ServiceManageVO selectService(FaultManageVO faultManageVO) throws SQLException;

    /**
     * 장애 장비 목록 조회
     * @param faultManageVO
     * @return List<FaultManageVO>
     * @exception SQLException
     */
    List<FaultManageVO> selectFaultDeviceList(FaultManageVO faultManageVO) throws SQLException;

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
     * @return int
     * @exception SQLException
     */
    int createFaultResponseHistory(FaultResponseHistoryVO faultResponseHistoryVO) throws SQLException;

    /**
     * 엑셀 다운로드를 위한 장애현황 대응이력 목록 조회
     * @param faultManageVO
     * @exception SQLException
     */
    List<Map<String, Object>> selectFaultResponseHistoryListExcel(FaultManageVO faultManageVO) throws SQLException;
}
