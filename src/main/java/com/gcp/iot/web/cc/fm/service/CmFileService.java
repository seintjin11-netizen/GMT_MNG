package com.gcp.iot.web.cc.fm.service;

import com.gcp.iot.web.cc.fm.vo.FileUploadResultVO;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.gcp.iot.web.cc.fm.vo.DetailFileVO;


/**
 * [시스템관리]첨부파일 관리 서비스 인터페이스
 * @author syoh
 * @since 2022.05.12
 * @version 1.0
 *
 * <pre>
 * == 개정이력(Modification Information)==
 * 수정일                 수정자          수정내용
 * -------      -------   ----------------------------
 * 2022.05.12   syoh           최초 작성
 *
 * COPYRIGHT 2023 GMT.. ALL RIGHT RESERVED.
 * </pre>
 */
public interface CmFileService {

	/**
	 * 첨부파일 정보 디테일 조회
	 * @param fileVO
	 * @return DetailFileVO
	 * @throws Exception
	 */
	DetailFileVO selectFileInfo(DetailFileVO fileVO);

	/**
	 * 첨부파일 정보 등록
	 * @param fileList,
	 * @param user
	 * @return HashMap
	 * @throws Exception
	 */
	HashMap<String, Object> insertFileUpload(List<DetailFileVO> fileList , String user) throws Exception;

	/**
	 * 첨부파일 정보 삭제
	 * @param fileVO
	 * @return Integer
	 * @throws Exception
	 */
	int deleteFile(DetailFileVO fileVO) throws Exception;

	/**
	 * 첨부파일 정보 디테일 삭제
	 * @param fileVO
	 * @return Integer
	 * @throws Exception
	 */
	int deleteDetailFile(DetailFileVO fileVO) throws Exception;

	/**
	 * File 그룹 저장
	 *
	 * @param request : multipartHttpServletRequest
	 * @param originFileId : 기존 fileId. 기존에 fileId가 없었다면 null로 전달할 것
	 * @param deleteFileList : 삭제할 file 목록. 삭제할 파일이 없다면 null로 전달할 것
	 * @return FileUploadResultVO
	 */
	FileUploadResultVO saveFileGroup(HttpServletRequest request, String originFileId, List<DetailFileVO> deleteFileList) throws Exception;

	/**
	 * 파일 다운로드
	 * @param fileVo
	 * @param response
	 * @return
	 * @throw Exception
	 * */
	void fileDownload(DetailFileVO fileVo,HttpServletResponse response) throws Exception;
}
