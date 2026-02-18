/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LinkedSystemManagerServiceImpl.java
 * Author       : 김영남
 * Created on 2025. 03. 27.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.lm.lm.service.impl;

import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.lm.lm.mapper.LinkedSystemManagementMapper;
import com.gcp.iot.web.lm.lm.service.LinkedSystemManagementService;
import com.gcp.iot.web.lm.lm.vo.LinkApiHdrVO;
import com.gcp.iot.web.lm.lm.vo.LinkApiHstryVO;
import com.gcp.iot.web.lm.lm.vo.LinkApiInfoVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.*;

/**
 * [연계 시스템 관리]연계 시스템 서비스 클래스<br>
 * <br>
 * <li>@author 김영남</li>
 * <li>@date 2025. 03. 27.</li>
 */
@Service
@RequiredArgsConstructor
public class LinkedSystemManagementServiceImpl implements LinkedSystemManagementService {

    private static final Logger log = LoggerFactory.getLogger(LinkedSystemManagementServiceImpl.class);

    private final LinkedSystemManagementMapper linkedSystemManagementMapper;

    @Value("${iot.platform.url}")
    private String platformUrl;

    @Value("${iot.platform.root}")
    private String platformRoot;

    /**
     * 연결 시스템 목록 조회
     * @return LinkApiInfoVO
     * @exception Exception
     */
    @Override
    public List<LinkApiInfoVO> selectLinkedSystemList(LinkApiInfoVO linkApiInfoVO) throws Exception {
        return this.linkedSystemManagementMapper.selectLinkedSystemList(linkApiInfoVO);
    }

    /**
     * 연결 시스템 목록 조회 cnt
     * @return LinkApiInfoVO
     * @exception Exception
     */
    @Override
    public int selectLinkedSystemListCnt(LinkApiInfoVO linkApiInfoVO) throws Exception {
        return this.linkedSystemManagementMapper.selectLinkedSystemListCnt(linkApiInfoVO);
    }

    /**
     * 연계 시스템 삭제
     * @return cnt
     * @exception Exception
     */
    public int deleteLinkedSystemList(List<LinkApiInfoVO> linkApiInfoVOList) throws Exception {
        return this.linkedSystemManagementMapper.deleteLinkedSystemList(linkApiInfoVOList);
    }

