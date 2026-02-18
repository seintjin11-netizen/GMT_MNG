/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceManageService
 * Author       : 윤재영
 * Created on   : 2025-02-21
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.dm.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.gcp.iot.web.cc.ts.ClmtyBrdcHstryVO;
import org.apache.poi.ss.usermodel.Workbook;

import com.gcp.iot.web.dm.dm.vo.DeviceExcelVO;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

/**
 * [기기 관리] 기기 관리 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-21</li>
 */
public interface DeviceManageService {

	/**
	 * 모든 기기 목록을 조회한다.
	 * @param deviceManageVO 기기 VO
	 * @param loginVO 로그인 사용자 VO
	 * @return 기기 목록
	 */
	List<DeviceManageVO> selectAllDeviceList(DeviceManageVO deviceManageVO, LoginVO loginVO) throws Exception;

	/**
	 * 기기 목록을 조회한다.
	 * @param deviceManageVO 검색 VO
	 * @param loginVO 로그인 사용자 VO
	 * @return 기기 목록
	 */
	List<DeviceManageVO> selectDeviceList(DeviceManageVO deviceManageVO, LoginVO loginVO) throws Exception;

	/**
	 * 매니저의 기기 목록을 조회한다.
	 * @param deviceManageVO 검색 VO
	 * @param loginVO 로그인 사용자 VO
	 * @return 기기 목록
	 */
	List<DeviceManageVO> selectManageDeviceList(DeviceManageVO deviceManageVO, LoginVO loginVO) throws Exception;

	/**
	 * 기기 목록 개수를 조회한다.
	 * @param deviceManageVO 로그인 유저 아이디 포함 VO
	 * @return 기기 목록 개수
	 */
	int selectDeviceListCnt(DeviceManageVO deviceManageVO);

	/**
	 * 기기를 등록/수정한다.
	 * @param loginVO 기기 등록 사용자
	 * @param deviceManageVO 기기 정보 VO
	 */
	void processDevice(LoginVO loginVO, DeviceManageVO deviceManageVO) throws Exception;

	/**
	 * 기기 중복 여부를 검사한다.
	 * @param map 기기 이름, 시리얼 넘버
	 */
	DeviceManageVO selectDeviceDuplicate(Map<String, Object> map);

	/**
	 * 기기 정보를 조회한다.
	 * @param deviceManageVO 기기 정보 VO
	 * @param loginVO 로그인 사용자 VO
	 * @return 기기 정보 VO
	 */
	DeviceManageVO selectDevice(DeviceManageVO deviceManageVO, LoginVO loginVO) throws Exception;

	/**
	 * 기기 활성화 여부를 변경한다.
	 * @param deviceManageVO 기기 정보 VO
	 * @param loginVO 로그인 사용자 VO
	 * @throws Exception exception
	 */
	void updateDeviceStts(DeviceManageVO deviceManageVO, LoginVO loginVO) throws Exception;

	/**
	 * 단일 기기를 삭제한다.
	 * @param loginVO 로그인 사용자
	 * @param deviceManageVO 기기 정보 VO
	 */
	void deleteDevice(LoginVO loginVO, DeviceManageVO deviceManageVO) throws SQLException;

	/**
	 * N개의 기기를 삭제한다.
	 * @param loginVO 로그인 사용자
	 * @param deviceManageVOList 기기 정보 리스트 VO
	 * @throws SQLException
	 */
	void deleteDeviceList(LoginVO loginVO, List<DeviceManageVO> deviceManageVOList) throws SQLException;

	/**
	 * 기기 일괄 등록 엑셀 파일을 검증한다.
	 * @param loginVO 로그인 사용자
	 * @param wb 엑셀 파일
	 * @return 검증 결과, 오류 필드 리스트
	 * @throws Exception
	 */
	DeviceExcelVO checkBulkDevice(LoginVO loginVO, Workbook wb, DeviceManageVO deviceManageVO) throws Exception;

	/**
	 * 기기를 일괄 등록한다.
	 * @param loginVO 로그인 사용자
	 * @param wb 엑셀 파일
	 * @param deviceManageVO 기기 공통 정보 VO
	 * @throws Exception
	 */
	void createBulkDevice(LoginVO loginVO, Workbook wb, DeviceManageVO deviceManageVO) throws Exception;

	/**
	 * 기기 일괄 등록 템플릿을 다운로드한다.
	 * @param request request
	 * @param response excel
	 * @throws Exception exception
	 */
	void downloadBulkDeviceUploadTemplate(HttpServletRequest request, HttpServletResponse response) throws Exception;

	/**
	 * 기기 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param deviceManageVO 기기 정보 VO
	 * @param request request
	 * @param response response
	 */
	void downloadDeviceListExcel(LoginVO loginVO, DeviceManageVO deviceManageVO, HttpServletRequest request, HttpServletResponse response);

	/**
	 * 기기 펌웨어 작업 이력 목록 및 펌웨어 정보를 기기 아이디로 조회한다.
	 * @param deviceManageVO 기기 정보 VO
	 * @return 기기 펌웨어 작업 이력 목록 및 펌웨어 정보
	 */
	List<Map<String, Object>> selectDeviceFrmwHistoryList(DeviceManageVO deviceManageVO);

	List<DeviceManageVO> selectDeviceMqttInfoList();

	DeviceManageVO selectDeviceByMqttInfo(DeviceManageVO deviceManageVO);

	DeviceManageVO selectDeviceByDvcId(String dvcId);

	void updateDeviceIpAddr(DeviceManageVO deviceManageVO);

	void updateLastUpdtDt(String dvcId);

	void updateBrdcRslt(ClmtyBrdcHstryVO clmtyBrdcHstryVO);

	void createClmtyBrdcHstry(ClmtyBrdcHstryVO clmtyBrdcHstryVO);

	List<ClmtyBrdcHstryVO> selectClmtyBrdcHstryList(ClmtyBrdcHstryVO clmtyBrdcHstryVO, LoginVO loginVO);

    List<DeviceManageVO> selectBrdcDeviceList();

	void sendAlertTransmissionAPI(ClmtyBrdcHstryVO clmtyBrdcHstryVO);

    void updateDeviceTelNo(DeviceManageVO deviceManageVO);
}
