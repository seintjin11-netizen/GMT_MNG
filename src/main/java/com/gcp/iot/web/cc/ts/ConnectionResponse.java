package com.gcp.iot.web.cc.ts;

import lombok.Data;

@Data
public class ConnectionResponse {
    private String messageId, senderId, receiverId, sentTime, result, id, password;
}
