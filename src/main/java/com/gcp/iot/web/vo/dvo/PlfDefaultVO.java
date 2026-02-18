/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : PlfDefaultVO.java
 * Author       : 송백호
 * Created on 2025. 03. 05.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.vo.dvo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * [공통]IoT_Platform Default VO<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 03. 05.</li>
 */
@Data
public class PlfDefaultVO {
    /**resourceID*/
    private String ri;
    /**parentID*/
    private String pi;
    /***/
    private String sri;
    /***/
    private String spi;
    /**resourceType*/
    private int ty;
    /**resourceName*/
    private String rn;
    /**expirationTime*/
    private String et;
    /**createTime*/
    private String ct;
    /** PlfDefaultVO List (트리구조로 사용) */
    private List<PlfDefaultVO> childrenList = new ArrayList<>();
}
