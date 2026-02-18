package com.gcp.iot.web.vo.dvo;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.gcp.iot.web.cc.ObjectToJsonStringDeserializer;
import lombok.Data;

@Data
public class GrpDVO extends PlfDefaultVO {

	/**resourceID*/
	private String ri;
	/**creator*/
	private String cr;
	/**memberType*/
	private String mt;
	/**currentNrOfMembers*/
	private String cnm;
	/**maxNrOfMembers*/
	private String mnm;
	/**memberIDs*/
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String mid;
	/**membersAccessControlPolicyIDs*/
	private String macp;
	/**memberTypeValidated*/
	private String mtv;
	/**consistencyStrategy*/
	private String csy;
	/**groupName*/
	private String gn;

}
