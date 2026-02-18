/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ExcelDownloadUtil.java
 * Author       : 송백호
 * Created on 2025. 04. 09.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.fc;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * [공통]엑셀 다운로드 유틸 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 04. 09.</li>
 */
public class ExcelDownloadUtil {
    private static final Logger LOGGER = LoggerFactory.getLogger(ExcelDownloadUtil.class);

    /**
     * 엑셀 다운로드 전 데이터 세팅 (8번째 행부터 입력)
     * @param resource Excel Template 경로
     * @param headerKey 데이터의 Column (엑셀 Column Row 순서대로 지정)
     * @param dataList 세팅할 테이터 목록
     * @return XSSFWorkbook
     * @exception Exception
     */
    public static XSSFWorkbook renderWorkBook(ClassPathResource resource, String[] headerKey, List<Map<String, Object>> dataList) throws Exception {

        Path path = Paths.get(resource.getURI());

        // 템플릿 엑셀 파일 읽기
        FileInputStream inputStream = new FileInputStream(path.toString());

        // XSSFWorkbook을 사용하여 템플릿을 읽음
        XSSFWorkbook workbook = new XSSFWorkbook(inputStream);

        // 시트 가져오기
        Sheet sheet = workbook.getSheetAt(0);

        // 기본 스타일과 빨간색 스타일
        CellStyle bodyCellStyle = createCellStyle(workbook, false);
//        CellStyle redColorStyle = createCellStyle(workbook, true);

        // 데이터 삽입
        Row bodyRow;
        for (int i = 0; i < dataList.size(); i++) {
            bodyRow = sheet.createRow(i + 7);		//	8번째 행부터 입력

            Map<String, Object> data = dataList.get(i);
            for (int j = 0; j < headerKey.length; j++) {
                Cell bodyCell = bodyRow.createCell(j);
                Object value = data.get(headerKey[j]);
                if (value == null) {
                    value = "";
                }

//                if (value instanceof Number) {
//                    double numericValue = ((Number) value).doubleValue();
//
//                    // 음수인 경우 빨간색 텍스트 스타일 적용
//                    if (numericValue < 0) {
//                        bodyCell.setCellStyle(redColorStyle);
//                    } else {
//                        bodyCell.setCellStyle(bodyCellStyle);
//                    }
//
//                    bodyCell.setCellValue(numericValue);
//                } else {
//                    bodyCell.setCellValue(value.toString());
//                    bodyCell.setCellStyle(bodyCellStyle); // 기본 스타일 적용
//                }
                bodyCell.setCellValue(value.toString());
                bodyCell.setCellStyle(bodyCellStyle); // 기본 스타일 적용
            }
        }

        // 열 너비 자동 조정 및 여유 추가
        for (int i = 0; i < headerKey.length; i++) {
            sheet.autoSizeColumn(i);
            int columnWidth = sheet.getColumnWidth(i);
            if (columnWidth > 5000) {
                sheet.setColumnWidth(0, 5000);  // 5000보다 크면 최대 너비를 5000으로 설정
            }
            int additionalSpace = 2000; // 여유 공간
            sheet.setColumnWidth(i, Math.min(255 * 256, columnWidth + additionalSpace));

            if (columnWidth + additionalSpace >= 255 * 256) {
                for (int j = 0; j < dataList.size(); j++) {
                    bodyRow = sheet.getRow(j + 7);
                    bodyRow.getCell(i).getCellStyle().setWrapText(true);
                }
            }
        }

        return workbook;
    }

