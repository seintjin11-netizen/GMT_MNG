package com.gcp.iot.web.cc.ts;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ConfigurationReport {
    private String messageId;
    private String senderId;
    private String receiverId;
    private String sentTime; // 예: 20250206162704
    private List<ConfigurationReportProperty> property = new ArrayList<>();
}
