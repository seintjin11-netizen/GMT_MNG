package com.gcp.iot.web.ss.rm.mapper;

import com.gcp.iot.web.ss.rm.vo.ReportVO;
import java.util.List;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

@Mapper
public interface ReportFormMapper {

    /**
     * 보고서 서식을 등록한다.
     */
    void insertReportForm(ReportVO reportVO);

    /**
     * 모든 보고서 서식을 조회한다.
     */
    List<ReportVO> selectReportFormList(ReportVO reportVO);

    /**
     * 보고서 서식을 조회한다.
     */
    ReportVO selectReportForm(ReportVO reportVO);

    /**
     * 보고서 서식을 수정한다.
     */
    void updateReportForm(ReportVO reportVO);

    /**
     * 보고서 서식을 삭제한다.
     */
    void deleteReportForm(ReportVO reportVO);
}
