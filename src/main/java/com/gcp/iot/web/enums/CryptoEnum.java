/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.enums
 * CryptoEnum.java
 *
 * @author bhsong
 * @version 1.0
 * @since 2024. 8. 6.
 */
package com.gcp.iot.web.enums;

import java.util.Arrays;
import java.util.List;

public enum CryptoEnum {
    /** 개인정보 암호화 */
    USER_PRIVACY(Arrays.asList("name", "email", "phone", "tel"));

    private List<String> cryptoTargetList;

    private CryptoEnum(List<String> cryptoTargetList) {
        this.cryptoTargetList = cryptoTargetList;
    }

    public List<String> getCryptoTargetList() {
        return cryptoTargetList;
    }
}
