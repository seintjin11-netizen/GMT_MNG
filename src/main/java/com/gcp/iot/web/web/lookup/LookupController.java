/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.web.lookup
 * LookupController.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 29.
 */
package com.gcp.iot.web.web.lookup;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.gcp.iot.web.service.lookup.LookupService;

/**
 * @author wsjeong
 *
 */
@Controller
public class LookupController {

	@Resource
	private LookupService lookupService;

	@RequestMapping("/resourceDiagram")
	public ModelAndView test() {

		ModelAndView mv = new ModelAndView();
		mv.setViewName("lookup/resourceDiagram");

		return mv;
	}

	@PostMapping("/selectNodeGroup")
	@ResponseBody
	public List<EgovMap> selectNodeGroup(@RequestParam String ri){
		EgovMap param = new EgovMap();
		param.put("rootNodeRi", ri);

		return lookupService.selectNodeGroup(param);
	}

}
