/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DataCollectionManageServiceImpl.java
 * Author       : 송백호
 * Created on 2025. 03. 25.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.cm.service.impl;

import com.gcp.iot.web.cc.*;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.dm.cm.mapper.DataCollectionManageMapper;
import com.gcp.iot.web.dm.cm.service.DataCollectionManageService;
import com.gcp.iot.web.dm.dm.vo.DeviceExcelVO;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.mm.mapper.DataModelManageMapper;
import com.gcp.iot.web.dm.mm.vo.DataModelFieldVO;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import com.gcp.iot.web.vo.dvo.CinDVO;
import com.gcp.iot.web.vo.dvo.PlfDefaultVO;
import com.gcp.iot.web.vo.dvo.SubDVO;

import egovframework.rte.fdl.string.EgovDateUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.*;

/**
 * [기기관리]데이터 관리 서비스 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 03. 25.</li>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DataCollectionManageServiceImpl implements DataCollectionManageService {

    /**
     * Logger
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(DataCollectionManageServiceImpl.class);

    private final DataCollectionManageMapper dataCollectionManageMapper;

    private final DataModelManageMapper dataModelManageMapper;

    @Value("${iot.platform.url}")
    private String platformUrl;

    /**
     * 데이터 관리 기기 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<DeviceManageVO>
     * @exception SQLException
     */
    @Override
    public List<DeviceManageVO> selectDeviceList(DeviceManageVO searchVO, LoginVO loginVO) throws SQLException {
        searchVO.setLoginUserId(loginVO.getUserId());

        List<DeviceManageVO> deviceManageList = dataCollectionManageMapper.selectDeviceList(searchVO);
        return deviceManageList;
    }

    /**
     * 데이터 관리 기기 목록 총 개수 조회
     * @param searchVO
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    @Override
    public int selectDeviceListCnt(DeviceManageVO searchVO, LoginVO loginVO) throws SQLException {
        searchVO.setLoginUserId(loginVO.getUserId());

        return dataCollectionManageMapper.selectDeviceListCnt(searchVO);
    }

    /**
     * 데이터 관리 상세 조회
     * @param deviceManageVO
     * @param loginVO
     * @return DeviceManageVO
     * @exception SQLException
     */
    @Override
    public DeviceManageVO selectDevice(DeviceManageVO deviceManageVO, LoginVO loginVO) throws SQLException {
        deviceManageVO.setLoginUserId(loginVO.getUserId());
        DeviceManageVO resultVO = dataCollectionManageMapper.selectDevice(deviceManageVO);

        if (EgovStringUtil.isNotEmpty(resultVO.getDvcId())) {
            DataModelManageVO dataModelManageVO = new DataModelManageVO();
            dataModelManageVO.setDvcId(resultVO.getDvcId());
            resultVO.setDataModelManageVOList(dataModelManageMapper.selectDvcDataModelList(dataModelManageVO));

            HttpHeaders headers = new HttpHeaders();
            headers.setAccept(Arrays.asList(MediaType.ALL, MediaType.APPLICATION_JSON));
            headers.set("X-M2M-RI", "12345");
            // Origin 값은 영향을 주지 않는다.
            headers.set("X-M2M-Origin", "Sae00001");

            Map<String, Object> requestData = new HashMap<String, Object>();

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestData, headers);

            List<DataModelManageVO> dataModelManageVOList = resultVO.getDataModelManageVOList();
            for (DataModelManageVO vo : dataModelManageVOList) {
                String uri = platformUrl + vo.getRi() + "?rcn=4&fu=2";
                log.info("[MANAGE TO PLATFORM] get subscription request = {}", request);

                String jsonString = ApiUtil.apiGet(uri, request);
                log.info("[PLATFORM TO MANAGE] get subscription response = {}", jsonString);

                Map<String, Object> plfVO = JSONUtil.convertPlfStringToMap(jsonString);
                if (plfVO.containsKey("m2m:dbg")) {
                    throw new EyesBoxException(ErrorCode.DEVICE_PLATFORM_API_FAIL);
                }

                List<PlfDefaultVO> list = JSONUtil.convertPlfMapToVOList(plfVO, "sub");
                for (PlfDefaultVO plfDefaultVO : list) {
                    SubDVO subDVO = (SubDVO) plfDefaultVO;
                    vo.getSubDVOList().add(subDVO);
                }
            }
        }

        return resultVO;
    }

    /**
     * 필터된 데이터 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<EgovMap>
     * @exception Exception
     */
    @Override
    public List<EgovMap> selectFilterDataCollectionList(DataModelManageVO searchVO, LoginVO loginVO) throws Exception {
        List<EgovMap> resultList = new ArrayList<EgovMap>();

        // 조회하려고 하는 컨테이너의 접근권한이 있는지 확인
        DeviceManageVO validDeviceVO = new DeviceManageVO();
        int lastIndex = searchVO.getRi().lastIndexOf("/");
        validDeviceVO.setRi(searchVO.getRi().substring(0, lastIndex));
        validDeviceVO.setLoginUserId(loginVO.getUserId());

        DeviceManageVO resultDeviceVO = dataCollectionManageMapper.selectDevice(validDeviceVO);
        if (CommonUtils.isEmpty(resultDeviceVO)) {
            throw new EyesBoxException(ErrorCode.ACCESS_DENIED);
        }

        StringBuilder sb = new StringBuilder(platformUrl + searchVO.getRi());
        sb.append("?rcn=4&fu=2&bgngDt=");
        if (!StringUtils.isEmpty(searchVO.getBgngDt())) {
            sb.append(StringUtil.getTimeToStringFormatAtPlf(EgovDateUtil.dateFormatCheck(searchVO.getBgngDt(), "yyyy-MM-dd")));
        }
        sb.append("&endDt=");
        if (!StringUtils.isEmpty(searchVO.getBgngDt())) {
            sb.append(StringUtil.getPlusDaysTimeToStringFormatAtPlf(EgovDateUtil.dateFormatCheck(searchVO.getEndDt(), "yyyy-MM-dd"), 1));
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(new MediaType[]{MediaType.ALL, MediaType.APPLICATION_JSON}));
        headers.set("X-M2M-RI", "12345");
        headers.set("X-M2M-Origin", "Sae00001");

        Map<String, Object> requestData = new HashMap<String, Object>();

        HttpEntity<Map<String, Object>> request = new HttpEntity<Map<String, Object>>(requestData, headers);

        String jsonString = ApiUtil.apiGet(sb.toString(), request);
        // Platform에서 받아온 cin List
        List<PlfDefaultVO> resVOList = JSONUtil.convertPlfStringToVOList(jsonString, "cin");

        // 데이터 모델의 상세정보 및 데이터 모델 필드 리스트 목록
        DataModelManageVO targetDataModelVO = dataModelManageMapper.selectDvcDataModelByDvcDataMdlId(searchVO);
        resultList = getFilterDataCollectionList(resVOList, targetDataModelVO);

        return resultList;
    }

    /**
     * 필터된 데이터의 컬럼 조회
     * @param filterDataList
     * @return List<EgovMap>
     * @exception Exception
     */
    @Override
    public List<String> getFilterDataColumnList(List<EgovMap> filterDataList) throws Exception {
        List<String> resultList = new ArrayList<String>();
        if (!filterDataList.isEmpty()) {
            EgovMap tempMap = filterDataList.get(0);
            resultList = tempMap.keyList();
        }

        return resultList;
    }

    /**
     * 원문 데이터 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<EgovMap>
     * @exception Exception
     */
    @Override
    public List<EgovMap> selectOriginDataCollectionList(DataModelManageVO searchVO, LoginVO loginVO) throws Exception {
        List<EgovMap> resultList = new ArrayList<EgovMap>();

        DeviceManageVO validDeviceVO = new DeviceManageVO();
        int lastIndex = searchVO.getRi().lastIndexOf("/");
        validDeviceVO.setRi(searchVO.getRi().substring(0, lastIndex));
        validDeviceVO.setLoginUserId(loginVO.getUserId());

        DeviceManageVO resultDeviceVO = dataCollectionManageMapper.selectDevice(validDeviceVO);
        if (CommonUtils.isEmpty(resultDeviceVO)) {
            throw new EyesBoxException(ErrorCode.ACCESS_DENIED);
        }

        StringBuilder sb = new StringBuilder(platformUrl + searchVO.getRi());
        sb.append("?rcn=4&fu=2&bgngDt=");
        if (!StringUtils.isEmpty(searchVO.getBgngDt())) {
            sb.append(StringUtil.getTimeToStringFormatAtPlf(EgovDateUtil.dateFormatCheck(searchVO.getBgngDt(), "yyyy-MM-dd")));
        }
        sb.append("&endDt=");
        if (!StringUtils.isEmpty(searchVO.getBgngDt())) {
            sb.append(StringUtil.getPlusDaysTimeToStringFormatAtPlf(EgovDateUtil.dateFormatCheck(searchVO.getEndDt(), "yyyy-MM-dd"), 1));
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(new MediaType[]{MediaType.ALL, MediaType.APPLICATION_JSON}));
        headers.set("X-M2M-RI", "12345");
        headers.set("X-M2M-Origin", "Sae00001");

        Map<String, Object> requestData = new HashMap<String, Object>();
        HttpEntity<Map<String, Object>> request = new HttpEntity<Map<String, Object>>(requestData, headers);

        String jsonString = ApiUtil.apiGet(sb.toString(), request);

        // Platform에서 받아온 cin List
        resultList.addAll(JSONUtil.convertPlfStringToMapList(jsonString, "cin"));

        return resultList;
    }

    /**
     * 데이터 일괄 등록 엑셀 파일 검증
     * @param loginVO
     * @param wb
     * @return DeviceExcelVO
     * @exception Exception
     */
    @Override
    public DeviceExcelVO validBulkDataCollection(LoginVO loginVO, Workbook wb) throws Exception {
        Sheet sheet = wb.getSheetAt(0);

        Set<String> nameSet = new HashSet<>();
        Set<String> snSet = new HashSet<>();

        Map<String, Object> map = new HashMap<>();
        List<String> positions = new ArrayList<>();
        boolean isInvalid = false;

        for (int i = 4; i < sheet.getPhysicalNumberOfRows(); i++) {
            Row row = sheet.getRow(i);

            Cell riCell = row.getCell(0);
            riCell = checkNullCell(row, riCell, 0);

            String ri = riCell.getStringCellValue();
            if (EgovStringUtil.isEmpty(ri)) {
                isInvalid = true;
                addErrorCellPosition(positions, row, riCell);
            }

            map.put("target", "ri");
            map.put("targetValue", ri);
            map.put("loginUserId", loginVO.getUserId());
            DataModelManageVO result = dataCollectionManageMapper.selectDataModelByRi(map);

            if (CommonUtils.isEmpty(result)) {
                isInvalid = true;
                addErrorCellPosition(positions, row, riCell);
            }

            Cell conCell = row.getCell(1);
            conCell = checkNullCell(row, conCell, 1);

            String con = conCell.getStringCellValue();
            if (EgovStringUtil.isEmpty(con)) {
                isInvalid = true;
                addErrorCellPosition(positions, row, conCell);
            }

            Cell ctCell = row.getCell(2);
            ctCell = checkNullCell(row, ctCell, 2);

            String ct = ctCell.getStringCellValue();
            if (!EgovStringUtil.isEmpty(ct) && !StringUtil.isDateFormat(ct, "yyyyMMdd'T'HHmmss")) {
                // 날짜형식이 맞는지 확인 필요
                isInvalid = true;
                addErrorCellPosition(positions, row, ctCell);
            }
        }

        DeviceExcelVO deviceExcelVO = new DeviceExcelVO();
        if (isInvalid) {
            deviceExcelVO.setStatus("FAIL");
            deviceExcelVO.setPositions(positions);
        } else {
            deviceExcelVO.setStatus("SUCCESS");
        }

        return deviceExcelVO;
    }

    /**
     * 엑셀 파일 데이터 일괄 등록
     * @param loginVO
     * @param wb
     * @exception Exception
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createBulkDataCollection(LoginVO loginVO, Workbook wb) throws Exception {
        Sheet sheet = wb.getSheetAt(0);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(new MediaType[]{MediaType.ALL, MediaType.APPLICATION_JSON}));
        headers.set("X-M2M-RI", "12345");
        headers.set("X-M2M-Origin", loginVO.getUserId());
        headers.set("Content-Type", "application/json;ty=4");

        Map<String, Object> requestData = new HashMap<String, Object>();

        for (int i = 4; i < sheet.getPhysicalNumberOfRows(); i++) {
            Map<String, Object> innerData = new HashMap<>();
            Row row = sheet.getRow(i);

            innerData.put("con", row.getCell(1).getStringCellValue());

            String ct = row.getCell(2).getStringCellValue();
            if (!EgovStringUtil.isEmpty(ct)) {
                innerData.put("ct", ct);
            }

            requestData.put("m2m:cin", innerData);

            HttpEntity<Map<String, Object>> request = new HttpEntity<Map<String, Object>>(requestData, headers);
            LOGGER.debug("POST request = {}", request);
            String jsonString = ApiUtil.apiPost(platformUrl + row.getCell(0).getStringCellValue(), request);
            LOGGER.debug("POST response = {}", jsonString);

            Map<String, Object> tempMap = JSONUtil.convertPlfStringToMap(jsonString);
            if (tempMap.containsKey("m2m:dbg")) {
                // 해당 메서드 로직의 Rollback을 위한 Exception 전달
                throw new EyesBoxException(ErrorCode.CREATE_DATA_COLLECTION_FAIL);
            }
        }
    }

    /**
     * 기기 목록 엑셀 다운로드
     * @param loginVO
     * @param deviceManageVO
     * @param request
     * @param response
     * @exception Exception
     */
    @Override
    public void downloadDeviceListExcel(LoginVO loginVO, DeviceManageVO deviceManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            deviceManageVO.setLoginUserId(loginVO.getUserId());
            List<Map<String, Object>> deviceList = dataCollectionManageMapper.selectDeviceListExcel(deviceManageVO);

            if (deviceList.isEmpty()) {
                throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
            }

            String[] headerKey = {
                    "srvcNm",
                    "dvcGroupNm",
                    "dvcNm",
                    "dvcActvtnYn",
                    "dataClctCyclYn",
                    "prtcl",
                    "dvcIpAddr",
                    "finalClctDt",
                    "regDt",
                    "dvcId",
                    "dvcExpryYmd"
            };

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/data_collection_template.xlsx"), headerKey, deviceList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "기기_목록");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }

    /**
     * 원문 데이터 목록 엑셀 다운로드
     * @param loginVO
     * @param originDataInfo
     * @param request
     * @param response
     * @exception Exception
     */
    @Override
    public void downloadOriginDataCollectionListExcel(LoginVO loginVO, EgovMap originDataInfo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        // 1. 해당 기기에 접근할 수 있는 계정인지 확인
        DeviceManageVO targetVO = new DeviceManageVO();
        targetVO.setLoginUserId(loginVO.getUserId());
        targetVO.setRi(String.valueOf(originDataInfo.get("ri")));

        DeviceManageVO validVO = dataCollectionManageMapper.selectDevice(targetVO);
        if (EgovStringUtil.isEmpty(validVO.getDvcId())) {
            throw new EyesBoxException(ErrorCode.ACCESS_DENIED);
        }
        // 2. 엑셀 다운로드
        try {
            String[] headerKey = {
                    "ct",
                    "originData"
            };

            List<Map<String, Object>> originDataList = (List<Map<String, Object>>) originDataInfo.get("originDataList");

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/origin_data_collection_template.xlsx"), headerKey, originDataList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "원문_데이터_목록");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }

    /**
     * 필터 데이터 목록 엑셀 다운로드
     * @param loginVO
     * @param filterDataInfo
     * @param request
     * @param response
     * @exception Exception
     */
    @Override
    public void downloadFilterDataCollectionListExcel(LoginVO loginVO, EgovMap filterDataInfo, HttpServletRequest request, HttpServletResponse response) throws Exception {

        // 1. 해당 기기에 접근할 수 있는 계정인지 확인
        DeviceManageVO targetVO = new DeviceManageVO();
        targetVO.setLoginUserId(loginVO.getUserId());
        targetVO.setRi(String.valueOf(filterDataInfo.get("ri")));

        DeviceManageVO validVO = dataCollectionManageMapper.selectDevice(targetVO);
        if (EgovStringUtil.isEmpty(validVO.getDvcId())) {
            throw new EyesBoxException(ErrorCode.ACCESS_DENIED);
        }

        // 2. 엑셀 다운로드
        try {
            List<Map<String, Object>> originDataList = (List<Map<String, Object>>) filterDataInfo.get("filterDataList");
            String[] headerKey = (String[]) ((ArrayList) filterDataInfo.get("filterDataColumnList")).stream().toArray(String[]::new);

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBookWithHeader(new ClassPathResource("excelTemplates/filter_data_collection_template.xlsx"), headerKey, originDataList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "필터_데이터_목록");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }

    }

    /**
     * Platform에서 받아온 CIN 리스트와 Manager의 기기 데이터 모델 정보를 토대로 필터된 데이터 리스트로 변환
     * @param resVOList
     * @param targetDataModelVO
     * @return List<EgovMap>
     * @exception Exception
     */
    private List<EgovMap> getFilterDataCollectionList(List<PlfDefaultVO> resVOList, DataModelManageVO targetDataModelVO) throws Exception {
        List<EgovMap> resultList = new ArrayList<EgovMap>();
        List<DataModelFieldVO> fieldVOList = new ArrayList<DataModelFieldVO>();
        if (!CommonUtils.isEmpty(targetDataModelVO)) { // 데이터 모델이 존재하는 경우
            fieldVOList = targetDataModelVO.getModelFieldVOList();

            for (int i = 0; i < resVOList.size(); i++) {
                CinDVO tempCinVO = (CinDVO) resVOList.get(i);
                Map<String, Object> tempDataMap = JSONUtil.convertStringToMap(tempCinVO.getCon());
                if (i == 0 && fieldVOList.size() == 0) {
                    // 데이터 모델 필드 리스트의 사이즈가 0인 경우
                    for (String key : tempDataMap.keySet()) {
                        DataModelFieldVO tempVO = new DataModelFieldVO();
                        tempVO.setDataFldNm(key);
                        tempVO.setDataFld(key);
                        fieldVOList.add(tempVO);
                    }

                    EgovMap tempFilterDataMap = new EgovMap();
                    tempFilterDataMap.put("수집일시", tempCinVO.getCt());
                    for (DataModelFieldVO fieldVO : fieldVOList) {
                        if (tempDataMap.containsKey(fieldVO.getDataFld())) {
                            tempFilterDataMap.put(fieldVO.getDataFldNm(), tempDataMap.get(fieldVO.getDataFld()));
                        }
                    }
                    resultList.add(tempFilterDataMap);
                } else {
                    EgovMap tempFilterDataMap = new EgovMap();
                    tempFilterDataMap.put("수집일시", tempCinVO.getCt());
                    for (DataModelFieldVO fieldVO : fieldVOList) {
                        if (tempDataMap.containsKey(fieldVO.getDataFld())) {
                            tempFilterDataMap.put(fieldVO.getDataFldNm(), tempDataMap.get(fieldVO.getDataFld()));
                        }
                    }
                    resultList.add(tempFilterDataMap);
                }
            }
        }

        return resultList;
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
}
