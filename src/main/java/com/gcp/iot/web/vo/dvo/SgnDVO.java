package com.gcp.iot.web.vo.dvo;

import lombok.Data;

@Data
public class SgnDVO extends PlfDefaultVO {

	/**
	 * subscription reference
	 */
	private String sur;

	/**
	 * notification event category
	 */
	private Integer nec;

	/**
	 * notification event
	 */
	private NevDVO nev;
}
