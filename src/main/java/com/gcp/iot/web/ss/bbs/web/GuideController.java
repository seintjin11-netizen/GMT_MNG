/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : GuideController.java
 * Author       : 정수지
 * Created on 2025. 03. 17.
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
 * [시스템 관리]관리자 메뉴얼 컨트롤러 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 03. 17.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ss/gm")
public class GuideController {

	private final BbsService bbsService;
	private final CmmnCodeService cmmnCodeService;
	private static final Logger LOGGER = LoggerFactory.getLogger(DataCollectionManageController.class);

	/**
	 * 관리자 메뉴얼 관리페이지로 이동한다.
	 * @param loginVO
	 * @return
	 * @throws Exception
	 */
	@GetMapping("/selectGuideManageList.do")
	public ModelAndView selectGuideManageListView(@LoginUser LoginVO loginVO) throws Exception {

		ModelAndView mv = new ModelAndView();

		// 기존 새만금은 해당 뷰 진입시 JS 에서 /selectCntNoticeListAjax.do 를 호출함.
		//        BbsVO bbsVO = new BbsVO();
		//        List<BbsVO> questionList = bbsService.selectBbsList(bbsVO);
		//        mv.addObject("questionList", questionList);
		CmmnCodeVO cmmnCodeVO = new CmmnCodeVO();
		cmmnCodeVO.setGroupCd("BBS_QA_DTL_SE");
		mv.addObject("bbsDtlSeList", cmmnCodeService.selectCmmnCodeComboList(cmmnCodeVO));
		mv.addObject("userAuthor", loginVO.getAuthorCode());
		mv.setViewName("/ss/gm/selectGuideListView");

		return mv;
	}

	/**
	 * 관리자 메뉴얼을 검색, 조회한다.
	 * @param loginVO
	 * @param bbsVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/selectCntGuideListAjax.do")
	public ModelAndView selectCntGuideListAjax(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") BbsVO bbsVO, HttpServletRequest request) throws Exception {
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
		bbsVO.setBbsSe("SMGM");
		bbsVO.setBbsDtlSe("BBS_GM_DTL_SE");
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
	 * 관리자 메뉴얼 등록/수정 페이지로 이동한다.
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
		cmmnCodeVO.setGroupCd("BBS_GM_DTL_SE");

		mv.addObject("result", result);
		mv.addObject("fileList", fileList);
		mv.addObject("loginVO", loginVO);
		mv.addObject("bbsDtlSeList", cmmnCodeService.selectCmmnCodeComboList(cmmnCodeVO));
		mv.addObject("now", new Date());
		mv.setViewName("/ss/gm/processGuideView"); // 경로 확인 필요

		return mv;
	}

	/**
	 * 관리자 메뉴얼을 상세를 조회한다.
	 * @param loginVO
	 * @param bbsInnb
	 * @param bbsVO
	 * @return
	 * @throws Exception
	 */
	// XXX: BbsVO는 활용하지 않고 ServletRequest 에서 파싱해서 사용중
	@RequestMapping(value = "/selectGuideDetail.do", method = RequestMethod.POST)
	public ModelAndView selectGuideDetailView(@LoginUser LoginVO loginVO, @RequestParam("bbsInnb") String bbsInnb, @ModelAttribute("searchVO") BbsVO bbsVO) throws Exception {

		ModelAndView mv = new ModelAndView();
		bbsVO.setBbsInnb(bbsInnb);

		//        BbsVO 로 통합됨에 따라 request 에서 BbsSe 를 추가로 파싱
		//        bbsVO.setBbsSe(request.getParameter("category"));
		bbsVO.setBbsSe("SMGM");
		bbsVO.setBbsDtlSe("BBS_GM_DTL_SE");
		Map<String, Object> result = bbsService.selectBbs(bbsVO);
		List<DetailFileVO>  fileList = bbsService.selectFileInfoList(bbsVO);
		mv.addObject("result", result);
		mv.addObject("fileList", fileList);
		mv.addObject("loginUser",loginVO);

		mv.setViewName("/ss/gm/selectGuideView");

		return mv;
	}

	/**
	 * 관리자 메뉴얼을 수정한다.
	 * @param loginVO
	 * @param bbsVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/updateGuideManageForm.do", method = RequestMethod.POST, produces = "application/json; charset=UTF-8")
	@ResponseBody
	public ModelAndView updateGuideManageForm(@LoginUser LoginVO loginVO, @ModelAttribute BbsVO bbsVO, HttpServletRequest request) throws Exception {

		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");
		bbsVO.setBbsSe("SMQA");
		// 로그인 사용자 정보
		HashMap<String, Object> result = bbsService.updateBbsWithFile(bbsVO, request);

		if (result.get("code") != Constants.SUCCESS_CODE) {
			throw new EyesBoxException(ErrorCode.DATABASE_ERROR);
		}

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "관리자 메뉴얼이 수정되었습니다.");
		return mv;
	}

	/**
	 * 관리자 메뉴얼을 등록한다.
	 * @param bbsVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/insertGuideManageForm.do", method = RequestMethod.POST, produces = "application/json; charset=UTF-8")
	@ResponseBody
	public ModelAndView insertGuideManageForm(@ModelAttribute("guideManageVO") BbsVO bbsVO, HttpServletRequest request) throws Exception {

		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		// 로그인 사용자 정보
		/*SecurityContext securityContext = SecurityContextHolder.getContext();
		Authentication authentication = securityContext.getAuthentication();
		String user = "";

		if (authentication != null) {
			LoginVO loginVO = (LoginVO)authentication.getDetails();
			user = loginVO.getUserId();
			bbsVO.setRegId(user);
			bbsVO.setMdfcnId(user);
		}*/

		// FIXME: 위와 동일
		bbsVO.setBbsSe("SMGM");

		//// 여기부터추가
		HashMap<String, Object> result = bbsService.insertBbs(bbsVO, request);

		/*if (result.get("code") != Constants.SUCCESS_CODE) {
			throw new EyesBoxException(ErrorCode.DATABASE_ERROR);
		}*/

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "관리자 메뉴얼이 등록되었습니다.");
		return mv;
	}

	/**
	 * 관리자 메뉴얼을 삭제한다.
	 * @param loginVO
	 * @param bbsVO
	 * @return
	 * @throws Exception
	 */
	@RequestMapping("/deleteGuideManageForm.do")
	public ModelAndView deleteGuideManageForm(@LoginUser LoginVO loginVO,@RequestBody BbsVO bbsVO) throws Exception {

		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		bbsVO.setMdfcnId(loginVO.getUserId());


		bbsService.deleteBbs(bbsVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "삭제되었습니다.");
		return mv;
	}

	/**
	 * 관리자 메뉴얼 다중삭제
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
	 * 괄리자 메뉴얼 엑셀 다운로드
	 * @param loginVO
	 * @param bbsVO
	 * @param request
	 * @param response
	 * @throws Exception
	 */
	@RequestMapping(value = "/downloadGuideManageExcelAjax.do")
	public void downloadGuideManageExcelAjax(@LoginUser LoginVO loginVO, BbsVO bbsVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			bbsVO.setBbsSe("SMGM");
			bbsVO.setBbsDtlSe("BBS_GM_DTL_SE");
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
