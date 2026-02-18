package com.gcp.iot.web.vo.dvo;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.gcp.iot.web.cc.ObjectToJsonStringDeserializer;
import lombok.Data;

@Data
public class CbDVO extends PlfDefaultVO {

	/**resourceID*/
	private String ri;
	/**cseType*/
	private String cst;
	/**CSE-ID*/
	private String csi;
	/**supportedResourceType*/
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String srt;
	/**pointOfAccess*/
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String poa;
	/**nodeLink*/
	private String nl;
	/**notificationCongestionPolicy*/
	private String ncp;
	/**serviceRoles*/
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String srv;

}
