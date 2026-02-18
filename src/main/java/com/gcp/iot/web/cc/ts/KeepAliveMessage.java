package com.gcp.iot.web.cc.ts;

import lombok.Data;

@Data
public class KeepAliveMessage {
    private String messageId, senderId, receiverId, sentTime;
}
