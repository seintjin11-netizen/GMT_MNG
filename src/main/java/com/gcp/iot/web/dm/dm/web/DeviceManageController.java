/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceManageController
 * Author       : 윤재영
 * Created on   : 2025-02-21
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.dm.web;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gcp.iot.web.cc.ts.*;
import com.gcp.iot.web.cc.ts.util.PfapTcpServer;
import com.gcp.iot.web.cc.ts.util.PfapXmlBuilder;
import org.apache.commons.io.FilenameUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.gcp.iot.web.cc.EgovStringUtil;
import com.gcp.iot.web.cc.StringUtil;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.dm.dm.service.DeviceManageService;
import com.gcp.iot.web.dm.dm.vo.DeviceExcelVO;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.ss.cm.service.CmmnCodeService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [기기 관리] 기기 관리 컨트롤러 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-07</li>
 */
@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/dm/dm")
public class DeviceManageController {

	private final CmmnCodeService cmmnCodeService;
	private final DeviceManageService deviceManageService;
	private final ServiceManageService serviceManageService;

	@Value("${tcp.server.ip}")
	private String tcpServerIp;

	/**
	 * 기기 관리 페이지로 이동한다.
	 * @return 기기 관리 페이지 jsp
	 */
	@RequestMapping("/selectDeviceListView.do")
	public ModelAndView selectDeviceListView() throws Exception {
		ModelAndView mv = new ModelAndView();

		mv.addObject("dtlRgnSeCdList", cmmnCodeService.selectCmmnCodeList("REGION_CD"));

		mv.setViewName("dm/dm/selectDeviceListView");
		return mv;
	}

