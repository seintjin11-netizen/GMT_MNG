/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : CmmnMenuServiceImpl.java
 * Author       : 정수지
 * Created on 2025. 02 05.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.mm.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import com.gcp.iot.web.config.ConfigSysLog;
import com.gcp.iot.web.ss.mm.mapper.CmmnMenuMapper;
import com.gcp.iot.web.ss.mm.service.CmmnMenuService;
import com.gcp.iot.web.ss.mm.vo.MenuVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.egovframe.rte.psl.dataaccess.util.EgovMap;

/**
 * 업무별 메뉴 관리 서비스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 2. 05.</li>
 */
@Service
public class CmmnMenuServiceImpl implements CmmnMenuService {

	@Resource(name = "cmmnMenuMapper")
	CmmnMenuMapper cmmnMenuMapper;
	@Autowired
	private ConfigSysLog configSysLog;

	@Override
	public List<EgovMap> selectCmmnMenuList() throws Exception {
		return cmmnMenuMapper.selectCmmnMenuList();
	}

	/**
	 * 메뉴 목록 조회
	 * @return
	 * @throws Exception
	 */
	@Override
	public List<MenuVO> selectCmmnMenuManageList() throws Exception {
		List<MenuVO> allMenus = cmmnMenuMapper.selectCmmnMenuManageList();
		return buildMenuTree(allMenus);
	}

	/**
	 * 메뉴 트리 구조
 	 * @param menus
	 * @return
	 */
	private List<MenuVO> buildMenuTree(List<MenuVO> menus) {
		Map<String, MenuVO> menuMap = new HashMap<>();
		List<MenuVO> rootMenus = new ArrayList<>();

		// 모든 메뉴를 Map에 저장
		for (MenuVO menu : menus) {
			menuMap.put(menu.getMenuId(), menu);
		}
		// 부모-자식 관계 설정
		for (MenuVO menu : menus) {
			if (menu.getUpMenuId() == null || menu.getUpMenuId().equals("#")) {
				rootMenus.add(menu);
			} else {
				MenuVO parent = menuMap.get(menu.getUpMenuId());
				if (parent != null) {
					parent.getChildren().add(menu);
				}
			}
		}
		int depth = calculateTreeDepth(rootMenus);
		return rootMenus;
	}
	private int calculateTreeDepth(List<MenuVO> rootMenus) {
		int maxDepth = 0;
		for (MenuVO menu : rootMenus) {
			maxDepth = Math.max(maxDepth, calculateDepth(menu, 1));
		}
		return maxDepth;
	}

	private int calculateDepth(MenuVO menu, int currentDepth) {
		int maxDepth = currentDepth;
		for (MenuVO child : menu.getChildren()) {
			maxDepth = Math.max(maxDepth, calculateDepth(child, currentDepth + 1));
		}
		return maxDepth;
	}
	/**
	 * 매뉴 상세 조회
	 * @param menuId
	 * @return
	 */
	@Override
	public EgovMap selectMenuDetail(String menuId) {
		return cmmnMenuMapper.selectMenuDetail(menuId);
	}

	/**
	 * 메뉴 등록 및 수정
	 * @param map
	 * @return
	 * @throws Exception
	 */
	@Override
	public Map<String, Object> processCmmnMenu(Map<String, Object> map)throws Exception  {
		Map<String, Object> resultMap = new HashMap<>();
		try {
			// insert or update
			cmmnMenuMapper.processCmmnMenu(map);

			// 메뉴권한 delete
			cmmnMenuMapper.deleteCmmnMenuAuthorCode(map);

			// 권한 다시 insert
			cmmnMenuMapper.processCmmnMenuAuthorCode(map);
			resultMap.put("result", "success");

		} catch (Exception e) {
			resultMap.put("result", "fail");
		}

		return resultMap;
	}

