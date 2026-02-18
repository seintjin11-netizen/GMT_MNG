/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ConfigSysLog
 * Author       : wsjeong 윤재영
 * Created on   : 2024-08-01
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */

package com.gcp.iot.web.config;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StopWatch;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.gcp.iot.web.cc.EgovStringUtil;
import com.gcp.iot.web.ss.am.mapper.HistoryMapper;
import com.gcp.iot.web.ss.am.service.ErrorHistoryService;
import com.gcp.iot.web.ss.am.service.HistoryService;
import com.gcp.iot.web.ss.am.service.SystemHistoryService;
import com.gcp.iot.web.ss.am.vo.VisitHistoryVO;
import com.gcp.iot.web.ss.mm.mapper.CmmnMenuMapper;
import com.gcp.iot.web.ua.ul.vo.LoginVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * [공통사항] AOP 를 적용하여 로그를 저장한다. <br>
 * <br>
 * <li>@author wsjeong</li>
 * <li>@author YJY</li>
 * <li>@date   2024-08-20</li>
 */
@Aspect
@RequiredArgsConstructor
@Slf4j
public class ConfigSysLog {

    private final HistoryMapper historyMapper;
    private final CmmnMenuMapper cmmnMenuMapper;

    private final HistoryService historyService;
    private final SystemHistoryService systemHistoryService;
    private final ErrorHistoryService errorHistoryService;

    /**
     * 메뉴 방문 로그를 등록한다.
     * AOP Pointcut 을 컨트롤러의 *View 메소드 이전으로 적용한다.
     * @throws Throwable
     */
    @Before("within(com.gcp.iot.web.*..*.web..*) && execution(* *View(..))")
    public void logVisit() throws Throwable {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();

        String userId = "";
        String contextPath = request.getContextPath();
        String menuUrl = EgovStringUtil.replaceOnce(request.getRequestURI(), contextPath, "");

        String[] menuUrlArr = menuUrl.split("/");
        String tpcRlmSe = null;
        // 기능코드를 파싱한다. e.g) /ua/ul/loginForm.do > UL
        if (menuUrlArr.length > 2) {
            tpcRlmSe = menuUrlArr[2].toUpperCase();
        }

        String menuId = cmmnMenuMapper.selectTopMenuIdByMenuUrl(menuUrl);

        SecurityContext securityContext = SecurityContextHolder.getContext();
        if (securityContext != null) {
            Authentication authentication = securityContext.getAuthentication();
            if (authentication == null || "anonymousUser".equals(authentication.getPrincipal())) {
                userId = "anonymous";
            } else {
                userId = authentication.getName();
            }
        } else {
            userId = "anonymous";
        }

        VisitHistoryVO visitHistoryVO = VisitHistoryVO.builder()
                .tpcRlmSe(tpcRlmSe)
                .menuId(menuId)
                .regId(userId)
                .build();

        historyMapper.createVisitHistory(visitHistoryVO);
    }

    /**
     * 시스템 로그를 등록한다.
     * AOP Pointcut 을 모든 서비스 구현체의 create* 메소드 전, 후로 지정한다.
     * @param joinPoint create* 메소드
     * @return Object
     * @throws Throwable
     */
    @Around("execution(public * com.gcp.iot.web.*..*.service.impl.*Impl.create*(..))")
    public Object logCreate(ProceedingJoinPoint joinPoint) throws Throwable {

        StopWatch stopWatch = new StopWatch();
        String hstryId = "";
        String errCn = "";
        boolean hasException = false;
        Object result;

        try {
            stopWatch.start();

            result = joinPoint.proceed();
        } catch (Exception e) {
            hstryId = historyService.getHistoryId();
            errCn = e.toString();
            hasException = true;

            throw e;
        } finally {

            stopWatch.stop();

            Map<String, Object> map = makeHistoryMap(joinPoint, "C", stopWatch);
            if (hstryId.trim().isEmpty()) {
                hstryId = historyService.getHistoryId();
            }
            map.put("hstryId", hstryId);
            map.put("errCn", errCn);
            systemHistoryService.insertSysHistory(map);

            if (hasException) {
                errorHistoryService.insertErrorHistory(map);
            }
        }

        return result;
    }

