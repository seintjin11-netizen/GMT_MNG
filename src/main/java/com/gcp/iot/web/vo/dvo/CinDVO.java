package com.gcp.iot.web.vo.dvo;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.gcp.iot.web.cc.ObjectToJsonStringDeserializer;
import lombok.Data;

@Data
public class CinDVO extends PlfDefaultVO {

	/**parentID*/
	private String pi;
	/**resourceID*/
	private String ri;
	/**contentSize*/
	private int cs;
	/**creator*/
	private String cr;
	/**contentInfo*/
	private String cnf;
	/**ontologyRef*/
	private String vor;
	/**content*/
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String con;

}
