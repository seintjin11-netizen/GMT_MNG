<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<div class="top">
    <c:choose>
        <c:when test='${menuFirstNm ne "" or menuSecondNm ne ""}'>
            <div class="title">
                <%--<h2 class="title-lv1">메뉴관리</h2>--%>
                <h2 class="title-lv1">
                    <c:choose>
                        <c:when test='${menuSecondNm ne ""}'>
                            <c:out value="${menuSecondNm}"/>
                        </c:when>
                        <c:when test='${menuFirstNm ne ""}'>
                            <c:out value="${menuFirstNm}"/>
                        </c:when>
                        <c:otherwise>
                            EyesBox
                        </c:otherwise>
                    </c:choose>
                </h2>
                <ul class="breadcrumb">
                    <li class="home">EyesBox</li>
                    <c:if test='${menuFirstNm ne ""}'>
                        <%--<li>시스템 관리</li>--%>
                        <li><c:out value="${menuFirstNm}"/></li>
                    </c:if>
                    <c:if test='${menuSecondNm ne ""}'>
                        <%--<li>메뉴 관리</li>--%>
                        <li><c:out value="${menuSecondNm}"/></li>
                    </c:if>
                </ul>
            </div>
        </c:when>
        <c:otherwise>
            <div class="current">
                <img src="${contextPath}/static/img/logo-txt.png" alt="EyesBox V2.0 IoT플랫폼" />
                <span class="time" id="currentTime"></span>
            </div>
        </c:otherwise>
    </c:choose>

    <div class="user-info">
        <!-- prettier-ignore -->
        <a href="${contextPath}/ua/uc/myPage.do" class="user">
            안녕하세요! <b class="name">${sessionScope.loginVO.userNm}</b>
        </a>
        <!-- 새 알림 발생 시 new클래스 추가 -->
        <button type="button" class="btn btn-line-icon alarm">알림</button>
    </div>
</div>
<!-- /top -->

