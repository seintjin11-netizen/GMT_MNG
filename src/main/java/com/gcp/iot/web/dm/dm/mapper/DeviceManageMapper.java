/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceManageMapper
 * Author       : 윤재영
 * Created on   : 2025-02-21
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */

package com.gcp.iot.web.dm.dm.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.gcp.iot.web.cc.ts.ClmtyBrdcHstryVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareDvcVO;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;

/**
 * [기기 관리] 기기 관리 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-21</li>
 */
@Mapper
public interface DeviceManageMapper {

	/**
	 * 기기 목록을 조회한다.
	 * @param deviceManageVO 로그인 유저 아이디 포함 VO
	 * @return 기기 목록
	 */
	List<DeviceManageVO> selectDeviceList(DeviceManageVO deviceManageVO);

	/**
	 * 기기 목록 개수를 조회한다.
	 * @param deviceManageVO 로그인 유저 아이디 포함 VO
	 * @return 기기 목록 개수
	 */
	int selectDeviceListCnt(DeviceManageVO deviceManageVO);

	/**
	 * 기기를 등록/수정한다.
	 * @param deviceManageVO 기기 정보 VO
	 */
	void processDevice(DeviceManageVO deviceManageVO);

	/**
	 * 기기 중복 여부를 검사한다.
	 * @param map 기기 이름, 시리얼 넘버
	 */
	DeviceManageVO selectDeviceDuplicate(Map<String, Object> map);

	/**
	 * 기기 정보를 조회한다.
	 * @param deviceManageVO 기기 정보 VO
	 * @return 기기 정보 VO
	 */
	DeviceManageVO selectDevice(DeviceManageVO deviceManageVO);

	/**
	 * 기기 활성화 여부를 변경한다.
	 * @param deviceManageVO 기기 정보 VO
	 */
	void updateDeviceStts(DeviceManageVO deviceManageVO);

	/**
	 * 단일 기기를 삭제한다.
	 * @param deviceManageVO 기기 정보 VO
	 */
	void deleteDevice(DeviceManageVO deviceManageVO) throws SQLException;

	/**
	 * N개의 기기를 삭제한다.
	 * @param deviceManageVOList 기기 정보 리스트 VO
	 * @throws SQLException
	 */
	void deleteDeviceList(List<DeviceManageVO> deviceManageVOList) throws SQLException;

	/**
	 * 기기 목록을 엑셀 다운로드 유틸 파라미터 형식에 맞게 조회한다.
	 * @param deviceManageVO 기기 정보 VO
	 * @return 기기 목록
	 */
	List<Map<String, Object>> selectDeviceListExcel(DeviceManageVO deviceManageVO);

	/**
	 * 기기 펌웨어 작업 이력 목록 및 펌웨어 정보를 기기 아이디로 조회한다.
	 * @param deviceManageVO 기기 정보 VO
	 * @return 기기 펌웨어 작업 이력 목록 및 펌웨어 정보
	 */
	List<Map<String, Object>> selectDeviceFrmwHistoryList(DeviceManageVO deviceManageVO);

	/**
	 * 펌웨어 버전 ID를 업데이트한다.
	 * @param deviceManageVOList
	 * @throws SQLException
	 */
	void updateFrmwVerId (List<FirmwareDvcVO> deviceManageVOList) throws SQLException;

	/**
	 * 서비스데이터모델과 매핑되지 않은 기기 목록을 조회한다.
	 * @param dataModelManageVO 서비스 데이터 모델
	 * @return 기기 목록
	 */
	List<DeviceManageVO> selectUnmappedDataModelDeviceList(DataModelManageVO dataModelManageVO);

    List<DeviceManageVO> selectDeviceMqttInfoList();

	DeviceManageVO selectDeviceByMqttInfo(DeviceManageVO deviceManageVO);

    DeviceManageVO selectDeviceByDvcId(String dvcId);

	void updateDeviceIpAddr(DeviceManageVO deviceManageVO);

	void updateLastUpdtDt(String dvcId);

	void updateBrdcRslt(ClmtyBrdcHstryVO clmtyBrdcHstryVO);

	void createClmtyBrdcHstry(ClmtyBrdcHstryVO clmtyBrdcHstryVO);

	List<ClmtyBrdcHstryVO> selectClmtyBrdcHstryList(ClmtyBrdcHstryVO clmtyBrdcHstryVO);

    List<DeviceManageVO> selectBrdcDeviceList();

    void updateDeviceTelNo(DeviceManageVO deviceManageVO);
}
