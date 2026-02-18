/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DataCollectionManageService.java
 * Author       : 송백호
 * Created on 2025. 03. 25.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.cm.service;

import com.gcp.iot.web.dm.dm.vo.DeviceExcelVO;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import org.apache.poi.ss.usermodel.Workbook;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.List;

/**
 * [기기관리]데이터 관리 서비스 인터페이스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 03. 25.</li>
 */
public interface DataCollectionManageService {

    /**
     * 데이터 관리 기기 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<DeviceManageVO>
     * @exception SQLException
     */
    List<DeviceManageVO> selectDeviceList(DeviceManageVO searchVO, LoginVO loginVO) throws SQLException;

    /**
     * 데이터 관리 기기 목록 총 개수 조회
     * @param searchVO
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    int selectDeviceListCnt(DeviceManageVO searchVO, LoginVO loginVO) throws SQLException;

    /**
     * 데이터 관리 상세 조회
     * @param deviceManageVO
     * @param loginVO
     * @return DeviceManageVO
     * @exception SQLException
     */
    DeviceManageVO selectDevice(DeviceManageVO deviceManageVO, LoginVO loginVO) throws SQLException;

    /**
     * 필터된 데이터 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<EgovMap>
     * @exception Exception
     */
    List<EgovMap> selectFilterDataCollectionList(DataModelManageVO searchVO, LoginVO loginVO) throws Exception;

    /**
     * 필터된 데이터의 컬럼 조회
     * @param filterDataList
     * @return List<EgovMap>
     * @exception Exception
     */
    List<String> getFilterDataColumnList(List<EgovMap> filterDataList) throws Exception;

    /**
     * 원문 데이터 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<EgovMap>
     * @exception Exception
     */
    List<EgovMap> selectOriginDataCollectionList(DataModelManageVO searchVO, LoginVO loginVO) throws Exception;

    /**
     * 데이터 일괄 등록 엑셀 파일 검증
     * @param loginVO
     * @param wb
     * @return DeviceExcelVO
     * @exception Exception
     */
    DeviceExcelVO validBulkDataCollection(LoginVO loginVO, Workbook wb) throws Exception;

    /**
     * 엑셀 파일 데이터 일괄 등록
     * @param loginVO
     * @param wb
     * @exception Exception
     */
    void createBulkDataCollection(LoginVO loginVO, Workbook wb) throws Exception;

    /**
     * 기기 목록 엑셀 다운로드
     * @param loginVO
     * @param deviceManageVO
     * @param request
     * @param response
     * @exception Exception
     */
    void downloadDeviceListExcel(LoginVO loginVO, DeviceManageVO deviceManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception;

    /**
     * 원문 데이터 목록 엑셀 다운로드
     * @param loginVO
     * @param originDataInfo
     * @param request
     * @param response
     * @exception Exception
     */
    void downloadOriginDataCollectionListExcel(LoginVO loginVO, EgovMap originDataInfo, HttpServletRequest request, HttpServletResponse response) throws Exception;

    /**
     * 필터 데이터 목록 엑셀 다운로드
     * @param loginVO
     * @param filterDataInfo
     * @param request
     * @param response
     * @exception Exception
     */
    void downloadFilterDataCollectionListExcel(LoginVO loginVO, EgovMap filterDataInfo, HttpServletRequest request, HttpServletResponse response) throws Exception;
}
