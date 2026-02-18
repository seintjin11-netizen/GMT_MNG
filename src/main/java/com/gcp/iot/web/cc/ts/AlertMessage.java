package com.gcp.iot.web.cc.ts;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class AlertMessage {
    // PFAP header
    private String messageId, senderId, receiverId, sentTime;

    // CAP alert core
    private String identifier, sender, sentIso, status, msgType, source, scope, addresses, code, note, language, references;

    // CAP info
    private String category, event, urgency, severity, certainty, senderName, headline;
    private List<CapEventCode> eventCodes = new ArrayList<>();
    private List<CapParameter> parameters = new ArrayList<>();

}
