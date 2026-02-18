package com.gcp.iot.web.vo.dvo;

import lombok.Data;

@Data
public class HitDVO extends PlfDefaultVO {

	/**creationTime*/
	private String ct;
	/**http*/
	private int http;
	/**mqtt*/
	private int mqtt;
	/**coap*/
	private int coap;
	/**ws*/
	private int ws;

}
