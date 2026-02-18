/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceGroupManageMapper.java
 * Author       : 송백호
 * Created on 2025. 03. 19.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.gm.mapper;

import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.gm.vo.DeviceGroupManageVO;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * [기기관리]기기 그룹 관리 매퍼 인터페이스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 03. 19.</li>
 */
@Mapper
public interface DeviceGroupManageMapper {

    /**
     * 기기 그룹 목록 조회
     * @param searchVO
     * @return List<DeviceGroupManageVO>
     * @exception SQLException
     */
    List<DeviceGroupManageVO> selectDeviceGroupList(DeviceGroupManageVO searchVO) throws SQLException;

    /**
     * 기기 그룹 목록 총 개수 조회
     * @param searchVO
     * @return int
     * @exception SQLException
     */
    int selectDeviceGroupListCnt(DeviceGroupManageVO searchVO) throws SQLException;

    /**
     * 기기 그룹 내 기기 목록 조회
     * @param searchVO
     * @return List<DeviceManageVO>
     * @exception SQLException
     */
    List<DeviceManageVO> selectGroupDeviceList(DeviceGroupManageVO searchVO) throws SQLException;

    /**
     * 기기 그룹 내 기기 목록 총 개수 조회
     * @param searchVO
     * @return int
     * @exception SQLException
     */
    int selectGroupDeviceListCnt(DeviceGroupManageVO searchVO) throws SQLException;

    /**
     * 서비스 생성 시 Default 그룹 생성
     * @param deviceGroupManageVO
     * @return int
     * @exception SQLException
     */
    int createDefaultGroup(DeviceGroupManageVO deviceGroupManageVO) throws SQLException;

    /**
     * 기기 그룹을 서비스 아이디와 그룹 이름으로 조회한다.
     * @param deviceGroupManageVO 기기 그룹 정보 VO
     * @return 기기 그룹 VO
     * @throws SQLException
     */
    DeviceGroupManageVO selectDeviceGroupBySrvcIdAndGroupNm(DeviceGroupManageVO deviceGroupManageVO) throws SQLException;

    /**
     * 기기 그룹 상세 조회
     * @param deviceGroupManageVO
     * @return DeviceGroupManageVO
     * @exception SQLException
     */
    DeviceGroupManageVO selectDeviceGroup(DeviceGroupManageVO deviceGroupManageVO) throws SQLException;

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
     * @return int
     * @exception SQLException
     */
    int processDeviceGroup(DeviceGroupManageVO deviceGroupManageVO) throws SQLException;

    /**
     * 기기 그룹 내 기기를 해당 서비스의 미분류그룹으로 이동
     * @param targetVOList
     * @return int
     * @exception SQLException
     */
    int moveDefaultDeviceGroupList(List<DeviceGroupManageVO> targetVOList) throws SQLException;

    /**
     * 기기 그룹 리스트 삭제
     * @param targetVOList
     * @return int
     * @exception SQLException
     */
    int deleteDevicGroupList(List<DeviceGroupManageVO> targetVOList) throws SQLException;

    List<Map<String, Object>> downloadDeviceGroupExcelAjax(DeviceGroupManageVO deviceGroupManageVO) throws SQLException;
}
