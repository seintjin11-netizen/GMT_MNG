package com.gcp.iot.web.vo.dvo;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.gcp.iot.web.cc.ObjectToJsonStringDeserializer;
import lombok.Data;

@Data
public class SubDVO extends PlfDefaultVO {

	/**resourceID*/
	private String ri;
	/**parentID*/
	private String pi;
	/**eventNotificationCriteria*/
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String enc;
	/**expirationCounter*/
	private String exc;
	/**notificationURI*/
	@JsonDeserialize(using = ObjectToJsonStringDeserializer.class) // JSON 변환 적용
	private String nu;
	/**groupID*/
	private String gpi;
	/**notificationForwardingURI*/
	private String nfu;
	/**batchNotify*/
	private String bn;
	/**rateLimit*/
	private String rl;
	/**preSubscriptionNotify*/
	private String psn;
	/**pendingNotification*/
	private String pn;
	/**notificationStoragePriority*/
	private String nsp;
	/**latestNotify*/
	private String ln;
	/**notificationContentType*/
	private String nct;
	/**notificationEventCat*/
	private String nec;
	/**creator*/
	private String cr;
	/**subscriberURI*/
	private String su;

}
