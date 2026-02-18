package com.gcp.iot.web.vo.dvo;

import lombok.Data;

@Data
public class AcpDVO extends PlfDefaultVO {

	/**resourceID*/
	private String ri;
	/**privileges*/
	private String pv;
	/**selfPrivileges*/
	private String pvs;
}
