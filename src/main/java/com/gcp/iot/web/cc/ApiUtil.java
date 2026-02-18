/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ApiUtil.java
 * Author       : 송백호
 * Created on 2025. 03. 06.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * [공통 Util] API Util<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 03. 06.</li>
 */
@Slf4j
@Component
public class ApiUtil {

    /**
     * GET 형식 API 요청 및 응답
     * @param url
     * @param request (HttpEntity<Map<String, Object>>)
     * @return String (body String)
     */
    public static String apiGet(String url, HttpEntity<Map<String, Object>> request) {
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, request, String.class);

        return response.getBody();
    }

    /**
     * POST 형식 API 요청 및 응답
     * @param url
     * @param request (HttpEntity<Map<String, Object>>)
     * @return String (body String)
     */
    public static String apiPost(String url, HttpEntity<Map<String, Object>> request) {
        RestTemplate restTemplate = new RestTemplate();
        log.info("API POST url = {}", url);
        log.info("API request = {}", request);
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
        log.info("API response = {}", response);
        return response.getBody();
    }

    /**
     * PUT 형식 API 요청 및 응답
     * @param url
     * @param request (HttpEntity<Map<String, Object>>)
     * @return String (body String)
     */
    public static String apiPut(String url, HttpEntity<Map<String, Object>> request) {
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.PUT, request, String.class);

        return response.getBody();
    }

    /**
     * DELETE 형식 API 요청 및 응답
     * @param url
     * @param request (HttpEntity<Map<String, Object>>)
     * @return String (body String)
     */
    public static String apiDelete(String url, HttpEntity<Map<String, Object>> request) {
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.DELETE, request, String.class);

        return response.getBody();
    }
}
