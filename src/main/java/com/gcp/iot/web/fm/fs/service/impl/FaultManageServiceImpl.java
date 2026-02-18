/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FaultManageServiceImpl.java
 * Author       : 송백호
 * Created on 2025. 04. 15.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.fm.fs.service.impl;

import com.gcp.iot.web.cc.EgovStringUtil;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.fm.fs.mapper.FaultManageMapper;
import com.gcp.iot.web.fm.fs.service.FaultManageService;
import com.gcp.iot.web.fm.fs.vo.FaultManageVO;
import com.gcp.iot.web.fm.fs.vo.FaultResponseHistoryVO;
import com.gcp.iot.web.sm.sm.vo.ServiceManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * [장애]장애 관리 서비스 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 04. 15.</li>
 */
@Service
@RequiredArgsConstructor
public class FaultManageServiceImpl implements FaultManageService {

    private static final Logger LOGGER = LoggerFactory.getLogger(FaultManageServiceImpl.class);

    private final FaultManageMapper faultManageMapper;

    /**
     * 장애 관리 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<FaultManageVO>
     * @exception SQLException
     */
    @Override
    public List<FaultManageVO> selectFaultList(FaultManageVO searchVO, LoginVO loginVO) throws SQLException {
        searchVO.setLoginUserId(loginVO.getUserId());

        List<FaultManageVO> faultManageList = faultManageMapper.selectFaultList(searchVO);
        return faultManageList;
    }

    /**
     * 장애 관리 목록 총 개수 조회
     * @param searchVO
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    @Override
    public int selectFaultListCnt(FaultManageVO searchVO, LoginVO loginVO) throws SQLException {
        searchVO.setLoginUserId(loginVO.getUserId());

        return faultManageMapper.selectFaultListCnt(searchVO);
    }

    /**
     * 장애 목록 엑셀 다운로드
     * @param loginVO
     * @param faultManageVO
     * @param request
     * @param response
     * @exception Exception
     */
    @Override
    public void downloadFaultListExcel(LoginVO loginVO, FaultManageVO faultManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            faultManageVO.setLoginUserId(loginVO.getUserId());
            List<Map<String, Object>> faultList = faultManageMapper.selectFaultListExcel(faultManageVO);

            if (faultList.isEmpty()) {
                throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
            }

            String[] headerKey = {
                    "srvcNm",
                    "eqpmntId",
                    "lastDataClctDt",
                    "dsbltySe",
                    "dsbltyCd",
                    "dsbltyCn",
                    "crspSttsSe",
                    "dsbltyDt"
            };

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/fault_template.xlsx"), headerKey, faultList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "장애_목록");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }

    /**
     * 장애 데이터와 연관된 서비스 상세 조회
     * @param faultManageVO
     * @param loginVO
     * @return ServiceManageVO
     * @exception SQLException
     */
    @Override
    public ServiceManageVO selectService(FaultManageVO faultManageVO, LoginVO loginVO) throws SQLException {
        faultManageVO.setLoginUserId(loginVO.getUserId());

        ServiceManageVO resultVO = new ServiceManageVO();
        if (EgovStringUtil.isNotEmpty(faultManageVO.getSrvcId())) {
            resultVO = faultManageMapper.selectService(faultManageVO);
        }

        return resultVO;
    }

    /**
     * 장애 장비 목록 조회
     * @param faultManageVO
     * @param loginVO
     * @return List<FaultManageVO>
     * @exception SQLException
     */
    @Override
    public List<FaultManageVO> selectFaultDeviceList(FaultManageVO faultManageVO, LoginVO loginVO) throws SQLException {
        faultManageVO.setLoginUserId(loginVO.getUserId());

        return faultManageMapper.selectFaultDeviceList(faultManageVO);
    }

    /**
     * 장애 대응 이력 목록 조회
     * @param faultManageVO
     * @return List<FaultResponseHistoryVO>
     * @exception SQLException
     */
    @Override
    public List<FaultResponseHistoryVO> selectFaultResponseHistoryList(FaultManageVO faultManageVO) throws SQLException {
        return faultManageMapper.selectFaultResponseHistoryList(faultManageVO);
    }

    /**
     * 장애현황 대응이력 등록
     * @param faultResponseHistoryVO
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    @Override
    public int createFaultResponseHistory(FaultResponseHistoryVO faultResponseHistoryVO, LoginVO loginVO) throws SQLException {
        faultResponseHistoryVO.setActnPicId(loginVO.getUserId());
        faultResponseHistoryVO.setRegId(loginVO.getUserId());
        faultResponseHistoryVO.setMdfcnId(loginVO.getUserId());

        return faultManageMapper.createFaultResponseHistory(faultResponseHistoryVO);
    }

    /**
     * 장애현황 대응이력 엑셀 다운로드 AJAX
     * @param loginVO
     * @param faultManageVO
     * @param request
     * @param response
     * @exception Exception
     */
    @Override
    public void downloadFaultResponseHistoryListExcel(LoginVO loginVO, FaultManageVO faultManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            faultManageVO.setLoginUserId(loginVO.getUserId());
            List<Map<String, Object>> faultResponseHistoryList = faultManageMapper.selectFaultResponseHistoryListExcel(faultManageVO);

            if (faultResponseHistoryList.isEmpty()) {
                throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
            }

            String[] headerKey = {
                    "srvcNm",
                    "dsbltySe",
                    "dsbltyCd",
                    "dsbltyCn",
                    "regDt",
                    "dsbltyCsSe",
                    "dsbltyCs",
                    "actnPicId",
                    "actnCn",
                    "actnRslt",
                    "actnDt"
            };

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/fault_response_history_template.xlsx"), headerKey, faultResponseHistoryList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "장애현황_대응이력_목록");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }
}
