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
    <title>회원가입</title>

    <link rel="stylesheet" href="<c:out value="${contextPath}/static/css/_guide.css"/>" type="text/css"/>
    <link rel="stylesheet" href="<c:out value="${contextPath}/static/css/_client.css"/>" type="text/css"/>
</head>
<body>
<div class="site-wrap login">
    <div class="login-form join">
        <form>
            <div class="member-cont">
                <h2 class="tit">사용자 회원가입</h2>

                <div class="flex jc-end">
                    <p class="required-ment">필수입력</p>
                </div>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="20%"/>
                            <col width=""/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th><label for="userId" class="required">ID</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <input type="text" id="userId" name="userId" class="put-basic put-txt size-320"
                                           placeholder=""/>
                                    <button type="button" onclick="checkIdDuplicate()" class="btn btn-put">중복확인</button>

                                    <ul class="unorder-list">
                                        <li>아이디는 영문자로 시작하는 6~20자의 영문자 또는 숫자여야 합니다.</li>
                                    </ul>
                                </div>
                            </td>
                        </tr>

                        <tr>
                            <th><label for="pswdEncpt" class="required">비밀번호</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <input type="password" id="pswdEncpt" name="pswdEncpt"
                                           class="put-basic put-txt size-320" placeholder=""/>
                                    <ul class="unorder-list">
                                        <li>비밀번호는 영문자, 숫자 또는 특수문자를 포함한 8글자 이상이어야 합니다.</li>
                                    </ul>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="cfmPassword" class="required">비밀번호 확인</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="password" id="cfmPassword" name="cfmPassword"
                                           class="put-basic put-txt size-320" placeholder=""/>
                                </div>
                            </td>
                        </tr>

                        <tr>
                            <th><label for="userNm" class="required">이름</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <input type="text" id="userNm" name="userNm" class="put-basic put-txt size-320"
                                           placeholder=""/>
                                </div>
                            </td>
                        </tr>

                        <tr>
                            <th><label for="phoneNumber" class="required">연락처</label></th>
                            <td>
                                <div class="flex jc-start flex-wrap gap5">
                                    <input type="text" id="phoneNumber" name="phoneNumber"
                                           class="put-basic put-txt size-320" placeholder="" maxlength="13"/>
                                    <ul class="unorder-list">
                                        <li>연락처는 최대 11자리까지 입력할 수 있습니다.</li>
                                    </ul>
                                </div>
                            </td>
                        </tr>

                        <tr>
                            <th><label for="email" class="required">E-Mail</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <input type="text" id="email" name="email" class="put-basic put-txt size-320"
                                           placeholder=""/>
                                </div>
                            </td>
                        </tr>

                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /modal-cont -->

            <div class="btn-wrap center gap10">
                <button type="button" onclick="location.href='${contextPath}/ua/ul/loginForm.do'"
                        class="btn btn-page gray">취소
                </button>
                <button type="button" onclick="userJoin()" class="btn btn-page navy">가입</button>
            </div>

            <div class="bottom">
                <div class="left">
                    <%--<a href="<c:out value="${contextPath}/ua/ul/findIdForm.do"/>" class="link">아이디 찾기</a>
                    <a href="<c:out value="${contextPath}/ua/ul/findPwForm.do"/>" class="link">비밀번호 찾기</a>
                    <a href="<c:out value="${contextPath}/ua/ul/unlockAccountForm.d7o"/>" class="link">계정 잠김 해제</a>--%>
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

<!-- Crypto JS -->
<script src="${contextPath}/static/js/cryptojs/core.js"></script>
<script src="${contextPath}/static/js/cryptojs/sha256.js"></script>

<script type="text/javascript">
    const userId = $("#userId");
    const phoneNumber = $("#phoneNumber");
    const email = $("#email");
    let flagIdDuplicate = false;

    phoneNumber.keyup(function () {
        $(this).val($(this).val().replace(/[^0-9]/g, '')
            .replace(/^(02)(\d{3,4})(\d{4})$/, "$1-$2-$3") // 02-xxx-xxxx
            .replace(/^(0\d{2})(\d{3,4})(\d{4})$/, "$1-$2-$3") // 02-xxxx-xxxx
            .replace(/^(\d{3})(\d{3,4})(\d{4})$/, "$1-$2-$3")
            .replace(/-$/g, ""));
    })

    function userJoin() {
        const password = $("#pswdEncpt");
        const cfmPassword = $("#cfmPassword");
        const name = $("#userNm");

        if (userId.val() === "") {
            alert("아이디는 필수로 입력되어야 합니다.");
            userId.focus();
            return;
        }

        if (isPasswordInvalid(password)) {
            alertAndClearPassword(password);
            password.focus();
            return;
        }

        if (isPasswordInvalid(cfmPassword)) {
            alertAndClearPassword(cfmPassword);
            cfmPassword.focus();
            return;
        }

        if (name.val() === "") {
            alert("이름은 필수로 입력되어야 합니다.");
            name.focus();
            return;
        }

        if (phoneNumber.val() === "") {
            alert("연락처는 필수로 입력되어야 합니다.");
            phoneNumber.focus();
            return;
        }

        if (isPhoneNumberInvalid(phoneNumber)) {
            alert("올바르지 않은 연락처 형식입니다.");
            return;
        }

        if (email.val() === "") {
            alert("이메일은 필수로 입력되어야 합니다.");
            email.focus();
            return;
        }

        if (!flagIdDuplicate) {
            alert("아이디 중복 검사가 되지 않았습니다.");
            return;
        }

        if (password.val() !== cfmPassword.val()) {
            alert("비밀번호가 일치하지 않습니다.");
            cfmPassword.val('');
            cfmPassword.focus();
            return;
        }

        $.ajax({
            type: "POST",
            url: "${contextPath}/ua/ur/registration.do",
            contentType: 'application/json',
            data: JSON.stringify({
                userId: userId.val(),
                pswdEncpt: encryptPwd(password.val(), userId.val()),
                userNm: name.val(),
                regId: userId.val(),
                phoneNumber: phoneNumber.val().replace(/-/g, ""),
                email: email.val()
            }),
            success: function (result) {
                alert(result.message);
                window.location.href = "${contextPath}/ua/ul/loginForm.do";
            },
            error: function (result) {
                alert(result.responseJSON.message);
            }
        })
    }

    function checkIdDuplicate() {
        if (userId.val() === "") {
            alert("아이디는 필수로 입력되어야 합니다.");
            userId.focus();
            return;
        }

        $.ajax({
            type: "POST",
            url: "${contextPath}/ua/ur/checkId.do",
            contentType: 'application/json',
            data: JSON.stringify({
                userId: userId.val()
            }),
            success: function (result) {
                alert(result.message);
                flagIdDuplicate = true;
                userId.prop('readonly', true);
                userId.css('background-color', '#f5f5f5');
            },
            error: function (result) {
                alert(result.responseJSON.message);
                userId.val('');
                userId.focus();
            }
        })
    }

    function isPhoneNumberInvalid(phoneNumber) {
        const regex = /^(0\d{1,2})[- ](\d{3,4})[- ](\d{4})$/;
        return !regex.test(phoneNumber.val());
    }

    function isPasswordInvalid(password) {
        const regex = /^(?=.*[a-zA-Z])(?=.*[0-9!@#$%]).{8,}$/;
        return !regex.test(password.val());
    }

    function alertAndClearPassword(password) {
        alert("비밀번호는 영문자, 숫자 또는 특수문자를 포함한 8글자 이상이어야 합니다.");
        password.val('');
        password.focus();
    }
</script>
</html>
