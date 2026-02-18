/**
 *
 *
 * IoT_Platform
 * com.gcp.iot.platform.vo.dvo
 * ExinDVO.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 8. 2.
 */
package com.gcp.iot.web.vo.dvo;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.gcp.iot.web.cc.ObjectToJsonStringDeserializer;
import lombok.Data;

/**
 * @author wsjeong
 *
 */
@Data
public class ExinDVO extends PlfDefaultVO {

	/** parentID */
	private String pi;
	/** resourceID */
	private String ri;
	/** execStatus */
	private String exs;
	/** execReqArgs */
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String exra;
	/** execEnable */
	private String exe;
	/** execTarget */
	private String ext;
	/** execMode */
	private String exm;
	/** execFrequency */
	private String exf;
	/** execDelay */
	private String exy;
	/** execNumber */
	private String exn;
	/** mgcResourceName */
	private String mrn;
	/** cseResourceName */
	private String crn;
	/** cseID */
	private String cid;
	/** Trigger-Recipient-ID */
	private String tri;
	/** Trigger-Recipient-ResourceName */
	private String trn;
}
