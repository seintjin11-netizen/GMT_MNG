/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ServiceManageServiceImpl.java
 * Author       : 송백호
 * Created on 2025. 02. 11.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.sm.sm.service.impl;

import com.gcp.iot.web.cc.ApiUtil;
import com.gcp.iot.web.cc.CommonUtils;
import com.gcp.iot.web.cc.JSONUtil;
import com.gcp.iot.web.cc.StringUtil;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.dm.dm.mapper.DeviceManageMapper;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.gm.mapper.DeviceGroupManageMapper;
import com.gcp.iot.web.dm.gm.vo.DeviceGroupManageVO;
import com.gcp.iot.web.dm.mm.mapper.DataModelManageMapper;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;
import com.gcp.iot.web.sm.sm.mapper.ServiceManageMapper;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.sm.sm.vo.ServiceManageVO;
import com.gcp.iot.web.ss.um.mapper.UserManageMapper;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import com.gcp.iot.web.vo.dvo.PlfDefaultVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * [서비스관리]서비스 관리 서비스 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 11.</li>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ServiceManageServiceImpl implements ServiceManageService {

    private final ServiceManageMapper serviceManageMapper;
    private final DataModelManageMapper dataModelManageMapper;
    private final DeviceManageMapper deviceManageMapper;
    private final UserManageMapper userManageMapper;
    private final DeviceGroupManageMapper deviceGroupManageMapper;

    @Value("${iot.platform.url}")
    private String platformUrl;

    @Value("${iot.platform.root}")
    private String platformRoot;

    @Value("${iot.manager.url}")
    private String manageUrl;

    @Value("${datasource.max.size}")
    private int datasourceMaxSize;

    @Value("${datasource.max.size.unit}")
    private String datasourceMaxSizeUnit;

    @Value("${iot.notification.cin.url}")
    private String notificationUrl;

    /**
     * 서비스 목록 총 개수 조회
     * @param searchVO
     * @return int
     * @exception SQLException
     */
    @Override
    public int selectServiceListCnt(ServiceManageVO searchVO) throws SQLException {
        return serviceManageMapper.selectServiceListCnt(searchVO);
    }

    /**
     * 서비스 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<ServiceManageVO>
     * @exception Exception
     */
    @Override
    public List<ServiceManageVO> selectServiceList(ServiceManageVO searchVO, LoginVO loginVO) throws Exception {
        // TODO: 기기수, 디스크 누적 사용량, 디스크 사용률, 데이터 수집건수, 제어 실행건수, 응용서비스 항목 조회 필요
        // API request & response
        StringBuilder sb = new StringBuilder(platformUrl + platformRoot);
        sb.append("?rcn=4&fu=2");

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(new MediaType[]{MediaType.ALL, MediaType.APPLICATION_JSON}));
        headers.set("X-M2M-RI", "12345");
        headers.set("X-M2M-Origin", "Sae00001");

        Map<String, Object> requestData = new HashMap<String, Object>();
        HttpEntity<Map<String, Object>> apiRequest = new HttpEntity<Map<String, Object>>(requestData, headers);

        String jsonString = ApiUtil.apiGet(sb.toString(), apiRequest);
        List<PlfDefaultVO> plfSrvcList = JSONUtil.convertPlfStringToVOList(jsonString, "csr");

        // platform에는 존재하지만 manage에는 존재하지 않는 서비스 포함
        List<PlfDefaultVO> filteredSrvcList = plfSrvcList.stream().filter(plfDefaultVO ->
                        StringUtil.getTimeToStringFormatAtPlf().compareTo(plfDefaultVO.getEt()) < 0)
                .collect(Collectors.toList());

        searchVO.setSrvcRiList(filteredSrvcList.stream().map(PlfDefaultVO::getRi).collect(Collectors.toList()));
        searchVO.setLoginUserId(loginVO.getUserId());

        List<ServiceManageVO> resultList = serviceManageMapper.selectServiceList(searchVO);
        resultList.forEach(serviceManageVO -> {
            serviceManageVO.setDataUseRt(calculateDataUsageRate(serviceManageVO.getDataUse()));
        });

        // 검색의 경우 매니저의 검색 결과만을 가지고 얼리 리턴한다.
        if (!StringUtil.isEmpty(searchVO.getSearchKeyword())) {
            return resultList;
        }

//        if (plfSrvcList.size() != resultList.size() && "admin".equals(loginVO.getAuthorCode())) {
//            resultList.addAll(plfSrvcList.stream()
//                    .filter(plfVO -> resultList.stream()
//                            .noneMatch(srvcVO -> srvcVO.getRi().equals(plfVO.getRi())))
//                    .map(plfVO -> new ServiceManageVO(plfVO.getRi()))
//                    .collect(Collectors.toList()));
//        }

        return resultList;
    }

    /**
     * 서비스 상세 조회
     * @param searchVO
     * @param loginVO
     * @return ServiceManageVO
     * @exception Exception
     */
    @Override
    public ServiceManageVO selectService(ServiceManageVO searchVO, LoginVO loginVO) throws Exception {
        // TODO: 기본정보 내 서비스 상태, 접속정보 (서비스 접근 URL, 어플리케이션 접속 정보), 기기 통계 항목 적용 필요
        searchVO.setLoginUserId(loginVO.getUserId());
        searchVO.setLoginUserAuthorCode(loginVO.getAuthorCode());
        ServiceManageVO resultVO = serviceManageMapper.selectService(searchVO);

        /**
         * resultVO의 상태
         *  1. 사용자
         *   1) 권한이 있는 경우 : 온전한 VO 출력
         *   2) 권한이 없는 경우 : null 출력
         *  2. 관리자
         *   1) 삭제된 경우 : 온전한 VO 출력
         *   2) 삭제되지 않은 경우 : 온전한 VO 출력
         *   3) platform에만 있는 경우 : null 출력
         */
        if ("admin".equals(searchVO.getLoginUserAuthorCode())) {
            if (CommonUtils.isEmpty(resultVO)) {
                resultVO = searchVO;
            } else if ("N".equals(resultVO.getUseYn())) {
                resultVO = null;
            }
        }

        // 서비스 하위 데이터 모델 목록 조회
        if (!CommonUtils.isEmpty(resultVO) && StringUtils.isNotEmpty(resultVO.getSrvcId())) {
            resultVO.setDataUseRt(calculateDataUsageRate(resultVO.getDataUse()));
            DataModelManageVO dataModelManageVO = new DataModelManageVO();
            dataModelManageVO.setSrvcId(resultVO.getSrvcId());
            // 서비스 내 데이터모델이므로 bscMdlYn이 Y인 항목들만 조회
            dataModelManageVO.setBscMdlYn("Y");
            // 삭제 여부에 따른 데이터모델 조회를 위해 서비스 VO의 searchUseYn 필드를 통해 조회한다.
            dataModelManageVO.setUseYn(searchVO.getSearchUseYn());
            resultVO.setDataModelManageVOList(dataModelManageMapper.selectDataModelList(dataModelManageVO));
        }

        return resultVO;
    }

    /**
     * 사용자 서비스 목록 조회
     * @return List<EgovMap>
     * @throws SQLException
     */
    @Override
    public List<EgovMap> selectUserServiceList() throws SQLException {
        return serviceManageMapper.selectUserServiceList();
    }

    /**
     * 사용자에게 부여된 서비스 목록을 조회한다.
     * @return
     * @throws SQLException
     */
    @Override
    public List<EgovMap> selectAssignedServiceList(LoginVO loginVO) throws SQLException {
        return serviceManageMapper.selectAssignedServiceList(loginVO);
    }

    /**
     * 선택 서비스를 이용할 수 있는 유저 목록을 조회한다.
     * @param loginVO 로그인 사용자 VO
     * @param serviceManageVO 서비스 관리 VO
     * @return 사용자 목록
     * @throws SQLException exception
     */
    @Override
    public List<EgovMap> selectServiceUserList(LoginVO loginVO, ServiceManageVO serviceManageVO) throws SQLException {
        return serviceManageMapper.selectServiceUserList(serviceManageVO);
    }

    /**
     * 서비스 단일 삭제
     * @param loginVO
     * @param serviceManageVO
     * @return int
     * @exception Exception
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public int deleteService(ServiceManageVO serviceManageVO, LoginVO loginVO) throws Exception {
        int result = 1;

        ServiceManageVO validVO = selectService(serviceManageVO, loginVO);
        if (CommonUtils.isEmpty(validVO)) {
            throw new EyesBoxException(ErrorCode.DELETE_SERVICE_NOT_FOUND);
        }
        serviceManageVO.setMdfcnId(loginVO.getUserId());

        // srvcId가 없는 경우에는 PlatformDB에만 존재하는 서비스
        if (StringUtils.isNotEmpty(validVO.getSrvcId())) {
            result = serviceManageMapper.deleteService(serviceManageVO);
        }

        // Platform DB 연동 (et만 수정)
        if (result > 0) {
            StringBuilder sb = new StringBuilder(platformUrl + serviceManageVO.getRi());

            HttpHeaders headers = new HttpHeaders();
            headers.setAccept(Arrays.asList(new MediaType[]{MediaType.ALL, MediaType.APPLICATION_JSON}));
            headers.set("X-M2M-RI", "12345");
            headers.set("X-M2M-Origin", "Sae00001");
            headers.set("Content-Type", "application/json;ty=16");

            Map<String, Object> requestData = new HashMap<String, Object>();
            Map<String, Object> innerData = new HashMap<>();
            innerData.put("et", StringUtil.getTimeToStringFormatAtPlf());
            requestData.put("m2m:csr", innerData);

            HttpEntity<Map<String, Object>> request = new HttpEntity<Map<String, Object>>(requestData, headers);
            log.debug("PUT request = {}", request);
            String jsonString = ApiUtil.apiPut(sb.toString(), request);
            log.debug("PUT response = {}", jsonString);

            Map<String, Object> tempMap = JSONUtil.convertPlfStringToMap(jsonString);
            if (tempMap.containsKey("m2m:dbg")) {
                // 해당 메서드 로직의 Rollback을 위한 Exception 전달
                throw new EyesBoxException(ErrorCode.DELETE_SERVICE_FAIL);
            }
        }

        return result;
    }

    /**
     * 서비스 다중 삭제
     * @param deleteServiceVOList
     * @param loginVO
     * @return int
     * @exception Exception
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public int deleteServiceList(List<ServiceManageVO> deleteServiceVOList, LoginVO loginVO) throws Exception {
        List<ServiceManageVO> targetVOList = new ArrayList<ServiceManageVO>();

        for (ServiceManageVO deleteVO : deleteServiceVOList) {
            ServiceManageVO validVO = selectService(deleteVO, loginVO);
            if (CommonUtils.isEmpty(validVO)) {
                throw new EyesBoxException(ErrorCode.DELETE_SERVICE_NOT_FOUND);
            }

            deleteVO.setMdfcnId(loginVO.getUserId());
            targetVOList.add(deleteVO);
        }

        int result = serviceManageMapper.deleteServiceList(targetVOList);

        // Platform DB 연동 (et만 수정)
        if (result > 0) {
            for (ServiceManageVO targetVO : targetVOList) {
                StringBuilder sb = new StringBuilder(platformUrl + targetVO.getRi());

                HttpHeaders headers = new HttpHeaders();
                headers.setAccept(Arrays.asList(new MediaType[]{MediaType.ALL, MediaType.APPLICATION_JSON}));
                headers.set("X-M2M-RI", "12345");
                headers.set("X-M2M-Origin", "Sae00001");
                headers.set("Content-Type", "application/json;ty=16");

                Map<String, Object> requestData = new HashMap<String, Object>();
                Map<String, Object> innerData = new HashMap<>();
                innerData.put("et", StringUtil.getTimeToStringFormatAtPlf());
                requestData.put("m2m:csr", innerData);

                HttpEntity<Map<String, Object>> request = new HttpEntity<Map<String, Object>>(requestData, headers);
                log.debug("PUT request = {}", request);
                String jsonString = ApiUtil.apiPut(sb.toString(), request);
                log.debug("PUT response = {}", jsonString);

                Map<String, Object> tempMap = JSONUtil.convertPlfStringToMap(jsonString);
                if (tempMap.containsKey("m2m:dbg")) {
                    // 해당 메서드 로직의 Rollback을 위한 Exception 전달
                    throw new EyesBoxException(ErrorCode.DELETE_SERVICE_FAIL);
                }
            }
        }

        return result;
    }

    /**
     * 서비스 항목 중복검사
     * @param checkDuplicateMap
     * @return int
     * @exception SQLException
     */
    @Override
    public int checkDuplicateService(Map<String, String> checkDuplicateMap) throws SQLException {
        return serviceManageMapper.checkDuplicateService(checkDuplicateMap);
    }

    /**
     * 서비스 등록/수정
     * @param loginVO
     * @param serviceManageVO
     * @return ServiceManageVO
     * @exception SQLException
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public ServiceManageVO processService(ServiceManageVO serviceManageVO, LoginVO loginVO) throws Exception {
        boolean createServiceBool = !("u".equals(serviceManageVO.getSaveSe()));
        serviceManageVO.setRegId(loginVO.getUserId());
        serviceManageVO.setMdfcnId(loginVO.getUserId());
        serviceManageVO.setPlatformRoot(platformRoot);

        if (StringUtil.isEmpty(serviceManageVO.getSrvcNm())) {
            throw new EyesBoxException(ErrorCode.PROCESS_SERVICE_FAIL);
        }

        // 1. 서비스 등록/수정
        serviceManageMapper.processService(serviceManageVO);
        // 등록 이후 상세화면으로 이동할 때 필요한 ri 세팅
        if (StringUtils.isEmpty(serviceManageVO.getRi())) {
            serviceManageVO.setRi(platformRoot + "/" + serviceManageVO.getSrvcId());
        }

        // 2. 데이터 모델 등록/수정/삭제, 데이터 모델 필드 등록/수정
        List<DataModelManageVO> dataModelManageVOList = serviceManageVO.getDataModelManageVOList();
        if (dataModelManageVOList != null && !dataModelManageVOList.isEmpty()) {
            for (DataModelManageVO dataModelManageVO : dataModelManageVOList) {
                dataModelManageVO.setSrvcId(serviceManageVO.getSrvcId());
                dataModelManageMapper.processDataModelAndFieldList(dataModelManageVO);

                // 해당 서비스 데이터 모델과 매핑되어 있지 않은 기기 목록을 조회하여 기기 데이터 모델에 추가한다.
                String aei = "2-" + StringUtil.getTimeMillisToStringFormatAtPlf();
                HttpHeaders headers = new HttpHeaders();
                headers.setAccept(Arrays.asList(new MediaType[] {MediaType.ALL, MediaType.APPLICATION_JSON}));
                headers.set("X-M2M-RI", "12345");
                headers.set("X-M2M-Origin", aei);

                List<DeviceManageVO> unmappedDvcList = deviceManageMapper.selectUnmappedDataModelDeviceList(dataModelManageVO);
                log.info("unmappedDvcList = {}", unmappedDvcList.size());
                for (DeviceManageVO deviceManageVO : unmappedDvcList) {
                    dataModelManageVO.setPlatformRoot(deviceManageVO.getRi());
                    dataModelManageVO.setDvcId(deviceManageVO.getDvcId());
                    dataModelManageMapper.createDvcDataModel(dataModelManageVO);

                    // 플랫폼 cnt와 sub을 생성한다.
                    createCntFromPlf(deviceManageVO, dataModelManageVO, headers);
                    createSubFromPlf(deviceManageVO, dataModelManageVO, headers);
                }
            }
        }

        // 3. 데이터 모델 삭제
        // 데이터 모델 삭제 시, 해당 서비스 데이터 모델을 참조하는 기기 데이터모델도 삭제한다.
        if (serviceManageVO.getDelDataMdlIdList() != null && !serviceManageVO.getDelDataMdlIdList().isEmpty()) {
            dataModelManageMapper.deleteDataModelListById(serviceManageVO.getDelDataMdlIdList());
            dataModelManageMapper.deleteDvcDataModelListById(serviceManageVO.getDelDataMdlIdList());
        }

        // 4. 데이터 모델 필드 삭제
        if (serviceManageVO.getDelDataFldIdList() != null && !serviceManageVO.getDelDataFldIdList().isEmpty()) {
            dataModelManageMapper.deleteDataModelFieldListById(serviceManageVO.getDelDataFldIdList());
        }

        // 5. 관리자 한정으로 서비스 등록인 경우에는 권한 부여
        // 6. 미분류 그룹 추가
        if (createServiceBool) {
            userManageMapper.createServiceAdminUserList(serviceManageVO);

            DeviceGroupManageVO deviceGroupManageVO = new DeviceGroupManageVO();
            deviceGroupManageVO.setRegId(loginVO.getUserId());
            deviceGroupManageVO.setSrvcId(serviceManageVO.getSrvcId());

            deviceGroupManageMapper.createDefaultGroup(deviceGroupManageVO);
        }

        if ("cc".equals(serviceManageVO.getSaveSe())) {
            StringBuilder sb = new StringBuilder(platformUrl + platformRoot);

            HttpHeaders headers = new HttpHeaders();
            headers.setAccept(Arrays.asList(new MediaType[]{MediaType.ALL, MediaType.APPLICATION_JSON}));
            headers.set("X-M2M-RI", "12345");
            headers.set("X-M2M-Origin", "Sae00001");
            headers.set("Content-Type", "application/json;ty=16");

            Map<String, Object> requestData = new HashMap<String, Object>();
            Map<String, Object> innerData = new HashMap<>();
            innerData.put("cb", platformRoot.replace("/", ""));
            innerData.put("csi", platformRoot);
            innerData.put("rr", true);
            innerData.put("rn", serviceManageVO.getSrvcId());

//            List<String> innerArray = new ArrayList<>();
//            innerArray.add("http://172.168.1.125:8080");
//            innerArray.add("http://172.168.1.125:8081");
//            innerData.put("poa", innerArray);
            requestData.put("m2m:csr", innerData);

            HttpEntity<Map<String, Object>> request = new HttpEntity<Map<String, Object>>(requestData, headers);
            log.debug("POST request = {}", request);
            String jsonString = ApiUtil.apiPost(sb.toString(), request);
            log.debug("POST response = {}", jsonString);

            Map<String, Object> tempMap = JSONUtil.convertPlfStringToMap(jsonString);
            if (tempMap.containsKey("m2m:dbg")) {
                // 해당 메서드 로직의 Rollback을 위한 Exception 전달
                throw new EyesBoxException(ErrorCode.PROCESS_SERVICE_FAIL);
            }
        } else { // manage DB에 저장된 칼럼에 맞춰 수정
            StringBuilder sb = new StringBuilder(platformUrl + serviceManageVO.getRi());

            HttpHeaders headers = new HttpHeaders();
            headers.setAccept(Arrays.asList(new MediaType[]{MediaType.ALL, MediaType.APPLICATION_JSON}));
            headers.set("X-M2M-RI", "12345");
            headers.set("X-M2M-Origin", "Sae00001");
            headers.set("Content-Type", "application/json;ty=16");

            Map<String, Object> requestData = new HashMap<String, Object>();
            Map<String, Object> innerData = new HashMap<>();

//            List<String> innerArray = new ArrayList<>();
//            innerArray.add("http://172.168.1.125:8080");
//            innerArray.add("http://172.168.1.125:8081");
//            innerData.put("poa", innerArray);
            requestData.put("m2m:csr", innerData);

            HttpEntity<Map<String, Object>> request = new HttpEntity<Map<String, Object>>(requestData, headers);
            log.debug("PUT request = {}", request);
            String jsonString = ApiUtil.apiPut(sb.toString(), request);
            log.debug("PUT response = {}", jsonString);

            Map<String, Object> tempMap = JSONUtil.convertPlfStringToMap(jsonString);
            if (tempMap.containsKey("m2m:dbg")) {
                // 해당 메서드 로직의 Rollback을 위한 Exception 전달
                throw new EyesBoxException(ErrorCode.PROCESS_SERVICE_FAIL);
            }
        }

        return serviceManageVO;
    }

    /**
     * 플랫폼 컨테이너 생성을 요청한다.
     * @param deviceManageVO 기기 VO
     * @param dataModelManageVO 데이터모델 VO
     * @param cntHeaders 헤더
     */
    private void createCntFromPlf(DeviceManageVO deviceManageVO, DataModelManageVO dataModelManageVO,
            HttpHeaders cntHeaders) {
        cntHeaders.set("Content-Type", "application/json;ty=3");

        String createCntUri = platformUrl + deviceManageVO.getRi();

        Map<String, Object> cntRequestData = new HashMap<>();
        Map<String, Object> cntInnerData = new HashMap<>();

        cntInnerData.put("rn", dataModelManageVO.getDvcDataMdlId());
        cntRequestData.put("m2m:cnt", cntInnerData);

        HttpEntity<Map<String, Object>> createRequest = new HttpEntity<>(cntRequestData, cntHeaders);
        log.debug("[MANAGE TO PLATFORM] create cnt request = {}", createRequest);

        String createJsonString = ApiUtil.apiPost(createCntUri, createRequest);
        log.debug("[PLATFORM TO MANAGE] create cnt response = {}", createJsonString);

        validatePlatformResponse(createJsonString);
    }

    /**
     * 플랫폼 구독 생성을 요청한다
     * @param deviceManageVO 기기 VO
     * @param dataModelManageVO 데이터모델 VO
     * @param subHeaders 헤더
     */
    private void createSubFromPlf(DeviceManageVO deviceManageVO, DataModelManageVO dataModelManageVO,
            HttpHeaders subHeaders) {
        subHeaders.set("Content-Type", "application/json;ty=23");

        String createSubUri = platformUrl + deviceManageVO.getRi() +
                "/" + dataModelManageVO.getDvcDataMdlId();

        Map<String, Object> subRequestData = new HashMap<>();
        Map<String, Object> subInnerData = new HashMap<>();

        List<String> notificationUrls = new ArrayList<>();
        notificationUrls.add(manageUrl + notificationUrl);
        subInnerData.put("nu", notificationUrls);

        // 구독 리소스명을 sub-데이터모델 컨테이너명으로 설정한다.
        subInnerData.put("rn", "sub-" + dataModelManageVO.getCntanrNm());

        // 구독 알림 기준을 3(하위 리소스 생성), 4(하위 리소스 삭제)로 설정한다.
        Map<String, List<Integer>> enc = new HashMap<>();
        List<Integer> nets = new ArrayList<>();
        nets.add(3);
        nets.add(4);

        enc.put("net", nets);
        subInnerData.put("enc", enc);

        subRequestData.put("m2m:sub", subInnerData);

        HttpEntity<Map<String, Object>> createSubRequest = new HttpEntity<>(subRequestData, subHeaders);
        log.debug("[MANAGE TO PLATFORM] create sub request = {}", createSubRequest);
        log.debug("[MANAGE TO PLATFORM] createSubUri = {}", createSubUri);


        // 여기서 결함 발생
        String createJsonString = ApiUtil.apiPost(createSubUri, createSubRequest);
        log.debug("[PLATFORM TO MANAGE] create sub response = {}", createJsonString);

        validatePlatformResponse(createJsonString);
    }

    /**
     * 플랫폼 API 호출 결과를 검증한다.
     * @param response 플랫폼 응답 문자열
     */
    private void validatePlatformResponse(String response) {
        Map<String, Object> result = JSONUtil.convertPlfStringToMap(response);
        if (result.containsKey("m2m:dbg")) {
            throw new EyesBoxException(ErrorCode.DEVICE_PLATFORM_API_FAIL);
        }
    }

    /**
     * 서비스 데이터 모델 목록 조회
     * @return
     * @throws Exception
     */
    @Override
    public List<ServiceManageVO> selectServiceDataModelList() throws Exception {
        return serviceManageMapper.selectServiceDataModelList();
    }

    /**
     * 대시보드 서비스 리스트 조회
     * @param serviceManageVO
     * @param loginVO
     * @return List<ServiceManageVO>
     * @throws SQLException
     */
    @Override
    public List<ServiceManageVO> selectDashboardServiceList(ServiceManageVO serviceManageVO, LoginVO loginVO) throws SQLException {
        serviceManageVO.setLoginUserId(loginVO.getUserId());
        List<ServiceManageVO> resultList = serviceManageMapper.selectDashboardServiceList(serviceManageVO);

        return resultList;
    }

    /**
     * 서비스 목록을 엑셀로 변환하여 다운로드한다.
     * @param loginVO 로그인 사용자 Vo
     * @param serviceManageVO 서비스 관리 VO
     * @param request request
     * @param response response
     * @throws Exception exception
     */
    @Override
    public void downloadServiceListExcel(LoginVO loginVO, ServiceManageVO serviceManageVO, HttpServletRequest request,
            HttpServletResponse response) throws Exception {
        try {
            serviceManageVO.setLoginUserId(loginVO.getUserId());
            List<Map<String, Object>> resultList = serviceManageMapper.selectServiceListExcel(serviceManageVO);

            if (resultList.isEmpty()) {
                throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
            }

            resultList.forEach(vo -> {
                vo.put("dataUseRt", calculateDataUsageRate(String.valueOf(vo.get("dataUse"))));
            });

            String[] headerKey = {"srvcNm", "dvcRegPlcySe", "useYn", "srvcId", "ri", "dataCollectTotCnt", "controlTotCnt",
                    "dataUse", "dataUseRt", "regDt", "mdfcnDt"};

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/service_list_template.xlsx"), headerKey, resultList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "서비스_목록");
        } catch (Exception e) {
            log.error("[Service List Excel Download Exception Occur] ", e);
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }

    /**
     * 데이터 사용률 계산
     * @param dataUse 데이터 사용량
     * @return String 사용률
     */
    private String calculateDataUsageRate(String dataUse) {
        if (StringUtil.isEmpty(dataUse)) {
            return "0.00";
        }

        double dataUseMB = Double.parseDouble(String.valueOf(dataUse));
        double maxSizeMB = convertToMB(datasourceMaxSize, datasourceMaxSizeUnit);

        // 사용률 계산 (소수점 2자리까지)
        double usageRate = (dataUseMB / maxSizeMB * 100);

        // 소수점 2자리까지 강제로 표시하고 단위 추가
        String formattedRate = String.format("%.2f", usageRate);
        return formattedRate;
    }

    /**
     * 용량 단위를 MB로 변환
     * @param size 용량 크기
     * @param unit 용량 단위 (MB, GB, TB)
     * @return double MB 단위로 변환된 용량
     */
    private double convertToMB(int size, String unit) {
        switch (unit.toUpperCase()) {
            case "TB":
                return size * 1024 * 1024; // TB -> MB
            case "GB":
                return size * 1024; // GB -> MB
            case "MB":
            default:
                return size;
        }
    }

}