    /**
     * 연계시스템 목록 엑셀 다운로드
     * @param loginVO
     * @param linkApiInfoVO
     * @param request
     * @param response
     * @exception Exception
     */
    @Override
    public void downloadLinkedListExcel(LoginVO loginVO, LinkApiInfoVO linkApiInfoVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            linkApiInfoVO.setLoginUserId(loginVO.getUserId());
            List<Map<String, Object>> linkedList = this.linkedSystemManagementMapper.selectLinkedListExcel(linkApiInfoVO);

            if (linkedList.isEmpty()) {
                throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
            }

            String[] headerKey = {
                "rnum",
                "linkApiNm",
                "linkApiUrl",
                "linkApiTypeSeNm",
                "linkApiMthdSeNm",
                "apiRspnsCd",
                "regDt"
            };

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/linked_system_template.xlsx"), headerKey, linkedList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "연계시스템_목록");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }

    /**
     * 연계시스템 관리 상세 조회
     * @param linkApiInfoVO
     * @return LinkApiInfoVO
     * @exception SQLException
     */
    @Override
    public LinkApiInfoVO selectLinkedDetailView(LinkApiInfoVO linkApiInfoVO) throws Exception {
        return this.linkedSystemManagementMapper.selectLinkedDetailView(linkApiInfoVO);
    }

    /**
     * 연계시스템 테스트이력 목록을 조회
     * @param List<LinkApiHstryVO>
     * @return 연계 시스템 테스트이력 목록
     */
    @Override
    public List<LinkApiHstryVO> selectLinkedHistoryList(LinkApiHstryVO linkApiHstryVO){
        return this.linkedSystemManagementMapper.selectLinkedHistoryList(linkApiHstryVO);
    }

    /**
     * 연계시스템 테스트이력 목록 Cnt
     * @param Cnt
     * @return 연계 시스템 테스트이력 Cnt
     */
    @Override
    public int selectLinkedHistoryListCnt(LinkApiHstryVO linkApiHstryVO){
        return this.linkedSystemManagementMapper.selectLinkedHistoryListCnt(linkApiHstryVO);
    }

    /**
     * 연계시스템 테스트 이력 목록 엑셀 다운로드
     * @param loginVO
     * @param linkApiHstryVO
     * @param request
     * @param response
     * @exception Exception
     */
    @Override
    public void downloadLinkedHistoryListExcel(LoginVO loginVO, LinkApiHstryVO linkApiHstryVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            linkApiHstryVO.setLoginUserId(loginVO.getUserId());
            List<Map<String, Object>> linkedList = this.linkedSystemManagementMapper.selectLinkedHistoryListExcel(linkApiHstryVO);

            if (linkedList.isEmpty()) {
                throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
            }

            String[] headerKey = {
                "rnum",
                "apiExcnDt",
                "apiTrgtId",
                "apiRspnsCd"
            };

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/linked_system_history_template.xlsx"), headerKey, linkedList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "연계시스템_테스트이력_목록");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }

    /**
     * 연계시스템 등록
     * @param linkApiInfoVO
     * @return 연계시스템 VO
     */
    @Override
    public LinkApiInfoVO processLinkedSystem(LinkApiInfoVO linkApiInfoVO) throws Exception {
        String loginId = linkApiInfoVO.getLoginUserId();

        // 연계시스템 새로등록
        this.linkedSystemManagementMapper.processLinkedSystem(linkApiInfoVO);

        // 파라미터 새로등록
        String linkApiId = linkApiInfoVO.getLinkApiId();

        List<LinkApiHdrVO> linkApiHdrVOList = linkApiInfoVO.getLinkApiHdrList();
        for(LinkApiHdrVO linkApiHdrVO : linkApiHdrVOList) {
            linkApiHdrVO.setLinkApiId(linkApiId);
            linkApiHdrVO.setLoginUserId(loginId);
            this.linkedSystemManagementMapper.processLinkedSystemHdr(linkApiHdrVO);
        }

        return linkApiInfoVO;
    }

    /**
     * 연계시스템 수정
     * @param linkApiInfoVO
     * @return 연계시스템 VO
     */
    @Override
    public LinkApiInfoVO updateLinkedSystem(LinkApiInfoVO linkApiInfoVO){

        String linkApiId = linkApiInfoVO.getLinkApiId();
        String loginId = linkApiInfoVO.getLoginUserId();
        linkApiInfoVO.setLoginUserId(loginId);

        // 연계시스템 수정
        this.linkedSystemManagementMapper.updateLinkedSystem(linkApiInfoVO);

        // 기존 파라미터 삭제
        this.linkedSystemManagementMapper.deleteLinkedSystemHdrList(linkApiInfoVO);

        // 파라미터 새로 등록
        List<LinkApiHdrVO> linkApiHdrVOList = linkApiInfoVO.getLinkApiHdrList();
        for(LinkApiHdrVO linkApiHdrVO : linkApiHdrVOList){
            linkApiHdrVO.setLinkApiId(linkApiId);
            linkApiHdrVO.setLoginUserId(loginId);
            this.linkedSystemManagementMapper.processLinkedSystemHdr(linkApiHdrVO);
        }

        return linkApiInfoVO;
    }

    /**
     * 연계시스템 테스트 이력 등록
     * @param linkApiHstryVO
     * @return Cnt
     */
    public int processLinkedSystemHstry(LinkApiHstryVO linkApiHstryVO) throws Exception{
        return this.linkedSystemManagementMapper.processLinkedSystemHstry(linkApiHstryVO);
    }

    /**
     * 연계시스템 테스트이력 상세를 조회
     * @param List<LinkApiHstryVO>
     * @return 연계 시스템 테스트이력 상세
     */
    public LinkApiHstryVO selectLinkedHistoryDetail(LinkApiHstryVO linkApiHstryVO){
        return this.linkedSystemManagementMapper.selectLinkedHistoryDetail(linkApiHstryVO);
    }
}
