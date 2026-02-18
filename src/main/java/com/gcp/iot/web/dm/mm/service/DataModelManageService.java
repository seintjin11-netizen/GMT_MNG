/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DataModelManageService
 * Author       : 윤재영
 * Created on   : 2025-03-07
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.mm.service;

import java.util.List;

import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * [데이터모델관리] 데이터 모델 관리 서비스 인터페이스 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-03-07</li>
 */
public interface DataModelManageService {

	/**
	 * 기기 아이디로 기기 데이터 모델 테이블과 매핑된 데이터 모델 목록을 조회한다.
	 * @param searchVO
	 * @return List<DataModelManageVO>
	 */
	List<DataModelManageVO> selectDvcDataModelList(DataModelManageVO searchVO) throws Exception;

	/**
	 * 데이터 모델 목록 조회
	 * @param searchVO
	 * @return
	 * @throws Exception
	 */
	List<DataModelManageVO> selectDataModelList(DataModelManageVO searchVO) throws Exception;



	/**
	 * 기기 목록을 엑셀로 변환하여 다운로드한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param request request
	 * @param response response
	 */
	void downloadDataModelListExcel(LoginVO loginVO, HttpServletRequest request, HttpServletResponse response);

	/**
	 * 데이터 모델, 데이터 모델 필드 리스트 추가/수정
	 * @param dataModelManageVO
	 * @throws Exception
	 */
	void processDataModelAndFieldList(DataModelManageVO dataModelManageVO) throws Exception;

	/**
	 * 데이터 모델 리스트 삭제
	 * @param dataModelManageVO
	 * @throws Exception
	 */
	void deleteDataModelListById(DataModelManageVO dataModelManageVO)throws Exception;

	/**
	 * 데이터 모델 필드 리스트 추가/수정/삭제
	 * @param dataModelManageVO
	 * @throws Exception
	 */
	void processDataModelFldAjax(DataModelManageVO dataModelManageVO) throws Exception;
}
