<%--
    파일명    : treeNodeView.jsp
    프로그램명 : 자원 구성도 include JSP
    설 명     : 자원 구성도 조회 내 트리구조 include JSP
    작성자    : 송백호
    작성일    : 2025.03.06
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<c:set var="node" value="${requestScope.childNode}"/>
<ul class="depth<c:out value="${param.depth}"/>">
    <li>
        <a href="javascript:void(0);">
    <c:choose>
        <c:when test='${node.ty eq "1"}'>
            <i class="file-label a"></i>
        </c:when>
        <c:when test='${node.ty eq "2"}'>
            <i class="file-label A"></i>
        </c:when>
        <c:when test='${node.ty eq "3"}'>
            <i class="file-label cn"></i>
        </c:when>
        <c:when test='${node.ty eq "4"}'>
            <i class="file-label c"></i>
        </c:when>
        <c:when test='${node.ty eq "5"}'>
            <i class="file-label C"></i>
        </c:when>
        <c:when test='${node.ty eq "14"}'>
            <i class="file-label N"></i>
        </c:when>
        <c:when test='${node.ty eq "16"}'>
            <i class="file-label C"></i>
        </c:when>
        <c:when test='${node.ty eq "23"}'>
            <i class="file-label s"></i>
        </c:when>
    </c:choose>
            <span class="name" onclick="fnDetail(this)" data-id="<c:out value="${node.ri}"/>"><c:out value="${node.rn}"/></span>
        </a>
        <c:if test='${not empty node.childrenList}'>
            <c:forEach items="${node.childrenList}" var="child">
                <c:set var="childNode" value="${child}" scope="request"/>
                <jsp:include page="treeNodeView.jsp">
                    <jsp:param name="depth" value="${param.depth + 1}"/>
                </jsp:include>
            </c:forEach>
        </c:if>
    </li>
</ul>
