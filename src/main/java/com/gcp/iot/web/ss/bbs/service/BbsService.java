/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : BbsService.java
 * Author       : 정수지
 * Created on 2025. 03. 10.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */

package com.gcp.iot.web.ss.bbs.service;

import com.gcp.iot.web.ss.bbs.vo.BbsVO;
import com.gcp.iot.web.cc.fm.vo.DetailFileVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


/**
 * Q&A게시판 관리 인터페이스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 3. 10.</li>
 */
public interface BbsService {

	/**
	 * 게시판 목록을 조회한다.
	 * @param bbsVO
	 * @return
	 */
	List<BbsVO> selectBbsList(BbsVO bbsVO) throws Exception;

	/**
	 * 대쉬보드를 위한 게시판 목록을 조회한다.
	 * @param bbsVO
	 * @return
	 */
	List<BbsVO> selectNoticeDashboardList(BbsVO bbsVO)throws Exception;
	/**
	 * 게시판을 등록한다.
	 * @param bbsVO
	 * @return
	 */
	HashMap<String, Object> insertBbs(BbsVO bbsVO) throws Exception;


	/**
	 * 게시판을 첨부파일조회.
	 * @param bbsVO
	 * @return
	 */
	List<DetailFileVO> selectFileInfoList(BbsVO bbsVO) throws Exception;

	/**
	 * 게시판 파일등록
	 */
	HashMap<String, Object> insertBbs(BbsVO bbsVO, HttpServletRequest request) throws Exception;


	/**
	 * 게시판 파일업데이트후 수정저장
	 */
	HashMap<String, Object> updateBbsWithFile(BbsVO bbsVO, HttpServletRequest request) throws Exception;

	/**
	 * 공지사항의 갯수.
	 * @param bbsVO
	 */

	int selectBbsCnt(BbsVO bbsVO) throws Exception;

	/**
	 * 게시판 상세를 조회한다.
	 * @param bbsVO
	 * @return
	 */
	Map<String, Object> selectBbs(BbsVO bbsVO) throws Exception;

	/**
	 * 클라이언트 메인페이지  게시판 조회한다.
	 * @param bbsVO
	 * @return
	 */
	BbsVO selectClientBbs(BbsVO bbsVO) throws Exception;


	/**
	 * 게시판,파일을 수정한다.
	 * @param bbsVO
	 */
	HashMap<String, Object> updateBbsWithoutFile(BbsVO bbsVO) throws Exception;

	void updateBbs(BbsVO bbsVO) throws Exception;

	/**
	 * 게시판 답글 update
	 * @param bbsVO
	 */
	void updateAns(BbsVO bbsVO) throws Exception;
	/**
	 * 게시판을 삭제한다.
	 * @param bbsVO
	 */
	void deleteBbs(BbsVO bbsVO) throws Exception;

	/**
	 * 게시판 답글 삭제한다.
	 * @param bbsVO
	 * @throws Exception
	 */
	void deletebbsAns(BbsVO bbsVO) throws Exception;

	/**
	 * 게시판 다중 삭제한다.
	 * @param deleteBbsMapList
	 * @return
	 * @throws SQLException
	 */
	int deleteBbsList(List<Map<String, Object>> deleteBbsMapList) throws SQLException;

	/**
	 * 게시판 엑셀 다운로드
	 * @param loginVO
	 * @param bbsVO
	 * @param request
	 * @param response
	 * @throws Exception
	 */
	void downloadBbsExcel(LoginVO loginVO, BbsVO bbsVO, HttpServletRequest request, HttpServletResponse response) throws Exception;
}
