/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LinkedSystemManagementMapper.java
 * Author       : 김영남
 * Created on 2025. 03. 27.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.lm.lm.mapper;

import com.gcp.iot.web.lm.lm.vo.LinkApiHdrVO;
import com.gcp.iot.web.lm.lm.vo.LinkApiHstryVO;
import com.gcp.iot.web.lm.lm.vo.LinkApiInfoVO;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * [연계 시스템 관리]연계 시스템 매퍼 인터페이스<br>
 * <br>
 * <li>@author 김영남</li>
 * <li>@date 2025. 03. 27.</li>
 */
@Mapper
public interface LinkedSystemManagementMapper {

    /**
     * 연계시스템 목록을 조회한다.
     * @param linkApiInfoVO
     * @return 연계시스템 목록
     */
    List<LinkApiInfoVO> selectLinkedSystemList(LinkApiInfoVO linkApiInfoVO);

    /**
     * 연계시스템 목록 조회 Cnt
     * @return cnt
     * @exception Exception
     */
    public int selectLinkedSystemListCnt(LinkApiInfoVO linkApiInfoVO) throws Exception;

    /**
     * 연계시스템 삭제
     * @return cnt
     * @exception Exception
     */
    public int deleteLinkedSystemList(List<LinkApiInfoVO> linkApiInfoVOList) throws Exception;

    /**
     * 연계시스템 엑셀 목록 가져오기
     * @param loginVO
     * @param linkApiInfoVO
     * @param request
     * @param response
     * @exception Exception
     */
    public List<Map<String, Object>> selectLinkedListExcel(LinkApiInfoVO linkApiInfoVO) throws Exception;

    /**
     * 연계시스템 관리 상세 조회
     * @param linkApiInfoVO
     * @return LinkApiInfoVO
     * @exception SQLException
     */
    public LinkApiInfoVO selectLinkedDetailView(LinkApiInfoVO linkApiInfoVO) throws Exception;

    /**
     * 연계시스템 테스트이력 목록을 조회
     * @param List<LinkApiHstryVO>
     * @return 연계 시스템 테스트이력 목록
     */
    public List<LinkApiHstryVO> selectLinkedHistoryList(LinkApiHstryVO linkApiHstryVO);

    /**
     * 연계시스템 테스트이력 목록 Cnt
     * @param Cnt
     * @return 연계 시스템 테스트이력 Cnt
     */
    public int selectLinkedHistoryListCnt(LinkApiHstryVO linkApiHstryVO);

    /**
     * 연계시스템 테스트이력 목록 엑셀 다운로드 AJAX
     * @param loginVO
     * @param linkApiHstryVO
     * @param request
     * @param response
     * @exception Exception
     */
    public List<Map<String, Object>> selectLinkedHistoryListExcel(LinkApiHstryVO linkApiHstryVO) throws Exception;

    /**
     * 연계시스템 등록
     * @param linkApiInfoVO
     * @return 연계시스템 VO
     */
    public int processLinkedSystem(LinkApiInfoVO linkApiInfoVO);

    /**
     * 연계시스템 수정
     * @param linkApiInfoVO
     * @return 연계시스템 VO
     */
    public int updateLinkedSystem(LinkApiInfoVO linkApiInfoVO);

    /**
     * 연계시스템 헤더 등록
     * @param linkApiInfoVO
     * @return 연계시스템 VO
     */
    public int processLinkedSystemHdr(LinkApiHdrVO linkApiHdrVO);

    /**
     * 연계시스템 헤더 수정
     * @param linkApiInfoVO
     * @return 연계시스템 VO
     */
    public int updateLinkedSystemHdr(LinkApiHdrVO linkApiHdrVO);

    /**
     * 연계시스템 헤더 조회
     * @param linkApiInfoVO
     * @return 연계시스템 헤더 List
     */
    public List<LinkApiHdrVO> selectLinkedHdr(LinkApiHdrVO linkApiHdrVO);

    /**
     * 연계시스템 헤더 리스트 삭제
     * @param linkApiInfoHdrVO
     * @return Cnt
     */
    public int deleteLinkedSystemHdrList(LinkApiInfoVO linkApiInfoVO);

    /**
     * 연계시스템 테스트 이력 등록
     * @param linkApiHstryVO
     * @return Cnt
     */
    public int processLinkedSystemHstry(LinkApiHstryVO linkApiHstryVO) throws Exception;

    /**
     * 연계시스템 테스트이력 상세를 조회
     * @param List<LinkApiHstryVO>
     * @return 연계 시스템 테스트이력 상세
     */
    public LinkApiHstryVO selectLinkedHistoryDetail(LinkApiHstryVO linkApiHstryVO);
}
