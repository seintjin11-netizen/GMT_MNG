/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserManageController.java
 * Author       : 정수지
 * Created on 2025. 02. 10.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.um.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.config.ConfigSysLog;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.gcp.iot.web.ss.cm.service.CmmnCodeService;
import com.gcp.iot.web.ss.um.service.UserManageService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import com.gcp.iot.web.ss.um.vo.UserManageVO;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

/**
 * [시스템관리] 사용자 관리 컨트롤러 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 2. 10.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ss/um")
public class UserManageController {

	private static final Logger LOGGER = LoggerFactory.getLogger(UserManageController.class);

	/**
	 * UserManageService
	 */
	private final UserManageService userManageService;

	/**
	 * CmmnCodeService
	 */
	private final CmmnCodeService cmmnCodeService;

	private final ConfigSysLog configSysLog;

	/**
	 * ServiceManageService
	 */
	private final ServiceManageService serviceManageService;
	@Value("${user.init_password}")
	private String initPw;
	/**
	 * 사용자 관리 목록으로 이동한다.
	 * @return view
	 * @throws Exception
	 */
	@RequestMapping("/selectUserManageListView.do")
	public ModelAndView selectUserManageListView(@ModelAttribute("searchVO") UserManageVO userManageVO) throws Exception {

		ModelAndView mv = new ModelAndView();

		//-- 코드 설정 S
//		CmmnCodeVO cmmnCodeVO = new CmmnCodeVO();

		//mv.addObject("authorList", userManageService.selectAuthorCodeList());
		//-- 코드 설정 E
		mv.addObject("initPw", initPw);
		mv.addObject("authorList", userManageService.selectAuthorCodeList());
		mv.addObject("serviceList", serviceManageService.selectUserServiceList());
		mv.setViewName("/ss/um/selectUserManageListView");

		return mv;
	}

	/**
	 * 사용자 관리 목록 조회
	 * @param userManageVO, searchVO
	 * @return view
	 * @throws Exception
	 */
	@RequestMapping("/selectUserManageListAjax.do")
	public ModelAndView selectUserManageListAjax(@ModelAttribute("searchVO") UserManageVO userManageVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();
		// 페이징 처리 : S
        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(userManageVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(userManageVO.getPageUnit());
        paginationInfo.setPageSize(userManageVO.getPageSize());
        userManageVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        userManageVO.setLastIndex(paginationInfo.getLastRecordIndex());
        userManageVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());
        // 페이징 처리 : E
		List<UserManageVO> reultList = userManageService.selectUserManageList(userManageVO);
		int totCnt = (reultList.isEmpty() ? 0 : reultList.size());

        paginationInfo.setTotalRecordCount(totCnt);

        mv.addObject("resultList", reultList);
        mv.addObject("resultCnt", totCnt);
        mv.addObject("paginationInfo", paginationInfo);
        //mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));

        mv.setViewName("jsonView");
		return mv;
	}

	/**
	 * 사용자 관리 상세를 조회 한다.
	 * @return
	 */
	@RequestMapping(path = "/selectUserManageDetail.do", method=RequestMethod.POST)
	public ModelAndView selectUserManageDetail(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") UserManageVO userManageVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();

		mv.addObject("userManageVO", userManageService.selectUserManageDetail(userManageVO));
		mv.addObject("serviceList", serviceManageService.selectUserServiceList());
		mv.addObject("loginUser", loginVO.getUserId());
		mv.addObject("initPw", initPw);

		mv.setViewName("/ss/um/selectUserManageView");
		return mv;
	}
	/**
	 * 사용자 정보 수정
	 */
	@RequestMapping(path = "/ManageUpdateUserInfo.do", method=RequestMethod.POST)
	public ModelAndView ManageUpdateUserInfo(@LoginUser LoginVO loginVO, @RequestBody UserManageVO userManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		userManageService.ManageUpdateUserInfo(loginVO, userManageVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "정보가 수정되었습니다.");
		mv.setViewName("jsonView");
		return mv;
	}

	/**
	 * 사용자 관리를 등록한다.
	 * @return
	 */
	@PostMapping("/createUserManage.do")
	public ModelAndView createUserManage() throws Exception {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		// TODO: 관리자가 사용자 계정을 등록한다.

		mv.addObject("status", "SUCCESS");

		return mv;
	}

	/**
	 * 관리자 - 사용자 비밀번호 변경
	 * @param loginVO
	 * @param userManageVO
	 * @return
	 */
	@RequestMapping("/ManageUpdateUserPassword.do")
	public ModelAndView ManageUpdateUserPassword(@LoginUser LoginVO loginVO, @RequestBody @Valid UserManageVO userManageVO) {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");
		userManageService.ManageUpdateUserPassword(loginVO, userManageVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "비밀번호가 변경되었습니다.");
		return mv;
	}

	/**
	 * 사용자 비밀번호를 초기화 한다.
	 * @return
	 */
	@RequestMapping(value = "/updateUserPasswordInitl.do", method = RequestMethod.POST)
	public ModelAndView updateUserPasswordInitl(@LoginUser LoginVO loginVO, @RequestBody UserManageVO userManageVO, BindingResult bindingResult) throws Exception {
		userManageVO.setMdfcnId(loginVO.getUserId());
		ModelAndView mv = new ModelAndView();
		userManageService.updateUserPasswordInitl(userManageVO);
		mv.setViewName("jsonView");

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "비밀번호 초기화가 완료 되었습니다.");

		return mv;
	}

	/**
	 * 관리자 사용자 등록
	 * @param loginVO
	 * @param userManageVO
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(path = "/creatreUser.do", method=RequestMethod.POST)
	public ModelAndView creatreUser(@LoginUser LoginVO loginVO, @RequestBody UserManageVO userManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();
		userManageService.creatreUser(loginVO, userManageVO);

		mv.addObject("status", "SUCCESS");
		mv.addObject("message", "사용자 등록이 완료되었습니다.");
		mv.setViewName("jsonView");
		return mv;
	}

	//사용자 일괄 삭제
	@RequestMapping("/deleteUserAll.do")
	public ModelAndView deleteUserAll(@RequestBody String deletebbsArr) throws Exception {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("jsonView");

		JSONParser jp = new JSONParser();

		JSONArray ja = (JSONArray) jp.parse(deletebbsArr);
		List<Map<String, Object>> deleteUserList = getListMapFromJsonArray(ja);
		int result = userManageService.deleteUserAll(deleteUserList);
		if (result > 0) {
			mv.addObject("status", "SUCCESS");
		} else {
			mv.addObject("status", "FAIL");
			mv.addObject("message", ErrorCode.DELETE_SERVICE_FAIL.getMessage());
		}
		return mv;
	}

	/**
	 * 사용자관리 목록 엑셀 다운로드
	 * @param loginVO
	 * @param userManageVO
	 * @param request
	 * @param response
	 * @throws Exception
	 */
	@RequestMapping(value = "/downloadUserExcelAjax.do")
	public void downloadUserExcelAjax(@LoginUser LoginVO loginVO, UserManageVO userManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			userManageService.downloadUserExcel(loginVO, userManageVO, request, response);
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
