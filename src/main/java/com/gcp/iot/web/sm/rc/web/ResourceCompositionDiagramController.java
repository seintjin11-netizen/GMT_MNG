/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ResourceCompositionDiagramController.java
 * Author       : 송백호
 * Created on 2025. 02. 27.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.sm.rc.web;

import com.gcp.iot.web.sm.rc.service.ResourceCompositionDiagramService;
import com.gcp.iot.web.vo.dvo.PlfDefaultVO;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;

/**
 * [서비스관리]자원 구성도 컨트롤러 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 27.</li>
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/sm/rc")
public class ResourceCompositionDiagramController {

    /**
     * Logger
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(ResourceCompositionDiagramController.class);

    private final ResourceCompositionDiagramService resourceCompositionDiagramService;

    /**
     * 자원 구성도 목록 조회 화면
     * @param request
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectResourceCompositionDiagramView.do")
    public ModelAndView selectResourceCompositionDiagramView(HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView();

        PlfDefaultVO result = resourceCompositionDiagramService.selectResourceCompositionRootTree();

        mv.setViewName("sm/rc/selectResourceCompositionDiagramView");
        mv.addObject("result", result);

        return mv;
    }

    /**
     * 자원 구성도 상세 조회 AJAX
     * @param ri
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping(value = "/selectResourceDetailAjax.do")
    public ModelAndView selectResourceDetailAjax(@RequestParam(required = false) String ri) throws Exception {
        ModelAndView mv = new ModelAndView();
        PlfDefaultVO result = resourceCompositionDiagramService.selectResourceDetail(ri);

        mv.setViewName("jsonView");
        mv.addObject("result", result);

        return mv;
    }
}
