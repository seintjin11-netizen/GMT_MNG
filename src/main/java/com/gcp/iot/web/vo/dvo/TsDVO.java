package com.gcp.iot.web.vo.dvo;

import lombok.Data;

@Data
public class TsDVO extends PlfDefaultVO {

	/**resourceID*/
	private String ri;
	/**creator*/
	private String cr;
	/**maxNrOfInstances*/
	private long mni;
	/**maxByteSize*/
	private long mbs;
	/**maxInstanceAge*/
	private long mia;
	/**currentNrOfInstances*/
	private String cni;
	/**currentByteSize*/
	private String cbs;
	/**ontologyRef*/
	private String vor;
	/***/
	private long pei;
	/***/
	private String mdd;
	/***/
	private String mdn;
	/***/
	private String mdl;
	/***/
	private String mdc;
	/***/
	private String mdt;

}
