package com.gcp.iot.web.ss.rm.mapper;

import com.gcp.iot.web.ss.rm.vo.ReportIssueVO;
import java.util.List;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

@Mapper
public interface ReportIssueMapper {

    /**
     * 보고서 발급 내역을 저장한다.
     */
    void insertReportIssue(ReportIssueVO reportIssueVO);

    /**
     * 보고서 발급 이력 리스트를 조회한다.
     */
    List<ReportIssueVO> selectReportIssueList(ReportIssueVO reportIssueVO);

    /**
     * 보고서 발급 이력을 조회한다.
     */
    ReportIssueVO selectReportIssue(ReportIssueVO reportIssueVO);
}