    /**
     * 시스템 로그를 등록한다.
     * AOP Pointcut 을 모든 서비스 구현체의 process* 메소드 전, 후로 지정한다.
     * @param joinPoint process* 메소드
     * @return Object
     * @throws Throwable
     */
    @Around("execution(public * com.gcp.iot.web.*..*.service.impl.*Impl.process*(..))")
    public Object logProcess(ProceedingJoinPoint joinPoint) throws Throwable {

        StopWatch stopWatch = new StopWatch();
        String hstryId = "";
        String errCn = "";
        boolean hasException = false;
        Object result;

        try {
            stopWatch.start();

            result = joinPoint.proceed();
        } catch (Exception e) {
            hstryId = historyService.getHistoryId();
            errCn = e.toString();
            hasException = true;

            throw e;
        } finally {

            stopWatch.stop();

            Map<String, Object> map = makeHistoryMap(joinPoint, "P", stopWatch);
            if (hstryId.trim().isEmpty()) {
                hstryId = historyService.getHistoryId();
            }
            map.put("hstryId", hstryId);
            map.put("errCn", errCn);
            systemHistoryService.insertSysHistory(map);

            if (hasException) {
                errorHistoryService.insertErrorHistory(map);
            }
        }

        return result;
    }

    /**
     * 시스템 로그를 등록한다.
     * AOP Pointcut 을 모든 서비스 구현체의 update* 메소드 전, 후로 지정한다.
     * @param joinPoint update* 메소드
     * @return Object
     * @throws Throwable
     */
    @Around("execution(public * com.gcp.iot.web.*..*.service.impl.*Impl.update*(..))"
            + " && ! execution(public * com.gcp.iot.web.dm.dm.service.impl.*Impl.updateLastUpdtDt(..))")
    public Object logUpdate(ProceedingJoinPoint joinPoint) throws Throwable {

        StopWatch stopWatch = new StopWatch();
        String hstryId = "";
        String errCn = "";
        boolean hasException = false;
        Object result;

        try {
            stopWatch.start();

            result = joinPoint.proceed();
        } catch (Exception e) {
            hstryId = historyService.getHistoryId();
            errCn = e.toString();
            hasException = true;

            throw e;
        } finally {

            stopWatch.stop();

            Map<String, Object> map = makeHistoryMap(joinPoint, "U", stopWatch);
            if (hstryId.trim().isEmpty()) {
                hstryId = historyService.getHistoryId();
            }
            map.put("hstryId", hstryId);
            map.put("errCn", errCn);
            systemHistoryService.insertSysHistory(map);

            if (hasException) {
                errorHistoryService.insertErrorHistory(map);
            }
        }

        return result;
    }

    /**
     * 시스템 로그를 등록한다.
     * AOP Pointcut 을 모든 서비스 구현체의 delete* 메소드 전, 후로 지정한다.
     * @param joinPoint delete* 메소드
     * @return Object
     * @throws Throwable
     */
    @Around("execution(public * com.gcp.iot.web.*..*.service.impl.*Impl.delete*(..))")
    public Object logDelete(ProceedingJoinPoint joinPoint) throws Throwable {

        StopWatch stopWatch = new StopWatch();
        String hstryId = "";
        String errCn = "";
        boolean hasException = false;
        Object result;

        try {
            stopWatch.start();

            result = joinPoint.proceed();
        } catch (Exception e) {
            hstryId = historyService.getHistoryId();
            errCn = e.toString();
            hasException = true;

            throw e;
        } finally {

            stopWatch.stop();

            Map<String, Object> map = makeHistoryMap(joinPoint, "D", stopWatch);
            if (hstryId.trim().isEmpty()) {
                hstryId = historyService.getHistoryId();
            }
            map.put("hstryId", hstryId);
            map.put("errCn", errCn);
            systemHistoryService.insertSysHistory(map);

            if (hasException) {
                errorHistoryService.insertErrorHistory(map);
            }
        }

        return result;
    }

