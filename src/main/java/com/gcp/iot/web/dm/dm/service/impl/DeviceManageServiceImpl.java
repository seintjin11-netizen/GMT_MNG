/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceManageServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-02-21
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.dm.service.impl;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.gcp.iot.web.cc.ts.ClmtyBrdcHstryVO;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gcp.iot.web.cc.ApiUtil;
import com.gcp.iot.web.cc.CommonUtils;
import com.gcp.iot.web.cc.EgovStringUtil;
import com.gcp.iot.web.cc.JSONUtil;
import com.gcp.iot.web.cc.StringUtil;
import com.gcp.iot.web.cc.bp.service.GoogleMapService;
import com.gcp.iot.web.cc.bp.service.KakaoMapService;
import com.gcp.iot.web.cc.bp.vo.GoogleElevationVO;
import com.gcp.iot.web.cc.bp.vo.KakaoLocalVO;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.dm.dm.mapper.DeviceManageMapper;
import com.gcp.iot.web.dm.dm.service.DeviceManageService;
import com.gcp.iot.web.dm.dm.vo.DeviceExcelVO;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.gm.mapper.DeviceGroupManageMapper;
import com.gcp.iot.web.dm.gm.vo.DeviceGroupManageVO;
import com.gcp.iot.web.dm.mm.mapper.DataModelManageMapper;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;
import com.gcp.iot.web.sm.sm.mapper.ServiceManageMapper;
import com.gcp.iot.web.sm.sm.vo.ServiceManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import com.gcp.iot.web.vo.dvo.PlfDefaultVO;
import com.gcp.iot.web.vo.dvo.SubDVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [기기 관리] 기기 관리 서비스 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-21</li>
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class DeviceManageServiceImpl implements DeviceManageService {

	private final DeviceManageMapper deviceManageMapper;
	private final DeviceGroupManageMapper deviceGroupManageMapper;
	private final DataModelManageMapper dataModelManageMapper;
	private final ServiceManageMapper serviceManageMapper;
	private final KakaoMapService kakaoMapService;
	private final GoogleMapService googleMapService;

	@Value("${iot.platform.url}")
	private String PLATFORM_URL;

	@Value("${iot.platform.app.id}")
	private String APP_ID;

	@Value("${iot.manager.url}")
	private String MANAGER_URL;

	@Value("${iot.notification.cin.url}")
	private String NOTIFICATION_CIN_URL;

	@Value("${dicp.server.url}")
	private String DICP_SERVER_URL;

	@Value("${send.alert.transmission.api.url}")
	private String SEND_ALERT_TRANSMISSION_API_URL;

	/**
	 * 모든 기기 목록을 조회한다.
	 * @param deviceManageVO 기기 VO
	 * @param loginVO 로그인 사용자 VO
	 * @return 기기 목록
	 */
	@Override
	public List<DeviceManageVO> selectAllDeviceList(DeviceManageVO deviceManageVO, LoginVO loginVO) throws Exception {
		List<EgovMap> serviceList = serviceManageMapper.selectAssignedServiceList(loginVO);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.ALL, MediaType.APPLICATION_JSON));
		headers.set("X-M2M-RI", "12345");
		headers.set("X-M2M-Origin", "Sae00001");

		Map<String, Object> requestData = new HashMap<>();
		HttpEntity<Map<String, Object>> apiRequest = new HttpEntity<>(requestData, headers);

		deviceManageVO.setLoginUserId(loginVO.getUserId());
		List<DeviceManageVO> mngDvcList = deviceManageMapper.selectDeviceList(deviceManageVO);
		List<DeviceManageVO> resultList = new ArrayList<>(mngDvcList);

		StringBuilder sb;
		for (EgovMap map : serviceList) {
			String srvcRi = String.valueOf(map.get("ri"));
			sb = new StringBuilder(PLATFORM_URL)
					.append(srvcRi)
					.append("?rcn=4&fu=2");

			List<PlfDefaultVO> plfAeList = new ArrayList<>();
			try {
				String jsonString = ApiUtil.apiGet(sb.toString(), apiRequest);
				plfAeList = JSONUtil.convertPlfStringToVOList(jsonString, "ae");
			} catch (Exception e) {
				log.warn("[PLATFORM CONNECTION FAILED] 플랫폼에서 AE 목록 조회 실패. DB 데이터만 표시됩니다. Service: {}, Error: {}", srvcRi, e.getMessage());
				// 플랫폼 연결 실패 시 빈 리스트로 계속 진행
			}

			// 플랫폼에서 삭제된 ae를 조회하지 않도록 필터링한다.
			List<PlfDefaultVO> filteredAeList = plfAeList.stream()
					.filter(vo -> StringUtil.getTimeToStringFormatAtPlf().compareTo(vo.getEt()) < 0)
					.collect(Collectors.toList());

			if (!StringUtil.isEmpty(deviceManageVO.getSearchBeginRegDt()) && !StringUtil.isEmpty(deviceManageVO.getSearchEndRegDt())) {
				LocalDateTime beginDt = convertDateStrToDateTime(deviceManageVO.getSearchBeginRegDt());
				LocalDateTime endDt = convertDateStrToDateTime(deviceManageVO.getSearchEndRegDt()).plusDays(1).minusSeconds(1);
				filteredAeList = filteredAeList.stream()
						.filter(vo -> LocalDateTime.parse(vo.getCt(), DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss")).isAfter(beginDt)
								&& LocalDateTime.parse(vo.getCt(), DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss")).isBefore(endDt))
						.collect(Collectors.toList());
			}

			if (!StringUtil.isEmpty(deviceManageVO.getSearchKeyword())) {
				// TODO: 검색 조건 필요 시 추가
			}

			// 매니저에서 조회한 기기 목록을 srvcRi로 필터링 과정을 거친다.
			List<DeviceManageVO> filteredDvcList = mngDvcList.stream()
					.filter(vo -> vo.getSrvcRi().equals(srvcRi))
					.collect(Collectors.toList());

			// 매니저에서 조회한 기기 목록 크기와 플랫폼에서 조회한 기기 목록 크기가 다르면 플랫폼에서 미리 생성한 AE가 존재
			if (filteredAeList.size() != filteredDvcList.size()) {
				resultList.addAll(filteredAeList.stream()
						.filter(plfVO -> filteredDvcList.stream()
								.noneMatch(vo -> plfVO.getRi().equals(vo.getRi())))
						.map(plfVO -> new DeviceManageVO(plfVO, map))
						.collect(Collectors.toList()));
			}
		}

		return resultList;
	}

	/**
	 * 기기 목록을 조회한다.
	 * @param deviceManageVO 검색 VO
	 * @param loginVO 로그인 사용자 VO
	 * @return 기기 목록
	 */
	@Override
	public List<DeviceManageVO> selectDeviceList(DeviceManageVO deviceManageVO, LoginVO loginVO) throws Exception {
		List<EgovMap> serviceList = serviceManageMapper.selectAssignedServiceList(loginVO);

		deviceManageVO.setLoginUserId(loginVO.getUserId());
		List<DeviceManageVO> resultList = new ArrayList<>();

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.ALL, MediaType.APPLICATION_JSON));
		headers.set("X-M2M-RI", "12345");
		headers.set("X-M2M-Origin", "Sae00001");

		Map<String, Object> requestData = new HashMap<>();
		HttpEntity<Map<String, Object>> apiRequest = new HttpEntity<>(requestData, headers);

		StringBuilder sb;
		for (EgovMap map : serviceList) {

			if (!StringUtil.isEmpty(deviceManageVO.getSrvcRi()) && !deviceManageVO.getSrvcRi().equals(map.get("ri"))) {
				continue;
			}

			sb = new StringBuilder(PLATFORM_URL)
					.append(map.get("ri"))
					.append("?rcn=4&fu=2");

			DeviceManageVO searchVO = new DeviceManageVO();
			searchVO.setLoginUserId(loginVO.getUserId());
			searchVO.setSrvcRi((String)map.get("ri"));
			List<DeviceManageVO> serviceDeviceList = deviceManageMapper.selectDeviceList(searchVO);

			List<PlfDefaultVO> plfAeList = new ArrayList<>();
			try {
				String jsonString = ApiUtil.apiGet(sb.toString(), apiRequest);
				plfAeList = JSONUtil.convertPlfStringToVOList(jsonString, "ae");
			} catch (Exception e) {
				log.warn("[PLATFORM CONNECTION FAILED] 플랫폼에서 AE 목록 조회 실패. DB 데이터만 표시됩니다. Service: {}, Error: {}", map.get("ri"), e.getMessage());
				// 플랫폼 연결 실패 시 빈 리스트로 계속 진행
			}

			// 플랫폼에서 삭제된 ae를 조회하지 않도록 필터링한다.
			List<PlfDefaultVO> filteredAeList = plfAeList.stream()
					.filter(vo -> StringUtil.getTimeToStringFormatAtPlf().compareTo(vo.getEt()) < 0)
					.collect(Collectors.toList());

			if (!StringUtil.isEmpty(deviceManageVO.getSearchKeyword())) {
				// TODO: 검색 조건 필요 시 추가
			}

			resultList.addAll(serviceDeviceList);

			// 매니저에서 조회한 기기 목록 크기와 플랫폼에서 조회한 기기 목록 크기가 다르면 플랫폼에서 미리 생성한 AE가 존재
			if (filteredAeList.size() != serviceDeviceList.size()) {
				resultList.addAll(filteredAeList.stream()
						.filter(plfVO -> serviceDeviceList.stream()
								.noneMatch(vo -> plfVO.getRi().equals(vo.getRi())))
						.map(plfVO -> new DeviceManageVO(plfVO, map))
						.collect(Collectors.toList()));
			}
		}

		return resultList;
	}

	/**
	 * 매니저의 기기 목록을 조회한다.
	 * @param deviceManageVO 검색 VO
	 * @param loginVO 로그인 사용자 VO
	 * @return 기기 목록
	 */
	@Override
	public List<DeviceManageVO> selectManageDeviceList(DeviceManageVO deviceManageVO, LoginVO loginVO) throws
			Exception {
		deviceManageVO.setLoginUserId(loginVO.getUserId());

		return deviceManageMapper.selectDeviceList(deviceManageVO);
	}

	/**
	 * 기기 목록 개수를 조회한다.
	 * @param deviceManageVO 로그인 유저 아이디 포함 VO
	 * @return 기기 목록 개수
	 */
	@Override
	public int selectDeviceListCnt(DeviceManageVO deviceManageVO) {
		return deviceManageMapper.selectDeviceListCnt(deviceManageVO);
	}

	/**
	 * 기기를 등록/수정한다.
	 * @param loginVO 기기 등록 사용자
	 * @param deviceManageVO 기기 정보 VO
	 */
	@Override
	@Transactional(rollbackFor = Exception.class)
	public void processDevice(LoginVO loginVO, DeviceManageVO deviceManageVO) throws Exception {
		// API를 직접 호출하는 경우를 대비하여 기기 정보의 중복 여부를 다시 검사한다.
		validateDuplicateDvc(deviceManageVO);

		deviceManageVO.setPlatformRoot(deviceManageVO.getSrvcRi());
		// 제조일, 만료일을 yyyyMMdd 형식으로 변환한다.
		deviceManageVO.setDvcMnftrYmd(deviceManageVO.getDvcMnftrYmd().replace("-", ""));
		deviceManageVO.setDvcExpryYmd(deviceManageVO.getDvcExpryYmd().replace("-", ""));
		deviceManageVO.setRegId(loginVO.getUserId());
		deviceManageVO.setMdfcnId(loginVO.getUserId());

		// 기기를 저장하고 selectKey 로 dvcId 를 가져온다.
		deviceManageMapper.processDevice(deviceManageVO);

		if (StringUtil.isEmpty(deviceManageVO.getRi())) {
			String ri = deviceManageVO.getSrvcRi() + "/" + deviceManageVO.getDvcId();
			deviceManageVO.setRi(ri);
		}
		// 데이터 모델, 데이터 모델 필드를 등록/수정/삭제한다.
		List<DataModelManageVO> dataModelManageVOList = deviceManageVO.getDataModelManageVOList();
		if (!dataModelManageVOList.isEmpty()) {
			for (DataModelManageVO dataModelManageVO : dataModelManageVOList) {
				// 기본 데이터 모델이 아닌 경우, 서비스 데이터 모델 테이블에 등록/수정한다.
				if (dataModelManageVO.getBscMdlYn().equals("N")) {
					dataModelManageVO.setSrvcId(deviceManageVO.getSrvcId());
					dataModelManageMapper.processDataModelAndFieldList(dataModelManageVO);
				}

				dataModelManageVO.setPlatformRoot(deviceManageVO.getRi());
				// 기기 데이터 모델을 등록한다.
				if (StringUtil.isEmpty(dataModelManageVO.getDvcId()) && dataModelManageVO.getUseYn().equals("Y")) {
					dataModelManageVO.setDvcId(deviceManageVO.getDvcId());
					dataModelManageMapper.createDvcDataModel(dataModelManageVO);
				}
			}
		}

		// 데이터 모델 삭제 / 서비스 데이터 모델과 기기 데이터 모델의 use_yn 컬럼을 n으로 변경한다.
		if (!deviceManageVO.getDelDataMdlIdList().isEmpty()) {
			dataModelManageMapper.deleteDataModelListById(deviceManageVO.getDelDataMdlIdList());
			dataModelManageMapper.deleteDvcDataModelListById(deviceManageVO.getDelDataMdlIdList());
		}

		if (deviceManageVO.getSaveSe().equals("cc")) {
			String aei = "2-" + StringUtil.getTimeMillisToStringFormatAtPlf();

			HttpHeaders headers = new HttpHeaders();
			headers.setAccept(Arrays.asList(new MediaType[] {MediaType.ALL, MediaType.APPLICATION_JSON}));
			headers.set("X-M2M-RI", "12345");
			headers.set("X-M2M-Origin", aei);
			headers.set("Content-Type", "application/json;ty=2");

			createAeFromPlf(deviceManageVO, headers);

			// create cnt, sub
			if (!dataModelManageVOList.isEmpty()) {
				for (DataModelManageVO dataModelManageVO : dataModelManageVOList) {
					createCntFromPlf(deviceManageVO, dataModelManageVO, headers);
					createSubFromPlf(deviceManageVO, dataModelManageVO, headers);
				}
			}

		} else {
			// u, c
			String uri = PLATFORM_URL + deviceManageVO.getRi();

			HttpHeaders headers = new HttpHeaders();
			headers.setAccept(Arrays.asList(MediaType.ALL, MediaType.APPLICATION_JSON));
			headers.set("X-M2M-RI", "12345");
			// 수정 시 Origin 값은 영향을 주지 않는다.
			headers.set("X-M2M-Origin", "Sae00001");
			headers.set("Content-Type", "application/json;ty=2");

			Map<String, Object> requestData = new HashMap<String, Object>();
			Map<String, Object> innerData = new HashMap<>();

			// TODO: 필요에 따라 수정할 AE 필드 추가
			innerData.put("et", deviceManageVO.getDvcExpryYmd() + "T000000");
			requestData.put("m2m:ae", innerData);

			HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestData, headers);
			log.debug("[MANAGE TO PLATFORM] update ae request = {}", request);

			String jsonString = ApiUtil.apiPut(uri, request);
			log.debug("[PLATFORM TO MANAGE] update ae response = {}", jsonString);

			validatePlatformResponse(jsonString);

			// update and delete cnt, sub
			if (!dataModelManageVOList.isEmpty()) {
				List<String> delDataModelList = deviceManageVO.getDelDataMdlIdList();
				String deleteTime = StringUtil.getTimeToStringFormatAtPlf();

				// 플랫폼의 해당 AE의 CNT 목록을 조회한다.
				StringBuilder retrieveCntUri = new StringBuilder(PLATFORM_URL)
						.append(deviceManageVO.getRi())
						.append("?rcn=4&fu=2");

				Map<String, Object> retrieveCntRequestData = new HashMap<>();
				HttpEntity<Map<String, Object>> retrieveCntApiRequest = new HttpEntity<>(retrieveCntRequestData,
						headers);
				String cntJsonString = ApiUtil.apiGet(retrieveCntUri.toString(), retrieveCntApiRequest);
				List<PlfDefaultVO> plfCntList = JSONUtil.convertPlfStringToVOList(cntJsonString, "cnt");
				Set<String> plfCntRiSet = plfCntList.stream()
						.filter(vo -> StringUtil.getTimeToStringFormatAtPlf().compareTo(vo.getEt()) < 0)
						.map(PlfDefaultVO::getRi)
						.collect(Collectors.toSet());

				for (DataModelManageVO dataModelManageVO : dataModelManageVOList) {
					if (delDataModelList.contains(dataModelManageVO.getSrvcDataMdlId())) {
						deleteCntFromPlf(dataModelManageVO, deleteTime);
						deleteSubFromPlf(dataModelManageVO, deleteTime);
					} else if (deviceManageVO.getSaveSe().equals("u")) {
						// 플랫폼의 기기 컨테이너 목록에 존재하지 않는 데이터모델 ri가 있는 경우 수정시 추가된 데이터모델로 판단한다.
						if (!plfCntRiSet.contains(dataModelManageVO.getRi())) {
							createCntFromPlf(deviceManageVO, dataModelManageVO, headers);
							createSubFromPlf(deviceManageVO, dataModelManageVO, headers);
						}

						// TODO: 수정 시 필요한 input body 추가 / 매니저에서 플랫폼의 cnt 요소를 수정할 게 없음
						// requestData.put("m2m:cnt", innerData);
						//
						// request = new HttpEntity<>(requestData, headers);
						// log.debug("[MANAGE TO PLATFORM] update cnt request = {}", request);
						//
						// jsonString = ApiUtil.apiPut(uri, request);
						// log.debug("[PLATFORM TO MANAGE] update cnt response = {}", jsonString);
						//
						// plfResult = JSONUtil.convertPlfStringToMap(jsonString);
						// if (plfResult.containsKey("m2m:dbg")) {
						// 	throw new EyesBoxException(ErrorCode.DEVICE_PROCESS_FAIL);
						// }
					} else {
						createCntFromPlf(deviceManageVO, dataModelManageVO, headers);
						createSubFromPlf(deviceManageVO, dataModelManageVO, headers);
					}
				}
			}
		}
	}

	/**
	 * 플랫폼 기기 생성을 요청한다.
	 * @param deviceManageVO 기기 정보 VO
	 * @param headers headers
	 */
	private void createAeFromPlf(DeviceManageVO deviceManageVO, HttpHeaders headers) {
		String uri = PLATFORM_URL + deviceManageVO.getSrvcRi();

		Map<String, Object> requestData = new HashMap<String, Object>();
		Map<String, Object> innerData = new HashMap<>();
		innerData.put("api", APP_ID);
		innerData.put("rr", true);
		innerData.put("rn", deviceManageVO.getDvcId());
		innerData.put("et", deviceManageVO.getDvcExpryYmd() + "T000000");
		requestData.put("m2m:ae", innerData);

		HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestData, headers);
		log.debug("[MANAGE TO PLATFORM] process ae request = {}", request);

		try {
			String jsonString = ApiUtil.apiPost(uri, request);
			log.debug("[PLATFORM TO MANAGE] process ae response = {}", jsonString);

			validatePlatformResponse(jsonString);
		} catch (Exception e) {
			log.warn("[PLATFORM CONNECTION FAILED] 플랫폼 서버 연결 실패. DB에만 저장됩니다. Error: {}", e.getMessage());
			// 플랫폼 연결 실패해도 DB 저장은 유지 (개발/테스트 환경용)
			// 운영 환경에서는 이 catch 블록을 제거하고 예외를 throw 해야 합니다.
		}
	}

	/**
	 * 기기 정보의 중복 여부를 검사한다.
	 * 등록/수정 시 사용하는 내부 private method
	 * @param deviceManageVO 기기 정보 VO
	 */
	private void validateDuplicateDvc(DeviceManageVO deviceManageVO) {
		Map<String, Object> map = new HashMap<>();
		map.put("target", "dvcNm");
		map.put("targetValue", deviceManageVO.getDvcNm());
		DeviceManageVO result = deviceManageMapper.selectDeviceDuplicate(map);
		if (result != null && !result.getDvcNm().equals(deviceManageVO.getDvcNm())) {
			throw new EyesBoxException(ErrorCode.DEVICE_NM_DUPLICATE);
		}

		map.put("target", "sn");
		map.put("targetValue", deviceManageVO.getSn());
		result = deviceManageMapper.selectDeviceDuplicate(map);
		if (result != null && !result.getSn().equals(deviceManageVO.getSn())) {
			throw new EyesBoxException(ErrorCode.DEVICE_SN_DUPLICATE);
		}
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

		String createCntUri = PLATFORM_URL + deviceManageVO.getRi();

		Map<String, Object> cntRequestData = new HashMap<>();
		Map<String, Object> cntInnerData = new HashMap<>();

		cntInnerData.put("rn", dataModelManageVO.getDvcDataMdlId());
		cntRequestData.put("m2m:cnt", cntInnerData);

		HttpEntity<Map<String, Object>> createRequest = new HttpEntity<>(cntRequestData, cntHeaders);
		log.debug("[MANAGE TO PLATFORM] create cnt request = {}", createRequest);

		try {
			String createJsonString = ApiUtil.apiPost(createCntUri, createRequest);
			log.debug("[PLATFORM TO MANAGE] create cnt response = {}", createJsonString);

			validatePlatformResponse(createJsonString);
		} catch (Exception e) {
			log.warn("[PLATFORM CONNECTION FAILED] 플랫폼 CNT 생성 실패. DB에만 저장됩니다. Error: {}", e.getMessage());
		}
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

		String createSubUri = PLATFORM_URL + deviceManageVO.getRi() +
				"/" + dataModelManageVO.getDvcDataMdlId();

		Map<String, Object> subRequestData = new HashMap<>();
		Map<String, Object> subInnerData = new HashMap<>();

		List<String> notificationUrls = new ArrayList<>();
		notificationUrls.add(MANAGER_URL + NOTIFICATION_CIN_URL);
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

		try {
			String createJsonString = ApiUtil.apiPost(createSubUri, createSubRequest);
			log.debug("[PLATFORM TO MANAGE] create sub response = {}", createJsonString);

			validatePlatformResponse(createJsonString);
		} catch (Exception e) {
			log.warn("[PLATFORM CONNECTION FAILED] 플랫폼 SUB 생성 실패. DB에만 저장됩니다. Error: {}", e.getMessage());
		}
	}

	/**
	 * 플랫폼 구독 삭제를 요청한다
	 * @param dataModelManageVO 기기 VO
	 * @param deleteTime 동일한 삭제시간을 위해 파라미터로 받는다.
	 */
	private void deleteSubFromPlf(DataModelManageVO dataModelManageVO, String deleteTime) {
		String deleteSubUri = PLATFORM_URL + dataModelManageVO.getRi()
				+ "/sub-" + dataModelManageVO.getCntanrNm();

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.ALL, MediaType.APPLICATION_JSON));
		headers.set("X-M2M-RI", "12345");
		// 수정 시 Origin 값은 영향을 주지 않는다.
		headers.set("X-M2M-Origin", "Sae00001");
		headers.set("Content-Type", "application/json;ty=23");

		Map<String, Object> subRequestData = new HashMap<>();
		Map<String, Object> subInnerData = new HashMap<>();

		subInnerData.put("et", deleteTime);
		subRequestData.put("m2m:sub", subInnerData);

		HttpEntity<Map<String, Object>> deleteSubRequest = new HttpEntity<>(subRequestData, headers);
		log.debug("[MANAGE TO PLATFORM] delete sub request = {}", deleteSubRequest);

		String deleteJsonString = ApiUtil.apiPut(deleteSubUri, deleteSubRequest);
		log.debug("[PLATFORM TO MANAGE] delete sub response = {}", deleteJsonString);

		validatePlatformResponse(deleteJsonString);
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
	 * 기기 중복 여부를 검사한다.
	 * @param map 기기 이름, 시리얼 넘버
	 * @return int
	 */
	@Override
	public DeviceManageVO selectDeviceDuplicate(Map<String, Object> map) {
		return deviceManageMapper.selectDeviceDuplicate(map);
	}

	/**
	 * 기기 정보를 조회한다.
	 * @param deviceManageVO 기기 정보 VO
	 * @param loginVO 로그인 사용자 VO
	 * @return 기기 정보 VO
	 * @throws Exception
	 */
	@Override
	public DeviceManageVO selectDevice(DeviceManageVO deviceManageVO, LoginVO loginVO) throws Exception {
		DeviceManageVO result = deviceManageMapper.selectDevice(deviceManageVO);

		/**
		 * 플랫폼에서 먼저 등록된 기기를 연동하는 경우 매니저에서 조회되지 않는다.
		 * 파라미터의 ri가 존재한다면 플랫폼에만 등록되어 있는 AE 이므로 관련 데이터를 조합하여 리턴한다.
		 */
		if (CommonUtils.isEmpty(result) && !StringUtil.isEmpty(deviceManageVO.getRi())) {
			result = deviceManageVO;

			String ri = deviceManageVO.getRi();
			int lastSlashIndex = ri.lastIndexOf('/');

			String srvcRi = ri.substring(0, lastSlashIndex);
			ServiceManageVO searchVO = new ServiceManageVO(srvcRi);
			searchVO.setLoginUserId(loginVO.getUserId());
			ServiceManageVO serviceManageVO = serviceManageMapper.selectService(searchVO);

			result.setSrvcId(serviceManageVO.getSrvcId());

			return result;
		}

		// 관련 데이터 모델 리스트를 조회하여 VO에 담는다.
		if (EgovStringUtil.isNotEmpty(result.getDvcId())) {
			DataModelManageVO dataModelManageVO = new DataModelManageVO();
			dataModelManageVO.setDvcId(result.getDvcId());
			result.setDataModelManageVOList(dataModelManageMapper.selectDvcDataModelList(dataModelManageVO));

			HttpHeaders headers = new HttpHeaders();
			headers.setAccept(Arrays.asList(MediaType.ALL, MediaType.APPLICATION_JSON));
			headers.set("X-M2M-RI", "12345");
			// Origin 값은 영향을 주지 않는다.
			headers.set("X-M2M-Origin", "Sae00001");

			Map<String, Object> requestData = new HashMap<String, Object>();

			HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestData, headers);

			List<DataModelManageVO> dataModelManageVOList = result.getDataModelManageVOList();
			for (DataModelManageVO vo : dataModelManageVOList) {
				String uri = PLATFORM_URL + vo.getRi() + "?rcn=4&fu=2";
				log.info("[MANAGE TO PLATFORM] get subscription request = {}", request);

				String jsonString = ApiUtil.apiGet(uri, request);
				log.info("[PLATFORM TO MANAGE] get subscription response = {}", jsonString);

				validatePlatformResponse(jsonString);

				Map<String, Object> tmp = JSONUtil.convertPlfStringToMap(jsonString);
				if (tmp.containsKey("m2m:dbg")) {
					continue;
				}

				List<PlfDefaultVO> list = JSONUtil.convertPlfMapToVOList(tmp, "sub");
				for (PlfDefaultVO plfDefaultVO : list) {
					SubDVO subDVO = (SubDVO) plfDefaultVO;
					vo.getSubDVOList().add(subDVO);
				}
			}
		}

		return result;
	}

	/**
	 * 기기 활성화 여부를 변경한다.
	 * @param deviceManageVO 기기 정보 VO
	 * @param loginVO 로그인 사용자 VO
	 * @throws Exception exception
	 */
	@Override
	public void updateDeviceStts(DeviceManageVO deviceManageVO, LoginVO loginVO) throws Exception {
		deviceManageVO.setLoginUserId(loginVO.getUserId());
		deviceManageMapper.updateDeviceStts(deviceManageVO);

		String uri = PLATFORM_URL + deviceManageVO.getRi();

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.ALL, MediaType.APPLICATION_JSON));
		headers.set("X-M2M-RI", "12345");
		// 수정 시 Origin 값은 영향을 주지 않는다.
		headers.set("X-M2M-Origin", "Sae00001");
		headers.set("Content-Type", "application/json;ty=2");

		Map<String, Object> requestData = new HashMap<String, Object>();
		Map<String, Object> innerData = new HashMap<>();

		boolean rr;
		rr = "Y".equals(deviceManageVO.getDvcActvtnYn());

		innerData.put("rr", rr);
		requestData.put("m2m:ae", innerData);

		HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestData, headers);
		log.debug("[MANAGE TO PLATFORM] update ae rr status request = {}", request);

		String jsonString = ApiUtil.apiPut(uri, request);
		log.debug("[PLATFORM TO MANAGE] update ae rr status response = {}", jsonString);

		validatePlatformResponse(jsonString);
	}

	/**
	 * 단일 기기를 삭제한다.
	 * @param loginVO 로그인 사용자
	 * @param deviceManageVO 기기 정보 VO
	 */
	@Override
	public void deleteDevice(LoginVO loginVO, DeviceManageVO deviceManageVO) throws SQLException {
		if (EgovStringUtil.isEmpty(deviceManageVO.getDvcId()) || EgovStringUtil.isEmpty(deviceManageVO.getRi())) {
			throw new EyesBoxException(ErrorCode.DEVICE_DELETE_FAIL);
		}

		String deleteTime = StringUtil.getTimeToStringFormatAtPlf();

		deviceManageVO.setMdfcnId(loginVO.getUserId());
		deviceManageMapper.deleteDevice(deviceManageVO);

		// 플랫폼 기기를 삭제한다.
		deleteAeFromPlf(deviceManageVO, deleteTime);

		DataModelManageVO dataModelManageVO = new DataModelManageVO();
		dataModelManageVO.setDvcId(deviceManageVO.getDvcId());

		// 기기 데이터 모델을 가져온다.
		List<DataModelManageVO> dataModelManageVOList = dataModelManageMapper.selectDvcDataModelList(dataModelManageVO);
		if (!dataModelManageVOList.isEmpty()) {
			List<String> delDataMdlIdList = new ArrayList<>();

			for (DataModelManageVO vo : dataModelManageVOList) {
				// delete cnt, sub
				deleteCntFromPlf(vo, deleteTime);
				deleteSubFromPlf(vo, deleteTime);
				if (vo.getBscMdlYn().equals("N")) {
					delDataMdlIdList.add(vo.getSrvcDataMdlId());
				}
			}

			if (!delDataMdlIdList.isEmpty()) {
				dataModelManageMapper.deleteDataModelListById(delDataMdlIdList);
			}
			dataModelManageMapper.deleteDvcDataModelListByDvcId(deviceManageVO);
		}
	}

	/**
	 * N개의 기기를 삭제한다.
	 * @param loginVO 로그인 사용자
	 * @param deviceManageVOList 기기 정보 리스트 VO
	 * @throws SQLException
	 */
	@Override
	public void deleteDeviceList(LoginVO loginVO, List<DeviceManageVO> deviceManageVOList) throws SQLException {
		if (deviceManageVOList.isEmpty()) {
			throw new EyesBoxException(ErrorCode.DEVICE_NOT_SELECTED);
		}

		String deleteTime = StringUtil.getTimeToStringFormatAtPlf();

		deviceManageVOList.get(0).setMdfcnId(loginVO.getUserId());
		deviceManageMapper.deleteDeviceList(deviceManageVOList);

		for (DeviceManageVO deviceManageVO : deviceManageVOList) {
			DataModelManageVO dataModelManageVO = new DataModelManageVO();
			dataModelManageVO.setDvcId(deviceManageVO.getDvcId());

			// 플랫폼 기기를 삭제한다.
			deleteAeFromPlf(deviceManageVO, deleteTime);

			// 기기 데이터 모델을 가져온다.
			List<DataModelManageVO> dataModelManageVOList = dataModelManageMapper.selectDvcDataModelList(
					dataModelManageVO);
			if (!dataModelManageVOList.isEmpty()) {
				List<String> delDataMdlIdList = new ArrayList<>();

				for (DataModelManageVO vo : dataModelManageVOList) {
					deleteCntFromPlf(vo, deleteTime);
					deleteSubFromPlf(vo, deleteTime);
					if (vo.getBscMdlYn().equals("N")) {
						delDataMdlIdList.add(vo.getSrvcDataMdlId());
					}
				}

				if (!delDataMdlIdList.isEmpty()) {
					dataModelManageMapper.deleteDataModelListById(delDataMdlIdList);
				}
				dataModelManageMapper.deleteDvcDataModelListByDvcId(deviceManageVO);
			}
		}
	}

	/**
	 * 플랫폼 기기 삭제를 요청한다.
	 * @param deviceManageVO 기기 정보 VO
	 */
	private void deleteAeFromPlf(DeviceManageVO deviceManageVO, String deleteTime) {
		String uri = PLATFORM_URL + deviceManageVO.getRi();

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.ALL, MediaType.APPLICATION_JSON));
		headers.set("X-M2M-RI", "12345");
		// 수정 시 Origin 값은 영향을 주지 않는다.
		headers.set("X-M2M-Origin", "Sae00001");
		headers.set("Content-Type", "application/json;ty=2");

		Map<String, Object> requestData = new HashMap<String, Object>();
		Map<String, Object> innerData = new HashMap<>();

		// TODO: 필요에 따라 수정할 AE 필드 추가
		innerData.put("et", deleteTime);
		requestData.put("m2m:ae", innerData);

		HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestData, headers);
		log.debug("[MANAGE TO PLATFORM] delete ae request = {}", request);

		String jsonString = ApiUtil.apiPut(uri, request);
		log.debug("[PLATFORM TO MANAGE] delete ae response = {}", jsonString);

		validatePlatformResponse(jsonString);
	}

	/**
	 * 플랫폼 컨테이너 삭제를 요청한다.
	 * @param dataModelManageVO 데이터모델 VO
	 * @param deleteTime 동일한 삭제시간을 위해 파라미터로 받는다.
	 */
	private void deleteCntFromPlf(DataModelManageVO dataModelManageVO, String deleteTime) {
		String dataModelUri = PLATFORM_URL + dataModelManageVO.getRi();

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.ALL, MediaType.APPLICATION_JSON));
		headers.set("X-M2M-RI", "12345");
		// 수정 시 Origin 값은 영향을 주지 않는다.
		headers.set("X-M2M-Origin", "Sae00001");
		headers.set("Content-Type", "application/json;ty=3");

		Map<String, Object> cntRequestData = new HashMap<>();
		Map<String, Object> cntInnerData = new HashMap<>();

		cntInnerData.put("et", deleteTime);
		cntRequestData.put("m2m:cnt", cntInnerData);

		HttpEntity<Map<String, Object>> deleteRequest = new HttpEntity<>(cntRequestData, headers);
		log.debug("[MANAGE TO PLATFORM] delete cnt request = {}", deleteRequest);

		String deleteJsonString = ApiUtil.apiPut(dataModelUri, deleteRequest);
		log.debug("[PLATFORM TO MANAGE] delete cnt response = {}", deleteJsonString);

		validatePlatformResponse(deleteJsonString);
	}

	/**
	 * 기기 일괄 등록 엑셀 파일을 검증한다.
	 * @param loginVO 로그인 사용자
	 * @param wb 엑셀 파일
	 * @return 검증 결과, 오류 필드 리스트
	 * @throws Exception
	 */
	@Override
	public DeviceExcelVO checkBulkDevice(LoginVO loginVO, Workbook wb, DeviceManageVO deviceManageVO) throws Exception {
		Sheet sheet = wb.getSheetAt(0);

		Set<String> nameSet = new HashSet<>();
		Set<String> snSet = new HashSet<>();

		Map<String, Object> map = new HashMap<>();
		List<String> positions = new ArrayList<>();
		boolean isInvalid = false;
		for (int i = 4; i < sheet.getPhysicalNumberOfRows(); i++) {
			Row row = sheet.getRow(i);

			Cell dvcNmCell = row.getCell(0);
			dvcNmCell = checkNullCell(row, dvcNmCell, 0);

			String dvcNm = dvcNmCell.getStringCellValue();
			if (EgovStringUtil.isEmpty(dvcNm)) {
				isInvalid = true;
				addErrorCellPosition(positions, row, dvcNmCell);
			}

			if (nameSet.contains(dvcNm)) {
				isInvalid = true;
				addErrorCellPosition(positions, row, dvcNmCell);
			} else {
				nameSet.add(dvcNm);
				map.put("target", "dvcNm");
				map.put("targetValue", dvcNm);
				DeviceManageVO result = deviceManageMapper.selectDeviceDuplicate(map);

				if (result != null) {
					isInvalid = true;
					addErrorCellPosition(positions, row, dvcNmCell);
				}
			}

			Cell dvcGrpCell = row.getCell(1);
			dvcGrpCell = checkNullCell(row, dvcGrpCell, 1);

			String dvcGrpNm = dvcGrpCell.getStringCellValue();
			if (EgovStringUtil.isEmpty(dvcGrpNm)) {
				isInvalid = true;
				addErrorCellPosition(positions, row, dvcGrpCell);
			} else {
				DeviceGroupManageVO searchVO = new DeviceGroupManageVO();
				searchVO.setSrvcId(deviceManageVO.getSrvcId());
				searchVO.setDvcGroupNm(dvcGrpNm);
				searchVO.setLoginUserId(loginVO.getUserId());

				DeviceGroupManageVO result = deviceGroupManageMapper.selectDeviceGroupBySrvcIdAndGroupNm(searchVO);
				if (CommonUtils.isEmpty(result)) {
					isInvalid = true;
					addErrorCellPosition(positions, row, dvcGrpCell);
				}
			}

			// TODO: 프로토콜 컬럼 수정
			Cell poaCell = row.getCell(2);
			poaCell = checkNullCell(row, poaCell, 2);

			// TODO: 설치유형 코드 검증
			Cell dvcInstlTypeCell = row.getCell(3);
			dvcInstlTypeCell = checkNullCell(row, dvcInstlTypeCell, 3);
			String dvcInstlType = dvcInstlTypeCell.getStringCellValue();

			Cell dvcAddrCell = row.getCell(4);
			dvcAddrCell = checkNullCell(row, dvcAddrCell, 4);

			String dvcAddr = dvcAddrCell.getStringCellValue();
			if (dvcInstlType.equals("고정형") && EgovStringUtil.isEmpty(dvcAddr)) {
				isInvalid = true;
				addErrorCellPosition(positions, row, dvcAddrCell);
			}

			String dvcLat;
			String dvcLot;
			if (dvcInstlType.equals("고정형")) {
				KakaoLocalVO kakaoLocalVO = kakaoMapService.selectLatLotByAddress(dvcAddr);
				dvcLat = kakaoLocalVO.getY().substring(0, 10);
				dvcLot = kakaoLocalVO.getX().substring(0, 11);

				double lat = Double.parseDouble(dvcLat);
				double lot = Double.parseDouble(dvcLot);
				if (lat < 33.0 || lat > 43.0 || lot < 124.0 || lot > 132.0) {
					isInvalid = true;
					addErrorCellPosition(positions, row, dvcAddrCell);
				}
			}

			Cell mkrCell = row.getCell(7);
			mkrCell = checkNullCell(row, mkrCell, 7);

			String mkr = mkrCell.getStringCellValue();
			if (EgovStringUtil.isEmpty(mkr)) {
				isInvalid = true;
				addErrorCellPosition(positions, row, mkrCell);
			}

			Cell snCell = row.getCell(8);
			snCell = checkNullCell(row, snCell, 8);

			String sn = snCell.getStringCellValue();
			if (EgovStringUtil.isEmpty(sn)) {
				isInvalid = true;
				addErrorCellPosition(positions, row, snCell);
			}

			if (snSet.contains(sn)) {
				isInvalid = true;
				addErrorCellPosition(positions, row, snCell);
			} else {
				snSet.add(sn);
				map.put("target", "sn");
				map.put("targetValue", sn);
				DeviceManageVO result = deviceManageMapper.selectDeviceDuplicate(map);

				if (result != null) {
					isInvalid = true;
					addErrorCellPosition(positions, row, snCell);
				}
			}

			Cell dvcMnftrYmdCell = row.getCell(9);
			LocalDate dvcMnftrYmdDate = null;

			if (dvcMnftrYmdCell != null) {
				dvcMnftrYmdDate = dvcMnftrYmdCell.getLocalDateTimeCellValue().toLocalDate();

				if (!dvcMnftrYmdDate.toString().matches("\\d{4}-\\d{2}-\\d{2}")) {
					isInvalid = true;
					addErrorCellPosition(positions, row, dvcMnftrYmdCell);
				}
			}

			if (dvcMnftrYmdCell == null || dvcMnftrYmdDate.isAfter(LocalDate.now())) {
				dvcMnftrYmdCell = row.createCell(9);
				isInvalid = true;
				addErrorCellPosition(positions, row, dvcMnftrYmdCell);
			}

			Cell dvcExpryYmdCell = row.getCell(10);
			LocalDate dvcExpryYmdDate = null;

			if (dvcExpryYmdCell != null) {
				dvcExpryYmdDate = dvcExpryYmdCell.getLocalDateTimeCellValue().toLocalDate();

				if (!dvcExpryYmdDate.toString().matches("\\d{4}-\\d{2}-\\d{2}")) {
					isInvalid = true;
					addErrorCellPosition(positions, row, dvcExpryYmdCell);
				}
			}

			if (dvcExpryYmdCell == null || dvcExpryYmdDate.isBefore(LocalDate.now())) {
				dvcExpryYmdCell = row.createCell(10);
				isInvalid = true;
				addErrorCellPosition(positions, row, dvcExpryYmdCell);
			}

			if ((dvcMnftrYmdDate != null && dvcExpryYmdDate != null) && dvcMnftrYmdDate.isAfter(dvcExpryYmdDate)) {
				isInvalid = true;
				addErrorCellPosition(positions, row, dvcMnftrYmdCell);
			}
		}

		DeviceExcelVO deviceExcelVO = new DeviceExcelVO();
		if (isInvalid) {
			deviceExcelVO.setStatus("FAIL");
			deviceExcelVO.setPositions(positions);

			return deviceExcelVO;
		}

		deviceExcelVO.setStatus("SUCCESS");
		return deviceExcelVO;
	}

	/**
	 * 셀의 Null 여부를 검증한다. <br>
	 * Null 이라면 셀을 추가하고 빈 문자열을 set 한다. <br>
	 * @param row row
	 * @param cell cell
	 * @param num 번호
	 * @return cell
	 */
	private Cell checkNullCell(Row row, Cell cell, int num) {
		if (cell == null) {
			cell = row.createCell(num);
			cell.setCellValue("");

			return cell;
		}

		return cell;
	}

	/**
	 * 검증에 실패한 셀의 위치를 리스트에 추가한다.
	 * @param positions response list
	 * @param row row
	 * @param cell cell
	 */
	private void addErrorCellPosition(List<String> positions, Row row, Cell cell) {
		String cellRef = new CellReference(row.getRowNum(), cell.getColumnIndex()).formatAsString();
		if (!positions.contains(cellRef)) {
			positions.add(cellRef);
		}
	}

	/**
	 * 기기를 일괄 등록한다.
	 * @param loginVO 로그인 사용자
	 * @param wb 엑셀 파일
	 * @param deviceManageVO 기기 공통 정보 VO
	 * @throws Exception
	 */
	@Override
	@Transactional(rollbackFor = Exception.class)
	public void createBulkDevice(LoginVO loginVO, Workbook wb, DeviceManageVO deviceManageVO) throws Exception {
		Sheet sheet = wb.getSheetAt(0);

		List<DataModelManageVO> dataModelManageVOList = deviceManageVO.getDataModelManageVOList();

		for (int i = 4; i < sheet.getPhysicalNumberOfRows(); i++) {
			Row row = sheet.getRow(i);

			DeviceManageVO vo = new DeviceManageVO();
			vo.setPlatformRoot(deviceManageVO.getSrvcRi());
			vo.setSrvcRi(deviceManageVO.getSrvcRi());
			vo.setSrvcId(deviceManageVO.getSrvcId());
			vo.setDvcNm(row.getCell(0).getStringCellValue());
			vo.setDvcGroupNm(row.getCell(1).getStringCellValue());

			DeviceGroupManageVO searchVO = new DeviceGroupManageVO();
			searchVO.setSrvcId(deviceManageVO.getSrvcId());
			searchVO.setDvcGroupNm(row.getCell(1).getStringCellValue());
			searchVO.setLoginUserId(loginVO.getUserId());
			DeviceGroupManageVO result = deviceGroupManageMapper.selectDeviceGroupBySrvcIdAndGroupNm(searchVO);
			vo.setDvcGroupId(result.getDvcGroupId());

			vo.setDvcType(deviceManageVO.getDvcType());
			vo.setDataClctCyclYn(deviceManageVO.getDataClctCyclYn());
			if (deviceManageVO.getDataClctCyclYn().equals("Y")) {
				vo.setDataClctCycl(deviceManageVO.getDataClctCycl());
			}
			vo.setUseYn(deviceManageVO.getUseYn());
			// TODO: 프로토콜 컬럼 수정
			// vo.setPrtcl(row.getCell(2).getStringCellValue());
			vo.setPrtcl(RandomStringUtils.randomAlphanumeric(20));
			vo.setDvcActvtnYn(deviceManageVO.getDvcActvtnYn());
			vo.setDvcInstlType(row.getCell(3).getStringCellValue());
			vo.setDvcAddr(row.getCell(4).getStringCellValue());

			// TODO: 이동형의 경우에도 위도, 경도, 고도가 필요함 / 이후 if문 삭제
			if (row.getCell(3).getStringCellValue().equals("고정형")) {
				KakaoLocalVO kakaoLocalVO = kakaoMapService.selectLatLotByAddress(row.getCell(4).getStringCellValue());
				String dvcLat = kakaoLocalVO.getY().substring(0, 10);
				String dvcLot = kakaoLocalVO.getX().substring(0, 11);
				vo.setDvcLat(dvcLat);
				vo.setDvcLot(dvcLot);

				GoogleElevationVO googleElevationVO = googleMapService.selectAltitudeByLatLot(dvcLat + "," + dvcLot);
				vo.setDvcAltd(googleElevationVO.getElevation().toString().substring(0, 9));
			}

			if (row.getCell(5) != null) {
				vo.setDvcDaddr(row.getCell(5).getStringCellValue());
			}

			if (row.getCell(6) != null) {
				vo.setDvcMacAddr(row.getCell(6).getStringCellValue());
			}

			vo.setMkr(row.getCell(7).getStringCellValue());
			vo.setSn(row.getCell(8).getStringCellValue());
			vo.setDvcMnftrYmd(row.getCell(9).getLocalDateTimeCellValue()
					.toLocalDate()
					.toString().replace("-", ""));
			vo.setDvcExpryYmd(row.getCell(10).getLocalDateTimeCellValue()
					.toLocalDate()
					.toString().replace("-", ""));

			vo.setRegId(loginVO.getUserId());
			vo.setMdfcnId(loginVO.getUserId());

			deviceManageMapper.processDevice(vo);

			if (StringUtil.isEmpty(vo.getRi())) {
				String ri = vo.getSrvcRi() + "/" + vo.getDvcId();
				vo.setRi(ri);
			}

			String aei = "2-" + StringUtil.getTimeMillisToStringFormatAtPlf();

			HttpHeaders headers = new HttpHeaders();
			headers.setAccept(Arrays.asList(new MediaType[] {MediaType.ALL, MediaType.APPLICATION_JSON}));
			headers.set("X-M2M-RI", "12345");
			headers.set("X-M2M-Origin", aei);
			headers.set("Content-Type", "application/json;ty=2");

			createAeFromPlf(vo, headers);

			List<DataModelManageVO> copiedDataModelList = new ArrayList<>();
			for (DataModelManageVO dataModelManageVO : dataModelManageVOList) {
				DataModelManageVO copyVO = new DataModelManageVO();
				copyVO.setSrvcDataMdlId(dataModelManageVO.getSrvcDataMdlId());
				copyVO.setSrvcId(dataModelManageVO.getSrvcId());
				copyVO.setDataMdlNm(dataModelManageVO.getDataMdlNm());
				copyVO.setCntanrNm(dataModelManageVO.getCntanrNm());
				copyVO.setBscMdlYn(dataModelManageVO.getBscMdlYn());
				copyVO.setModelFieldVOList(dataModelManageVO.getModelFieldVOList());
				copyVO.setUseYn(dataModelManageVO.getUseYn());

				copiedDataModelList.add(copyVO);
			}

			if (!copiedDataModelList.isEmpty()) {
				for (DataModelManageVO dataModelManageVO : copiedDataModelList) {
					// 기본 데이터 모델이 아닌 경우, 서비스 데이터 모델 테이블에 등록/수정한다.
					if (dataModelManageVO.getBscMdlYn().equals("N")) {
						dataModelManageVO.setSrvcId(vo.getSrvcId());
						dataModelManageMapper.processDataModelAndFieldList(dataModelManageVO);
					}

					dataModelManageVO.setPlatformRoot(vo.getRi());
					// 기기 데이터 모델을 등록한다.
					if (StringUtil.isEmpty(dataModelManageVO.getDvcId()) && dataModelManageVO.getUseYn().equals("Y")) {
						dataModelManageVO.setDvcId(vo.getDvcId());
						dataModelManageMapper.createDvcDataModel(dataModelManageVO);

						createCntFromPlf(vo, dataModelManageVO, headers);
						createSubFromPlf(vo, dataModelManageVO, headers);
					}
				}
			}
		}
	}

	/**
	 * 기기 일괄 등록 템플릿을 다운로드한다.
	 * @param request request
	 * @param response excel
	 * @throws Exception
	 */
	@Override
	public void downloadBulkDeviceUploadTemplate(HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			ExcelDownloadUtil.downloadExcelTemplate(new ClassPathResource("excelTemplates/bulk_device_upload_template.xlsx"), request, response);
		} catch (Exception e) {
			log.info("[Bulk Device Upload Template Download Exception] {}", e.getMessage());
			throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
		}
	}

	/**
	 * 기기 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param deviceManageVO 기기 정보 VO
	 * @param request request
	 * @param response response
	 */
	@Override
	public void downloadDeviceListExcel(LoginVO loginVO, DeviceManageVO deviceManageVO, HttpServletRequest request,
			HttpServletResponse response) {
		try {
			deviceManageVO.setLoginUserId(loginVO.getUserId());
			List<Map<String, Object>> deviceList = deviceManageMapper.selectDeviceListExcel(deviceManageVO);

			if (deviceList.isEmpty()) {
				throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
			}

			String[] headerKey = {"srvcNm", "dvcGroupNm", "dvcNm", "dvcId", "ri", "dvcActvtnYn", "dvcActvtnChgDt",
					"cyclRptStts", "cyclRptMsngDt", "dataClctCycl", "dvcInstlType", "dvcLat", "dvcLot", "dvcAltd", "dvcAddr", "dvcDaddr",
					"dvcExpryYmd", "regDt"};

			XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/device_list_template.xlsx"), headerKey, deviceList);
			ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "기기_목록");
		} catch (Exception e) {
			log.error("[Device List Excel Download Exception Occur] ", e);
			throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
		}
	}

	/**
	 * 시간 정보가 없는 날짜 문자열을 LocalDateTime 객체로 변환한다.
	 * @param dateStr 시간 정보가 없는 날짜 문자열
	 * @return LocalDateTime
	 */
	private LocalDateTime convertDateStrToDateTime(String dateStr) {
		LocalDate date = LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);

		return date.atStartOfDay();
	}

	/**
	 * 기기 펌웨어 작업 이력 목록 및 펌웨어 정보를 기기 아이디로 조회한다.
	 * @param deviceManageVO 기기 정보 VO
	 * @return 기기 펌웨어 작업 이력 목록 및 펌웨어 정보
	 */
	@Override
	public List<Map<String, Object>> selectDeviceFrmwHistoryList(DeviceManageVO deviceManageVO) {
		return deviceManageMapper.selectDeviceFrmwHistoryList(deviceManageVO);
	}

	@Override
	public List<DeviceManageVO> selectDeviceMqttInfoList() {
		return deviceManageMapper.selectDeviceMqttInfoList();
	}

	@Override
	public DeviceManageVO selectDeviceByMqttInfo(DeviceManageVO deviceManageVO) {
		return deviceManageMapper.selectDeviceByMqttInfo(deviceManageVO);
	}

	@Override
	public DeviceManageVO selectDeviceByDvcId(String dvcId) {
		return deviceManageMapper.selectDeviceByDvcId(dvcId);
	}

	@Override
	public void updateDeviceIpAddr(DeviceManageVO deviceManageVO) {
		deviceManageMapper.updateDeviceIpAddr(deviceManageVO);
	}

	@Override
	public void updateLastUpdtDt(String dvcId) {
		deviceManageMapper.updateLastUpdtDt(dvcId);
	}

	@Override
	public void updateBrdcRslt(ClmtyBrdcHstryVO clmtyBrdcHstryVO) {
		deviceManageMapper.updateBrdcRslt(clmtyBrdcHstryVO);
	}

	@Override
	public void createClmtyBrdcHstry(ClmtyBrdcHstryVO clmtyBrdcHstryVO) {
		deviceManageMapper.createClmtyBrdcHstry(clmtyBrdcHstryVO);
	}

	@Override
	public List<ClmtyBrdcHstryVO> selectClmtyBrdcHstryList(ClmtyBrdcHstryVO clmtyBrdcHstryVO, LoginVO loginVO) {
		return deviceManageMapper.selectClmtyBrdcHstryList(clmtyBrdcHstryVO);
	}

	@Override
	public List<DeviceManageVO> selectBrdcDeviceList() {
		return deviceManageMapper.selectBrdcDeviceList();
	}

	@Override
	public void sendAlertTransmissionAPI(ClmtyBrdcHstryVO clmtyBrdcHstryVO) {
		HttpURLConnection connection = null;
		try {
			String alertTransmissionUrl = DICP_SERVER_URL + SEND_ALERT_TRANSMISSION_API_URL;

			URL url = new URL(alertTransmissionUrl);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            connection.setDoOutput(true);

			ObjectMapper objectMapper = new ObjectMapper();
            String jsonData = objectMapper.writeValueAsString(clmtyBrdcHstryVO);

			try (OutputStream os = connection.getOutputStream()) {
                byte[] input = jsonData.getBytes("UTF-8");
                os.write(input, 0, input.length);
            }

            // 응답 확인
            int responseCode = connection.getResponseCode();
            boolean ok = (responseCode / 100) == 2;
            if (ok) {

                // 응답 본문 읽기
                try (BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream(), "UTF-8"))) {
                    StringBuilder response = new StringBuilder();
                    String responseLine;
                    while ((responseLine = br.readLine()) != null) {
                        response.append(responseLine.trim());
                    }
                }
            } else {
                // 실패 로그
                log.info("방송 요청 전송 실패: " + responseCode);
            }

		} catch (Exception e) {
			log.error("Alert Transmission API 호출 중 오류 발생", e);
		} finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
	}

	@Override
	public void updateDeviceTelNo(DeviceManageVO deviceManageVO) {
		deviceManageMapper.updateDeviceTelNo(deviceManageVO);
	}
}
