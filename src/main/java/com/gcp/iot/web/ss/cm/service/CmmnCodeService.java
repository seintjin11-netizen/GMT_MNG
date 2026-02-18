/*
 * Project Name : 선박 전자증서발급시스템
 * File Name      : CmmnCodeServiceImpl.java
 * Author          : SDH
 * Created on 2023. 3. 13.
 *
 * COPYRIGHT 2023 GMT. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.cm.service;

import com.gcp.iot.web.ss.cm.vo.CmmnCodeVO;
import com.gcp.iot.web.ss.cm.vo.CmmnGrpCodeVO;

import java.util.List;
import java.util.Map;


/**
 * 공통코드 관리 서비스 인터페이스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 2. 07.</li>
 */
public interface CmmnCodeService {


	/**
	 * 공통코드 콤보박스 목록 조회
	 * @param cmmnCodeVO
	 * @return List<CmmnCodeVO>
	 * @throws Exception
	 */
	List<CmmnCodeVO> selectCmmnCodeComboList(CmmnCodeVO cmmnCodeVO) throws Exception;

	/**
	 * 그룹코드 단일 죄회
	 * @param groupCd
	 * @return CmmnGrpCodeVO
	 * @throws Exception
	 */
	CmmnGrpCodeVO selectGroupCodeOne (String groupCd) throws Exception;

	/**
	 * 공통코드 단일 조회
	 * @param map cmmnId
	 * @return Map
	 * @throws Exception
	 */
	Map<String, Object> selectCmmnCodeOne(Map<String, Object> map) throws Exception;
	/**
	 * 공통코드 그룹코드 목록 조회
	 * @param  cmmnGrpCodeVO cmmnGrpCodeVO
	 * @return List<CmmnGrpCodeVO>
	 * @throws Exception
	 */
	List<CmmnGrpCodeVO> selectCmmnGrpCodeList(CmmnGrpCodeVO cmmnGrpCodeVO) throws Exception;


	/**
	 * 공통코드 목록 조회
	 * @param groupCd groupCd
	 * @return List<CmmnCodeVO>
	 * @throws Exception
	 */
	List<CmmnCodeVO> selectCmmnCodeList(String groupCd) throws Exception;

	/**
	 * 공통코드 그룹코드 존재여부 조회
	 * @param cmmnGrpCodeVO cmmnGrpCodeVO
	 * @return Integer
	 * @throws Exception
	 */
	int selectExistCmmnGrpCode(CmmnGrpCodeVO cmmnGrpCodeVO) throws Exception;

	/**
	 * 공통코드 그룹 정보 등록
	 * @param cmmnGrpCodeVO cmmnGrpCodeVO
	 * @return Integer
	 * @throws Exception
	 */
	int createCmmnGrpCode(CmmnGrpCodeVO cmmnGrpCodeVO) throws Exception;

	/**
	 * 공통코드 그룹 정보 수정
	 * @param cmmnGrpCodeVO cmmnGrpCodeVO
	 * @return Integer
	 * @throws Exception
	 */
	int updateCmmnGrpCode(CmmnGrpCodeVO cmmnGrpCodeVO) throws Exception;

	/**
	 * 공통코드 그룹 정보 삭제
	 * @param map
	 * @return Integer
	 * @throws Exception
	 */
	int deleteCmmnGrpCode(Map<String, Object> map) throws Exception;

	/**
	 * 공통코드 존재여부 조회
	 * @param cmmnCodeVO cmmnGrpCodeVO
	 * @return Integer
	 * @throws Exception
	 */
	int selectExistCmmnCode(CmmnCodeVO cmmnCodeVO) throws Exception;

	/**
	 * 공통코드 정보 등록
	 * @param cmmnCodeVO cmmnCodeVO
	 * @return Integer
	 * @throws Exception
	 */
	int createCmmnCode(CmmnCodeVO cmmnCodeVO) throws Exception;

	/**
	 * 공통코드 정보 수정
	 * @param cmmnCodeVO cmmnCodeVO
	 * @return Integer
	 * @throws Exception
	 */
	int updateCmmnCode(CmmnCodeVO cmmnCodeVO) throws Exception;

	/**
	 * 공통코드 정보 삭제
	 * @param map
	 * @return Integer
	 * @throws Exception
	 */
	int deleteCmmnCode(Map<String, Object> map) throws Exception;
}
