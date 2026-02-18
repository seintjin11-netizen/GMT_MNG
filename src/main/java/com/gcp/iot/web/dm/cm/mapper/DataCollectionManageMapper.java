/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DataCollectionManageMapper.java
 * Author       : 송백호
 * Created on 2025. 03. 25.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.cm.mapper;

import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * [기기관리]데이터 관리 매퍼 인터페이스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 03. 25.</li>
 */
@Mapper
public interface DataCollectionManageMapper {

    /**
     * 데이터 관리 기기 목록 조회
     * @param searchVO
     * @return List<DeviceManageVO>
     * @exception SQLException
     */
    List<DeviceManageVO> selectDeviceList(DeviceManageVO searchVO) throws SQLException;

    /**
     * 데이터 관리 기기 목록 총 개수 조회
     * @param searchVO
     * @return int
     * @exception SQLException
     */
    int selectDeviceListCnt(DeviceManageVO searchVO) throws SQLException;

    /**
     * 데이터 관리 상세 조회
     * @param deviceManageVO
     * @return DeviceManageVO
     * @exception SQLException
     */
    DeviceManageVO selectDevice(DeviceManageVO deviceManageVO) throws SQLException;

    /**
     * 해당 데이터 모델의 서비스 권한을 가지고 있는지 조회
     * @param map
     * @return DataModelManageVO
     * @exception SQLException
     */
    DataModelManageVO selectDataModelByRi(Map<String, Object> map) throws SQLException;

    /**
     * 엑셀 다운로드를 위한 기기 목록 조회
     * @param deviceManageVO
     * @return List<Map<String, Object>>
     * @exception SQLException
     */
    List<Map<String, Object>> selectDeviceListExcel(DeviceManageVO deviceManageVO) throws SQLException;
}
