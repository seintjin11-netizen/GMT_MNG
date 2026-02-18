/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceExcelVO
 * Author       : 윤재영
 * Created on   : 2025-03-14
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.dm.vo;

import java.util.List;

import lombok.Data;

/**
 * [기기 관리] 기기 일괄 등록 엑셀 파일 검증 결과 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-14</li>
 */
@Data
public class DeviceExcelVO {

	private String status;

	private List<String> positions;
}
