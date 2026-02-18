/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : QAController.java
 * Author       : 정수지
 * Created on 2025. 03. 10.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.bbs.web;

import java.util.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.fm.vo.DetailFileVO;
import com.gcp.iot.web.dm.cm.web.DataCollectionManageController;
import com.gcp.iot.web.ss.cm.service.CmmnCodeService;
import com.gcp.iot.web.ss.cm.vo.CmmnCodeVO;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.gcp.iot.web.cc.Constants;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.ss.bbs.service.BbsService;
import com.gcp.iot.web.ss.bbs.vo.BbsVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;

/**
 * [시스템 관리]Q&A관리 컨트롤러 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 03. 10.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ss/qm")
public class QAController {

	private final BbsService bbsService;
	private final CmmnCodeService cmmnCodeService;
	private static final Logger LOGGER = LoggerFactory.getLogger(DataCollectionManageController.class);
	/**
	 * 모든 QnA 게시물 조회와 함께 관리페이지로 이동한다.
	 */
	@RequestMapping("/selectQuestionManageList.do")
	public ModelAndView selectQuestionManageListView(@LoginUser LoginVO loginVO) throws Exception {

		ModelAndView mv = new ModelAndView();

		// 기존 새만금은 해당 뷰 진입시 JS 에서 /selectCntQuestionListAjax.do 를 호출함.
		//        BbsVO bbsVO = new BbsVO();
		//        List<BbsVO> questionList = bbsService.selectBbsList(bbsVO);
		//        mv.addObject("questionList", questionList);
		mv.addObject("userAuthor", loginVO.getAuthorCode());
		mv.setViewName("/ss/qm/selectQuestionListView");

		return mv;
	}

	/**
	 *  QnA 게시물을 검색, 조회한다.
	 * @param loginVO
	 * @param bbsVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/selectCntQuestionListAjax.do", method = RequestMethod.POST)
	public ModelAndView selectCntQuestionListAjax(@LoginUser LoginVO loginVO,@ModelAttribute("searchVO") BbsVO bbsVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();
		// 페이징 처리 : S
		PaginationInfo paginationInfo = new PaginationInfo();

		paginationInfo.setCurrentPageNo(bbsVO.getPageIndex());
		paginationInfo.setRecordCountPerPage(bbsVO.getPageUnit());
		paginationInfo.setPageSize(bbsVO.getPageSize());

		bbsVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
		bbsVO.setLastIndex(paginationInfo.getLastRecordIndex());
		bbsVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());
		// 페이징 처리 : E
		// FIXME: 이렇게 해도 괜찮은지 / 동적으로 받을 방법 없는지
		bbsVO.setBbsSe("SMQA");
		bbsVO.setBbsDtlSe("BBS_QA_DTL_SE");
		List<BbsVO> reultList = bbsService.selectBbsList(bbsVO);
		int totCnt = bbsService.selectBbsCnt(bbsVO);
		paginationInfo.setTotalRecordCount(totCnt);

		mv.addObject("resultList", reultList);
		mv.addObject("userAuthor", loginVO.getAuthorCode());
		mv.addObject("resultCnt", totCnt);
		mv.addObject("paginationInfo", paginationInfo);
		//mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * Q&A 상세를 조회한다.
	 * @param loginVO
	 * @param bbsInnb
	 * @param bbsVO
	 * @return
	 * @throws Exception
	 */
	// XXX: BbsVO는 활용하지 않고 ServletRequest 에서 파싱해서 사용중
	@RequestMapping(path = "/selectQuestionDetail.do", method = RequestMethod.POST)
	public ModelAndView selectQuestionDetailView(@LoginUser LoginVO loginVO, @RequestParam("bbsInnb") String bbsInnb, @ModelAttribute("searchVO") BbsVO bbsVO) throws Exception {

		ModelAndView mv = new ModelAndView();
		bbsVO.setBbsInnb(bbsInnb);
		bbsVO.setBbsSe("SMQM");
		bbsVO.setBbsDtlSe("BBS_QA_DTL_SE");
		Map<String, Object> result = bbsService.selectBbs(bbsVO);
		List<DetailFileVO>  fileList = bbsService.selectFileInfoList(bbsVO);
		mv.addObject("result", result);
		mv.addObject("fileList", fileList);
		mv.addObject("loginUser",loginVO);

		mv.setViewName("/ss/qm/selectQuestionView");

		return mv;
	}

	/**
	 * Q&A 답변 조회한다.
	 * @param bbsVO
	 * @param loginVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(path = "/processAnsView.do", method = RequestMethod.POST)
	public ModelAndView processAnsView(@ModelAttribute("searchVO") BbsVO bbsVO,@LoginUser LoginVO loginVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();
		Map<String, Object> result = bbsService.selectBbs(bbsVO);
		List<DetailFileVO> fileList = bbsService.selectFileInfoList(bbsVO);

		mv.addObject("result", result);
		mv.addObject("fileList", fileList);
		mv.setViewName("/ss/qm/processAnsView");

		return mv;

	}

	/**
	 * Q&A 등록 폼으로 이동한다.
	 * @param bbsVO
	 * @param loginVO
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(path = "/processBbsView.do", method = RequestMethod.POST)
	public ModelAndView processBbsView(@ModelAttribute("searchVO") BbsVO bbsVO,@LoginUser LoginVO loginVO) throws Exception {
		ModelAndView mv = new ModelAndView();
		Map<String, Object> result = new HashMap<>();
		List<DetailFileVO> fileList = new ArrayList<>();

		if (bbsVO == null || bbsVO.getBbsInnb() == null) {
			result.put("bbsVO", new BbsVO());
		} else {
			result = bbsService.selectBbs(bbsVO);
			fileList = bbsService.selectFileInfoList(bbsVO);
		}

		if (result == null) {
			result = new HashMap<>();
		}
		if (fileList == null) {
			fileList = new ArrayList<>();
		}
		CmmnCodeVO cmmnCodeVO = new CmmnCodeVO();
		cmmnCodeVO.setGroupCd("BBS_QA_DTL_SE");

		mv.addObject("result", result);
		mv.addObject("fileList", fileList);
		mv.addObject("loginVO", loginVO);
		mv.addObject("bbsDtlSeList", cmmnCodeService.selectCmmnCodeComboList(cmmnCodeVO));
		mv.addObject("now", new Date());
		mv.setViewName("/ss/qm/processQuestionView");

		return mv;
	}

	/**
	 * QnA 수정한다.
 	 * @param bbsVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/updateQuestionDetailManageForm.do", method = RequestMethod.POST, produces = "application/json; charset=UTF-8")
	@ResponseBody
	public ModelAndView updateQuestionDetailManageForm(@RequestBody BbsVO bbsVO, HttpServletRequest request) throws Exception {

		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		// 로그인 사용자 정보
		/*SecurityContext securityContext = SecurityContextHolder.getContext();
		Authentication authentication = securityContext.getAuthentication();
		String user = "";

		if (authentication != null) {
			LoginVO loginVO = (LoginVO)authentication.getDetails();
			user = loginVO.getUserId();
			bbsVO.setMdfcnId(user);
		}*/

		HashMap<String, Object> result = bbsService.updateBbsWithoutFile(bbsVO);

		if (result.get("code") != Constants.SUCCESS_CODE) {
			throw new EyesBoxException(ErrorCode.DATABASE_ERROR);
		}

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "답변이 등록되었습니다.");
		return mv;
	}

	/**
	 * QnA 에 질문을 등록한다.
	 */
	@RequestMapping(value = "/insertQuestionManageForm.do", method = RequestMethod.POST, produces = "application/json; charset=UTF-8")
	@ResponseBody
	public ModelAndView insertQuestionManageForm(@LoginUser LoginVO loginVO, @ModelAttribute BbsVO bbsVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		// 로그인 사용자 정보
		/*SecurityContext securityContext = SecurityContextHolder.getContext();
		Authentication authentication = securityContext.getAuthentication();
		String user = "";*/

		/*if (authentication != null) {
			LoginVO loginVO = (LoginVO) authentication.getDetails();
			user = loginVO.getUserId();
			bbsVO.setRegId(user);
			bbsVO.setMdfcnId(user);
		}*/

		// FIXME: 위와 동일
		bbsVO.setBbsSe("SMQA");
		// 파일 저장 로직

		// 데이터 저장 로직
		HashMap<String, Object> result = bbsService.insertBbs(bbsVO, request);
//		if (result.get("code") != Constants.SUCCESS_CODE) {
//			throw new EyesBoxException(ErrorCode.DATABASE_ERROR);
//		}

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "질문이 등록되었습니다.");
		return mv;
	}

	/**
	 * qa 질문 수정
	 * @param loginVO
	 * @param bbsVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/updateQuestionManageForm.do", method = RequestMethod.POST, produces = "application/json; charset=UTF-8")
	@ResponseBody
	public ModelAndView updateQuestionManageForm(@LoginUser LoginVO loginVO, @ModelAttribute BbsVO bbsVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		// FIXME: 위와 동일
		bbsVO.setBbsSe("SMQA");
		// 데이터 저장 로직
		HashMap<String, Object> result = bbsService.updateBbsWithFile(bbsVO, request);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "질문이 등록되었습니다.");
		return mv;
	}

	/**
	 * Q&A 를 삭제한다.
	 * @param loginVO
	 * @param bbsVO
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/deleteQuestionManageForm.do" , method = RequestMethod.POST)
	public ModelAndView deleteQuestionManageForm(@LoginUser LoginVO loginVO,@RequestBody BbsVO bbsVO) throws Exception {

		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		bbsVO.setMdfcnId(loginVO.getUserId());

		bbsService.deleteBbs(bbsVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "삭제되었습니다.");
		return mv;
	}

	/**
	 * Q&A 답변을 삭제한다.
	 * @param loginVO
	 * @param bbsVO
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value ="/deletebbsAns.do", method = RequestMethod.POST)
	public ModelAndView deletebbsAns(@LoginUser LoginVO loginVO,@RequestBody BbsVO bbsVO) throws Exception {

		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		bbsVO.setMdfcnId(loginVO.getUserId());
		bbsService.deletebbsAns(bbsVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "답변이 삭제되었습니다.");
		return mv;
	}

	/**
	 * Q&A 답변을 수정한다.
	 * @param bbsVO
	 * @return
	 */
	@RequestMapping(value = "/updateAns.do" , method = RequestMethod.POST)
	public ModelAndView updateAns(@RequestBody BbsVO bbsVO){
		ModelAndView mv = new ModelAndView();
		try {
			bbsService.updateAns(bbsVO);
			mv.addObject("status", "SUCCESS");
			mv.addObject("message", "답변이 등록되었습니다.");
		} catch (Exception e) {
			mv.addObject("status", "FAIL");
			mv.addObject("message", "답변 등록에 실패하였습니다.");
		}
		mv.setViewName("jsonView");
		return mv;
	}

	/**
	 * 게시글 다중 삭제
	 * @param deletebbsArr
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/deleteBbsInnbListAjax.do")
	public ModelAndView deleteBbsInnbListAjax(@RequestBody String deletebbsArr) throws Exception {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		JSONParser jp = new JSONParser();

		JSONArray ja = (JSONArray) jp.parse(deletebbsArr);
		List<Map<String, Object>> deletebbsList = getListMapFromJsonArray(ja);
		int result = bbsService.deleteBbsList(deletebbsList);
		if (result > 0) {
			mv.addObject("status", "SUCCESS");
		} else {
			mv.addObject("status", "FAIL");
			mv.addObject("message", ErrorCode.DELETE_SERVICE_FAIL.getMessage());
		}
		return mv;
	}

	/**
	 * Q&A 엑셀 다운로드
	 * @param loginVO
	 * @param bbsVO
	 * @param request
	 * @param response
	 * @throws Exception
	 */
	@RequestMapping(value = "/downloadQuestionExcelAjax.do")
	public void downloadQuestionExcelAjax(@LoginUser LoginVO loginVO, BbsVO bbsVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			bbsVO.setBbsSe("SMQA");
			bbsVO.setBbsDtlSe("BBS_QA_DTL_SE");
			bbsService.downloadBbsExcel(loginVO, bbsVO, request, response);
		} catch (Exception e) {
			LOGGER.error("Q&A목록 엑셀 다운로드 처리 중 오류 발생: ", e);
			response.setStatus((int) ErrorCode.EXCEL_DOWNLOAD_FAIL.getCode());
			response.getWriter().write(ErrorCode.EXCEL_DOWNLOAD_FAIL.getMessage());
		}
	}
	/**
	 * JSONObject를 Map<String, String>으로 변환
	 *
	 * @param jsonObject
	 * @return Map<String, Object>
	 */
	@SuppressWarnings("unchecked")
	public Map<String, Object> getMapFromJsonObject(JSONObject jsonObject) throws Exception {
		Map<String, Object> map = null;
		map = new ObjectMapper().readValue(jsonObject.toJSONString(), Map.class);

		return map;
	}
	/**
	 * JSONArray를 List<Map<String, Object>>으로 변환
	 *
	 * @param jsonArray
	 * @return List<Map<String, Object>>
	 */
	public List<Map<String, Object>> getListMapFromJsonArray(JSONArray jsonArray) throws Exception {
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();

		if (jsonArray != null) {
			int jsonSize = jsonArray.size();

			for (int i = 0; i < jsonSize; i++) {
				Map<String, Object> map = getMapFromJsonObject((JSONObject)jsonArray.get(i));
				list.add(map);
			}
		}

		return list;
	}
}
