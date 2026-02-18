package com.gcp.iot.web.ss.rm.service;

import com.gcp.iot.web.ss.rm.vo.ReportVO;
import java.util.HashMap;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

public interface ReportFormService {

    /**
     * 보고서 서식을 파일과 함께 저장한다.
     */
    HashMap<String, Object> insertReportFormWithFile(ReportVO reportVO, HttpServletRequest request) throws Exception;

    /**
     * 보고서 서식을 소스와 함께 저장한다.
     */
    HashMap<String, Object> insertReportFormWithSource(ReportVO reportVO) throws Exception;

    /**
     * 보고서 서식 리스트를 조회한다.
     */
    List<ReportVO> selectReportFormList(ReportVO reportVO) throws Exception;

    /**
     * 보고서 서식을 조회한다.
     */
    ReportVO selectReportForm(ReportVO reportVO) throws Exception;

    /**
     * 보고서 서식을 수정한다.
     */
    HashMap<String, Object> updateReportForm(ReportVO reportVO, HttpServletRequest request) throws Exception;

    /**
     * 보고서 서식을 삭제한다.
     */
    void deleteReportForm(ReportVO reportVO) throws Exception;
}
