<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <meta http-equiv="X-UA-Compatible" content="ie=edge"/>
    <title>아이디찾기 결과</title>

    <link rel="stylesheet" href="${contextPath}/static/css/_guide.css" type="text/css"/>
    <link rel="stylesheet" href="${contextPath}/static/css/_client.css" type="text/css"/>
</head>
<body>
<div class="site-wrap login">
    <div class="login-form join">
        <form>
            <div class="member-cont">
                <h2 class="tit">아이디 찾기</h2>

                <table class="grid-list-b td-center">
                    <colgroup>
                        <col/>
                    </colgroup>
                    <thead>
                    <tr>
                        <th>아이디 찾기 결과</th>
                    </tr>
                    </thead>
                    <tbody>
                    <tr>
                        <td>
                            <div class="find-ment">
                                <c:choose>
                                    <c:when test="${result.userId eq null}">
                                        <strong class="color-blue">아이디가 존재하지 않습니다.</strong>
                                    </c:when>
                                    <c:otherwise>
                                        <strong class="color-blue">${result.userId}</strong>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </td>
                    </tr>
                    </tbody>
                </table>
            </div>
            <!-- /modal-cont -->

            <div class="btn-wrap center gap10">
                <button type="button" onclick="location.href='${contextPath}/ua/ul/findIdForm.do'" class="btn btn-page gray">돌아가기</button>
                <button type="button" onclick="location.href='${contextPath}/ua/ul/loginForm.do'" class="btn btn-page navy">로그인</button>
            </div>

            <div class="bottom">
                <div class="left">
                    <a href="<c:out value="${contextPath}/ua/ul/findIdForm.do"/>" class="link">아이디 찾기</a>
                    <a href="<c:out value="${contextPath}/ua/ul/findPwForm.do"/>" class="link">비밀번호 찾기</a>
                    <a href="<c:out value="${contextPath}/ua/ul/unlockAccountForm.do"/>" class="link">계정 잠김 해제</a>
                </div>
                <a href="<c:out value="${contextPath}/ua/ur/joinForm.do"/>" class="link">회원가입</a>
            </div>
        </form>
    </div>
</div>
</body>

<!-- FontAwesom Icon Free Ver 6.4.0 -->
<link rel="stylesheet" type="text/css" href="${contextPath}/static/js/fontawesome/all.min.css"/>
<script src="${contextPath}/static/js/fontawesome/all.min.js" charset="utf-8"></script>

<!-- JS 임포트 -->
<script src="${contextPath}/static/js/jquery-3.6.4.min.js"></script>
<script src="${contextPath}/static/js/common.js"></script>
<script src="${contextPath}/static/js/guide.js"></script>
</html>
