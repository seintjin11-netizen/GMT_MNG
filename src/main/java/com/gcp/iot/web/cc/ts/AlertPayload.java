package com.gcp.iot.web.cc.ts;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class AlertPayload {
    // PFAP header
    private String messageId;
    private String senderId;
    private String receiverId;
    private String sentTime; // 예: 20250206162704

    // CAP alert core
    private String identifier;           // 예: 20250206162704
    private String sender;               // 예: 20.112.1.100
    private String sentIso;              // 예: 2025-02-06T16:27:04+09:00
    private String status = "Actual";               // Test, Actual 등
    private String msgType = "Alert";              // Alert, Update 등
    private String source;
    private String scope = "Private";                // Private/Public/Restricted
    private String addresses;            // 수신자 주소
    private String code = "대한민국정부1.1";                 // 예: 대한민국정부1.1
    private String note = "TCP";                 // TCP 등
    private String language = "ko-KR";             // ko-KR
    private String references = "Unknown";           // “사용 안함” 등

    // CAP <info>
    private String category = "Security";             // Security 등
    private String event = "재난 경보";                // 민방위 경보 해제
    private String urgency = "Unknown";              // Unknown 등
    private String severity = "Unknown";             // Unknown 등
    private String certainty = "Unknown";            // Unknown 등
    private List<CapEventCode> eventCodes = new ArrayList<>();
    private String senderName;
    private String headline;
    private List<CapParameter> parameters = new ArrayList<>();
    private String dvcId;
    private String textMsg;
    private String wholeMsg;
}
