package com.gcp.iot.web.vo.dvo;

import lombok.Data;

@Data
public class ReqDVO extends PlfDefaultVO {

	/**resourceID*/
	private String ri;
	/***/
	private String op;
	/**target*/
	private String tg;
	/***/
	private String org;
	/**requestID*/
	private String rid;
	/**metaInformation*/
	private String mi;
	/**primitiveContent*/
	private String pc;
	/**requestStatus*/
	private String rs;
	/***/
	private String ors;
	/**creator*/
	private String cr;

}
