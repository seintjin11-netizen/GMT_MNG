/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : JSONUtil.java
 * Author       : 송백호
 * Created on 2025. 03. 05.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.gcp.iot.web.vo.dvo.*;
import org.apache.commons.lang3.StringUtils;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * [공통 Util] JSON Util<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 03. 04.</li>
 */
public class JSONUtil {

    private static Logger LOGGER = LoggerFactory.getLogger(JSONUtil.class);
    private final static String DEFAULT_SURFIX = "m2m:";

    /**
     * JSON String을 Map<String, Object>로 변환
     * @param jsonString
     * @return Map<String, Object>
     */
    public static Map<String, Object> convertPlfStringToMap(String jsonString) {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        if (StringUtils.isEmpty(jsonString) || jsonString.trim().isEmpty()) {
            return resultMap;
        }
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        try {
            resultMap = objectMapper.readValue(jsonString, Map.class);
        } catch (JsonProcessingException e) {
//            e.printStackTrace();
            LOGGER.error(e.getMessage());
        } catch (Exception e) {
//            e.printStackTrace();
            LOGGER.error(e.getMessage());
        }

        return resultMap;
    }

    /**
     * JSON String을 타입에 맞는 Platform VO로 변환
     * IoT_Platform에서 단일 객체 조회 혹은
     * @param jsonString
     * @return T (타입에 맞는 Platform VO)
     */
    public static <T extends PlfDefaultVO> T convertPlfStringToVO(String jsonString) {
        T resultVO = null;
        Map<String, Object> convertMap = convertPlfStringToMap(jsonString);

        resultVO = convertPlfMapToVO(convertMap);

        return resultVO;
    }

    /**
     * Map<String, Object>를 타입에 맞는 Platform VO로 변환
     * @param plfMap
     * @return T (타입에 맞는 Platform VO)
     */
    public static <T extends PlfDefaultVO> T convertPlfMapToVO(Map<String, Object> plfMap) {
        T resultVO = null;

        for (Map.Entry<String, Object> entry : plfMap.entrySet()) {
            resultVO = getPlfVOFromEntry(entry);
        }

        return resultVO;
    }

    /**
     * JSON String을 타입에 맞는 Platform VO List로 변환
     * @param jsonString
     * @return List<PlfDefaultVO> (타입에 맞는 Platform VO list)
     */
    public static List<PlfDefaultVO> convertPlfStringToVOList(String jsonString) {
        return convertPlfStringToVOList(jsonString, null);
    }

    /**
     * JSON String을 타입에 맞는 Platform VO List로 변환
     * @param jsonString
     * @param rsrcType (특정 타입)
     * @return List<PlfDefaultVO> (타입에 맞는 Platform VO list)
     */
    public static List<PlfDefaultVO> convertPlfStringToVOList(String jsonString, String rsrcType) {
        Map<String, Object> convertMap = convertPlfStringToMap(jsonString);

        List<PlfDefaultVO> resultList = convertPlfMapToVOList(convertMap, rsrcType);

        return resultList;
    }

    /**
     * Map<String, Object>를 타입에 맞는 Platform VO List로 변환
     * @param plfMap
     * @return List<PlfDefaultVO> (타입에 맞는 Platform VO list)
     */
    public static List<PlfDefaultVO> convertPlfMapToVOList(Map<String, Object> plfMap) {
        return convertPlfMapToVOList(plfMap, null);
    }

    /**
     * Map<String, Object>를 타입에 맞는 Platform VO List로 변환
     * @param plfMap
     * @param rsrcType (특정 타입)
     * @return List<PlfDefaultVO> (타입에 맞는 Platform VO list)
     */
    public static List<PlfDefaultVO> convertPlfMapToVOList(Map<String, Object> plfMap, String rsrcType) {
        List<PlfDefaultVO> resultList = new ArrayList<>();

        for (Map.Entry<String, Object> entry : plfMap.entrySet()) {
            if ((DEFAULT_SURFIX + "rsp").equals(entry.getKey())) {
                try {
                    ObjectMapper objectMapper = new ObjectMapper();
                    objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
                    Map<String, Object> tempMap = objectMapper.convertValue(entry.getValue(), Map.class);

                    for (Map.Entry<String, Object> tempEntry: tempMap.entrySet()) {
                        resultList.addAll(getPlfVOListFromEntry(tempEntry, rsrcType));
                    }
                } catch (Exception e) {
//                    e.printStackTrace();
                    LOGGER.error(e.getMessage());
                }
            } else {
                resultList.addAll(getPlfVOListFromEntry(entry, rsrcType));
            }
        }

        return resultList;
    }

