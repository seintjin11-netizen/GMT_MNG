/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.web.cse
 * CseController.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 6. 28.
 */
package com.gcp.iot.web.web.cse;

import java.util.List;
import java.util.Optional;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.gcp.iot.web.service.cse.CseService;
import com.gcp.iot.web.vo.dvo.CbDVO;

@Controller
public class CseController {

	Logger logger = LoggerFactory.getLogger(this.getClass());

	@Resource
	private CseService cseService;


	@GetMapping("/testTiles")
	public ModelAndView test() {
		logger.debug(">>test");
		List<CbDVO> list = cseService.selectCseList();

		ModelAndView mv = new ModelAndView();
		mv.setViewName("cse/test");
		mv.addObject("list",list);

		return mv;
	}


	@GetMapping(value = {"/test/{param1}/{param2}", "/test/{param1}/{param2}/{param3}"})
	public String testParam2(@PathVariable String param1, @PathVariable Optional<String> param2, @PathVariable Optional<String> param3) {
		logger.debug("param1:"+param1);
		logger.debug("param2:"+param2.get());
		logger.debug("param3:"+ (param3.isPresent()?param3.get():null));
		return "cse/test";
	}

	/**
	 * getCseList
	 *
	 * @return List&lt;CbVO&gt;
	 */
	@PostMapping(value="/getCseList")
	@ResponseBody
	public List<CbDVO> getCseList(){
		return cseService.selectCseList();
	}

}
