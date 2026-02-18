package com.gcp.iot.web.cc.ts;

import lombok.Data;

@Data
public class ConfigurationReportResponse {
    private String messageId, senderId, receiverId, sentTime, result, resultDescription;
}
