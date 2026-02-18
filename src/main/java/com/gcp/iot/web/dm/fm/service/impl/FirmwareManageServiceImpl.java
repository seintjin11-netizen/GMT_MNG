/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FirmwareManageServiceImpl.java
 * Author       : 정수지
 * Created on 2025. 03. 24.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.fm.service.impl;


import com.gcp.iot.web.cc.Constants;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.cc.fm.service.CmFileService;
import com.gcp.iot.web.cc.fm.vo.FileUploadResultVO;
import com.gcp.iot.web.cc.ts.ConfigurationReportProperty;
import com.gcp.iot.web.cc.ts.ConfigurationRequest;
import com.gcp.iot.web.cc.ts.util.PfapTcpServer;
import com.gcp.iot.web.cc.ts.util.PfapXmlBuilder;
import com.gcp.iot.web.dm.dm.mapper.DeviceManageMapper;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.fm.mapper.FirmwareManageMapper;
import com.gcp.iot.web.dm.fm.service.FirmwareManageService;
import com.gcp.iot.web.dm.fm.vo.FirmwareDvcVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareManageVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareRsltVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareVerVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareJobVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * [기기관리]펌웨어 관리 서비스 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 03. 24.</li>
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class FirmwareManageServiceImpl implements FirmwareManageService {

    private final FirmwareManageMapper firmwareManageMapper;
    private final DeviceManageMapper deviceManageMapper;
    @Autowired
    private CmFileService cmFileService;

    @Value("${tcp.server.ip}")
    private String tcpServerIp;

    @Value("${iot.manager.url}")
    private String iotManagerUrl;

    @Value("${iot.manager.external.url}")
    private String iotManagerExternalUrl;

    /**
     * 펌웨어 관리 목록 수를 조회 한다.
     * @param searchVO
     * @return int
     */
    @Override
    public int selectFrameworListCnt(FirmwareManageVO searchVO) {
        return firmwareManageMapper.selectFrameworListCnt(searchVO);
    }
    /**
     * 펌웨어 관리 목록을 조회 한다.
     * @param searchVO
     * @return List<FirmwereManageVO>
     */
    @Override
    public List<FirmwareManageVO> selectFrameworList(FirmwareManageVO searchVO) {
        return firmwareManageMapper.selectFrameworList(searchVO);
    }

    /**
     * 대쉬보드를 위한 펌웨어 작업 이력 목록 조회
     * @param firmwareManageVO
     * @return
     */
    @Override
    public List<FirmwareManageVO> selectFrameworDashboardList(FirmwareManageVO firmwareManageVO) {
        return firmwareManageMapper.selectFrameworDashboardList(firmwareManageVO);
    }

    /**
     * 펌웨어 관리 상세 조회 한다.
     * @param firmwareManageVO
     * @return FirmwereManageVO
     */
    @Override
    public FirmwareManageVO selectFrmwDetail(FirmwareManageVO firmwareManageVO) {
        return firmwareManageMapper.selectFrmwDetail(firmwareManageVO);
    }

    /**
     * 펌웨어 버전을 조회한다
     * @param firmwareManageVO
     * @return List<FirmwereManageVO>
     */
    @Override
    public List<FirmwareManageVO> selectFrmwVerList(FirmwareManageVO firmwareManageVO) {
        return firmwareManageMapper.selectFrmwVerList(firmwareManageVO);
    }

    /**
     * 펌웨어 작업결과를 조회한다
     * @param firmwareRsltVO
     * @return List<FirmwereRsltVO>
     */
    @Override
    public List<FirmwareRsltVO> selectJobRsltList(FirmwareRsltVO firmwareRsltVO) {
        return firmwareManageMapper.selectJobRsltList(firmwareRsltVO);
    }

    /**
     * 펌웨어 작업결과 목록 수를 조회 한다.
     * @param searchVO
     * @return int
     */
    @Override
    public int selectJobRsltListCnt(FirmwareRsltVO searchVO) {
        return firmwareManageMapper.selectJobRsltListCnt(searchVO);
    }

    /**
     * 펌웨어 사용여부를 수정한다
     * @param firmwareManageVO
     */
    @Override
    public void updateFrmwYn(FirmwareManageVO firmwareManageVO) {

        firmwareManageMapper.updateFrmwYn(firmwareManageVO);
    }

    /**
     * 업그레이드 대상 기기 목록 수를 조회 한다.
     * @param firmwareManageVO
     * @return
     */
    @Override
    public int selectUpgradeDvcListCnt(FirmwareManageVO firmwareManageVO) {
        return firmwareManageMapper.selectUpgradeDvcListCnt(firmwareManageVO);
    }

    /**
     * 업그레이드 대상 기기 목록을 조회 한다.
     * @param firmwareManageVO
     * @return List<EgovMap>
     */
    @Override
    public List<EgovMap> selectUpgradeDvcList(FirmwareManageVO firmwareManageVO) {
        return firmwareManageMapper.selectUpgradeDvcList(firmwareManageVO);
    }

    /**
     * 펌웨어 업그레이드 작업을 등록한다.
     * @param firmwreJobVO
     */
    @Override
    public void insertupGradFrmwJob(FirmwareJobVO firmwreJobVO) throws SQLException {
        List<FirmwareDvcVO> firmwareDvcList = firmwreJobVO.getFirmwareDvcList();
        FirmwareManageVO firmwareManageVO = new FirmwareManageVO();
        firmwareManageVO.setFrmwVerId(firmwreJobVO.getFrmwVerId());
        FirmwareManageVO tempFirmwareManageVO = firmwareManageMapper.selectFrmwDetail(firmwareManageVO);
        firmwareDvcList.forEach(firmwareDvcVO -> firmwareDvcVO.setFrmwVerId(firmwreJobVO.getFrmwVerId()));
        // 성공 후 기기에 펌웨어 아이디 수정하는걸로 변경
        // deviceManageMapper.updateFrmwVerId(firmwareDvcList);

        firmwareManageMapper.insertupGradFrmwJob(firmwreJobVO);

        for (FirmwareDvcVO firmwareDvcVO : firmwareDvcList) {
            DeviceManageVO deviceManageVO = deviceManageMapper.selectDeviceByDvcId(firmwareDvcVO.getDvcId());
            String messageId = PfapTcpServer.genMsgId('C');

            firmwareDvcVO.setMessageId(messageId);
            firmwareDvcVO.setFrmwJobId(firmwreJobVO.getFrmwJobId());
            firmwareDvcVO.setRegId(firmwreJobVO.getRegId());
            firmwareManageMapper.insertUpgradeFrmwDvc(firmwareDvcVO);
            try {
                String deviceId = deviceManageVO.getDvcIpAddr();
                String dvcId = deviceManageVO.getDvcId();
                String serverIp = tcpServerIp;
                String nowYYYYMMDDhhmmss = PfapTcpServer.nowYYYYMMDDhhmmss();
                ConfigurationRequest cr = new ConfigurationRequest();

                cr.setMessageId(messageId);
                cr.setSenderId(serverIp);
                cr.setReceiverId(deviceId);
                cr.setSentTime(nowYYYYMMDDhhmmss);

                cr.getProperty().add(new ConfigurationReportProperty("MCUUpdate", iotManagerExternalUrl + "/cc/fm/downloadFile.do?fileId=" + tempFirmwareManageVO.getFrmwFileId()));

                String xml = PfapXmlBuilder.buildConfigurationRequest(cr);
                cr.setWholeMsg(xml);

                boolean sendBool = PfapTcpServer.sendConfigurationXmlTo(dvcId, xml);
                if (!sendBool) {
                    firmwareDvcVO.setJobRslt("FAIL");
                    firmwareManageMapper.updateFrmwDvcInfo(firmwareDvcVO);
                }
            } catch (Exception e) {
                log.error("error: {}", e.getMessage());
                log.error("dvcId : {}", deviceManageVO.getDvcId());
                firmwareDvcVO.setJobRslt("FAIL");
                firmwareManageMapper.updateFrmwDvcInfo(firmwareDvcVO);
            }

        }

    }

    /**
     * 펌웨어 이름 목록을 조회한다.
     * @param firmwareManageVO
     * @return List<FirmwereManageVO>
     */
    @Override
    public List<FirmwareManageVO> selectFrmwNmList(FirmwareManageVO firmwareManageVO) {
        return firmwareManageMapper.selectFrmwNmList(firmwareManageVO);
    }

    /**
     * 펌웨어 max 버전울 조회한다.
     * @param firmwareManageVO
     * @return List<FirmwereManageVO>
     */
    @Override
    public FirmwareManageVO selectFrmwMaxVerAjax(FirmwareManageVO firmwareManageVO) {
        return firmwareManageMapper.selectFrmwMaxVerAjax(firmwareManageVO);
    }

    /**
     * 펌웨어 이름 중복 체크
     * @param firmwareManageVO
     * @return int
     */
    @Override
    public int selectFrmwNmDuplicate(FirmwareManageVO firmwareManageVO) {
        return firmwareManageMapper.selectFrmwNmDuplicate(firmwareManageVO);
    }

    /**
     * 펌웨어 정보를 등록한다.
     * @param firmwareManageVO
     * @param flag
     * @return HashMap<String, Object>
     * @throws Exception
     */
    @Override
    @Transactional
    public HashMap<String, Object> insertFrmwInfo(FirmwareManageVO firmwareManageVO, String flag) throws Exception {
        HashMap<String, Object> rtnMap = new HashMap<String, Object>();
        if(flag.equals("u")){
            firmwareManageMapper.insertFrmwVerInfo(firmwareManageVO);
        }else{
            firmwareManageMapper.insertFrmwInfo(firmwareManageVO);
            firmwareManageMapper.insertFrmwVerInfo(firmwareManageVO);
        }

        rtnMap.put("code", Constants.SUCCESS_CODE);
        return rtnMap;
    }

    /**
     * 펌웨어 정보를 등록한다.
     * @param firmwareManageVO
     * @param request
     * @param flag
     * @return HashMap<String, Object>
     * @throws Exception
     */
    @Override
    public HashMap<String, Object> insertFrmwInfo(FirmwareManageVO firmwareManageVO, HttpServletRequest request, String flag) throws Exception {
        HashMap<String, Object> returnMap = new HashMap<String, Object>();

        FileUploadResultVO fileUploadResultVO = cmFileService.saveFileGroup(request, null, null);
        try {
            if (Constants.FILE_UPLOAD_SUCCESS_CODE.equals(fileUploadResultVO.getResultCd())) {
                String fileId = fileUploadResultVO.getFileId();

                firmwareManageVO.setFrmwFileId(fileId);
                HashMap<String, Object> resellerMap = insertFrmwInfo(firmwareManageVO, flag);

                if (resellerMap.get("code").equals(Constants.SUCCESS_CODE)) {
                    returnMap.put("code", Constants.SUCCESS_CODE);
                    returnMap.put("success", "success");
                } else {
                    returnMap.put("code", Constants.ERROR_CODE);
                    returnMap.put("success", "fail");
                }
            } else {
                returnMap.put("code", Constants.ERROR_CODE);
                returnMap.put("success", "fail");
            }

        } catch (Exception e) {
            throw e;
        }

        return returnMap;

    }

    /**
     * 펌웨어 작업결과 수정한다.
     * @param firmwreJobVO
     */
    @Override
    public void updateUpGradFrmwJob(FirmwareJobVO firmwreJobVO) {
        firmwareManageMapper.updateUpGradFrmwJob(firmwreJobVO);
    }

    /**
     * 펌웨어관리 엑셀다운로드
     * @param loginVO
     * @param firmwareManageVO
     * @param request
     * @param response
     * @throws Exception
     */
    @Override
    public void downloadFrmwExcel(LoginVO loginVO, FirmwareManageVO firmwareManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try{
            List<Map<String, Object>> frmwList = firmwareManageMapper.selectFrmwListExcel(firmwareManageVO);
            if (frmwList.isEmpty()) {
                throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
            }
            String[] headerKey = {
                    "srvcNm",
                    "frmwNm",
                    "frmwVer",
                    "frmwUseYn",
                    "frmwFileNm",
                    "regDt",
                    "mdfcnDt"
            };

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/firmware_template.xlsx"), headerKey, frmwList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "펌웨어_목록");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }

    /**
     * 펌웨어를 딘일 삭제
     * @param firmwareManageVO
     */
    @Override
    public void deleteFrmw(FirmwareManageVO firmwareManageVO) throws Exception {
        firmwareManageMapper.deleteFrmw(firmwareManageVO);
    }

    /**
     * 펌웨어를 다중 삭제
     * @param deletefrmwMapList
     * @return
     * @throws Exception
     */
    @Override
    public int deleteFrmwList(List<Map<String, Object>> deletefrmwMapList) throws Exception {
        return firmwareManageMapper.deleteFrmwList(deletefrmwMapList);
    }

    /**
     * 펌웨어 기기 정보를 조회한다
     * @param messageId
     * @return FirmwareDvcVO
     */
    @Override
    public FirmwareDvcVO selectFirmwareDvcInfoByMessageId(String messageId) {
        return firmwareManageMapper.selectFirmwareDvcInfoByMessageId(messageId);
    }

    /**
     * 펌웨어 기기 정보를 수정한다
     * @param firmwareDvcVO
     */
    @Override
    public void updateFrmwDvcInfo(FirmwareDvcVO firmwareDvcVO) throws SQLException {
        firmwareManageMapper.updateFrmwDvcInfo(firmwareDvcVO);
    }
}
