package com.gcp.iot.web.ic.ic.web;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.gcp.iot.web.ss.bbs.service.BbsService;
import com.gcp.iot.web.ss.bbs.vo.BbsVO;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.bp.vo.NtcnInfoVO;
import com.gcp.iot.web.dm.fm.service.FirmwareManageService;
import com.gcp.iot.web.dm.fm.vo.FirmwareManageVO;
import com.gcp.iot.web.ic.ps.service.DeviceStatusService;
import com.gcp.iot.web.ic.ps.vo.DeviceStatusVO;
import com.gcp.iot.web.sm.sm.service.ServiceManageService;
import com.gcp.iot.web.sm.sm.vo.ServiceManageVO;
import com.gcp.iot.web.sm.ss.service.ServiceStatisticsService;
import com.gcp.iot.web.ss.em.service.AlarmEventManageService;
import com.gcp.iot.web.ss.em.vo.AlarmEventManageVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class DashboardController {

	private final AlarmEventManageService alarmEventManageService;
	private final DeviceStatusService deviceStatusService;
	private final ServiceStatisticsService serviceStatisticsService;
	private final FirmwareManageService firmwereManageService;
	private final ServiceManageService serviceManageService;
	private final BbsService bbsService;

	@Value("${datasource.max.size}")
	private int datasourceMaxSize;

	@Value("${datasource.max.size.unit}")
	private String datasourceMaxSizeUnit;

	@RequestMapping("/index.do")
	public ModelAndView index(@LoginUser LoginVO loginVO) {
		ModelAndView mv = new ModelAndView();

		// TODO: add default models

		mv.setViewName("eyesbox-dashboard");
		return mv;
	}

    /**
     * 대시보드 데이터 수집 현황 조회
     * @param loginVO
     * @param searchMap
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping("/ic/dc/selectDataStatisticsAjax.do")
    public ModelAndView selectDashboardDataStatistics(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap) throws Exception {
        ModelAndView mv = new ModelAndView("jsonView");

		setSearchDates(searchMap);

        searchMap.put("loginUserId", loginVO.getUserId());
        List<EgovMap> resultList = serviceStatisticsService.selectDashboardServiceDataStatisticsChartList(searchMap, loginVO);
		mv.addObject("searchMap", searchMap);
        mv.addObject("resultList", resultList);

        return mv;
    }

    /**
     * 대시보드 제어 실행 현황 조회
     * @param loginVO
     * @param searchMap
     * @return ModelAndView
     * @exception Exception
     */
    @RequestMapping("/ic/dc/selectControlStatisticsAjax.do")
    public ModelAndView selectDashboardControlStatistics(@LoginUser LoginVO loginVO, @RequestParam Map<String, Object> searchMap) throws Exception {
        ModelAndView mv = new ModelAndView("jsonView");

		setSearchDates(searchMap);

        searchMap.put("loginUserId", loginVO.getUserId());
        List<EgovMap> resultList = serviceStatisticsService.selectDashboardServiceControlStatisticsChartList(searchMap, loginVO);
		mv.addObject("searchMap", searchMap);
        mv.addObject("resultList", resultList);

        return mv;
    }

	/**
	 * 검색 날짜 설정
	 * @param searchMap
	 */
	private void setSearchDates(Map<String, Object> searchMap) {
		String searchType = (String) searchMap.getOrDefault("searchType", "day");

		LocalDateTime endDt = LocalDateTime.now().withSecond(0).withNano(0);
		endDt = endDt.withMinute(endDt.getMinute() - (endDt.getMinute() % 10));

		LocalDateTime beginDt;
		switch (searchType) {
			case "week":
				beginDt = endDt.minusWeeks(1);
				break;
			case "month":
				beginDt = endDt.minusMonths(1);
				break;
			default:
				beginDt = endDt.minusDays(1);
		}

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		searchMap.put("searchBeginDt", beginDt.format(formatter));
		searchMap.put("searchEndDt", endDt.format(formatter));
	}

	/**
	 * 대시보드 펌웨어 작업이력 목록 조회
	 * @param loginVO
	 * @param firmwereManageVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/ic/fm/selectFrameworDashboardList.do")
	public ModelAndView selectFrameworDashboardList(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") FirmwareManageVO firmwereManageVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();
		firmwereManageVO.setLoginUserId(loginVO.getUserId());
		List<FirmwareManageVO> resultList =firmwereManageService.selectFrameworDashboardList(firmwereManageVO);
		mv.addObject("resultList", resultList);

		mv.setViewName("jsonView");
		return mv;
	}

	/**
	 * 전체 / 특정 서비스의 기기 현황을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param deviceStatusVO 기기 현황 VO
	 * @return 기기현황 VO
	 * @throws Exception exception
	 */
	@RequestMapping("/ic/ps/selectDeviceStatusAjax.do")
	public ModelAndView selectDeviceStatusAjax(@LoginUser LoginVO loginVO, @RequestBody DeviceStatusVO deviceStatusVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		mv.addObject("status", "SUCCESS");
		mv.addObject("result", deviceStatusService.selectServiceDeviceStatus(deviceStatusVO, loginVO));

		mv.setViewName("jsonView");

		return mv;
	}

	/**
	 * 전체 / 특정 서비스에서 발생한 알람(이벤트) 목록을 조회한다.
	 * @param loginVO 로그인 사용자 VO
	 * @param alarmEventManageVO 알람(이벤트) VO
	 * @return 알림 정보 VO
	 */
	@RequestMapping("/ic/eh/selectAlarmEventListAjax.do")
	public ModelAndView selectAlarmEventListAjax(@LoginUser LoginVO loginVO, @RequestBody AlarmEventManageVO alarmEventManageVO) {
		ModelAndView mv = new ModelAndView();

		List<NtcnInfoVO> resultList = alarmEventManageService.selectTop5RecentAlarmEventHistoryList(loginVO, alarmEventManageVO);
		mv.addObject("resultList", resultList);

		mv.setViewName("jsonView");

		return mv;
	}


	/**
	 * 서비스 목록 조회
	 * @param loginVO 로그인 사용자 VO
	 * @param serviceManageVO 서비스 관리 VO
	 * @return ModelAndView 서비스 목록
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/ic/sl/selectServiceListAjax.do")
	public ModelAndView selectServiceListAjax(@LoginUser LoginVO loginVO, @RequestBody ServiceManageVO serviceManageVO) throws Exception {
		ModelAndView mv = new ModelAndView();

		List<ServiceManageVO> resultList = serviceManageService.selectDashboardServiceList(serviceManageVO, loginVO);
		mv.addObject("resultList", resultList);
		mv.addObject("datasourceMaxSize", datasourceMaxSize);
		mv.addObject("datasourceMaxSizeUnit", datasourceMaxSizeUnit);


		mv.setViewName("jsonView");
		return mv;
	}

	/**
	 * 공지사항 목록 조회
	 * @param loginVO
	 * @param bbsVO
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/ic/nm/selectNoticeDashboardList.do")
	public ModelAndView selectNoticeDashboardList(@LoginUser LoginVO loginVO, @ModelAttribute("searchVO") BbsVO bbsVO, HttpServletRequest request) throws Exception {
		ModelAndView mv = new ModelAndView();
		bbsVO.setLoginUserId(loginVO.getUserId());
		bbsVO.setBbsSe("SMNM");
		List<BbsVO> resultList = bbsService.selectNoticeDashboardList(bbsVO);

		mv.addObject("resultList", resultList);

		mv.setViewName("jsonView");
		return mv;
	}
}
