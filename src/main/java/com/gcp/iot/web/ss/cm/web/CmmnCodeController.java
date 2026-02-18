/*
 * Project Name : 새만금 분양정보시스템
 * File Name      : CmmnCodeController.java
 * Created on 2024. 07. 30.
 *
 */
package com.gcp.iot.web.ss.cm.web;

import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.gcp.iot.web.cc.EgovMessageSource;
import com.gcp.iot.web.ss.cm.service.CmmnCodeService;
import com.gcp.iot.web.ss.cm.vo.CmmnCodeVO;
import com.gcp.iot.web.ss.cm.vo.CmmnGrpCodeVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springmodules.validation.commons.DefaultBeanValidator;

/**
 * 공통코드 관리 컨트롤러 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 02. 07.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ss/cm")
public class CmmnCodeController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmmnCodeController.class);

	/**
	 * CmmnCodeService
	 */
	private final CmmnCodeService cmmnCodeService;

	/**
	 * DefaultBeanValidator
	 */
    private final DefaultBeanValidator beanValidator;

	/**
	 * EgovMessageSource
	 */
	private final EgovMessageSource egovMessageSource;



	/**
	 * 공통코드 관리 화면 이동,공통코드 그룹 목록 조회
	 *
	 * @param cmmnGrpCodeVO
	 * @return View
	 * @throws Exception
	 */
