package com.gcp.iot.web.vo.dvo;

import lombok.Data;

@Data
public class NodDVO extends PlfDefaultVO {

	/**resourceID*/
	private String ri;
	/**nodeID*/
	private String ni;
	/**hostedCSELink*/
	private String hcl;
	/***/
	private String mgca;
	/**creator*/
	private String cr;

}
