/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ResourceCompositionDiagramServiceImpl.java
 * Author       : 송백호
 * Created on 2025. 02. 27.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.sm.rc.service.impl;

import com.gcp.iot.web.cc.ApiUtil;
import com.gcp.iot.web.cc.JSONUtil;
import com.gcp.iot.web.sm.rc.mapper.ResourceCompositionDiagramMapper;
import com.gcp.iot.web.sm.rc.service.ResourceCompositionDiagramService;
import com.gcp.iot.web.vo.dvo.PlfDefaultVO;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * [서비스관리]자원 구성도 서비스 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 27.</li>
 */
@Service
@RequiredArgsConstructor
public class ResourceCompositionDiagramServiceImpl implements ResourceCompositionDiagramService {

    private final ResourceCompositionDiagramMapper resourceCompositionDiagramMapper;

    @Value("${iot.platform.url}")
    private String platformUrl;

    @Value("${iot.platform.root}")
    private String platformRoot;

    /**
     * 자원 구성도 목록 조회
     * @return PlfDefaultVO
     * @exception Exception
     */
    @Override
    public PlfDefaultVO selectResourceCompositionRootTree() throws Exception {
        // rootVO 내 childrenList 조회
        StringBuilder sb = new StringBuilder(platformUrl + platformRoot);
        sb.append("?rcn=4&fu=2");

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(new MediaType[]{MediaType.ALL, MediaType.APPLICATION_JSON}));
        headers.set("X-M2M-RI", "12345");
        headers.set("X-M2M-Origin", "Sae00001");

        Map<String, Object> requestData = new HashMap<String, Object>();

        HttpEntity<Map<String, Object>> request = new HttpEntity<Map<String, Object>>(requestData, headers);

        String jsonString = ApiUtil.apiGet(sb.toString(), request);

        // rootVO 상세 조회
        sb = new StringBuilder(platformUrl + platformRoot);
        sb.append("?rcn=1&fu=2");

        String rootJsonString = ApiUtil.apiGet(sb.toString(), request);
        PlfDefaultVO rootVO = JSONUtil.convertPlfStringToVO(rootJsonString);

        List<PlfDefaultVO> resultList = new ArrayList<PlfDefaultVO>();
        try {
            resultList = JSONUtil.convertPlfStringToVOList(jsonString);
            resultList = buildTreeComposition(resultList);

            rootVO.setChildrenList(resultList);
        } catch (Exception e) {
//            e.printStackTrace();
        }

        return rootVO;
    }

    /**
     * 자원 구성도 상세 조회
     * @param ri
     * @return T (타입에 맞는 IoT_Platform VO)
     * @exception Exception
     */
    @Override
    public <T extends PlfDefaultVO> T selectResourceDetail(String ri) throws Exception {
        StringBuilder sb = new StringBuilder(platformUrl);
        sb.append((StringUtils.isEmpty(ri) ? platformRoot : ri));
        sb.append("?rcn=1&fu=2");

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(new MediaType[]{MediaType.ALL, MediaType.APPLICATION_JSON}));
        headers.set("X-M2M-RI", "12345");
        headers.set("X-M2M-Origin", "Sae00001");

        Map<String, Object> requestData = new HashMap<String, Object>();
        requestData.put("rcn", "1");
        requestData.put("fu", "2");

        HttpEntity<Map<String, Object>> request = new HttpEntity<Map<String, Object>>(requestData, headers);
        String jsonString = ApiUtil.apiGet(sb.toString(), request);

        T result = JSONUtil.convertPlfStringToVO(jsonString);

        return result;
    }

    /**
     * List를 Tree구조로 변환
     * @param plfDefaultVOList (API response를 변환한 List)
     * @return List<PlfDefaultVO>
     * @exception Exception
     */
    private static List<PlfDefaultVO> buildTreeComposition(List<PlfDefaultVO> plfDefaultVOList) {
        Map<String, PlfDefaultVO> nodeMap = new HashMap<>(); // 모든 노드를 저장하는 Map
        Map<String, List<PlfDefaultVO>> parentMap = new HashMap<>(); // 부모-자식 관계 매핑

        // 1. 모든 객체를 ri(자신의 ID) 기준으로 Map에 저장
        for (PlfDefaultVO node : plfDefaultVOList) {
            nodeMap.put(node.getRi(), node);
            parentMap.putIfAbsent(node.getPi(), new ArrayList<>()); // 부모 ID에 대한 리스트 초기화
            parentMap.get(node.getPi()).add(node); // 부모 ID를 기준으로 자식 추가
        }

        // 2. 부모-자식 관계 연결
        for (Map.Entry<String, List<PlfDefaultVO>> entry : parentMap.entrySet()) {
            String parentId = entry.getKey();
            List<PlfDefaultVO> children = entry.getValue();

            if (nodeMap.containsKey(parentId)) {
                nodeMap.get(parentId).getChildrenList().addAll(children);
            }
        }

        // 3. 루트 노드 찾기 (pi가 없는 노드)
        List<PlfDefaultVO> rootNodes = new ArrayList<>();

        for (PlfDefaultVO node : plfDefaultVOList) {
            if (!nodeMap.containsKey(node.getPi())) { // 부모 ID(pi)가 다른 ri에 매칭되지 않으면 루트
                rootNodes.add(node);
            }
        }

        return rootNodes;
    }
}
