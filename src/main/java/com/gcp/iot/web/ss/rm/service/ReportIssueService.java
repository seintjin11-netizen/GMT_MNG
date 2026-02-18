package com.gcp.iot.web.ss.rm.service;

import com.gcp.iot.web.ss.rm.vo.ReportIssueVO;
import com.gcp.iot.web.ss.rm.vo.ReportVO;
import java.util.List;

public interface ReportIssueService {

    /**
     * 보고서 발급 이력을 파일과 함께 저장한다.
     */
    void insertReportIssueWithFile(ReportVO reportId, String userId) throws Exception;

    /**
     * 보고서 발급 이력을 소스와 함께 저장한다.
     */
    void insertReportIssueWithSource(ReportVO reportId, String userId) throws Exception;

    /**
     * 보고서 발급 이력 리스트를 조회한다.
     */
    List<ReportIssueVO> selectReportIssueList(ReportIssueVO reportIssueVO) throws Exception;

    /**
     * 보고서 발급 이력을 조회한다.
     */
    ReportIssueVO selectReportIssue(ReportIssueVO reportIssueVO) throws Exception;
}