	/**
	 * 메뉴 아이디 생성
	 * @return
	 * @throws Exception
	 */
	@Override
	public String selectCmmnMenuId(String upMenuId) throws Exception {
		return cmmnMenuMapper.selectCmmnMenuId(upMenuId);
	}

	/**
	 * 매뉴 권한 조회
	 * @return
	 * @throws Exception
	 */
	@Override
	public List<EgovMap> selectAuthMenuList() throws Exception{
		return cmmnMenuMapper.selectAuthMenuList();
	}

	/**
	 * 매뉴 일괄 삭제
	 * @param param
	 * @throws Exception
	 */
	@Override
	public void deleteCmmnMenuList(Map<String, Object> param) throws Exception {

		if(param != null) {
			// 메뉴 삭제 처리
			cmmnMenuMapper.deleteCmmnMenuList(param);	// 메뉴 목록 삭제 여부 처리
			cmmnMenuMapper.deleteCmmnMenuAllAuthorCode(param);
			// 권한 역할 매핑 관리, 역할관리 테이블 삭제로 인한 삭제
//			cmmnMenuMapper.deleteCmmnAuthorRoleMapngManageList(param);	// 권한 역할 매핑 관리 목록 삭제
//			cmmnMenuMapper.deleteCmmnRoleManageList(param);	// 역할관리 목록 삭제
		}
	}

	/**
	 * 타일즈 내 메뉴 목록 조회
	 * @param loginVO
	 * @return List<MenuVO>
	 * @throws Exception
	 */
	@Override
	public List<MenuVO> setMenuListAtTiles(LoginVO loginVO) throws Exception {
		List<MenuVO> tilesMenus = cmmnMenuMapper.setMenuListAtTiles(loginVO);
		return buildMenuTree(tilesMenus);
	}

	/*@Override
	public void processCmmnMenu(List<Map<String, Object>> list) throws Exception {

		SecurityContext securityContext = SecurityContextHolder.getContext();
		Authentication authentication = securityContext.getAuthentication();
		String userId = "";

		if(authentication != null) {
			LoginVO loginVO = (LoginVO)authentication.getDetails();
			userId = loginVO.getUserId();
		}

		if(list != null) {
			for (int i=0; i<list.size(); i++) {
				// 메뉴관리 저장 : tbcmcc003
				Map<String, Object> map = list.get(i);
				map.put("userId", userId);
				map.put("menuSn", (i+1));	// 매뉴 순번

				cmmnMenuMapper.processCmmnMenu(map);

				// 메뉴권한관리 저장 : tbcmcc009
				String authorCode = String.valueOf(map.get("authorCode"));
				List<AuthorCodeVO> authorList = new ArrayList<AuthorCodeVO>();
				if(StringUtils.isNotEmpty(authorCode)) {
					String[] code = authorCode.split(",");
					for(int j=0; j<code.length; j++) {
						AuthorCodeVO authorCodeVO = new AuthorCodeVO();
						authorCodeVO.setAuthrtCd(code[j].trim());
						authorList.add(authorCodeVO);
					}
					map.put("authorList", authorList);
				}

				if(authorList != null && authorList.size() > 0) {
					cmmnMenuMapper.deleteCmmnMenuAuthorCode(map);
					cmmnMenuMapper.processCmmnMenuAuthorCode(map);
				}

				// 역할관리 저장 : tbcmcc007	-- regex > ant 방식으로 바꿔야 하며, 모든 메뉴를 등록해야만 가능하므로 추후에 개선
				*//*if(StringUtils.isNotEmpty(String.valueOf(map.get("menuUrl")))) {
					cmmnMenuMapper.processCmmnRoleManage(map);

					// 권한역할매핑관리 저장 : tbcmcc008
					if(authorList != null && authorList.size() > 0) {
						cmmnMenuMapper.deleteCmmnAuthorRoleMapngManage(map);
						cmmnMenuMapper.processCmmnAuthorRoleMapngManage(map);
					}
				}*//*

			}
		}
	}*/

}
