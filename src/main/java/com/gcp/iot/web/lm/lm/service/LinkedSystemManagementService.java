/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LinkedSystemManagementService.java
 * Author       : 김영남
 * Created on 2025. 03. 27.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.lm.lm.service;

import com.gcp.iot.web.lm.lm.vo.LinkApiHstryVO;
import com.gcp.iot.web.lm.lm.vo.LinkApiInfoVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.List;

/**
 * [연계 시스템 관리]연계 시스템 서비스 인터페이스<br>
 * <br>
 * <li>@author 김영남</li>
 * <li>@date 2025. 03. 27.</li>
 */
public interface LinkedSystemManagementService {

    /**
     * 연결 시스템 목록 조회
     * @return LinkApiInfoVO
     * @exception Exception
     */
    public List<LinkApiInfoVO> selectLinkedSystemList(LinkApiInfoVO linkApiInfoVO) throws Exception;

    /**
     * 연결 시스템 목록 조회 Cnt
     * @return cnt
     * @exception Exception
     */
    public int selectLinkedSystemListCnt(LinkApiInfoVO linkApiInfoVO) throws Exception;

    /**
     * 연계 시스템 삭제
     * @return cnt
     * @exception Exception
     */
    public int deleteLinkedSystemList(List<LinkApiInfoVO> linkApiInfoVOList) throws Exception;

    /**
     * 연계시스템 목록 엑셀 다운로드
     * @param loginVO
     * @param linkApiInfoVO
     * @param request
     * @param response
     * @exception Exception
     */
    public void downloadLinkedListExcel(LoginVO loginVO, LinkApiInfoVO linkApiInfoVO, HttpServletRequest request, HttpServletResponse response) throws Exception;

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
    public void downloadLinkedHistoryListExcel(LoginVO loginVO, LinkApiHstryVO linkApiHstryVO, HttpServletRequest request, HttpServletResponse response) throws Exception;

    /**
     * 연계시스템 등록
     * @param linkApiInfoVO
     * @return 연계시스템 VO
     */
    public LinkApiInfoVO processLinkedSystem(LinkApiInfoVO linkApiInfoVO) throws Exception ;

    /**
     * 연계시스템 수정
     * @param linkApiInfoVO
     * @return 연계시스템 VO
     */
    public LinkApiInfoVO updateLinkedSystem(LinkApiInfoVO linkApiInfoVO) throws Exception ;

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
