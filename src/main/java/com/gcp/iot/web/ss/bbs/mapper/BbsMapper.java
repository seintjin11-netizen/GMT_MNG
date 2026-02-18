/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : BbsMapper.java
 * Author       : 정수지
 * Created on 2025. 03. 10.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.bbs.mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.gcp.iot.web.ss.bbs.vo.BbsVO;
import com.gcp.iot.web.cc.fm.vo.DetailFileVO;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

/**
 * Q&A게시판 매퍼 인터페이스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 3. 10.</li>
 */
@Mapper("bbsMapper")
public interface BbsMapper {

	/**
	 * 게시판 목록을 조회한다.
	 * @param bbsVO
	 * @return
	 */
	List<BbsVO> selectBbsList(BbsVO bbsVO);

	/**
	 * 대쉬보드를 위한 게사판 목록 조회
	 * @param bbsVO
	 * @return
	 */
	List<BbsVO> selectNoticeDashboardList(BbsVO bbsVO);
	/**
	 * 게시판 파일목록 조회한다.
	 * @param bbsVO
	 * @return
	 */
	List<DetailFileVO> selectFileInfoList (BbsVO bbsVO);

	/**
	 * 게시판을 등록한다.
	 * @param bbsVO
	 */
	void insertBbs(BbsVO bbsVO);


	/**
	 * 게시글 수를 조회한다.
	 * @param bbsVO
	 * @return
	 */
	 int selectBbsCnt(BbsVO bbsVO);

	/**
	 * 게시판 상세를 조회한다.
	 * @param bbsVO
	 * @return
	 */
	Map<String, Object> selectBbs(BbsVO bbsVO);


	BbsVO selectClientBbs(BbsVO bbsVO);

	/**
	 * 게시판을 수정한다.
	 * @param bbsVO
	 */
	void updateBbs(BbsVO bbsVO);

	/**
	 * 게시판을 삭제한다.
	 * @param bbsVO
	 */
	void deleteBbs(BbsVO bbsVO);

	/**
	 * 게시판을 수정한다.
	 * @param bbsVO
	 */
	void updateAns(BbsVO bbsVO);

	/**
	 * 게시판 답글을 삭제한다.
	 * @param bbsVO
	 */
	void deletebbsAns(BbsVO bbsVO);

	/**
	 * 게시판 다중 삭제
	 * @param deleteBbsMapList
	 * @return
	 */
	int deleteBbsList(List<Map<String, Object>> deleteBbsMapList);

	/**
	 * 게시판 엑셀 다운로드
	 * @param bbsVO
	 * @return
	 * @throws SQLException
	 */
	List<Map<String, Object>> selectBbsListExcel(BbsVO bbsVO) throws SQLException;
}
