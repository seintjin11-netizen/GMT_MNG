package com.gcp.iot.web.cc.ts;

import lombok.Data;

@Data
public class ReportTransmission {
    private String messageId, senderId, receiverId, sentTime;
    private String type; // AlertReport
    private String alertId;
    private String alertResult; // Success / Fail ...
}