    /**
     * Map Entry로 타입에 맞는 DVO 리턴
     * @param entry
     * @return T (타입에 맞는 클래스 인스턴스)
     */
    private static <T extends PlfDefaultVO> T getPlfVOFromEntry(Map.Entry<String, Object> entry) {
        T resultVO = null;
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        switch (entry.getKey()) {
            case DEFAULT_SURFIX + "cb":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), CbDVO.class);
                break;
            case DEFAULT_SURFIX + "ae":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), AeDVO.class);
                break;
            case DEFAULT_SURFIX + "cnt":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), CntDVO.class);
                break;
            case DEFAULT_SURFIX + "cin":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), CinDVO.class);
                break;
            case DEFAULT_SURFIX + "sub":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), SubDVO.class);
                break;
            case DEFAULT_SURFIX + "csr":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), CsrDVO.class);
                break;
            case DEFAULT_SURFIX + "acp":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), AcpDVO.class);
                break;
            case DEFAULT_SURFIX + "smd":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), SmdDVO.class);
                break;
            case DEFAULT_SURFIX + "ts":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), TsDVO.class);
                break;
            case DEFAULT_SURFIX + "tsi":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), TsiDVO.class);
                break;
            case DEFAULT_SURFIX + "nod":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), NodDVO.class);
                break;
            case DEFAULT_SURFIX + "grp":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), GrpDVO.class);
                break;
            case DEFAULT_SURFIX + "sgn":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), SgnDVO.class);
                break;
            case DEFAULT_SURFIX + "fwr":
            case DEFAULT_SURFIX + "bat":
            case DEFAULT_SURFIX + "dvi":
            case DEFAULT_SURFIX + "dvc":
            case DEFAULT_SURFIX + "rbo":
                resultVO = (T) objectMapper.convertValue(entry.getValue(), MgoDVO.class);
                break;
            default:
                break;
        }

        return resultVO;
    }

    /**
     * Map Entry로 타입에 맞는 DVO List 리턴
     * @param entry
     * @param rsrcType (특정 타입)
     * @return List<? extends PlfDefaultVO> (타입에 맞는 클래스 리스트)
     */
    private static List<PlfDefaultVO> getPlfVOListFromEntry(Map.Entry<String, Object> entry, String rsrcType) {
        List<PlfDefaultVO> resultList = new ArrayList<>();
        if (StringUtils.isNotEmpty(rsrcType) && !(DEFAULT_SURFIX + rsrcType).equals(entry.getKey())) {
            return resultList;
        }

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        switch (entry.getKey()) {
            case DEFAULT_SURFIX + "cb":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, CbDVO.class));
                break;
            case DEFAULT_SURFIX + "ae":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, AeDVO.class));
                break;
            case DEFAULT_SURFIX + "cnt":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, CntDVO.class));
                break;
            case DEFAULT_SURFIX + "cin":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, CinDVO.class));
                break;
            case DEFAULT_SURFIX + "sub":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, SubDVO.class));
                break;
            case DEFAULT_SURFIX + "csr":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, CsrDVO.class));
                break;
            case DEFAULT_SURFIX + "acp":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, AcpDVO.class));
                break;
            case DEFAULT_SURFIX + "smd":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, SmdDVO.class));
                break;
            case DEFAULT_SURFIX + "ts":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, TsDVO.class));
                break;
            case DEFAULT_SURFIX + "tsi":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, TsiDVO.class));
                break;
            case DEFAULT_SURFIX + "nod":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, NodDVO.class));
                break;
            case DEFAULT_SURFIX + "grp":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, GrpDVO.class));
                break;
            case DEFAULT_SURFIX + "fwr":
            case DEFAULT_SURFIX + "bat":
            case DEFAULT_SURFIX + "dvi":
            case DEFAULT_SURFIX + "dvc":
            case DEFAULT_SURFIX + "rbo":
                resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, MgoDVO.class));
                break;
            default:
                break;
        }

        return resultList;
    }

    public static Map<String, Object> convertStringToMap(String jsonString) {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        if (StringUtils.isEmpty(jsonString) || jsonString.trim().isEmpty()) {
            return resultMap;
        }
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        try {
            resultMap = objectMapper.readValue(jsonString, Map.class);
        } catch (JsonProcessingException e) {
//            e.printStackTrace();
            LOGGER.error(e.getMessage());
        } catch (Exception e) {
//            e.printStackTrace();
            LOGGER.error(e.getMessage());
        }

        return resultMap;
    }

    /**
     * JSON String을 Map List로 변환
     * @param jsonString
     * @param rsrcType (특정 타입)
     * @return List<EgovMap> (Map list)
     */
    public static List<EgovMap> convertPlfStringToMapList(String jsonString, String rsrcType) {
        Map<String, Object> convertMap = convertPlfStringToMap(jsonString);

        List<EgovMap> resultList = convertPlfMapToMapList(convertMap, rsrcType);

        return resultList;
    }

    /**
     * Map<String, Object>를 Map List로 변환
     * @param plfMap
     * @param rsrcType (특정 타입)
     * @return List<EgovMap> (map list)
     */
    public static List<EgovMap> convertPlfMapToMapList(Map<String, Object> plfMap, String rsrcType) {
        List<EgovMap> resultList = new ArrayList<EgovMap>();

        for (Map.Entry<String, Object> entry : plfMap.entrySet()) {
            if ((DEFAULT_SURFIX + "rsp").equals(entry.getKey())) {
                try {
                    ObjectMapper objectMapper = new ObjectMapper();
                    objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
                    Map<String, Object> tempMap = objectMapper.convertValue(entry.getValue(), Map.class);

                    for (Map.Entry<String, Object> tempEntry: tempMap.entrySet()) {
                        resultList.addAll(getMapListFromEntry(tempEntry, rsrcType));
                    }
                } catch (Exception e) {
//                    e.printStackTrace();
                    LOGGER.error(e.getMessage());
                }
            } else {
                resultList.addAll(getMapListFromEntry(entry, rsrcType));
            }
        }

        return resultList;
    }

    /**
     * Map Entry로 Map List 리턴
     * @param entry
     * @param rsrcType (특정 타입)
     * @return List<EgovMap>
     */
    private static List<EgovMap> getMapListFromEntry(Map.Entry<String, Object> entry, String rsrcType) {
        List<EgovMap> resultList = new ArrayList<EgovMap>();
        if (StringUtils.isNotEmpty(rsrcType) && !(DEFAULT_SURFIX + rsrcType).equals(entry.getKey())) {
            return resultList;
        }

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        resultList = objectMapper.convertValue(entry.getValue(), TypeFactory.defaultInstance().constructCollectionType(List.class, Map.class));

        return resultList;
    }
}