    public static void renderMergedOutputModel(XSSFWorkbook workbook, HttpServletRequest request, HttpServletResponse response, String fileName) throws Exception {
        // 겹치는 파일 이름 중복을 피하기 위해 시간을 이용해서 파일 이름에 추가
        Date date = new Date();
        SimpleDateFormat dayformat = new SimpleDateFormat("yyyyMMdd", Locale.KOREA);
        SimpleDateFormat hourformat = new SimpleDateFormat("hhmmss", Locale.KOREA);
        String day = dayformat.format(date);
        String hour = hourformat.format(date);
        fileName = fileName + "_" + day + "_" + hour + ".xlsx";

        // 여기서부터는 각 브라우저에 따른 파일이름 인코딩작업
        String browser = request.getHeader("User-Agent");
        if (browser.indexOf("MSIE") > -1) {
            fileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
        } else if (browser.indexOf("Trident") > -1) {       // IE11
            fileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
        } else if (browser.indexOf("Firefox") > -1) {
            fileName = "\"" + new String(fileName.getBytes("UTF-8"), "8859_1") + "\"";
        } else if (browser.indexOf("Opera") > -1) {
            fileName = "\"" + new String(fileName.getBytes("UTF-8"), "8859_1") + "\"";
        } else if (browser.indexOf("Chrome") > -1) {
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < fileName.length(); i++) {
                char c = fileName.charAt(i);
                if (c > '~') {
                    sb.append(URLEncoder.encode("" + c, "UTF-8"));
                } else {
                    sb.append(c);
                }
            }
            fileName = sb.toString();
        } else if (browser.indexOf("Safari") > -1){
            fileName = "\"" + new String(fileName.getBytes("UTF-8"), "8859_1")+ "\"";
        } else {
            fileName = "\"" + new String(fileName.getBytes("UTF-8"), "8859_1")+ "\"";
        }

//        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setContentType("application/download;charset=utf-8");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\";");

