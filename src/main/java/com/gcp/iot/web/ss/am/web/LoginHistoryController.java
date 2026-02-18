package com.gcp.iot.web.ss.am.web;

import com.gcp.iot.web.cc.PagingStringUtil;
import com.gcp.iot.web.ss.am.service.LoginHistoryService;
import com.gcp.iot.web.ss.am.vo.LoginHistoryVO;
import com.gcp.iot.web.ss.um.web.UserManageController;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;

/**
 * [사용자 관리]사용자 로그인 아력 관리 컨트롤러 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 02. 18.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/ss/am")
public class LoginHistoryController {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserManageController.class);

    private final LoginHistoryService loginHistoryService;

    /**
     * 사용자 로그인 이력을 조회 한다.
     * @param loginHistoryVO
     * @param request
     * @return view
     * @throws Exception
     */
    @RequestMapping(value = "/selectLoginHistoryListAjax.do", method = RequestMethod.POST)
    @ResponseBody
    public ModelAndView selectUserManageListAjax(@RequestBody LoginHistoryVO loginHistoryVO, HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        PaginationInfo paginationInfo = new PaginationInfo();

        paginationInfo.setCurrentPageNo(loginHistoryVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(5);
        paginationInfo.setPageSize(loginHistoryVO.getPageSize());

        loginHistoryVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        loginHistoryVO.setLastIndex(paginationInfo.getLastRecordIndex());
        loginHistoryVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        int totCnt = loginHistoryService.selectLoginHistoryListCnt(loginHistoryVO);
        paginationInfo.setTotalRecordCount(totCnt);

        mv.addObject("loginHistoryList", loginHistoryService.selectLoginHistoryList(loginHistoryVO));
        mv.addObject("paginationInfo", paginationInfo);
        mv.addObject("pagination", PagingStringUtil.pagingString(request, paginationInfo, "image", "fnPaging"));
        mv.setViewName("jsonView");
        return mv;
    }
}
