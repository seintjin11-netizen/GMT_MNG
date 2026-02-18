package com.gcp.iot.web.cc.ts;

import lombok.Data;

@Data
public class ConfigurationResponse {
    private String messageId, senderId, receiverId, sentTime, result, resultDescription;
}
