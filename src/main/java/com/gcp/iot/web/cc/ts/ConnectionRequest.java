package com.gcp.iot.web.cc.ts;

import lombok.Data;

@Data
public class ConnectionRequest {
    private String messageId, senderId, receiverId, id, password, sentTime;
}
