/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : FirmwareManageMapper.java
 * Author       : 정수지
 * Created on 2025. 03. 24.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.fm.mapper;


import com.gcp.iot.web.dm.fm.vo.FirmwareManageVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareRsltVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareDvcVO;
import com.gcp.iot.web.dm.fm.vo.FirmwareJobVO;
import org.apache.ibatis.annotations.Mapper;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * 펌웨어 관리 매퍼 인터페이스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 3. 24.</li>
 */
@Mapper
public interface FirmwareManageMapper {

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
     * @return List<FirmwereManageVO>
     */
    List<FirmwareManageVO> selectFrameworDashboardList(FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 관리 상세 조회 한다.
     * @param firmwareManageVO
     * @return FirmwereManageVO
     */
    FirmwareManageVO selectFrmwDetail(FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 버전을 조회한다
     * @param firmwareManageVO
     * @return List<FirmwereManageVO>
     */
    List<FirmwareManageVO> selectFrmwVerList(FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 작업결과를 조회한다
     * @param firmwareRsltVO
     * @return List<FirmwereRsltVO>
     */
    List<FirmwareRsltVO> selectJobRsltList(FirmwareRsltVO firmwareRsltVO);

    /**
     * 펌웨어 작업결과 목록 수를 조회 한다.
     * @param firmwareRsltVO
     * @return int
     */
    int selectJobRsltListCnt(FirmwareRsltVO firmwareRsltVO);

    /**
     * 펌웨어 사용여부를 수정한다
     * @param firmwareManageVO
     */
    void updateFrmwYn(FirmwareManageVO firmwareManageVO);

    /**
     * 업그레이드 대상 기기 목록 수를 조회 한다.
     * @param firmwareManageVO
     * @return
     */
    int selectUpgradeDvcListCnt(FirmwareManageVO firmwareManageVO);

    /**
     * 업그레이드 대상 기기 목록을 조회 한다.
     * @param firmwareManageVO
     * @return List<EgovMap>
     */
    List<EgovMap> selectUpgradeDvcList(FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 업그레이드 작업을 등록한다
     * @param firmwreJobVO
     */
    void insertupGradFrmwJob(FirmwareJobVO firmwreJobVO);

    /**
     * 펌웨어 이름 목록을 조회 한다.
     * @param firmwareManageVO
     * @return List<FirmwereManageVO>
     */
    List<FirmwareManageVO> selectFrmwNmList(FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 max 버전을 조회 한다.
     * @param firmwareManageVO
     * @return FirmwereManageVO
     */
    FirmwareManageVO selectFrmwMaxVerAjax(FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 이름 중복 체크
     * @param firmwareManageVO
     * @return int
     */
    int selectFrmwNmDuplicate(FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 정보를 등록한다
     * @param firmwareManageVO
     * @return HashMap<String, Object>
     */
    void insertFrmwInfo(FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 버전 정보를 등록한다
     * @param firmwareManageVO
     */
    void insertFrmwVerInfo(FirmwareManageVO firmwareManageVO);

    /**
     * 펌웨어 작업 정보를 수정한다
     * @param firmwreJobVO
     */
    void updateUpGradFrmwJob(FirmwareJobVO firmwreJobVO);
    /**
     * 펌웨어관리 엑셀 다운로드
     * @param firmwareManageVO
     */
    List<Map<String, Object>> selectFrmwListExcel(FirmwareManageVO firmwareManageVO) throws SQLException;

    /**
     * 펌웨어 관리 딘일 삭제
     * @param firmwareManageVO
     * @throws SQLException
     */
    void deleteFrmw(FirmwareManageVO firmwareManageVO) throws SQLException;

    /**
     * 펌웨어 관리 다중 삭제
     * @param deletefrmwMapList
     * @return
     */
    int deleteFrmwList(List<Map<String, Object>> deletefrmwMapList);

    /**
     * 펌웨어 작업 결과를 수정한다
     * @param firmwareDvcVO
     */
    void updateFrmwDvcInfo(FirmwareDvcVO firmwareDvcVO) throws SQLException;

    /**
     * 펌웨어 업그레이드 기기 정보를 등록한다
     * @param firmwareDvcVO
     */
    void insertUpgradeFrmwDvc(FirmwareDvcVO firmwareDvcVO) throws SQLException;

    /**
     * 펌웨어 업그레이드 기기 정보를 조회한다
     * @param messageId
     * @return FirmwareDvcVO
     */
    FirmwareDvcVO selectFirmwareDvcInfoByMessageId(String messageId);

}
