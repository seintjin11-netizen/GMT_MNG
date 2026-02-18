/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ServiceStatisticsServiceImpl.java
 * Author       : 송백호
 * Created on 2025. 04. 21.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.sm.ss.service.impl;

import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.sm.ss.mapper.ServiceStatisticsMapper;
import com.gcp.iot.web.sm.ss.service.ServiceStatisticsService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * [서비스관리]서비스 통계 서비스 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 04. 21.</li>
 */
@Service
@RequiredArgsConstructor
public class ServiceStatisticsServiceImpl implements ServiceStatisticsService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ServiceStatisticsServiceImpl.class);

    private final ServiceStatisticsMapper serviceStatisticsMapper;

    @Value("${datasource.max.size}")
    private int datasourceMaxSize;

    @Value("${datasource.max.size.unit}")
    private String datasourceMaxSizeUnit;

    /**
     * 서비스 이름 조회
     * @param searchMap
     * @return String
     * @exception SQLException
     */
    @Override
    public String selectSrvcNmById(Map<String, Object> searchMap) throws SQLException {
        return serviceStatisticsMapper.selectSrvcNmById(searchMap);
    }

    /**
     * 서비스 데이터 통계 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    @Override
    public List<EgovMap> selectServiceDataStatisticsList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException {
        searchMap.put("loginUserId", loginVO.getUserId());
        List<EgovMap> dataStatisticsList = serviceStatisticsMapper.selectServiceDataStatisticsList(searchMap);
        return calculateDataUsageRate(dataStatisticsList);
    }

    /**
     * 서비스 데이터 통계 총 개수 조회
     * @param searchMap
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    @Override
    public int selectServiceDataStatisticsListCnt(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException {
        searchMap.put("loginUserId", loginVO.getUserId());
        return serviceStatisticsMapper.selectServiceDataStatisticsListCnt(searchMap);
    }

    /**
     * 서비스 차트 데이터 통계 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    @Override
    public List<EgovMap> selectServiceDataStatisticsChartList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException {
        searchMap.put("loginUserId", loginVO.getUserId());
        return serviceStatisticsMapper.selectServiceDataStatisticsChartList(searchMap);
    }

    /**
     * 서비스 데이터 수집 목록 건수 엑셀 다운로드
     * @param loginVO
     * @param searchMap
     * @param request
     * @param response
     * @exception Exception
     */
    @Override
    public void downloadServiceDataStatisticsExcel(LoginVO loginVO, Map<String, Object> searchMap, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            searchMap.put("loginUserId", loginVO.getUserId());
            List<Map<String, Object>> dataStatisticsList = serviceStatisticsMapper.selectServiceDataStatisticsListExcel(searchMap);

            if (dataStatisticsList.isEmpty()) {
                throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
            }
            dataStatisticsList = calculateDataUsageRateExcel(dataStatisticsList);

            String[] headerKey = {
                    "srvcNm",
                    "dataUse",
                    "dataUseRt",
                    "totalCount",
                    "successCount",
                    "failCount",
                    "statDate"
            };

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/service_data_statistics_template.xlsx"), headerKey, dataStatisticsList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "서비스_데이터_수집_통계");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }

    /**
     * 서비스 알람(이벤트) 통계 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    @Override
    public List<EgovMap> selectServiceAlarmStatisticsList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException {
        searchMap.put("loginUserId", loginVO.getUserId());
        return serviceStatisticsMapper.selectServiceAlarmStatisticsList(searchMap);
    }

    /**
     * 서비스 알람(이벤트) 통계 조회
     * @param loginVO
     * @param searchMap
     * @return int
     * @exception SQLException
     */
    @Override
    public int selectServiceAlarmStatisticsListCnt(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException {
        searchMap.put("loginUserId", loginVO.getUserId());
        return serviceStatisticsMapper.selectServiceAlarmStatisticsListCnt(searchMap);
    }

    /**
     * 서비스 차트 알람(이벤트) 통계 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    @Override
    public List<EgovMap> selectServiceAlarmStatisticsChartList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException {
        searchMap.put("loginUserId", loginVO.getUserId());
        return serviceStatisticsMapper.selectServiceAlarmStatisticsChartList(searchMap);
    }

    /**
     * 서비스 알람(이벤트) 발송 목록 건수 엑셀 다운로드
     * @param loginVO
     * @param searchMap
     * @param request
     * @param response
     * @exception Exception
     */
    @Override
    public void downloadServiceAlarmStatisticsExcel(LoginVO loginVO, Map<String, Object> searchMap, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            searchMap.put("loginUserId", loginVO.getUserId());
            List<Map<String, Object>> dataStatisticsList = serviceStatisticsMapper.selectServiceAlarmStatisticsListExcel(searchMap);

            if (dataStatisticsList.isEmpty()) {
                throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
            }

            String[] headerKey = {
                    "srvcNm",
                    "totalCount",
                    "successCount",
                    "failCount",
                    "statDate"
            };

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/service_alarm_statistics_template.xlsx"), headerKey, dataStatisticsList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "서비스_알람(이벤트)_발송_통계");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }

    /**
     * 서비스 제어 실행 통계 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    @Override
    public List<EgovMap> selectServiceControlStatisticsList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException {
        searchMap.put("loginUserId", loginVO.getUserId());
        return serviceStatisticsMapper.selectServiceControlStatisticsList(searchMap);
    }

    /**
     * 서비스 제어 실행 통계 조회
     * @param loginVO
     * @param searchMap
     * @return int
     * @exception SQLException
     */
    @Override
    public int selectServiceControlStatisticsListCnt(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException {
        searchMap.put("loginUserId", loginVO.getUserId());
        return serviceStatisticsMapper.selectServiceControlStatisticsListCnt(searchMap);
    }

    /**
     * 서비스 차트 제어 실행 통계 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    @Override
    public List<EgovMap> selectServiceControlStatisticsChartList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException {
        searchMap.put("loginUserId", loginVO.getUserId());
        return serviceStatisticsMapper.selectServiceControlStatisticsChartList(searchMap);
    }

    /**
     * 서비스 제어 실행 목록 건수 엑셀 다운로드
     * @param loginVO
     * @param searchMap
     * @param request
     * @param response
     * @exception Exception
     */
    @Override
    public void downloadServiceControlStatisticsExcel(LoginVO loginVO, Map<String, Object> searchMap, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            searchMap.put("loginUserId", loginVO.getUserId());
            List<Map<String, Object>> dataStatisticsList = serviceStatisticsMapper.selectServiceControlStatisticsListExcel(searchMap);

            if (dataStatisticsList.isEmpty()) {
                throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
            }

            String[] headerKey = {
                    "srvcNm",
                    "totalCount",
                    "successCount",
                    "excnCount",
                    "failCount",
                    "statDate"
            };

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/service_control_statistics_template.xlsx"), headerKey, dataStatisticsList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "서비스_제어_실행_통계");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }

    /**
     * 대시보드 서비스 데이터 통계 차트 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    @Override
    public List<EgovMap> selectDashboardServiceDataStatisticsChartList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException {
        searchMap.put("loginUserId", loginVO.getUserId());
        return serviceStatisticsMapper.selectDashboardServiceDataStatisticsChartList(searchMap);
    }

    /**
     * 대시보드 서비스 제어 실행 현황 차트 조회
     * @param searchMap
     * @param loginVO
     * @return List<EgovMap>
     * @exception SQLException
     */
    @Override
    public List<EgovMap> selectDashboardServiceControlStatisticsChartList(Map<String, Object> searchMap, LoginVO loginVO) throws SQLException {
        searchMap.put("loginUserId", loginVO.getUserId());
        return serviceStatisticsMapper.selectDashboardServiceControlStatisticsChartList(searchMap);
    }

    /**
     * 데이터 사용률 계산하여 EgovMap에 추가
     * @param dataStatisticsList 데이터 통계 목록
     * @return List<EgovMap> 사용률이 추가된 데이터 통계 목록
     */
    private List<EgovMap> calculateDataUsageRate(List<EgovMap> dataStatisticsList) {
        for (EgovMap item : dataStatisticsList) {
            double dataUseMB = Double.parseDouble(String.valueOf(item.get("dataUse")));
            double maxSizeMB = convertToMB(datasourceMaxSize, datasourceMaxSizeUnit);

            // 사용률 계산 (소수점 2자리까지)
            double usageRate = (dataUseMB / maxSizeMB * 100);

            // 소수점 2자리까지 강제로 표시
            String formattedRate = String.format("%.2f", usageRate);
            item.put("dataUseRt", formattedRate);
        }
        return dataStatisticsList;
    }

    /**
     * 데이터 사용률 계산하여 Map에 추가 (엑셀 출력용)
     * @param dataStatisticsList 데이터 통계 목록
     * @return List<Map<String, Object>> 사용률이 추가된 데이터 통계 목록
     */
    private List<Map<String, Object>> calculateDataUsageRateExcel(List<Map<String, Object>> dataStatisticsList) {
        for (Map<String, Object> item : dataStatisticsList) {
            double dataUseMB = Double.parseDouble(String.valueOf(item.get("dataUse")));
            double maxSizeMB = convertToMB(datasourceMaxSize, datasourceMaxSizeUnit);

            // 사용률 계산 (소수점 2자리까지)
            double usageRate = (dataUseMB / maxSizeMB * 100);

            // 소수점 2자리까지 강제로 표시하고 단위 추가
            String formattedDataUse = String.format("%.2f MB", dataUseMB);
            String formattedRate = String.format("%.2f%%", usageRate);

            item.put("dataUse", formattedDataUse);
            item.put("dataUseRt", formattedRate);
        }
        return dataStatisticsList;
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
