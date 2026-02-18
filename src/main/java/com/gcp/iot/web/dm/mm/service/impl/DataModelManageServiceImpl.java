/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DataModelManageServiceImpl
 * Author       : 윤재영
 * Created on   : 2025-03-07
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.mm.service.impl;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.gcp.iot.web.dm.mm.mapper.DataModelManageMapper;
import com.gcp.iot.web.dm.mm.service.DataModelManageService;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;

import lombok.RequiredArgsConstructor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * [데이터모델관리] 데이터 모델 관리 서비스 구현체 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-07</li>
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class DataModelManageServiceImpl implements DataModelManageService {

	private final DataModelManageMapper dataModelManageMapper;

	/**
	 * 기기 아이디로 기기 데이터 모델 테이블과 매핑된 데이터 모델 목록을 조회한다.
	 * @param searchVO
	 * @return List<DataModelManageVO>
	 */
	@Override
	public List<DataModelManageVO> selectDvcDataModelList(DataModelManageVO searchVO) throws Exception {
		return dataModelManageMapper.selectDvcDataModelList(searchVO);
	}

	/**
	 * 데이터 모델 목록 조회
	 * @param searchVO
	 * @return
	 * @throws SQLException
	 */
	@Override
	public List<DataModelManageVO> selectDataModelList(DataModelManageVO searchVO) throws SQLException {
		return dataModelManageMapper.selectDataModelList(searchVO);
	}

	@Override
	public void downloadDataModelListExcel(LoginVO loginVO, HttpServletRequest request, HttpServletResponse response) {
		try{
			List<Map<String, Object>> dataModelList = dataModelManageMapper.selectDataModelListExcel();

			if(dataModelList.isEmpty()){
				throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
			}

			String[] headerKey = {"srvcDataMdlId", "srvcId", "dataMdlNm", "cntanrNm", "bscMdlYn", "userYn", "srvcNm", "dataMdlFldId", "dataFld", "dataFldNm", "dataFrmtSeCd"};

			XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/device_list_template.xlsx"), headerKey, dataModelList);
			ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "데이터_목록");

		}catch (Exception e) {
			log.error("[Device List Excel Download Exception Occur] ", e);
			throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
		}

	}

	/**
	 * 데이터 모델, 데이터 모델 필드 리스트 추가/수정
	 * @param dataModelManageVO
	 * @throws SQLException
	 */
	@Override
	public void processDataModelAndFieldList(DataModelManageVO dataModelManageVO) throws SQLException {
		dataModelManageMapper.processDataModelAndFieldList(dataModelManageVO);
	}

	/**
	 * 데이터 모델 리스트 삭제
	 * @param DataModelManageVO
	 * @throws Exception
	 */
	@Override
	public void deleteDataModelListById(DataModelManageVO DataModelManageVO) throws Exception {
		dataModelManageMapper.deleteDataModelListById(DataModelManageVO.getDelDataMdlIdList());
		if(DataModelManageVO.getDelDataMdlIdList() != null && DataModelManageVO.getDelDataMdlIdList().size() > 0) {
			dataModelManageMapper.deleteDataModelFieldListById(DataModelManageVO.getDelDataMdlIdList());
		}
	}

	/**
	 * 데이터 모델 필드 리스트 추가/수정/삭제
	 * @param dataModelManageVO
	 * @throws Exception
	 */
	@Override
	public void processDataModelFldAjax(DataModelManageVO dataModelManageVO) throws Exception {
		if(dataModelManageVO.getModelFieldVOList() != null && dataModelManageVO.getModelFieldVOList().size() > 0){
			dataModelManageMapper.processDataModelFldAjax(dataModelManageVO.getModelFieldVOList());
		}
		if(dataModelManageVO.getDelDataFldIdList() != null && dataModelManageVO.getDelDataFldIdList().size() > 0) {
			dataModelManageMapper.deleteDataModelFieldListById(dataModelManageVO.getDelDataFldIdList());
		}
	}
}
