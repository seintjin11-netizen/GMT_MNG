package com.gcp.iot.web.vo.dvo;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.gcp.iot.web.cc.ObjectToJsonStringDeserializer;
import lombok.Data;

@Data
public class AeDVO extends PlfDefaultVO {

	/**resourceID*/
	private String ri;
	/**appName*/
	private String apn;
	/**App-ID*/
	private String api;
	/**AE-ID*/
	private String aei;
	/**pointOfAccess*/
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String poa;
	/**ontologyRef*/
	private String vor;
	/**requestReachability*/
	private String rr;
	/**nodeLink*/
	private String nl;
	/**contentSerialization*/
	private String csz;
	/**serviceRoles*/
	private String srv;

}
