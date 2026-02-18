package com.gcp.iot.web.vo.dvo;

import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class NevDVO {

	/**
	 * representation
	 * 확장성을 고려하여 리스트 내부 값을 Map<String, Object> 으로 선언한다.
	 */
	private List<Map<String, Object>> rep;

	/**
	 * notification event type
	 */
	private Integer net;
}
