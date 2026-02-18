package com.gcp.iot.web.cc.ts;

import lombok.Data;

@Data
public class KeepAlivePayload {
    private String messageId;
    private String senderId;
    private String receiverId;
    private String sentTime; // 예: 20250206162651
}
