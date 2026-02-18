/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FirmwareManageService.java
 * Author       : 정수지
 * Created on 2025. 03. 24.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.fm.service;

import com.gcp.iot.web.dm.fm.vo.FirmwareManageVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareRsltVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareDvcVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareJobVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * [기기관리]펌웨어 관리 서비스 인터페이스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 03. 24.</li>
 */
public interface FirmwareManageService {

    /**
     * 펌웨어 관리 목록 수를 조회 한다.
     * @param searchVO
     * @return int
     */
    int selectFrameworListCnt(FirmwareManageVO searchVO);

    /**
     * 펌웨어 관리 목록을 조회 한다.
     * @param searchVO
     * @return List<FirmwereManageVO>
     */
    List<FirmwareManageVO> selectFrameworList(FirmwareManageVO searchVO);

    /**
     * 대쉬보드를 위한 펌웨어 작업 이력 목록 조회
     * @param firmwareManageVO
     * @return
     */
    List<FirmwareManageVO> selectFrameworDashboardList(FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 관리 상세 조회 한다.
     * @param firmwareManageVO
     * @return FirmwereManageVO
     */
    FirmwareManageVO selectFrmwDetail (FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 버전을 조회한다
     * @param firmwareManageVO
     * @return List<FirmwereManageVO>
     */
    List<FirmwareManageVO> selectFrmwVerList  (FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 작업결과를 조회한다
     * @param firmwareRsltVO
     * @return List<FirmwereRsltVO>
     */
    List<FirmwareRsltVO> selectJobRsltList(FirmwareRsltVO firmwareRsltVO);

    /**
     * 펌웨어 작업결과 목록 수를 조회한다
     * @param searchVO
     * @return int
     */
    int selectJobRsltListCnt(FirmwareRsltVO searchVO);

    /**
     * 펌웨어 사용여부를 수정한다
     * @param firmwareManageVO
     */
    void updateFrmwYn(FirmwareManageVO firmwareManageVO);

    /**
     * 업그레이드 대상 기기 목록 수를 조회 한다.
     * @param firmwareManageVO
     */
    int selectUpgradeDvcListCnt(FirmwareManageVO firmwareManageVO);

    /**
     * 업그레이드 대상 기기 목록을 조회 한다.
     * @param firmwareManageVO
     * @return
     */
    List<EgovMap> selectUpgradeDvcList(FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 업그레이드 작업을 등록한다.
     * @param firmwreJobVO
     */
    void insertupGradFrmwJob (FirmwareJobVO firmwreJobVO) throws SQLException;

    /**
     * 펌웨어 이름 목록을 조회한다.
     * @param firmwareManageVO
     */
    List<FirmwareManageVO> selectFrmwNmList (FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 버전 목록을 조회한다.
     * @param firmwareManageVO
     * @return FirmwereManageVO
     */
    FirmwareManageVO selectFrmwMaxVerAjax(FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 이름 중복 체크
     * @param firmwareManageVO
     * @return int
     */
    int selectFrmwNmDuplicate (FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 등록/수정
     * @param firmwareManageVO
     * @return HashMap<String, Object>
     */
    HashMap<String, Object> insertFrmwInfo(FirmwareManageVO firmwareManageVO, String flag) throws Exception;
    /**
     * 펌웨어 등록/수정
     * @param firmwareManageVO
     * @param request
     * @param flag
     * @return HashMap<String, Object>
     */
    HashMap<String, Object> insertFrmwInfo(FirmwareManageVO firmwareManageVO, HttpServletRequest request, String flag) throws Exception;

    /**
     * 펌웨어 작업 결과 업데이트
     * @param firmwreJobVO
     */
    void updateUpGradFrmwJob(FirmwareJobVO firmwreJobVO);

    /**
     * 펌웨어 관리 엑셀 다운로드
     * @param loginVO
     * @param firmwareManageVO
     * @param request
     * @param response
     * @throws Exception
     */
    void downloadFrmwExcel(LoginVO loginVO, FirmwareManageVO firmwareManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception;

    /**
     * 펌웨어 관리 단일 삭제
     * @param firmwareManageVO
     * @throws Exception
     */
    void deleteFrmw(FirmwareManageVO firmwareManageVO) throws Exception;

    /**
     * 펌웨어 관리 다중 삭제
     * @param deletefrmwMapList
     * @return
     * @throws Exception
     */
    int deleteFrmwList(List<Map<String, Object>> deletefrmwMapList) throws Exception;

    /**
     * 펌웨어 기기 정보를 조회한다
     * @param messageId
     * @return FirmwareDvcVO
     */
    FirmwareDvcVO selectFirmwareDvcInfoByMessageId(String messageId);

    /**
     * 펌웨어 기기 정보를 수정한다
     * @param firmwareDvcVO
     * @throws SQLException
     */ 
    void updateFrmwDvcInfo(FirmwareDvcVO firmwareDvcVO) throws SQLException;
}
