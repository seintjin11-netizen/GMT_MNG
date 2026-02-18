<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>
<c:set var="menuFirstUri" value=""/>
<c:set var="menuSecondUri" value=""/>
<c:set var="menuFirstNm" value="" scope="request"/>
<c:set var="menuSecondNm" value="" scope="request"/>

<c:forEach items='${fn:split(pageContext.getRequest().getAttribute("javax.servlet.forward.request_uri"), "/")}' var="uriItem" varStatus="uriStatus">
    <c:if test='${uriStatus.index eq 0}'>
        <c:set var="menuFirstUri" value="/${uriItem}"/>
        <c:set var="menuSecondUri" value="/${uriItem}"/>
    </c:if>
    <c:if test='${uriStatus.index eq 1}'>
        <c:set var="menuSecondUri" value="${menuSecondUri}/${uriItem}"/>
    </c:if>
</c:forEach>

    <!-- header START -->
    <%-- 데이터 메뉴 소스코드 --%>
    <header id="header">
        <div class="logo">
            <a href="<c:url value="/index.do"/>">
                <img src="<c:out value="${contextPath}/static/img/logo.png"/>" alt="EyesBox V2.0 IoT플랫폼" />
            </a>
        </div>
        <tiles:importAttribute name="tilesMenuList" />

        <!-- gnb START -->
        <nav id="gnb">
            <ul>
            <c:forEach items="${tilesMenuList[0].children}" var="menuFirst" varStatus="firstStatus">
                <li>
            <c:choose>
                <c:when test='${fn:length(menuFirst.children) > 0 && menuFirst.menuIndctYn eq "Y"}'>
                    <c:if test='${fn:contains(menuFirst.menuUrl, menuFirstUri)}'>
                        <c:set var="menuFirstNm" value="${menuFirst.menuNm}" scope="request"/>
                    </c:if>
                    <a href="javascript:void(0)" class="menu<c:out value="${firstStatus.count > 6 ? 6 : firstStatus.count}" /><c:out value='${fn:contains(menuFirst.menuUrl, menuFirstUri) ? " on" : ""}'/>"><span><c:out value="${menuFirst.menuNm}"/></span></a>
                    <div class="lnb-wrap<c:out value='${fn:contains(menuFirst.menuUrl, menuFirstUri) ? " active" : ""}'/>">
                        <ul class="lnb">
                    <c:forEach items="${menuFirst.children}" var="menuSecond">
                        <c:if test='${fn:contains(menuSecond.menuUrl, menuSecondUri)}'>
                            <c:set var="menuSecondNm" value="${menuSecond.menuNm}" scope="request"/>
                        </c:if>
                        <c:if test='${menuSecond.menuIndctYn eq "Y"}'>
                            <li><a href="<c:out value="${contextPath}${menuSecond.menuUrl}"/>" class="<c:out value='${fn:contains(menuSecond.menuUrl, menuSecondUri) ? "on" : ""}'/>"><c:out value="${menuSecond.menuNm}"/></a></li>
                        </c:if>
                    </c:forEach>
                        </ul>
                    </div>
                </c:when>
                <c:when test='${fn:length(menuFirst.children) == 0 && menuFirst.menuIndctYn eq "Y"}'>
                    <c:if test='${fn:contains(menuFirst.menuUrl, menuFirstUri)}'>
                        <c:set var="menuFirstNm" value="${menuFirst.menuNm}" scope="request"/>
                    </c:if>
                    <a href="<c:out value="${contextPath}${menuFirst.menuUrl}"/>" class="menu<c:out value="${firstStatus.count > 6 ? 6 : firstStatus.count}" /><c:out value='${fn:contains(menuFirst.menuUrl, menuFirstUri) ? " on" : ""}'/>"><span><c:out value="${menuFirst.menuNm}"/></span></a>
                </c:when>
                <c:otherwise>
                    <c:if test='${fn:contains(menuFirst.menuUrl, menuFirstUri)}'>
                        <c:set var="menuFirstNm" value="${menuFirst.menuNm}" scope="request"/>
                    </c:if>
                    <c:forEach items="${menuFirst.children}" var="menuSecond">
                        <c:if test='${fn:contains(menuSecond.menuUrl, menuSecondUri)}'>
                            <c:set var="menuSecondNm" value="${menuSecond.menuNm}" scope="request"/>
                        </c:if>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
                </li>
            </c:forEach>
            </ul>
        </nav>
        <!-- /gnb END -->

        <form action="${contextPath}/ua/ul/actionLogout.do" method="POST">
            <button type="submit" class="btn-icon round logout">로그아웃</button>
        </form>
    </header>

    <%-- 기존 하드코딩 메뉴 소스코드--%>
    <%--<header id="header">
        <div class="logo"><img src="${contextPath}/static/img/logo.png" alt="EyesBox V2.0 IoT플랫폼" /></div>

        <!-- gnb START -->
        <nav id="gnb">
            <ul>
                <li>
                    <a href="#" class="menu1"><span>서비스 관리</span></a>
                    <div class="lnb-wrap">
                        <ul class="lnb">
                            <li><a href="${contextPath}/sm/sm/selectServiceListView.do">서비스 관리</a></li>
                            <li><a href="#">서비스 통계</a></li>
                            <li><a href="${contextPath}/sm/rc/selectResourceCompositionDiagramView.do">자원 구성도</a></li>
                        </ul>
                    </div>
                </li>
                <li>
                    <a href="#" class="menu2"><span>기기 관리</span></a>
                    <div class="lnb-wrap">
                        <ul class="lnb">
                            <li><a href="${contextPath}/dm/dm/selectDeviceListView.do">기기 관리</a></li>
                            <li><a href="#">기기 그룹 관리</a></li>
                            <li><a href="#">데이터 모델 관리</a></li>
                            <li><a href="#">데이터 관리</a></li>
                            <li><a href="#">펌웨어 관리</a></li>
                        </ul>
                    </div>
                </li>
                <li>
                    <a href="#" class="menu3"><span>장애 관리</span></a>
                    <div class="lnb-wrap">
                        <ul class="lnb">
                            <li><a href="#">장애 현황</a></li>
                        </ul>
                    </div>
                </li>
                <li>
                    <a href="#" class="menu4"><span>보고서 관리</span></a>
                    <div class="lnb-wrap">
                        <ul class="lnb">
                            <li><a href="#">보고서 관리</a></li>
                        </ul>
                    </div>
                </li>
                <li>
                    <a href="#" class="menu5 on">
                <span>
                  연계시스템
                  <br />
                  관리
                </span>
                    </a>
                    <div class="lnb-wrap active">
                        <ul class="lnb">
                            <li><a href="#" class="on">연계 시스템 관리</a></li>
                        </ul>
                    </div>
                </li>
                <li>
                    <a href="#" class="menu6"><span>시스템 관리</span></a>
                    <div class="lnb-wrap">
                        <ul class="lnb">
                            <li><a href="/ss/um/selectUserManageListView.do">사용자 정보 관리</a></li>
                            <li><a href="/ss/ma/selectCmmnMenuManageList.do">메뉴 관리</a></li>
                            <li><a href="/ss/cm/selectCmmnCodeManage.do">코드 관리</a></li>
                            <li><a href="/ss/qm/selectQuestionManageList.do">Q&A 관리</a></li>
                            <li><a href="#">FAQ 관리</a></li>
                            <li><a href="#">관리자 매뉴얼 관리</a></li>
                            <li><a href="${contextPath}/ss/am/selectHistoryListView.do">접속통계 관리</a></li>
                            <li><a href="#">알람(이벤트) 관리</a></li>
                            <li><a href="#">보고서 서식 관리</a></li>
                        </ul>
                    </div>
                </li>
            </ul>
        </nav>
        <!-- /gnb END -->

        <form action="${contextPath}/ua/ul/actionLogout.do" method="POST">
            <button type="submit" class="btn-icon round logout">로그아웃</button>
        </form>
    </header>--%>

    <!-- /header END -->
