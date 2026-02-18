package com.gcp.iot.web.web.crypto;

import com.gcp.iot.web.cc.CryptoARIAUtil;
import com.gcp.iot.web.cc.StringUtil;
import com.gcp.iot.web.enums.CryptoEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootTest
@AutoConfigureMockMvc
public class CryptoControllerTest {

    Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    @Autowired
    MockMvc mockMvc;

    @Autowired
    private CryptoARIAUtil cryptoARIAUtil;

    @BeforeEach
    void testInit() {

    }

    @Test
    @DisplayName("ARIA 암호화 테스트")
    void encryptDataTest() {
        try {
            String testStr = "홍길동";
            String encryptStr = cryptoARIAUtil.encryptData(testStr);
            LOGGER.debug("encryptStr >> " + encryptStr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    @DisplayName("ARIA 복호화 테스트")
    void decryptDataTest() {
        try {
            String testStr = "0Z3r1Zwwzp1P3zmHIIczrQ==";
            String decryptStr = cryptoARIAUtil.decryptData(testStr);
            LOGGER.debug("decryptStr >> " + decryptStr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    @DisplayName("ARIA 암호화 및 복호화 원사이클 테스트")
    public void cryptoARIAOneCycleTest() {
        try {
            List<Map> infoList = new ArrayList<>();

            Map<String, Object> infoMap1 = new HashMap<String, Object>();
            infoMap1.put("id", "gdHong");
            infoMap1.put("name", "홍길동");
            infoMap1.put("email", "gdHong@gmail.com");

            Map<String, Object> infoMap2 = new HashMap<String, Object>();
            infoMap2.put("id", "wcJun");
            infoMap2.put("name", "전우치");
            infoMap2.put("email", "wcJun@gmail.com");

            infoList.add(infoMap1);
            infoList.add(infoMap2);

//            List<Map> encryptInfoList = cryptoARIAUtil.encryptInfoList(infoList, Map.class, cryptoArr);
            List<Map> encryptInfoList = cryptoARIAUtil.encryptInfoList(infoList, Map.class, CryptoEnum.USER_PRIVACY);

            LOGGER.debug("==============================================");
            LOGGER.debug("encryptInfo");
            for (int i = 0; i < encryptInfoList.size(); i++) {
                LOGGER.debug("{} 번째 Map");
                LOGGER.debug("encryptInfoMap = {}", encryptInfoList.get(i));
                if (i != encryptInfoList.size() - 1) {
                    LOGGER.debug("");
                }
            }
            LOGGER.debug("==============================================");

            List<Map> decryptInfoList = cryptoARIAUtil.decryptInfoList(encryptInfoList, Map.class, CryptoEnum.USER_PRIVACY);

            LOGGER.debug("==============================================");
            LOGGER.debug("decryptInfo");
            for (int i = 0; i < decryptInfoList.size(); i++) {
                LOGGER.debug("{} 번째 Map");
                LOGGER.debug("decryptInfoMap = {}", decryptInfoList.get(i));
                if (i != decryptInfoList.size() - 1) {
                    LOGGER.debug("");
                }
            }
            LOGGER.debug("==============================================");

            assert(StringUtil.nvl(infoMap1.get("email")).equals(StringUtil.nvl(decryptInfoList.get(0).get("email"))));
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
