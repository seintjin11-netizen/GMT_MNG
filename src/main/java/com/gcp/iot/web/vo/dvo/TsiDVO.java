package com.gcp.iot.web.vo.dvo;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.gcp.iot.web.cc.ObjectToJsonStringDeserializer;
import lombok.Data;

@Data
public class TsiDVO extends PlfDefaultVO {

	/**parentID*/
	private String pi;
	/**resourceID*/
	private String ri;
	/**contentSize*/
	private int cs;
	/***/
	private String dgt;
	/**content*/
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String con;
	/***/
	private String sqn;
	/**creator*/
	private String cr;

}