	/**
	 * 모든 기기 목록을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param deviceManageVO 기기관리 VO
	 * @return 기기 목록
	 */
	@RequestMapping("/selectAllDeviceListAjax.do")
	public ModelAndView selectAllDeviceListAjax(@LoginUser LoginVO loginVO,
			@ModelAttribute DeviceManageVO deviceManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		List<DeviceManageVO> resultList = deviceManageService.selectAllDeviceList(deviceManageVO, loginVO);
		int totCnt = deviceManageService.selectDeviceListCnt(deviceManageVO);

		mv.addObject("resultList", resultList);
		mv.addObject("resultCnt", totCnt);
		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 기기 목록을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param deviceManageVO 기기관리 VO
	 * @return 기기 목록
	 */
	@RequestMapping("/selectDeviceListAjax.do")
	public ModelAndView selectDeviceListAjax(@LoginUser LoginVO loginVO,
			@ModelAttribute DeviceManageVO deviceManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		List<DeviceManageVO> resultList = deviceManageService.selectDeviceList(deviceManageVO, loginVO);
		int totCnt = deviceManageService.selectDeviceListCnt(deviceManageVO);

		mv.addObject("resultList", resultList);
		mv.addObject("resultCnt", totCnt);
		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 매니저의 기기 목록을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param deviceManageVO 기기관리 VO
	 * @return 기기 목록
	 */
	@RequestMapping("/selectManageDeviceListAjax.do")
	public ModelAndView selectManageDeviceListAjax(@LoginUser LoginVO loginVO,
			@ModelAttribute DeviceManageVO deviceManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		mv.addObject("resultList", deviceManageService.selectManageDeviceList(deviceManageVO, loginVO));
		mv.addObject("resultCnt", deviceManageService.selectDeviceListCnt(deviceManageVO));
		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 기기 조회 페이지로 이동한다.
	 * @param deviceManageVO 기기관리 VO
	 * @return 기기 조회 페이지 jsp
	 */
	@RequestMapping("/selectDeviceView.do")
	public ModelAndView selectDeviceView(@LoginUser LoginVO loginVO,
			@ModelAttribute DeviceManageVO deviceManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		mv.addObject("result", deviceManageService.selectDevice(deviceManageVO, loginVO));
		mv.addObject("frmwInfoList", deviceManageService.selectDeviceFrmwHistoryList(deviceManageVO));

		mv.setViewName("dm/dm/selectDeviceView");

		return mv;
	}

	/**
	 * 기기를 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param deviceManageVO 기기관리 VO
	 * @return 기기 정보 VO
	 */
	@RequestMapping("/selectDeviceAjax.do")
	public ModelAndView selectDeviceAjax(@LoginUser LoginVO loginVO,
			@ModelAttribute DeviceManageVO deviceManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		mv.addObject("result", deviceManageService.selectDevice(deviceManageVO, loginVO));
		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 기기 활성화 여부를 변경한다.
	 * @param deviceManageVO 기기 정보 VO
	 * @param loginVO 로그인 사용자 VO
	 * @return status
	 * @throws Exception exception
	 */
	@RequestMapping("/updateDeviceSttsAjax.do")
	public ModelAndView updateDeviceSttsAjax(@LoginUser LoginVO loginVO,
			@RequestBody DeviceManageVO deviceManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		deviceManageService.updateDeviceStts(deviceManageVO, loginVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("result", deviceManageVO);

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 기기 등록/수정 페이지로 이동한다.
	 * @param loginVO 로그인 사용자
	 * @param deviceManageVO 기기관리VO
	 * @return 기기 등록 페이지 jsp
	 */
	@RequestMapping("/processDeviceView.do")
	public ModelAndView processDeviceView(@LoginUser LoginVO loginVO,
			@ModelAttribute DeviceManageVO deviceManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		mv.addObject("loginVO", loginVO);
		mv.addObject("dataFrmtCdList", cmmnCodeService.selectCmmnCodeList("DATA_FRMT_SE_CD"));
		mv.addObject("aeCdList", cmmnCodeService.selectCmmnCodeList("DVC_SE_CD"));
		mv.addObject("dtlRgnSeCdList", cmmnCodeService.selectCmmnCodeList("REGION_CD"));
		mv.addObject("serviceList", serviceManageService.selectAssignedServiceList(loginVO));

		DeviceManageVO resultVO = null;
		if (!StringUtil.isEmpty(deviceManageVO.getRi())) {
			resultVO = deviceManageService.selectDevice(deviceManageVO, loginVO);
		}
		mv.addObject("result", resultVO);

		mv.setViewName("dm/dm/processDeviceView");
		return mv;
	}

	/**
	 * 기기 정보 중복 여부를 검사한다.
	 * @param map target (dvcNm, sn), targetValue (dvcNm, sn)
	 * @return status with message
	 */
	@RequestMapping("/checkDuplicatedDvcAjax.do")
	public ModelAndView checkDuplicatedDvcAjax(@RequestBody Map<String, Object> map) {
		ModelAndView mv = new ModelAndView();

		DeviceManageVO result = deviceManageService.selectDeviceDuplicate(map);
		if (result != null) {
			if (map.get("target").equals("dvcNm")) {
				throw new EyesBoxException(ErrorCode.DEVICE_NM_DUPLICATE);
			} else {
				throw new EyesBoxException(ErrorCode.DEVICE_SN_DUPLICATE);
			}
		}
		mv.addObject("status", "SUCCESS");

		if (map.get("target").equals("dvcNm")) {
			mv.addObject("message", "사용 가능한 기기 이름입니다.");
		} else {
			mv.addObject("message", "사용 가능한 시리얼넘버입니다.");
		}

		mv.setViewName("jsonView");
		return mv;
	}

	/**
	 * 기기를 등록/수정한다.
	 * @param loginVO 사용자 정보 VO
	 * @param deviceManageVO 기기 정보 VO
	 * @return status with message
	 */
	@RequestMapping("/processDeviceAjax.do")
	public ModelAndView processDeviceAjax(@LoginUser LoginVO loginVO,
			@RequestBody @Valid DeviceManageVO deviceManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		String saveSe = deviceManageVO.getSaveSe();

		deviceManageService.processDevice(loginVO, deviceManageVO);

		mv.addObject("status", "SUCCESS");
		mv.setViewName("jsonView");

		if (saveSe.equals("cc")) {
			mv.addObject("message", "기기가 등록되었습니다.");

			return mv;
		}

		if (saveSe.equals("c")) {
			mv.addObject("message", "기기가 관제 플랫폼과 연동되었습니다.");
			return mv;
		}

		mv.addObject("message", "기기가 수정되었습니다.");
		return mv;
	}

	/**
	 * 단일 기기를 삭제한다.
	 * @param loginVO 로그인 사용자
	 * @param deviceManageVO 기기 정보 VO
	 * @return status with message
	 * @throws Exception
	 */
	@RequestMapping("/deleteDeviceAjax.do")
	public ModelAndView deleteDeviceAjax(@LoginUser LoginVO loginVO, DeviceManageVO deviceManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		deviceManageService.deleteDevice(loginVO, deviceManageVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "기기가 삭제되었습니다.");

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * N개의 기기를 삭제한다.
	 * @param loginVO 로그인 사용자
	 * @param deviceManageVOList 기기 정보 리스트 VO
	 * @return status with message
	 * @throws Exception
	 */
	@RequestMapping("/deleteDeviceListAjax.do")
	public ModelAndView deleteDeviceListAjax(@LoginUser LoginVO loginVO,
			@RequestBody List<DeviceManageVO> deviceManageVOList) throws Exception {
		ModelAndView mv = new ModelAndView();

		deviceManageService.deleteDeviceList(loginVO, deviceManageVOList);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "선택한 기기가 삭제되었습니다.");

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 기기 일괄 등록 페이지로 이동한다.
	 * @param loginVO 로그인 사용자
	 * @return 기기 일괄 등록 페이지 jsp
	 * @throws Exception
	 */
	@RequestMapping("/createBulkDeviceView.do")
	public ModelAndView createBulkDeviceView(@LoginUser LoginVO loginVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		mv.addObject("loginVO", loginVO);
		mv.addObject("cmmnCodeList", cmmnCodeService.selectCmmnCodeList("DATA_FRMT_SE_CD"));
		mv.addObject("aeCdList", cmmnCodeService.selectCmmnCodeList("DVC_SE_CD"));
		mv.addObject("serviceList", serviceManageService.selectAssignedServiceList(loginVO));

		mv.setViewName("dm/dm/createBulkDeviceView");

		return mv;
	}

	/**
	 * 기기 일괄 등록 엑셀 파일을 검증한다.
	 * @param loginVO 로그인 사용자
	 * @param file 엑셀 파일
	 * @return mv
	 * @throws Exception
	 */
	@RequestMapping("/checkBulkDeviceAjax.do")
	public ModelAndView checkBulkDevice(@LoginUser LoginVO loginVO, @RequestPart("file") MultipartFile file,
			@RequestPart("deviceManageVO") DeviceManageVO deviceManageVO) throws
			Exception {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		String extension = FilenameUtils.getExtension(file.getOriginalFilename());
		if (!extension.equals("xlsx") && !extension.equals("xls")) {
			throw new EyesBoxException(ErrorCode.FILE_EXTENSION_INVALID);
		}

		Workbook wb;
		if (extension.equals("xlsx")) {
			wb = new XSSFWorkbook(file.getInputStream());
		} else {
			wb = new HSSFWorkbook(file.getInputStream());
		}

		DeviceExcelVO result = deviceManageService.checkBulkDevice(loginVO, wb, deviceManageVO);
		wb.close();
		if (result.getStatus().equals("FAIL")) {
			mv.addObject("status", "FAIL");
			mv.addObject("result", result);

			return mv;
		}

		mv.addObject("status", "SUCCESS");
		return mv;
	}

	/**
	 * 기기를 일괄 등록한다.
	 * @param loginVO 로그인 사용자
	 * @param file 엑셀 파일
	 * @param deviceManageVO 기기 공통 정보 VO
	 * @return
	 * @throws Exception
	 */
	@RequestMapping("/createDeviceBulkUploadAjax.do")
	public ModelAndView createDevicesBulkUploadAjax(@LoginUser LoginVO loginVO, @RequestPart("file") MultipartFile file,
			@RequestPart("deviceManageVO") DeviceManageVO deviceManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		String extension = FilenameUtils.getExtension(file.getOriginalFilename());
		if (!extension.equals("xlsx") && !extension.equals("xls")) {
			throw new EyesBoxException(ErrorCode.FILE_EXTENSION_INVALID);
		}

		Workbook wb;
		if (extension.equals("xlsx")) {
			wb = new XSSFWorkbook(file.getInputStream());
		} else {
			wb = new HSSFWorkbook(file.getInputStream());
		}

		deviceManageService.createBulkDevice(loginVO, wb, deviceManageVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "기기가 등록되었습니다.");

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 기기 일괄 등록 템플릿을 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param request request
	 * @param response response
	 * @throws Exception exception
	 */
	@RequestMapping("/downloadUploadTemplateAjax.do")
	public void downloadUploadTemplateAjax(@LoginUser LoginVO loginVO, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		try {
			deviceManageService.downloadBulkDeviceUploadTemplate(request, response);
		} catch (Exception e) {
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
		}
	}

	/**
	 * 기기 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param deviceManageVO 기기 정보 VO
	 * @param request request
	 * @param response response
	 * @throws Exception exception
	 */
	@RequestMapping("/downloadDeviceListExcelAjax.do")
	public void downloadDeviceListExcelAjax(@LoginUser LoginVO loginVO, DeviceManageVO deviceManageVO,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			deviceManageService.downloadDeviceListExcel(loginVO, deviceManageVO, request, response);
		} catch (Exception e) {
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
		}
	}

	@RequestMapping(value = "/sendAlertAjax.do")
	public ModelAndView sendAlertAjax(@RequestBody AlertPayload alertPayload) throws Exception {
		ModelAndView mv = new ModelAndView();

		DeviceManageVO deviceManageVO = deviceManageService.selectDeviceByDvcId(alertPayload.getDvcId());

		String deviceId = deviceManageVO.getDvcIpAddr();
		String dvcId = alertPayload.getDvcId();
		String serverIp = tcpServerIp;
		String nowYYYYMMDDhhmmss = PfapTcpServer.nowYYYYMMDDhhmmss();
		String nowKstIso = PfapTcpServer.nowKstIsoOffset();
		AlertPayload ap = new AlertPayload();

		// --- PFAP Header ---
		ap.setMessageId(PfapTcpServer.genMsgId('C'));
		ap.setSenderId(serverIp);
		ap.setReceiverId(deviceId);
		ap.setSentTime(nowYYYYMMDDhhmmss);

		// --- CAP alert core ---
		ap.setIdentifier(nowYYYYMMDDhhmmss);
		ap.setSender(serverIp);
		ap.setSentIso(nowKstIso);
		ap.setSource(serverIp);
		ap.setAddresses(deviceId);

		// --- CAP info ---

		// eventCode 1개
		ap.getEventCodes().add(new CapEventCode("KRDSTCode", "AL3"));

		ap.setSenderName(serverIp);
		ap.setHeadline(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + " [실제][재난경보] 발령");

		// parameters (여러 개)
		ap.getParameters().add(new CapParameter(
				"BoardText",
				alertPayload.getTextMsg()
		));
		ap.getParameters().add(new CapParameter(
				"TTSText",
				alertPayload.getTextMsg()
		));
		ap.getParameters().add(new CapParameter("IssueMedia",   "TTS"));
		ap.getParameters().add(new CapParameter("resourceDesc", "사용안함"));
		ap.getParameters().add(new CapParameter("mimeType",     "사용안함"));
		ap.getParameters().add(new CapParameter("areaDesc",     "대한민국"));

		String xml = PfapXmlBuilder.buildAlertTransmission(ap);
		ap.setWholeMsg(xml);

		log.debug("AlertPayload = {}", ap);
		log.debug("AlertPayload 발송 전");

		ClmtyBrdcHstryVO clmtyBrdcHstryVO = new ClmtyBrdcHstryVO();
		clmtyBrdcHstryVO.setDvcId(dvcId);
		clmtyBrdcHstryVO.setAlertId(nowYYYYMMDDhhmmss);
		clmtyBrdcHstryVO.setBrdcRgrdsNm(ap.getHeadline());
		clmtyBrdcHstryVO.setBrdcRgrdsCn(ap.getWholeMsg());

		deviceManageService.createClmtyBrdcHstry(clmtyBrdcHstryVO);

		PfapTcpServer.sendAlertXmlTo(dvcId, xml);
		log.debug("AlertPayload 발송 후");

		mv.setViewName("jsonView");

		return mv;
	}

	@RequestMapping(value = "/sendConfigurationAjax.do")
	public ModelAndView sendConfigurationAjax(@RequestBody ConfigurationRequest configurationRequest) throws Exception {
		ModelAndView mv = new ModelAndView();

		List<DeviceManageVO> deviceManageVOList = deviceManageService.selectBrdcDeviceList(); // 모든 방송장비 조회

		for (int i = 0; i < deviceManageVOList.size(); i++) {
			DeviceManageVO tempDeviceManageVO = deviceManageVOList.get(i);
			String deviceId = tempDeviceManageVO.getDvcIpAddr();
			String dvcId = tempDeviceManageVO.getDvcId();
			String serverIp = tcpServerIp;
			String nowYYYYMMDDhhmmss = PfapTcpServer.nowYYYYMMDDhhmmss();
			ConfigurationRequest cr = new ConfigurationRequest();

			cr.setMessageId(PfapTcpServer.genMsgId('C'));
			cr.setSenderId(serverIp);
			cr.setReceiverId(deviceId);
			cr.setSentTime(nowYYYYMMDDhhmmss);

			List<ConfigurationReportProperty> tempList = configurationRequest.getProperty();

			for (ConfigurationReportProperty crp : tempList) {
				cr.getProperty().add(new ConfigurationReportProperty(crp.getName(), crp.getValue()));
			}

//			cr.setName1(configurationRequest.getName1());
//			cr.setValue1(configurationRequest.getValue1());
//			if (EgovStringUtil.isNotEmpty(configurationRequest.getName2()) && EgovStringUtil.isNotEmpty(configurationRequest.getValue2())) {
//				cr.setName2(configurationRequest.getName2());
//				cr.setValue2(configurationRequest.getValue2());
//			}
//			if (EgovStringUtil.isNotEmpty(configurationRequest.getName3()) && EgovStringUtil.isNotEmpty(configurationRequest.getValue3())) {
//				cr.setName3(configurationRequest.getName3());
//				cr.setValue3(configurationRequest.getValue3());
//			}

			String xml = PfapXmlBuilder.buildConfigurationRequest(cr);

			log.debug("ConfigurationRequest = {}", cr);
			log.debug("ConfigurationRequest 발송 전");

			PfapTcpServer.sendConfigurationXmlTo(dvcId, xml);
			log.debug("ConfigurationRequest 발송 후");
		}

		mv.setViewName("jsonView");

		return mv;
	}

	@RequestMapping(value = "/selectClmtyBrdcHstryListAjax.do")
	public ModelAndView selectClmtyBrdcHstryListAjax(@LoginUser LoginVO loginVO, ClmtyBrdcHstryVO clmtyBrdcHstryVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		List<ClmtyBrdcHstryVO> resultList = new ArrayList<ClmtyBrdcHstryVO>();
		int totCnt = 0;

		try {
			resultList = deviceManageService.selectClmtyBrdcHstryList(clmtyBrdcHstryVO, loginVO);
			totCnt = (resultList.isEmpty() ? 0 : resultList.size());
		} catch (EyesBoxException e) {
			mv.addObject("status", "FAIL");
			mv.addObject("message", e.getMessage());
		} catch (Exception e) {
			mv.addObject("status", "FAIL");
			mv.addObject("message", e.getMessage());
		}

		mv.addObject("resultList", resultList);
		mv.addObject("resultCnt", totCnt);

		return mv;
	}

	@RequestMapping(value = "/sendAlertApi.do", method = RequestMethod.POST)
	public ResponseEntity<Void> sendAlertApi(@RequestBody String alertJson) throws Exception {
		log.debug("alertJson = {}", alertJson);

		try {
			ObjectMapper objectMapper = new ObjectMapper();
			JsonNode jsonNode = objectMapper.readTree(alertJson);

			String brdcSttnSeCd = jsonNode.get("brdcSttnSeCd").asText();
			String brdcRgrdsCn = jsonNode.get("brdcRgrdsCn").asText();
			String alertId = jsonNode.get("alertId").asText();

			JsonNode lnkgEqpmntIdListNode = jsonNode.get("lnkgEqpmntIdList");
			List<String> lnkgEqpmntIdList = new ArrayList<String>();
			if (lnkgEqpmntIdListNode.isArray()) {
				for (JsonNode idNode : lnkgEqpmntIdListNode) {
					lnkgEqpmntIdList.add(idNode.asText());
				}
			}

			log.debug("brdcSttnSeCd = {}", brdcSttnSeCd);
			log.debug("brdcRgrdsCn = {}", brdcRgrdsCn);
			log.debug("alertId = {}", alertId);
			log.debug("lnkgEqpmntIdList = {}", lnkgEqpmntIdList);

			for (String dvcId : lnkgEqpmntIdList) {
				DeviceManageVO deviceManageVO = deviceManageService.selectDeviceByDvcId(dvcId);

				String deviceId = deviceManageVO.getDvcIpAddr();
				String serverIp = tcpServerIp;
				String nowKstIso = PfapTcpServer.nowKstIsoOffset();
				AlertPayload ap = new AlertPayload();

				// --- PFAP Header ---
				ap.setMessageId(PfapTcpServer.genMsgId('C'));
				ap.setSenderId(serverIp);
				ap.setReceiverId(deviceId);
				ap.setSentTime(alertId);

				// --- CAP alert core ---
				ap.setIdentifier(alertId);
				ap.setSender(serverIp);
				ap.setSentIso(nowKstIso);
				ap.setSource(serverIp);
				ap.setAddresses(deviceId);

				// --- CAP info ---

				// eventCode 1개
				ap.getEventCodes().add(new CapEventCode("KRDSTCode", "AL3"));

				ap.setSenderName(serverIp);
				ap.setHeadline(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + " [실제][재난경보] 발령");

				// parameters (여러 개)
				ap.getParameters().add(new CapParameter(
						"BoardText",
						brdcRgrdsCn
				));
				ap.getParameters().add(new CapParameter(
						"TTSText",
						brdcRgrdsCn
				));
				ap.getParameters().add(new CapParameter("IssueMedia",   "TTS"));
				ap.getParameters().add(new CapParameter("resourceDesc", "사용안함"));
				ap.getParameters().add(new CapParameter("mimeType",     "사용안함"));
				ap.getParameters().add(new CapParameter("areaDesc",     "대한민국"));

				String xml = PfapXmlBuilder.buildAlertTransmission(ap);
				ap.setWholeMsg(xml);

				log.debug("AlertPayload = {}", ap);
				log.debug("AlertPayload 발송 전");

				ClmtyBrdcHstryVO clmtyBrdcHstryVO = new ClmtyBrdcHstryVO();
				clmtyBrdcHstryVO.setDvcId(dvcId);
				clmtyBrdcHstryVO.setAlertId(alertId);
				clmtyBrdcHstryVO.setBrdcRgrdsNm(ap.getHeadline());
				clmtyBrdcHstryVO.setBrdcRgrdsCn(ap.getWholeMsg());

				deviceManageService.createClmtyBrdcHstry(clmtyBrdcHstryVO);

				PfapTcpServer.sendAlertXmlTo(dvcId, xml);
				log.debug("AlertPayload 발송 후");
			}
		} catch (Exception e) {
			log.error("Alert 발송 중 오류 발생", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}

		return ResponseEntity.ok().build();
	}

	@RequestMapping(value = "/sendFirmwareUpdateAjax.do")
	public ModelAndView sendAlertAjax(@RequestBody DeviceManageVO vo) throws Exception {
		ModelAndView mv = new ModelAndView();

		DeviceManageVO deviceManageVO = deviceManageService.selectDeviceByDvcId(vo.getDvcId());

		String deviceId = deviceManageVO.getDvcIpAddr();
		String dvcId = deviceManageVO.getDvcId();
		String serverIp = tcpServerIp;
		String nowYYYYMMDDhhmmss = PfapTcpServer.nowYYYYMMDDhhmmss();
		ConfigurationRequest cr = new ConfigurationRequest();

		// --- PFAP Header ---
		cr.setMessageId(PfapTcpServer.genMsgId('C'));
		cr.setSenderId(serverIp);
		cr.setReceiverId(deviceId);
		cr.setSentTime(nowYYYYMMDDhhmmss);

		// --- Property ---
		cr.getProperty().add(new ConfigurationReportProperty("MCUUpdate", "http://59.24.116.245:18080/cc/fm/downloadFile.do?fileId=a6a5ec46-2619-4160-ab8a-f3d73c224638"));


		String xml = PfapXmlBuilder.buildConfigurationRequest(cr);
		cr.setWholeMsg(xml);

		log.debug("ConfigurationRequest = {}", cr);
		log.debug("ConfigurationRequest 발송 전");

		PfapTcpServer.sendConfigurationXmlTo(dvcId, xml);
		log.debug("ConfigurationRequest 발송 후");

		mv.setViewName("jsonView");

		return mv;
	}

	@RequestMapping(value = "/sendTTSSettingApi.do", method = RequestMethod.POST)
	public ResponseEntity<Void> sendTTSSettingApi(@RequestBody String ttsSettingJson) throws Exception {
		log.debug("ttsSettingJson = {}", ttsSettingJson);

		try {
			ObjectMapper objectMapper = new ObjectMapper();
			JsonNode jsonNode = objectMapper.readTree(ttsSettingJson);

			String ttsVol = jsonNode.get("ttsVol").asText();
			String ttsSpeed = jsonNode.get("ttsSpeed").asText();
			String ttsPitch = jsonNode.get("ttsPitch").asText();
			String repeat = jsonNode.get("repeat").asText();
			String nowYYYYMMDDhhmmss = PfapTcpServer.nowYYYYMMDDhhmmss();

			JsonNode lnkgEqpmntIdListNode = jsonNode.get("lnkgEqpmntIdList");
			List<String> lnkgEqpmntIdList = new ArrayList<String>();
			if (lnkgEqpmntIdListNode.isArray()) {
				for (JsonNode idNode : lnkgEqpmntIdListNode) {
					lnkgEqpmntIdList.add(idNode.asText());
				}
			}

			log.debug("ttsVol = {}", ttsVol);
			log.debug("ttsSpeed = {}", ttsSpeed);
			log.debug("ttsPitch = {}", ttsPitch);
			log.debug("repeat = {}", repeat);
			log.debug("lnkgEqpmntIdList = {}", lnkgEqpmntIdList);

			log.info("ConfigurationRequest(TTS Setting) 건수 : {}건", lnkgEqpmntIdList.size());

			for (String dvcId : lnkgEqpmntIdList) {
				DeviceManageVO deviceManageVO = deviceManageService.selectDeviceByDvcId(dvcId);

				String deviceId = deviceManageVO.getDvcIpAddr();
				String serverIp = tcpServerIp;
				ConfigurationRequest cr = new ConfigurationRequest();

				// --- PFAP Header ---
				cr.setMessageId(PfapTcpServer.genMsgId('C'));
				cr.setSenderId(serverIp);
				cr.setReceiverId(deviceId);
				cr.setSentTime(nowYYYYMMDDhhmmss);

				cr.getProperty().add(new ConfigurationReportProperty("TTSVol", ttsVol));
				cr.getProperty().add(new ConfigurationReportProperty("TTSSpeed", ttsSpeed));
				cr.getProperty().add(new ConfigurationReportProperty("TTSPitch", ttsPitch));
				cr.getProperty().add(new ConfigurationReportProperty("Repeat", repeat));

				String xml = PfapXmlBuilder.buildConfigurationRequest(cr);
				cr.setWholeMsg(xml);

				log.debug("ConfigurationRequest(TTS Setting) = {}", cr);
				log.debug("ConfigurationRequest(TTS Setting) 발송 전");

				PfapTcpServer.sendConfigurationXmlTo(dvcId, xml);
				log.debug("ConfigurationRequest(TTS Setting) 발송 후");
			}
		} catch (Exception e) {
			log.error("ConfigurationRequest(TTS Setting) 발송 중 오류 발생", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}

		return ResponseEntity.ok().build();
	}

	@RequestMapping(value = "/sendTTSSettingUpdateAjax.do")
	public ModelAndView sendTTSSettingUpdateAjax(@RequestBody ConfigurationRequest configurationRequest) throws Exception {
		ModelAndView mv = new ModelAndView();

		DeviceManageVO deviceManageVO = deviceManageService.selectDeviceByDvcId(configurationRequest.getDvcId());

		String deviceId = deviceManageVO.getDvcIpAddr();
		String dvcId = deviceManageVO.getDvcId();
		String serverIp = tcpServerIp;
		String nowYYYYMMDDhhmmss = PfapTcpServer.nowYYYYMMDDhhmmss();
		ConfigurationRequest cr = new ConfigurationRequest();

		// --- PFAP Header ---
		cr.setMessageId(PfapTcpServer.genMsgId('C'));
		cr.setSenderId(serverIp);
		cr.setReceiverId(deviceId);
		cr.setSentTime(nowYYYYMMDDhhmmss);

		// --- Property ---
		for (ConfigurationReportProperty crp : configurationRequest.getProperty()) {
			cr.getProperty().add(new ConfigurationReportProperty(crp.getName(), crp.getValue()));
		}

		String xml = PfapXmlBuilder.buildConfigurationRequest(cr);
		cr.setWholeMsg(xml);

		log.debug("ConfigurationRequest = {}", cr);
		log.debug("ConfigurationRequest TTSSetting 발송 전");

		PfapTcpServer.sendConfigurationXmlTo(dvcId, xml);
		log.debug("ConfigurationRequest TTSSetting 발송 후");

		mv.setViewName("jsonView");

		return mv;
	}

	@RequestMapping(value = "/sendNumberSettingUpdateAjax.do")
	public ModelAndView sendNumberSettingUpdateAjax(@RequestBody ConfigurationRequest configurationRequest) throws Exception {
		ModelAndView mv = new ModelAndView();

		DeviceManageVO deviceManageVO = deviceManageService.selectDeviceByDvcId(configurationRequest.getDvcId());

		String deviceId = deviceManageVO.getDvcIpAddr();
		String dvcId = deviceManageVO.getDvcId();
		String serverIp = tcpServerIp;
		String nowYYYYMMDDhhmmss = PfapTcpServer.nowYYYYMMDDhhmmss();
		ConfigurationRequest cr = new ConfigurationRequest();

		// --- PFAP Header ---
		cr.setMessageId(PfapTcpServer.genMsgId('C'));
		cr.setSenderId(serverIp);
		cr.setReceiverId(deviceId);
		cr.setSentTime(nowYYYYMMDDhhmmss);

		String unknownStr = "Unknown";
		// --- Property ---
		for (ConfigurationReportProperty crp : configurationRequest.getProperty()) {
			if (EgovStringUtil.isNotEmpty(crp.getName()) && EgovStringUtil.isNotEmpty(crp.getValue())) {
				cr.getProperty().add(new ConfigurationReportProperty(crp.getName(), crp.getValue()));
				if ("TELNo1".equals(crp.getName())) {
					deviceManageVO.setTelNo1(unknownStr.equals(crp.getValue()) ? null : crp.getValue());
				} else if ("TELNo2".equals(crp.getName())) {
					deviceManageVO.setTelNo2(unknownStr.equals(crp.getValue()) ? null : crp.getValue());
				} else if ("TELNo3".equals(crp.getName())) {
					deviceManageVO.setTelNo3(unknownStr.equals(crp.getValue()) ? null : crp.getValue());
				} else if ("TELNo4".equals(crp.getName())) {
					deviceManageVO.setTelNo4(unknownStr.equals(crp.getValue()) ? null : crp.getValue());
				} else if ("TELNo5".equals(crp.getName())) {
					deviceManageVO.setTelNo5(unknownStr.equals(crp.getValue()) ? null : crp.getValue());
				} else if ("TELNo6".equals(crp.getName())) {
					deviceManageVO.setTelNo6(unknownStr.equals(crp.getValue()) ? null : crp.getValue());
				} else if ("TELNo7".equals(crp.getName())) {
					deviceManageVO.setTelNo7(unknownStr.equals(crp.getValue()) ? null : crp.getValue());
				} else if ("TELNo8".equals(crp.getName())) {
					deviceManageVO.setTelNo8(unknownStr.equals(crp.getValue()) ? null : crp.getValue());
				} else if ("TELNo9".equals(crp.getName())) {
					deviceManageVO.setTelNo9(unknownStr.equals(crp.getValue()) ? null : crp.getValue());
				} else if ("TELNo10".equals(crp.getName())) {
					deviceManageVO.setTelNo10(unknownStr.equals(crp.getValue()) ? null : crp.getValue());
				}
			}
		}

		String xml = PfapXmlBuilder.buildConfigurationRequest(cr);
		cr.setWholeMsg(xml);

		log.debug("ConfigurationRequest = {}", cr);
		log.debug("ConfigurationRequest NumberSetting 발송 전");

		PfapTcpServer.sendConfigurationXmlTo(dvcId, xml);
		log.debug("ConfigurationRequest NumberSetting 발송 후");

		// 이장님 번호 세팅
		deviceManageService.updateDeviceTelNo(deviceManageVO);

		mv.setViewName("jsonView");

		return mv;
	}

	@RequestMapping(value = "/sendDeviceRebootAjax.do")
	public ModelAndView sendDeviceRebootAjax(@RequestBody ConfigurationRequest configurationRequest) throws Exception {
		ModelAndView mv = new ModelAndView();

		DeviceManageVO deviceManageVO = deviceManageService.selectDeviceByDvcId(configurationRequest.getDvcId());

		String deviceId = deviceManageVO.getDvcIpAddr();
		String dvcId = deviceManageVO.getDvcId();
		String serverIp = tcpServerIp;
		String nowYYYYMMDDhhmmss = PfapTcpServer.nowYYYYMMDDhhmmss();
		ConfigurationRequest cr = new ConfigurationRequest();

		// --- PFAP Header ---
		cr.setMessageId(PfapTcpServer.genMsgId('C'));
		cr.setSenderId(serverIp);
		cr.setReceiverId(deviceId);
		cr.setSentTime(nowYYYYMMDDhhmmss);

		// --- Property ---
		cr.getProperty().add(new ConfigurationReportProperty("Reboot", "1"));

		String xml = PfapXmlBuilder.buildConfigurationRequest(cr);
		cr.setWholeMsg(xml);

		log.debug("ConfigurationRequest = {}", cr);
		log.debug("ConfigurationRequest DeviceReboot 발송 전");

		boolean bool = PfapTcpServer.sendConfigurationXmlTo(dvcId, xml);
		log.debug("ConfigurationRequest DeviceReboot 발송 후");

		mv.setViewName("jsonView");
		mv.addObject("returnBool", bool);

		return mv;
	}

}
