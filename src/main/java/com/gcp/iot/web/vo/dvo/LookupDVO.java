package com.gcp.iot.web.vo.dvo;

import lombok.Data;

@Data
public class LookupDVO extends PlfDefaultVO {

	/**parentID*/
	private String pi;
	/**resourceID*/
	private String ri;
	/**resourceType*/
	private int ty;
	/**creationTime*/
	private String ct;
	/***/
	private int st;
	/**resourceName*/
	private String rn;
	/**lastModifiedTime*/
	private String lt;
	/**expirationTime*/
	private String et;
	/**accessControlPolicyIDs*/
	private String acpi;
	/**labels*/
	private String lbl;
	/**announceTo*/
	private String at;
	/**announcedAttribute*/
	private String aa;
	/***/
	private String sri;
	/***/
	private String spi;
	/***/
	private String subl;

}
