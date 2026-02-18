package com.gcp.iot.web.ss.um.vo;

import lombok.Data;

/**
 * [시스템관리] 사용자 서비스 VO 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 02. 20.</li>
 */
@Data
public class UserSrvcVO {
    /**
     * 사용자 아이디
     */
    private String userId;
    /**
     * 서비스 아이디
     */
    private String srvcId;
}
