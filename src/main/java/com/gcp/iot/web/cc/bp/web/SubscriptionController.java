/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : SubscriptionController
 * Author       : 윤재영
 * Created on   : 2025-04-15
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.web;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gcp.iot.web.cc.JSONUtil;
import com.gcp.iot.web.cc.bp.service.ContentInstanceService;
import com.gcp.iot.web.vo.dvo.CinDVO;
import com.gcp.iot.web.vo.dvo.SgnDVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [공통] 플랫폼 구독 연계 컨트롤러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-15</li>
 */
@RestController
@RequestMapping("/cc/bp")
@RequiredArgsConstructor
@Slf4j
public class SubscriptionController {

	private final ContentInstanceService contentInstanceService;

	/**
	 * 구독중인 컨테이너의 CIN 값을 플랫폼으로 부터 수신한다.
	 * @param jsonNotification json 문자열
	 * @return response entity
	 */
	@PostMapping("/receiveCin.do")
	public ResponseEntity<Void> receiveCin(@RequestBody String jsonNotification) throws Exception {
		try {
			SgnDVO sgnDVO = JSONUtil.convertPlfStringToVO(jsonNotification);
			Map<String, Object> entry = sgnDVO.getNev().getRep().get(0);
			CinDVO cinDVO = JSONUtil.convertPlfMapToVO(entry);

			log.debug("[Receive Platform Event] receive content instance = {}", cinDVO);
			contentInstanceService.receiveCin(cinDVO);
			return ResponseEntity.ok().build();
		} catch (Exception e) {
			return ResponseEntity.ok().build();
		}
	}
}
