/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceGroupManageService.java
 * Author       : 송백호
 * Created on 2025. 03. 19.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.gm.service;

import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.gm.vo.DeviceGroupManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * [기기관리]기기 그룹 관리 서비스 인터페이스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 03. 19.</li>
 */
public interface DeviceGroupManageService {

    /**
     * 기기 그룹 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<DeviceGroupManageVO>
     * @exception SQLException
     */
    List<DeviceGroupManageVO> selectDeviceGroupList(DeviceGroupManageVO searchVO, LoginVO loginVO) throws SQLException;

    /**
     * 기기 그룹 목록 총 개수 조회
     * @param searchVO
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    int selectDeviceGroupListCnt(DeviceGroupManageVO searchVO, LoginVO loginVO) throws SQLException;

    /**
     * 기기 그룹 내 기기 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<DeviceManageVO>
     * @exception SQLException
     */
    List<DeviceManageVO> selectGroupDeviceList(DeviceGroupManageVO searchVO, LoginVO loginVO) throws SQLException;

    /**
     * 기기 그룹 내 기기 목록 총 개수 조회
     * @param searchVO
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    int selectGroupDeviceListCnt(DeviceGroupManageVO searchVO, LoginVO loginVO) throws SQLException;

    /**
     * 기기 그룹 상세 조회
     * @param deviceGroupManageVO
     * @param loginVO
     * @return DeviceGroupManageVO
     * @exception SQLException
     */
    DeviceGroupManageVO selectDeviceGroup(DeviceGroupManageVO deviceGroupManageVO, LoginVO loginVO) throws SQLException;

    /**
     * 기기 그룹 이름 중복 체크
     * @param checkDuplicateMap
     * @return int
     * @exception SQLException
     */
    int checkDuplicateDvcGroupNm(Map<String, String> checkDuplicateMap) throws SQLException;

    /**
     * 기기 그룹 등록/수정
     * @param deviceGroupManageVO
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    int processDeviceGroup(DeviceGroupManageVO deviceGroupManageVO, LoginVO loginVO) throws SQLException;

    /**
     * 기기 그룹 리스트 삭제
     * @param deleteDeviceGroupVOList
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    int deleteDeviceGroupList(List<DeviceGroupManageVO> deleteDeviceGroupVOList, LoginVO loginVO) throws SQLException;

    void downloadDeviceGroupExcelAjax (LoginVO loginVO, DeviceGroupManageVO deviceGroupManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception;
}
