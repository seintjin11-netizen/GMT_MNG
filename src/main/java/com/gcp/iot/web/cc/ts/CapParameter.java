package com.gcp.iot.web.cc.ts;

import lombok.Data;

@Data
public class CapParameter {
    private String valueName;
    private String value;
    public CapParameter(String name, String value) { this.valueName = name; this.value = value; }
}
