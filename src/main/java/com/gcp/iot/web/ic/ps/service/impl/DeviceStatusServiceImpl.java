/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceStatusServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-04-29
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ic.ps.service.impl;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import com.gcp.iot.web.cc.ApiUtil;
import com.gcp.iot.web.cc.JSONUtil;
import com.gcp.iot.web.cc.StringUtil;
import com.gcp.iot.web.ic.ps.mapper.DeviceStatusMapper;
import com.gcp.iot.web.ic.ps.service.DeviceStatusService;
import com.gcp.iot.web.ic.ps.vo.DeviceStatusVO;
import com.gcp.iot.web.sm.sm.mapper.ServiceManageMapper;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import com.gcp.iot.web.vo.dvo.PlfDefaultVO;

import lombok.RequiredArgsConstructor;

/**
 * [대시보드] 전체 / 특정 서비스 기기 현황 서비스 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-29</li>
 */
@Service
@RequiredArgsConstructor
public class DeviceStatusServiceImpl implements DeviceStatusService {

	private final DeviceStatusMapper deviceStatusMapper;
	private final ServiceManageMapper serviceManageMapper;

	@Value("${iot.platform.url}")
	private String PLATFORM_URL;

	/**
	 * 기기 현황 정보를 조회한다.
	 * @param deviceStatusVO 기기현황 VO
	 * @param loginVO 로그인 사용자 VO
	 * @return 기기현황 VO
	 */
	@Override
	public DeviceStatusVO selectServiceDeviceStatus(DeviceStatusVO deviceStatusVO, LoginVO loginVO) throws Exception {
		deviceStatusVO.setLoginUserId(loginVO.getUserId());
		DeviceStatusVO result = deviceStatusMapper.selectServiceDeviceStatus(deviceStatusVO);

		List<EgovMap> serviceList = serviceManageMapper.selectAssignedServiceList(loginVO);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.ALL, MediaType.APPLICATION_JSON));
		headers.set("X-M2M-RI", "12345");
		headers.set("X-M2M-Origin", "Sae00001");

		Map<String, Object> requestData = new HashMap<>();
		HttpEntity<Map<String, Object>> apiRequest = new HttpEntity<>(requestData, headers);

		StringBuilder sb;
		int totalPlfAeCount = 0;
		for (EgovMap map : serviceList) {

			if (!StringUtil.isEmpty(deviceStatusVO.getSrvcRi()) && !deviceStatusVO.getSrvcRi().equals(map.get("ri"))) {
				continue;
			}

			sb = new StringBuilder(PLATFORM_URL)
					.append(map.get("ri"))
					.append("?rcn=4&fu=2");

			String jsonString = ApiUtil.apiGet(sb.toString(), apiRequest);
			List<PlfDefaultVO> plfAeList = JSONUtil.convertPlfStringToVOList(jsonString, "ae");

			// 플랫폼에서 삭제된 ae를 조회하지 않도록 필터링한다.
			List<PlfDefaultVO> filteredAeList = plfAeList.stream()
					.filter(vo -> StringUtil.getTimeToStringFormatAtPlf().compareTo(vo.getEt()) < 0)
					.collect(Collectors.toList());

			totalPlfAeCount += filteredAeList.size();
		}

		int diff = totalPlfAeCount - Integer.parseInt(result.getDvcCount());
		result.setNotUsed(String.valueOf(diff));

		return result;
	}

}
