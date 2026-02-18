package com.gcp.iot.web.cc.ts;

import lombok.Data;

@Data
public class CapEventCode {
    private String valueName;
    private String value;
    public CapEventCode(String name, String value) { this.valueName = name; this.value = value; }
}
