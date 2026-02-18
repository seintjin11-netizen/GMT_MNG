/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceStatusMapper
 * Author       : 윤재영
 * Created on   : 2025-04-29
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ic.ps.mapper;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import com.gcp.iot.web.ic.ps.vo.DeviceStatusVO;

/**
 * [대시보드] 전체 / 특정 서비스 기기 현황 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-29</li>
 */
@Mapper
public interface DeviceStatusMapper {

	/**
	 * 기기 현황 정보를 조회한다.
	 * @param deviceStatusVO 기기현황 VO
	 * @return 기기현황 VO
	 */
	DeviceStatusVO selectServiceDeviceStatus(DeviceStatusVO deviceStatusVO);

}
