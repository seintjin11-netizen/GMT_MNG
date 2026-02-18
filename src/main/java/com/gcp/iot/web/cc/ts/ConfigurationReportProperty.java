package com.gcp.iot.web.cc.ts;

import lombok.Data;

@Data
public class ConfigurationReportProperty {
    private String name;
    private String value;
    public ConfigurationReportProperty(String name, String value) { this.name = name; this.value = value; }
}
