/*
 * Project Name : 새만금 분양정보시스템
 * File Name      : MenuController.java
 * Created on 2024. 07. 30.
 */
package com.gcp.iot.web.ss.mm.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.ss.mm.service.CmmnMenuService;
import com.gcp.iot.web.ss.um.service.UserManageService;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.RequiredArgsConstructor;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;


/**
 * [시스템관리]업무별 메뉴 관리 컨트롤러 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 2. 05.</li>
 */

@Controller
@RequiredArgsConstructor

@RequestMapping("/ss/ma")
public class CmmnMenuController {
	/**
	 * Logger
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(CmmnMenuController.class);

	/**
	 * MenuService
	 */
	private final CmmnMenuService cmmnMenuService;

	/**
	 * userService
	 */
	private final UserManageService userManageService;

	/**
	 * 메뉴 관리 목록 조회
	 * @return View
	 * @throws Exception
	 */
	@GetMapping(value = "/selectCmmnMenuManageList.do")
	public ModelAndView selectCmmnMenuManageListView() throws Exception {
		ModelAndView mv = new ModelAndView();
		//@LoginUser LoginVO user
		mv.addObject("menuList", cmmnMenuService.selectCmmnMenuManageList());
		mv.addObject("authorList", userManageService.selectAuthorCodeList());
		mv.setViewName("ss/mm/selectMenuListView");
		return mv;
	}

	/**
	 * 메뉴 상세 조회
	 * @param menuId
	 * @return view
	 */
	@PostMapping("/selectMenuDetail.do")
	public ModelAndView selectMenuDetailView(@RequestParam("menuid") String menuId) {
		ModelAndView mv = new ModelAndView();
		mv.addObject("menuDtail", cmmnMenuService.selectMenuDetail(menuId));
		mv.setViewName("jsonView");
		return mv;
	}

	/**
	 * 메뉴 등록, 수정
	 * @param map
	 * @param user
	 * @return map
	 * @throws Exception
	 */
	@PostMapping("/processCmmnMenu.do")
	@ResponseBody
	public Map<String, Object> processCmmnMenu(@RequestBody Map<String, Object> map, @LoginUser LoginVO user) throws Exception {
		String userId = user.getUserId();
		map.put("userId", userId);
		if(map.get("menuId") == null || "".equals(map.get("menuId"))) {
			String upMenuId = map.get("upMenuId").toString();
			String newMenuId = cmmnMenuService.selectCmmnMenuId(upMenuId);
			map.put("menuId", newMenuId);
		}
		Map<String, Object> resultMap = cmmnMenuService.processCmmnMenu(map);
		return resultMap;
	}

	/**
	 * 메뉴 삭제 처리
	 * @param map
	 * @param user
	 * @return map
	 * @throws Exception
	 */
	@PostMapping("/deleteCmmnMenu.do")
	@ResponseBody
	public Map<String, Object> deleteCmmnMenu(@RequestBody Map<String, Object> map, @LoginUser LoginVO user)  throws Exception {
		Map<String, Object> resultMap = new HashMap<>();
		String userId = user.getUserId();
		map.put("userId", userId);
		cmmnMenuService.deleteCmmnMenuList(map);
		resultMap.put("result", "success");


		return resultMap;
	}

	/**
	 * JSONObject를 Map<String, String>으로 변환
	 *
	 * @param jsonObject
	 * @return map
	 */
	@SuppressWarnings("unchecked")
	public Map<String, Object> getMapFromJsonObject(JSONObject jsonObject) throws Exception {

		Map<String, Object> map = null;

		map = new ObjectMapper().readValue(jsonObject.toJSONString(), Map.class);

		return map;
	}

	/**
	 * JSONArray를 List<Map<String, String>>으로 변환
	 *
	 * @param jsonArray
	 * @return list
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

	/**
	 * JSONArray를 List<String>으로 변환
	 *
	 * @param jsonArray
	 * @return list
	 */
	public List<String> getListStringFromJsonArray(JSONArray jsonArray) {

		List<String> list = new ArrayList<String>();

		if (jsonArray != null) {

			int jsonSize = jsonArray.size();

			for (int i = 0; i < jsonSize; i++) {

//				Map<String, Object> map = getMapFromJsonObject((JSONObject)jsonArray.get(i));
				String value = String.valueOf(jsonArray.get(i));
				list.add(value);
			}
		}

		return list;
	}
}