    /**
     * 시스템 로그를 등록한다.
     * AOP Pointcut 을 모든 서비스 구현체의 select* 메소드 전, 후로 지정한다.
     * 로그 조회 관련 메소드는 Pointcut 을 지정하지 않는다.
     * @param joinPoint select* 메소드
     * @return Object
     * @throws Throwable
     */
    @Around("execution(public * com.gcp.iot.web.*..*.service.impl.*Impl.select*(..))"
			+ " && ! execution(public * com.gcp.iot.web.ss.am.service.impl.*Impl.select*(..))"
            + " && ! execution(public * com.gcp.iot.web.ic.rn.service.impl.*Impl.selectSysNtcnList(..))"
            + " && ! execution(public * com.gcp.iot.web.ic.rn.service.impl.*Impl.selectUnreadSysNtcnListCnt(..))")
    public Object logSelect(ProceedingJoinPoint joinPoint) throws Throwable {

        StopWatch stopWatch = new StopWatch();
        String hstryId = "";
        String errCn = "";
        boolean hasException = false;
        Object result;

        try {
            stopWatch.start();

            result = joinPoint.proceed();
        } catch (Exception e) {
            hstryId = historyService.getHistoryId();
            errCn = e.toString();
            hasException = true;

            throw e;
        } finally {

            stopWatch.stop();

            Map<String, Object> map = makeHistoryMap(joinPoint, "R", stopWatch);
            if (hstryId.trim().isEmpty()) {
                hstryId = historyService.getHistoryId();
            }
            map.put("hstryId", hstryId);
            map.put("errCn", errCn);
            systemHistoryService.insertSysHistory(map);

            if (hasException) {
                errorHistoryService.insertErrorHistory(map);
            }
        }

        return result;
    }

    /**
     * 공통된 로그 관련 필드를 삽입한다.
     * @param joinPoint
     * @param prcsSeCd 처리구분 (C, R, U, D)
     * @param stopWatch
     * @return
     */
    private Map<String, Object> makeHistoryMap(final ProceedingJoinPoint joinPoint, final String prcsSeCd,
                                               final StopWatch stopWatch) {
        Map<String, Object> map = new HashMap<>();

        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String prcsHr = Long.toString(stopWatch.getTotalTimeMillis());
        // TODO: PRCS_TRGT는 임시로 지정 / 이후 수정
        // 함수를 호출할 때 넘기는 인자를 파싱한다.
        List<String> args = Arrays.stream(joinPoint.getArgs())
                .map(arg -> (arg != null) ? arg.getClass().getSimpleName() : "None Target")
                .collect(Collectors.toList());
        String prcsTrgt = String.join(", ", args);
        String instCd = "KRC";    // 접속 구분

        map.put("srvcNm", className);
        map.put("mthdNm", methodName);
        map.put("prcsSeCd", prcsSeCd);
        map.put("prcsHr", prcsHr);
        map.put("prcsTrgt", prcsTrgt);
        map.put("instCd", instCd);

        // RequestContextHolder 에 request 정보가 존재하지 않는다면 비동기 요청으로 판단하여 얼리 리턴한다.
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        if (!(requestAttributes instanceof ServletRequestAttributes)) {
            map.put("regId", "anonymous");
            map.put("regIp", "async");
            map.put("srvcUrl", "async");
            log.debug("[Aspect Logger] omit request and security context for async");
            return map;
        }

        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
        String userId = "";
        String srvcUrl = request.getRequestURI();
        String regIp = request.getRemoteAddr();
        // 프록시 환경에서의 접속일 경우 실제 클라이언트 아이피를 파싱한다.
        String forwardedFor = request.getHeader("X-Forwarded-For");
        if (forwardedFor != null && !forwardedFor.isEmpty()) {
            regIp = forwardedFor.split(",")[0].trim();
        }
        String contextPath = request.getContextPath();
        srvcUrl = EgovStringUtil.replaceOnce(srvcUrl, contextPath, "");

        SecurityContext securityContext = SecurityContextHolder.getContext();
        if (securityContext != null) {
            Authentication authentication = securityContext.getAuthentication();
            if (authentication == null || "anonymousUser".equals(authentication.getPrincipal())) {
                userId = "anonymous";
            } else {
                userId = authentication.getName();
                LoginVO loginVO = (LoginVO) authentication.getDetails();
                if (loginVO != null && StringUtils.isNotEmpty(loginVO.getInstCd())) {
                    instCd = loginVO.getInstCd();
                }
            }
        } else {
            userId = "anonymous";
        }

        map.put("instCd", instCd);
        map.put("regId", userId);
        map.put("regIp", regIp);
        map.put("srvcUrl", srvcUrl);

        return map;
    }
}
