/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.common
 * CryptoARIAUtil.java
 *
 * @author bhsong
 * @version 1.0
 * @since 2024. 8. 1.
 */
package com.gcp.iot.web.cc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gcp.iot.web.enums.CryptoEnum;
import org.apache.commons.codec.binary.Base64;
import org.egovframe.rte.fdl.cryptography.EgovCryptoService;
import org.egovframe.rte.fdl.cryptography.EgovPasswordEncoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Component("cryptoARIAUtil")
public class CryptoARIAUtil {

    private static final Logger LOGGER = LoggerFactory.getLogger(CryptoARIAUtil.class);

    @Value("${crypto.aria.password}")
    private String ariaPassword;

    @Value("${crypto.aria.hashed.password}")
    private String ariaHashedPassword;

    @Autowired
    private EgovCryptoService egovCryptoService;

    @PostConstruct
    public void init() {
        setEgovCryptoService();
    }

    public void setEgovCryptoService() {
        EgovPasswordEncoder passwordEncoder = new EgovPasswordEncoder();
        passwordEncoder.setAlgorithm("SHA-256");
        passwordEncoder.setHashedPassword(ariaHashedPassword);

        egovCryptoService.setPasswordEncoder(passwordEncoder);
    }

    /**
     * 문자열 복호화
     * @param plainText (암호화할 평문)
     * @return String (암호화된 문자열)
     */
    public String encryptData(String plainText) {
        String encodeText = null;
        try {
            byte[] encrypted = egovCryptoService.encrypt(plainText.getBytes("UTF-8"), ariaPassword);
            encodeText = Base64.encodeBase64String(encrypted);
        } catch(UnsupportedEncodingException uee) {
            LOGGER.error("encryptData ERROR");
        }
        return encodeText;
    }

    /**
     * 문자열 복호화
     * @param encodeText (복호화할 텍스트)
     * @return String (복호화 평문)
     */
    public String decryptData(String encodeText) {
        String plainText = null;
        try {
            byte[] base64dec = Base64.decodeBase64(encodeText);
            byte[] decrypted = egovCryptoService.decrypt(base64dec, ariaPassword);
            plainText = new String(decrypted, "UTF-8");
        } catch (UnsupportedEncodingException uee) {
            LOGGER.error("decryptData ERROR");
        }
        return plainText;
    }

    /**
     * 정보 Map 복호화
     * @param infoMap
     * @param type (Map 변경 전 객체의 클래스)
     * @param decryptEnum (복호화 해야하는 칼럼)
     * @return T (타입에 맞는 클래스 인스턴스)
     */
    public <T> T decryptInfoMap(Map<String, Object> infoMap, Class<T> type, CryptoEnum decryptEnum) {
        ObjectMapper objectMapper = new ObjectMapper();
        // TODO: 복호화 예시
        List<String> decryptTargetList = decryptEnum.getCryptoTargetList();

        for (String decryptTargetStr : decryptTargetList) {
            if (infoMap.containsKey(decryptTargetStr)) {
                try {
                    String decrypt = decryptData(StringUtil.nvl(infoMap.get(decryptTargetStr)));
                    infoMap.put(decryptTargetStr, decrypt);
                } catch (Exception e) {
                    LOGGER.error(decryptTargetStr + " 복호화 오류");
                    LOGGER.error("error message >> " + e.getMessage());
                }
            }
        }
//        if (infoMap.containsKey("email")) {
//            try {
//                String decrypt = decryptData(StringUtil.nvl(infoMap.get("email")));
//                infoMap.put("email", decrypt);
//            } catch (Exception e) {
//                LOGGER.error("email 복호화 오류");
//                LOGGER.error("error message >> " + e.getMessage());
//            }
//        }

        return objectMapper.convertValue(infoMap, type);
    }

    /**
     * 정보 List 복호화
     * @param infoList (VO 리스트)
     * @param type (Map 변경 전 객체의 클래스)
     * @param decryptEnum (복호화 해야하는 칼럼)
     * @return List<T> (복호화한 사용자 정보 리스트)
     */
    public <T> List<T> decryptInfoList(List<T> infoList, Class<T> type, CryptoEnum decryptEnum) {
        if (infoList == null || infoList.isEmpty()) {
            return Collections.emptyList();
        }

        List<T> resultList = new ArrayList<T>(infoList.size());
        for (int i = 0; i < infoList.size(); i++) {
            ObjectMapper objectMapper = new ObjectMapper();
            T tempVO = (T) decryptInfoMap(objectMapper.convertValue(infoList.get(i), Map.class), type, decryptEnum);
            resultList.add(tempVO);
        }

        return resultList;
    }

    /**
     * 정보 Map 암호화
     * @param infoMap
     * @param type (Map 변경 전 객체의 클래스)
     * @param encryptEnum (암호화 해야하는 칼럼)
     * @return T (타입에 맞는 클래스 인스턴스)
     */
    public <T> T encryptInfoMap(Map<String, Object> infoMap, Class<T> type, CryptoEnum encryptEnum) {
        ObjectMapper objectMapper = new ObjectMapper();
        List<String> encryptTargetList = encryptEnum.getCryptoTargetList();

        for (String encryptTargetStr : encryptTargetList) {
            if (infoMap.containsKey(encryptTargetStr)) {
                try {
                    String encrypt = encryptData(StringUtil.nvl(infoMap.get(encryptTargetStr)));
                    infoMap.put(encryptTargetStr, encrypt);
                } catch (Exception e) {
                    LOGGER.error(encryptTargetStr + " 암호화 오류");
                    LOGGER.error("error message >> " + e.getMessage());
                }
            }
        }

//        if (encryptColArr.length > 0) {
//            for (int i = 0; i < encryptColArr.length; i++) {
//                if (infoMap.containsKey(encryptColArr[i])) {
//                    try {
//                        String encrypt = encryptData(StringUtil.nvl(infoMap.get(encryptColArr[i])));
//                        infoMap.put(encryptColArr[i], encrypt);
//                    } catch (Exception e) {
//                        LOGGER.error(encryptColArr[i] + " 암호화 오류");
//                        LOGGER.error("error message >> " + e.getMessage());
//                    }
//                }
//            }
//        }

        return objectMapper.convertValue(infoMap, type);
    }

    /**
     * 정보 List 암호화
     * @param infoList (VO 리스트)
     * @param type (Map 변경 전 객체의 클래스)
     * @param encryptEnum (암호화 해야하는 칼럼)
     * @return List<T> (암호화한 사용자 정보 리스트)
     */
    public <T> List<T> encryptInfoList(List<T> infoList, Class<T> type, CryptoEnum encryptEnum) {
        if (infoList == null || infoList.isEmpty()) {
            return Collections.emptyList();
        }

        List<T> resultList = new ArrayList<T>(infoList.size());
        for (int i = 0; i < infoList.size(); i++) {
            ObjectMapper objectMapper = new ObjectMapper();
            T tempVO = (T) encryptInfoMap(objectMapper.convertValue(infoList.get(i), Map.class), type, encryptEnum);
            resultList.add(tempVO);
        }

        return resultList;
    }
}
