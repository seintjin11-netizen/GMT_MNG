package com.gcp.iot.web.vo.dvo;

import lombok.Data;

@Data
public class LcpDVO extends PlfDefaultVO {

	/**resourceID*/
	private String ri;
	/**locationSource*/
	private String los;
	/**locationUpdatePeriod*/
	private String lou;
	/**locationTargetId*/
	private String lot;
	/**locationServer*/
	private String lor;
	/**locationContainerID*/
	private String loi;
	/**locationContainerName*/
	private String lon;
	/**locationStatus*/
	private String lost;
	/**creationTime*/
	private String cr;

}