        OutputStream os = null;
        try {
            os = response.getOutputStream();
            // 파일생성
            workbook.write(os);
        } finally {
            if(workbook != null) {
                workbook.close();
            }

            if(os != null) {
                os.close();
            }
        }
    }

    /**
     * 서버에 있는 엑셀파일을 단순 다운로드한다.
     * @param resource 파일 경로
     * @param request request
     * @param response response
     * @throws Exception exception
     */
    public static void downloadExcelTemplate(ClassPathResource resource, HttpServletRequest request, HttpServletResponse response) throws Exception {
        Path path = Paths.get(resource.getURI());

        // 템플릿 엑셀 파일 읽기
        FileInputStream inputStream = new FileInputStream(path.toString());

        // XSSFWorkbook을 사용하여 템플릿을 읽음
        XSSFWorkbook workbook = new XSSFWorkbook(inputStream);

        String fileName = path.getFileName().toString();

        // 여기서부터는 각 브라우저에 따른 파일이름 인코딩작업
        String browser = request.getHeader("User-Agent");
        if (browser.contains("MSIE")) {
            fileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
        } else if (browser.contains("Trident")) {       // IE11
            fileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
        } else if (browser.contains("Firefox")) {
            fileName = "\"" + new String(fileName.getBytes("UTF-8"), "8859_1") + "\"";
        } else if (browser.contains("Opera")) {
            fileName = "\"" + new String(fileName.getBytes("UTF-8"), "8859_1") + "\"";
        } else if (browser.contains("Chrome")) {
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < fileName.length(); i++) {
                char c = fileName.charAt(i);
                if (c > '~') {
                    sb.append(URLEncoder.encode("" + c, "UTF-8"));
                } else {
                    sb.append(c);
                }
            }
            fileName = sb.toString();
        } else if (browser.contains("Safari")){
            fileName = "\"" + new String(fileName.getBytes("UTF-8"), "8859_1")+ "\"";
        } else {
            fileName = "\"" + new String(fileName.getBytes("UTF-8"), "8859_1")+ "\"";
        }

        //        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setContentType("application/download;charset=utf-8");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\";");

        OutputStream os = null;
        try {
            os = response.getOutputStream();
            // 파일생성
            workbook.write(os);
        } finally {
			workbook.close();

			if(os != null) {
                os.close();
            }
        }
    }

    // 공통된 셀 스타일 생성 메서드
    private static CellStyle createCellStyle(Workbook workbook, boolean isRed) {
        CreationHelper createHelper = workbook.getCreationHelper();
        DataFormat dataFormat = createHelper.createDataFormat();

        CellStyle style = workbook.createCellStyle();
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setDataFormat(dataFormat.getFormat("#,##0"));

        Font font = workbook.createFont();
        if (isRed) {
            font.setColor(IndexedColors.RED.getIndex());
        }
        style.setFont(font);

        return style;
    }

    private static CellStyle createHeaderCellStyle(Workbook workbook) {
        CreationHelper createHelper = workbook.getCreationHelper();
        DataFormat dataFormat = createHelper.createDataFormat();

        CellStyle style = workbook.createCellStyle();
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setDataFormat(dataFormat.getFormat("#,##0"));
        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setVerticalAlignment(VerticalAlignment.CENTER);

        Font font = workbook.createFont();
        style.setFont(font);

        return style;
    }

    /**
     * 엑셀 다운로드 전 컬럼 & 데이터 세팅 (컬럼 : 5번째 행, 데이터 : 8번째 행부터 입력)
     * @param resource Excel Template 경로
     * @param headerKey 데이터의 Column (엑셀 Column Row 순서대로 지정)
     * @param dataList 세팅할 테이터 목록
     * @return XSSFWorkbook
     * @exception Exception
     */
    public static XSSFWorkbook renderWorkBookWithHeader(ClassPathResource resource, String[] headerKey, List<Map<String, Object>> dataList) throws Exception {

        Path path = Paths.get(resource.getURI());

        // 템플릿 엑셀 파일 읽기
        FileInputStream inputStream = new FileInputStream(path.toString());

        // XSSFWorkbook을 사용하여 템플릿을 읽음
        XSSFWorkbook workbook = new XSSFWorkbook(inputStream);

        // 시트 가져오기
        Sheet sheet = workbook.getSheetAt(0);

        // 기본 스타일과 빨간색 스타일
        CellStyle headerCellStyle = createHeaderCellStyle(workbook);
        CellStyle bodyCellStyle = createCellStyle(workbook, false);
//        CellStyle redColorStyle = createCellStyle(workbook, true);

        // 헤더 생성
        Row headerRow;
        for (int i = 6; i >= 4; i--) {
            headerRow = sheet.createRow(i);
            for (int j = 0; j < headerKey.length; j++) {
                Cell headerCell = headerRow.createCell(j);
                headerCell.setCellStyle(headerCellStyle);
                // 5~7행 병합
                if (i == 4) {
                    headerCell.setCellValue(headerKey[j]);

                    CellRangeAddress mergedCell = new CellRangeAddress(4, 6, j, j);
                    sheet.addMergedRegion(mergedCell);
                }
            }
        }

        // 데이터 삽입
        Row bodyRow;
        for (int i = 0; i < dataList.size(); i++) {
            bodyRow = sheet.createRow(i + 7);		//	8번째 행부터 입력

            Map<String, Object> data = dataList.get(i);
            for (int j = 0; j < headerKey.length; j++) {
                Cell bodyCell = bodyRow.createCell(j);
                Object value = data.get(headerKey[j]);
                if (value == null) {
                    value = "";
                }

                bodyCell.setCellValue(value.toString());
                bodyCell.setCellStyle(bodyCellStyle); // 기본 스타일 적용
            }
        }

        // 열 너비 자동 조정 및 여유 추가
        for (int i = 0; i < headerKey.length; i++) {
            sheet.autoSizeColumn(i);
            int columnWidth = sheet.getColumnWidth(i);
            if (columnWidth > 5000) {
                sheet.setColumnWidth(0, 5000);  // 5000보다 크면 최대 너비를 5000으로 설정
            }
            int additionalSpace = 2000; // 여유 공간
            sheet.setColumnWidth(i, Math.min(255 * 256, columnWidth + additionalSpace));

            if (columnWidth + additionalSpace >= 255 * 256) {
                for (int j = 0; j < dataList.size(); j++) {
                    bodyRow = sheet.getRow(j + 7);
                    bodyRow.getCell(i).getCellStyle().setWrapText(true);
                }
            }
        }

        // 자동 필터 적용
        sheet.setAutoFilter(new CellRangeAddress(4, 7 + dataList.size(), 0, headerKey.length - 1));

        return workbook;
    }
}