//	@GetMapping("/selectCmmnCodeManage.do")
	@RequestMapping("/selectCmmnCodeManage.do")
	public ModelAndView selectCmmnCodeManageView(@ModelAttribute("cmmnGrpCodeVO") CmmnGrpCodeVO cmmnGrpCodeVO) throws Exception {
		ModelAndView mv = new ModelAndView();
		String searchKeyword = cmmnGrpCodeVO.getSearchKeyword();
		String searchType = cmmnGrpCodeVO.getSearchType();

		mv.setViewName("/ss/cm/selectCommonCodeListView");
		List<CmmnGrpCodeVO> groupCdList = cmmnCodeService.selectCmmnGrpCodeList(cmmnGrpCodeVO);
		mv.addObject("groupCdList", groupCdList);
		mv.addObject("searchType", searchType);
		mv.addObject("searchKeyword", searchKeyword);
		return mv;
	}

	/**
	 * 그룹코드 단일 조회
	 * @param groupCd
	 * @return Map
	 * @throws Exception
	 */
	@PostMapping("/selectGroupCodeOne.do")
	@ResponseBody
	public Map<String, Object>  selectGroupCodeOne(@RequestParam("groupCd") String groupCd) throws Exception {
		Map<String, Object> resultMap = new HashMap<String, Object>();

		CmmnGrpCodeVO groupCdVo = cmmnCodeService.selectGroupCodeOne(groupCd);
		resultMap.put("result", "success");
		resultMap.put("groupCdVo", groupCdVo);
		return resultMap;
	}

	/**
	 * 공통코드 단일 조회
	 * @param map
	 * @return Map
	 * @throws Exception
	 */
	@PostMapping("/selectCmmnCodeOne.do")
	@ResponseBody
	public Map<String, Object>  selectCmmnCodeOne(@RequestBody Map<String, Object> map) throws Exception {
		if(map.get("flag").equals("c")){
			Object codeValue = map.remove("code");
			map.put("groupCd", codeValue);
		}else{
			Object codeValue = map.remove("code");
			map.put("comCd", codeValue);
		}
		Map<String, Object> resultMap = new HashMap<String, Object>();

		Map<String, Object> fd = cmmnCodeService.selectCmmnCodeOne(map);
		resultMap.put("result", "success");
		resultMap.put("cmmnCodeVO", fd);
		return resultMap;
	}

	/**
	 * 공통코드 목록 조회
	 * @param groupCd
	 * @return Map
	 * @throws Exception
	 */
	@RequestMapping(value="/selectCmmnCodeList.do", method=RequestMethod.POST)
	@ResponseBody
	public Map<String, Object> selectCmmnCodeList(@RequestParam String groupCd) throws Exception {

		Map<String, Object> resultMap = new HashMap<String, Object>();
		if (groupCd != null) {
			List<CmmnCodeVO> cmmnCodeList = cmmnCodeService.selectCmmnCodeList(groupCd);
			resultMap.put("cmmnCodeList", cmmnCodeList);
		}
		return resultMap;
	}

	/**
	 * 공통코드 그룹 등록/수정 처리
	 * @param cmmnGrpCodeVO
	 * @return Map
	 * @throws Exception
	 */
	@RequestMapping(value="/processCmmnGrpCode.do", method=RequestMethod.POST)
	@ResponseBody
	public Map<String,Object> processCmmnGrpCode(@RequestBody CmmnGrpCodeVO cmmnGrpCodeVO, @LoginUser LoginVO user) throws Exception {
		Map<String,Object> map = new HashMap<>();
		String userId = user.getUserId();
		cmmnGrpCodeVO.setRegId(userId);
		cmmnGrpCodeVO.setMdfcnId(userId);
		if (cmmnGrpCodeVO.getSaveSe().equals("c")) {
			if (cmmnCodeService.selectExistCmmnGrpCode(cmmnGrpCodeVO) > 0) {
				throw new EyesBoxException(ErrorCode.CODE_DUPLICATED);
			}
			cmmnCodeService.createCmmnGrpCode(cmmnGrpCodeVO);
			map.put("result", "success");
			map.put("flag", "c");
		}else{
			cmmnCodeService.updateCmmnGrpCode(cmmnGrpCodeVO);
			map.put("result", "success");
			map.put("flag", "u");
		}
		return map;
	}

	/**
	 * 공통코드 그룹 삭제 처리
	 * @param map
	 * @return Map
	 * @throws Exception
	 */
	@RequestMapping(value="/deleteCmmnGrpCode.do", method=RequestMethod.POST)
	@ResponseBody
	public Map<String, Object> deleteCmmnGrpCode(@RequestBody Map<String, Object> map) throws Exception {
		Map<String, Object> resultMap = new HashMap<>();
		cmmnCodeService.deleteCmmnGrpCode(map);
		resultMap.put("result", "success");
		return resultMap;
	}

	/**
	 * 공통코드 등록 처리
	 * @param cmmnCodeVO
	 * @param user
	 * @return Map
	 * @throws Exception
	 */
	@RequestMapping(value="/processCmmnCode.do", method=RequestMethod.POST)
	@ResponseBody
	public Map<String,Object> processCmmnCode(@RequestBody @Validated CmmnCodeVO cmmnCodeVO, @LoginUser LoginVO user) throws Exception {
		Map<String,Object> map = new HashMap<>();
		String userId = user.getUserId();
		cmmnCodeVO.setRegId(userId);
		cmmnCodeVO.setMdfcnId(userId);
		if (cmmnCodeVO.getSaveSe().equals("c")) {
			if (cmmnCodeService.selectExistCmmnCode(cmmnCodeVO) > 0) {
				throw new EyesBoxException(ErrorCode.CODE_DUPLICATED);
			}
			cmmnCodeService.createCmmnCode(cmmnCodeVO);
			map.put("result", "success");
			map.put("flag", "c");
		}else{
			cmmnCodeService.updateCmmnCode(cmmnCodeVO);
			map.put("result", "success");
			map.put("flag", "u");
		}
		return map;
	}

	/**
	 * 공통코드 삭제 처리
	 * @param map
	 * @return Map
	 * @throws Exception
	 */
	@RequestMapping(value="/deleteCmmnCode.do", method=RequestMethod.POST)
	@ResponseBody
	public Map<String, Object> deleteCmmnCode(@RequestBody Map<String, Object> map) throws Exception {
		Map<String, Object> resultMap = new HashMap<>();
		cmmnCodeService.deleteCmmnCode(map);
		resultMap.put("result", "success");
		return resultMap;
	}

}
