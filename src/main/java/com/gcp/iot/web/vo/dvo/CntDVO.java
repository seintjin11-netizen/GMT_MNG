package com.gcp.iot.web.vo.dvo;

import lombok.Data;

@Data
public class CntDVO extends PlfDefaultVO {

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
	private long cni;
	/**currentByteSize*/
	private long cbs;
	/**locationID*/
	private String li;
	/**ontologyRef*/
	private String vor;
	/***/
	private String disr;

}
