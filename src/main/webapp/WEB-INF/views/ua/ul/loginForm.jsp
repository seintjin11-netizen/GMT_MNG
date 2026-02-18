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
    <title>로그인</title>

    <link rel="stylesheet" href="<c:out value="${contextPath}/static/css/_guide.css"/>" type="text/css"/>
    <link rel="stylesheet" href="<c:out value="${contextPath}/static/css/_client.css"/>" type="text/css"/>
</head>
<body>
<div class="site-wrap login">
    <div class="login-form">
        <form id="loginForm" action="<c:out value="${contextPath}/ua/ul/actionLogin.do"/>" method="POST">
            <div class="logo"><img src="<c:out value="${contextPath}/static/img/login-logo.png"/>" alt="EyesBox V2.0 IoT플랫폼"/></div>
            <div class="login-wrap">
                <label>
                    <input type="text" id="userId" name="userId" class="put-basic put-login" placeholder="계정명을 입력하세요." value=""/>
                </label>
                <label>
                    <input type="password" id="password" name="password" class="put-basic put-login"
                           placeholder="패스워드를 입력하세요." value=""/>
                </label>
                <button type="button" onclick="userLogin()" class="btn btn btn-basic blue btn-login">로그인</button>
            </div>

            <div class="bottom">
                <div class="left">
                    <%--<a href="<c:out value="${contextPath}/ua/ul/findIdForm.do"/>" class="link">아이디 찾기</a>
                    <a href="<c:out value="${contextPath}/ua/ul/findPwForm.do"/>" class="link">비밀번호 찾기</a>
                    <a href="<c:out value="${contextPath}/ua/ul/unlockAccountForm.do"/>" class="link">계정 잠김 해제</a>--%>
                </div>
                <a href="<c:out value="${contextPath}/ua/ur/joinForm.do"/>" class="link">회원가입</a>
            </div>
        </form>
    </div>
</div>

<!-- FontAwesome Icon Free Ver 6.4.0 -->
<link rel="stylesheet" type="text/css" href="<c:out value="${contextPath}/static/js/fontawesome/all.min.css"/>"/>
<script src="<c:out value="${contextPath}/static/js/fontawesome/all.min.js"/>" charset="utf-8"></script>

<!-- Import JS -->
<script src="<c:out value="${contextPath}/static/js/jquery-3.6.4.min.js"/>"></script>
<script src="<c:out value="${contextPath}/static/js/common.js"/>"></script>
<script src="<c:out value="${contextPath}/static/js/guide.js"/>"></script>

<!-- Crypto JS -->
<script src="<c:out value="${contextPath}/static/js/cryptojs/core.js"/>"></script>
<script src="<c:out value="${contextPath}/static/js/cryptojs/sha256.js"/>"></script>

<%
    // 세션에 로그인 실패 메시지가 존재한다면 알림창을 표시한다.
    String message = String.valueOf(session.getAttribute("message"));
    if (!message.equals("null") && !message.trim().isEmpty()) {
        session.removeAttribute("message");
%>
<script>
    alert("<%= message %>")
</script>
<%
    }
%>

<script type="text/javascript">
    $(document).ready(function () {
        // 로그인 폼 내부에서 엔터로 로그인이 가능하게 한다.
        $(".login-wrap").on("keyup", function (key) {
            if (key.keyCode === 13) {
                userLogin();
            }
        });
    });

    function userLogin() {

        const idRegex = /^[a-zA-Z]+[a-zA-Z0-9]{5,19}$/g;
        const userId = $("#userId");
        const password = $("#password");
        if (!idRegex.test(userId.val())) {
            alert("아이디는 영문자로 시작하는 6~20자 영문자 또는 숫자이어야 합니다.");
            userId.focus();
            return;
        }

        if (password.val() === '') {
            alert('비밀번호는 필수 입력값입니다.');
            password.focus();
            return false;
        }

        if (password.val().length < 8 || password.val().length > 20) {
            alert('비밀번호는 8글자 이상 20글자 이하여야 합니다.');
            password.val('');
            password.focus();
            return false;
        }

        // 비밀번호 암호화
        password.val(encryptPwd(password.val(), userId.val()));
        $("#loginForm").submit();
    }
</script>
</body>
</html>
