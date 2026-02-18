/*
 * Project Name : 선박 전자증서발급시스템
 * File Name      : CmmnCodeServiceImpl.java
 * Author          : SDH
 * Created on 2023. 3. 13.
 *
 * COPYRIGHT 2023 GMT. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.cm.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import com.gcp.iot.web.ss.cm.mapper.CmmnCodeMapper;
import com.gcp.iot.web.ss.cm.service.CmmnCodeService;
import com.gcp.iot.web.ss.cm.vo.CmmnCodeVO;
import com.gcp.iot.web.ss.cm.vo.CmmnGrpCodeVO;
import org.springframework.stereotype.Service;


/**
 * 공통코드관리 서비스 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 2. 07.</li>
 */
@Service
public class CmmnCodeServiceImpl implements CmmnCodeService {

	@Resource(name = "cmmnCodeMapper")
	CmmnCodeMapper cmmnCodeMapper;

	@Override
	public List<CmmnCodeVO> selectCmmnCodeComboList(CmmnCodeVO cmmnCodeVO) throws Exception {
		return cmmnCodeMapper.selectCmmnCodeComboList(cmmnCodeVO);
	}

	/**
	 * 공통코드 그룹코드 목록 조회
	 * @param cmmnGrpCodeVO cmmnGrpCodeVO
	 * @return List<CmmnGrpCodeVO>
	 * @throws Exception
	 */
	@Override
	public List<CmmnGrpCodeVO> selectCmmnGrpCodeList(CmmnGrpCodeVO cmmnGrpCodeVO) throws Exception {
		return cmmnCodeMapper.selectCmmnGrpCodeList(cmmnGrpCodeVO);
	}

	/**
	 * 그룹코드 단일 조회
	 * @param groupCd
	 * @return CmmnGrpCodeVO
	 * @throws Exception
	 */
	@Override
	public CmmnGrpCodeVO selectGroupCodeOne(String groupCd) throws Exception {
		return cmmnCodeMapper.selectGroupCodeOne(groupCd);
	}

	/**
	 * 공통코드 단일 조회
	 * @param map cmmnId
	 * @return Map
	 * @throws Exception
	 */
	@Override
	public Map<String, Object> selectCmmnCodeOne(Map<String, Object> map) throws Exception {
		return cmmnCodeMapper.selectCmmnCodeOne(map);
	}

	/**
	 * 공통코드 목록 조회
	 * @param groupCd groupCd
	 * @return List<CmmnCodeVO>
	 * @throws Exception
	 */
	@Override
	public List<CmmnCodeVO> selectCmmnCodeList(String groupCd) throws Exception {
		return cmmnCodeMapper.selectCmmnCodeList(groupCd);
	}

	/**
	 * 공통코드 그룹코드 존재여부 조회
	 * @param cmmnGrpCodeVO cmmnGrpCodeVO
	 * @return Integer
	 * @throws Exception
	 */
	@Override
	public int selectExistCmmnGrpCode(CmmnGrpCodeVO cmmnGrpCodeVO) throws Exception {
		return cmmnCodeMapper.selectExistCmmnGrpCode(cmmnGrpCodeVO);
	}

	/**
	 * 공통코드 그룹 정보 등록
	 * @param cmmnGrpCodeVO cmmnGrpCodeVO
	 * @return Integer
	 * @throws Exception
	 */
	@Override
	public int createCmmnGrpCode(CmmnGrpCodeVO cmmnGrpCodeVO) throws Exception {
		return cmmnCodeMapper.createCmmnGrpCode(cmmnGrpCodeVO);
	}

	/**
	 * 공통코드 그룹 정보 수정
	 * @param cmmnGrpCodeVO cmmnGrpCodeVO
	 * @return Integer
	 * @throws Exception
	 */
	@Override
	public int updateCmmnGrpCode(CmmnGrpCodeVO cmmnGrpCodeVO) throws Exception {
		return cmmnCodeMapper.updateCmmnGrpCode(cmmnGrpCodeVO);
	}

	/**
	 * 공통코드 그룹 정보 삭제
	 * @param map
	 * @return Integer
	 * @throws Exception
	 */
	@Override
	public int deleteCmmnGrpCode(Map<String, Object> map) throws Exception {

		/*List<String> cmmnCdList  = cmmnCodeMapper.selectCmmnCodeGroupList(map);
		if(cmmnCdList.size()>0){
			map.put("cmmnCdList",cmmnCdList);
			cmmnCodeMapper.deleteCmmnCode(map);
		}*/

		return cmmnCodeMapper.deleteCmmnGrpCode(map);
	}

	/**
	 * 공통코드 존재여부 조회
	 * @param cmmnCodeVO cmmnGrpCodeVO
	 * @return Integer
	 * @throws Exception
	 */
	@Override
	public int selectExistCmmnCode(CmmnCodeVO cmmnCodeVO) throws Exception {
		return cmmnCodeMapper.selectExistCmmnCode(cmmnCodeVO);
	}

	/**
	 * 공통코드 정보 등록
	 * @param cmmnCodeVO cmmnCodeVO
	 * @return Integer
	 * @throws Exception
	 */
	@Override
	public int createCmmnCode(CmmnCodeVO cmmnCodeVO) throws Exception {
		return cmmnCodeMapper.createCmmnCode(cmmnCodeVO);
	}

	/**
	 * 공통코드 정보 수정
	 * @param cmmnCodeVO cmmnCodeVO
	 * @return Integer
	 * @throws Exception
	 */
	@Override
	public int updateCmmnCode(CmmnCodeVO cmmnCodeVO) throws Exception {
		return cmmnCodeMapper.updateCmmnCode(cmmnCodeVO);
	}

	/**
	 * 공통코드 정보 삭제
	 * @param map
	 * @return Integer
	 * @throws Exception
	 */
	@Override
	public int deleteCmmnCode(Map<String, Object> map) throws Exception {
		return cmmnCodeMapper.deleteCmmnCode(map);
	}
}
