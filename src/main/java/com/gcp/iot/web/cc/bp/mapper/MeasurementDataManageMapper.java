/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : MeasurementDataManageMapper
 * Author       : 윤재영
 * Created on   : 2025-04-15
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.mapper;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import com.gcp.iot.web.cc.bp.vo.MeasurementDataManageVO;

/**
 * [공통] 측정데이터 관리 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-15</li>
 */
@Mapper
public interface MeasurementDataManageMapper {

	/**
	 * 측정 데이터를 등록한다.
	 * @param measurementDataManageVO 측정 데이터 VO
	 */
	void saveMeasurementData(MeasurementDataManageVO measurementDataManageVO);
}
