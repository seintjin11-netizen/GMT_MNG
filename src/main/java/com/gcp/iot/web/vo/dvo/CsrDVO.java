package com.gcp.iot.web.vo.dvo;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.gcp.iot.web.cc.ObjectToJsonStringDeserializer;
import lombok.Data;

@Data
public class CsrDVO extends PlfDefaultVO {

	/**resourceID*/
	private String ri;
	/**cseType*/
	private String cst;
	/**pointOfAccess*/
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String poa;
	/**CSEBase*/
	private String cb;
	/**CSE-ID*/
	private String csi;
	/**M2M-Ext-ID*/
	private String mei;
	/**Trigger-Recipient-ID*/
	private String tri;
	/**requestReachability*/
	private String rr;
	/**nodeLink*/
	private String nl;
	/**serviceRoles*/
	private String srv;

}
