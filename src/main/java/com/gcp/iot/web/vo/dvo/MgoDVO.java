package com.gcp.iot.web.vo.dvo;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.gcp.iot.web.cc.ObjectToJsonStringDeserializer;
import lombok.Data;

@Data
public class MgoDVO extends PlfDefaultVO {

	/**resourceID*/
	private String ri;
	/**mgmtDefinition*/
	private String mgd;
	/**obis*/
	private String objs;
	/**objectPaths*/
	private String obps;
	/**description*/
	private String dc;
	/**version*/
	private String vr;
	/**firmwareName*/
	private String fwnnam;
	/**URL*/
	private String url;
	/**update*/
	private String ud;
	/**updateStatus*/
	private String uds;
	/**batteryLevel*/
	private String btl;
	/**batteryStatus*/
	private String bts;
	/**deviceLabel*/
	private String dlb;
	/**manufacturer*/
	private String man;
	/**model*/
	private String mod;
	/**deviceType*/
	private String dty;
	/**fwVersion*/
	private String fwv;
	/**swVersion*/
	private String swv;
	/**hwVersion*/
	private String hwv;
	/**capabilityName*/
	private String can;
	/**attached*/
	private String att;
	/**capabilityActionStatus*/
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String cas;
	/**currentState*/
	private String cus;
	/**enable*/
	private String ena;
	/**disable*/
	private String dis;
	/**reboot*/
	private String rbo;
	/**factoryReset*/
	private String far;
	/**creator*/
	private String cr;

}
