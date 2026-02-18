/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : AlarmEventUrlVO
 * Author       : 윤재영
 * Created on   : 2025-04-07
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.em.vo;

import lombok.Data;

/**
 * [알람(이벤트) 관리] 알람(이벤트) 관리 URL 설정 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-07</li>
 */
@Data
public class AlarmEventUrlVO {

	/**
	 * 알람(이벤트) 아이디
	 */
	private String srvcNtcnId;

	/**
	 * URL
	 */
	private String url;
}
