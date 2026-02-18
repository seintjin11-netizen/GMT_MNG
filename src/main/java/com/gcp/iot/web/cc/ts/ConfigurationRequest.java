package com.gcp.iot.web.cc.ts;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ConfigurationRequest {
    private String messageId;
    private String senderId;
    private String receiverId;
    private String sentTime;
    private List<ConfigurationReportProperty> property = new ArrayList<>();
    private String wholeMsg;
    private String dvcId;
}
