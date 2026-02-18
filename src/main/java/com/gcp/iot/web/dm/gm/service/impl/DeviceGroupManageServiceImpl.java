/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceGroupManageServiceImpl.java
 * Author       : 송백호
 * Created on 2025. 03. 19.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.gm.service.impl;

import com.gcp.iot.web.cc.CommonUtils;
import com.gcp.iot.web.cc.StringUtil;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.gm.mapper.DeviceGroupManageMapper;
import com.gcp.iot.web.dm.gm.service.DeviceGroupManageService;
import com.gcp.iot.web.dm.gm.vo.DeviceGroupManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * [기기관리]기기 그룹 관리 서비스 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 03. 19.</li>
 */
@Service
@RequiredArgsConstructor
public class DeviceGroupManageServiceImpl implements DeviceGroupManageService {

    /**
     * Logger
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(DeviceGroupManageServiceImpl.class);

    private final DeviceGroupManageMapper deviceGroupManageMapper;

    /**
     * 기기 그룹 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<DeviceGroupManageVO>
     * @exception SQLException
     */
    @Override
    public List<DeviceGroupManageVO> selectDeviceGroupList(DeviceGroupManageVO searchVO, LoginVO loginVO) throws SQLException {
        searchVO.setLoginUserId(loginVO.getUserId());

        return deviceGroupManageMapper.selectDeviceGroupList(searchVO);
    }

    /**
     * 기기 그룹 목록 총 개수 조회
     * @param searchVO
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    @Override
    public int selectDeviceGroupListCnt(DeviceGroupManageVO searchVO, LoginVO loginVO) throws SQLException {
        searchVO.setLoginUserId(loginVO.getUserId());

        return deviceGroupManageMapper.selectDeviceGroupListCnt(searchVO);
    }

    /**
     * 기기 그룹 내 기기 목록 조회
     * @param searchVO
     * @param loginVO
     * @return List<DeviceManageVO>
     * @exception SQLException
     */
    @Override
    public List<DeviceManageVO> selectGroupDeviceList(DeviceGroupManageVO searchVO, LoginVO loginVO) throws SQLException {
        searchVO.setLoginUserId(loginVO.getUserId());

        return deviceGroupManageMapper.selectGroupDeviceList(searchVO);
    }

    /**
     * 기기 그룹 내 기기 목록 총 개수 조회
     * @param searchVO
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    @Override
    public int selectGroupDeviceListCnt(DeviceGroupManageVO searchVO, LoginVO loginVO) throws SQLException {
        searchVO.setLoginUserId(loginVO.getUserId());

        return deviceGroupManageMapper.selectGroupDeviceListCnt(searchVO);
    }

    /**
     * 기기 그룹 상세 조회
     * @param deviceGroupManageVO
     * @param loginVO
     * @return DeviceGroupManageVO
     * @exception SQLException
     */
    @Override
    public DeviceGroupManageVO selectDeviceGroup(DeviceGroupManageVO deviceGroupManageVO, LoginVO loginVO) throws SQLException {
        deviceGroupManageVO.setLoginUserId(loginVO.getUserId());

        return deviceGroupManageMapper.selectDeviceGroup(deviceGroupManageVO);
    }

    /**
     * 기기 그룹 이름 중복 체크
     * @param checkDuplicateMap
     * @return int
     * @exception SQLException
     */
    @Override
    public int checkDuplicateDvcGroupNm(Map<String, String> checkDuplicateMap) throws SQLException {
        return deviceGroupManageMapper.checkDuplicateDvcGroupNm(checkDuplicateMap);
    }

    /**
     * 기기 그룹 등록/수정
     * @param deviceGroupManageVO
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    @Override
    public int processDeviceGroup(DeviceGroupManageVO deviceGroupManageVO, LoginVO loginVO) throws SQLException {
        if (StringUtil.isEmpty(deviceGroupManageVO.getDvcGroupNm())) {
            return 0;
        }

        deviceGroupManageVO.setRegId(loginVO.getUserId());
        deviceGroupManageVO.setMdfcnId(loginVO.getUserId());

        return deviceGroupManageMapper.processDeviceGroup(deviceGroupManageVO);
    }

    /**
     * 기기 그룹 리스트 삭제
     * @param deleteDeviceGroupVOList
     * @param loginVO
     * @return int
     * @exception SQLException
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public int deleteDeviceGroupList(List<DeviceGroupManageVO> deleteDeviceGroupVOList, LoginVO loginVO) throws SQLException {
        List<DeviceGroupManageVO> targetVOList = new ArrayList<DeviceGroupManageVO>();

        for (DeviceGroupManageVO deviceGroupManageVO : deleteDeviceGroupVOList) {
            DeviceGroupManageVO validVO = selectDeviceGroup(deviceGroupManageVO, loginVO);
            if (!CommonUtils.isEmpty(validVO)) {
                validVO.setMdfcnId(loginVO.getUserId());
                targetVOList.add(validVO);
            } else {
                LOGGER.info("Don't have auth");
                LOGGER.info("loginUserId = {}", loginVO.getUserId());
                LOGGER.info("dvcGroupId = {}", deviceGroupManageVO.getDvcGroupId());
            }
        }

        int result = 0;
        if (!targetVOList.isEmpty()) {
            // 1. 해당 그룹에 있는 기기들을 미분류그룹으로 이동
            deviceGroupManageMapper.moveDefaultDeviceGroupList(targetVOList);
            // 2. 해당 그룹 리스트 삭제
            result = deviceGroupManageMapper.deleteDevicGroupList(targetVOList);
        }

        return result;
    }

    @Override
    public void downloadDeviceGroupExcelAjax(LoginVO loginVO, DeviceGroupManageVO deviceGroupManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            deviceGroupManageVO.setLoginUserId(loginVO.getUserId());
            List<Map<String, Object>> deviceGroupList = deviceGroupManageMapper.downloadDeviceGroupExcelAjax(deviceGroupManageVO);
            if (deviceGroupList.isEmpty()) {
                throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
            }
            String[] headerKey = new String[0];
            String excelTemplate = "";
                headerKey = new String[]{"rnum", "srvcNm","dvcGroupNm", "dvcId", "dvcNm"};
                excelTemplate = "excelTemplates/deviceGroup_template.xlsx";

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource(excelTemplate), headerKey, deviceGroupList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "기기그룹목록");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }
}
