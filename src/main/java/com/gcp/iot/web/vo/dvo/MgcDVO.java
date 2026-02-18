/**
 *
 *
 * IoT_Platform
 * com.gcp.iot.platform.vo.dvo
 * MgcDVO.java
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
public class MgcDVO extends PlfDefaultVO {
	/** parentID */
	private String pi;
	/** resourceID */
	private String ri;
	/** commandType */
	private int cmt;
	/** execReqArgs */
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String exra;
	/** execEnable */
	private String exe;
	/** execTarget */
	private String ext;
	/** execMode */
	private int exm;
	/** execFrequency */
	private int exf;
	/** execDelay */
	private int exy;
	/** execNumber */
	private int exn;
}
