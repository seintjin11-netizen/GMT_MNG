/*
 * Project Name : 새만금 분양정보시스템
 * File Name      : CmFileMapper.java
 * Created on 2024. 07. 30.
 *
 */
package com.gcp.iot.web.cc.fm.mapper;

import java.util.List;
import java.util.Map;

import com.gcp.iot.web.cc.fm.vo.DetailFileVO;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

/**
 * [시스템관리]첨부파일 관리 매퍼 인터페이스<br>
 * <br>
 * <li>@author SDH</li>
 * <li>@date 2023. 3. 14.</li>
 */
@Mapper("cmFileMapper")
public interface CmFileMapper {

	/**
	 * 게시판 첨부파일 정보 조회
	 * @param fileVO
	 * @return DetailFileVO
	 * @throws Exception
	 */
	public DetailFileVO selectFileInfo(DetailFileVO fileVO);

	/**
	 * 파일 그룹 내 리스트 조회
	 *
	 * @param fileVO
	 * @return List&lt;DetailFileVO&gt;
	 */
	public List<DetailFileVO> selectFileInfoList(DetailFileVO fileVO);

	/**
	 * 게시판 첨부파일 정보 등록
	 * @param DetailFileVO fileVO
	 * @return int
	 * @throws Exception
	 */
	public int insertFileUpload(DetailFileVO fileVO);

	/**
	 * 게시판 첨부파일 정보상세 등록
	 * @param DetailFileVO fileVO
	 * @return int
	 * @throws Exception
	 */
	public int insertFileUploadDetail(DetailFileVO fileVO);

	/**
	 * 게시판 첨부파일 정보 삭제
	 * @param DetailVO fileVO
	 * @return int
	 * @throws Exception
	 */
	public int deleteFile(DetailFileVO fileVO);

	/**
	 * 게시판 첨부파일 정보상세 삭제
	 * @param DetailVO fileVO
	 * @return int
	 * @throws Exception
	 */
	public int deleteDetailFile(DetailFileVO fileVO);

	/**
	 * 첨부파일 정보 수정
	 * @param Map<String, String> file
	 * @return Integer
	 * @throws Exception
	 */
	public int updateFile(Map<String, String> file) throws Exception;
}
