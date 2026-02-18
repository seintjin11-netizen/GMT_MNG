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
    <title>계정 잠김 해제</title>

    <link rel="stylesheet" href="<c:out value="${contextPath}/static/css/_guide.css"/>" type="text/css"/>
    <link rel="stylesheet" href="<c:out value="${contextPath}/static/css/_client.css"/>" type="text/css"/>
</head>
<body>
<div class="site-wrap login">
    <div class="login-form join">
        <form>
            <div class="member-cont">
                <h2 class="tit">계정 잠김 해제</h2>

                <div class="flex jc-end">
                    <p class="required-ment">필수입력</p>
                </div>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="15%"/>
                            <col width=""/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th><label for="userId" class="required">아이디</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <input type="text" id="userId" name="userId" class="put-basic put-txt size-320"
                                           placeholder=""/>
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
                                <div class="flex flex-wrap jc-start gap5" id="verificationDiv">
                                    <input type="text" id="email" name="email" class="put-basic put-txt size-320"
                                           placeholder=""/>
                                    <button type="button" id="sendCodeBtn" class="btn btn-put" onclick="sendCertCd()">인증번호 전송</button>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /modal-cont -->

            <div class="btn-wrap center gap10">
                <button type="button" onclick="location.href='<c:out value="${contextPath}/ua/ul/loginForm.do"/>'"
                        class="btn btn-page gray">취소
                </button>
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

<script type="text/javascript">
    const userId = $("#userId");
    const name = $("#userNm");
    const phoneNumber = $("#phoneNumber");
    const email = $("#email");
    const form = $("#findPwForm");

    phoneNumber.keyup(function () {
        $(this).val($(this).val().replace(/[^0-9]/g, '')
            .replace(/^(02)(\d{0,3})(\d{0,4})$/, "$1-$2-$3") // 02-xxx-xxxx
            .replace(/^(02)(\d{0,4})(\d{0,4})$/, "$1-$2-$3") // 02-xxxx-xxxx
            .replace(/^(\d{0,3})(\d{0,4})(\d{0,4})$/g, "$1-$2-$3")
            .replace(/(-{1,2})$/g, ""));
    });

    function sendCertCd() {
        if (userId.val() === "") {
            alert("아이디는 필수로 입력되어야 합니다.")
            userId.focus();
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

        if (email.val() === "") {
            alert("이메일은 필수로 입력되어야 합니다.");
            email.focus();
            return;
        }

        $.ajax({
            type: "POST",
            url: "<c:url value="/ua/ul/validateUnlockAccountForm.do"/>",
            contentType: "application/json",
            data: JSON.stringify({
                userId: userId.val(),
                userNm: name.val(),
                phoneNumber: phoneNumber.val().replace(/-/g, ""),
                email: email.val(),
            }),
            success: function (result) {
                if (result.status === "SUCCESS") {
                    userId.prop("readonly", true);
                    name.prop("readonly", true);
                    phoneNumber.prop("readonly", true);
                    email.prop("readonly", true);

                    if ($('#sendCodeBtn').text() === '재전송') {
                        $('#certCd').val('');
                        sendCode();
                        return;
                    }

                    let verifyInput = `
                        <input type="text" id="certCd" name="certCd" class="put-basic put-txt size-320"
                               placeholder="인증번호" maxlength="6"/>
                        <button type="button" class="btn btn-put" onclick="verifyCode()">인증</button>
                        <ul class="unorder-list">
                            <li class="color-orange">인증번호가 전송되었습니다.</li>
                        </ul>
                    `;
                    $('#verificationDiv').append(verifyInput);
                    $("#certCd").keyup(function () {
                        $(this).val($(this).val().replace(/[^0-9]/g, ''));
                    })

                    $('#sendCodeBtn').text('재전송');
                    sendCode();
                }
            },
            error: function (result) {
                if (result.responseJSON.status === 500) {
                    alert("요청처리를 실패하였습니다.");
                    location.reload();
                    return;
                }
                alert(result.responseJSON.message);
            }
        })
    }

    function sendCode() {
        $.ajax({
            type: "POST",
            url: "<c:url value="/ua/ul/createUnlockVerificationCodeAjax.do"/>",
            contentType: "application/json",
            data: JSON.stringify({
                userId: userId.val(),
                userNm: name.val(),
                phoneNumber: phoneNumber.val().replace(/-/g, ""),
                email: email.val(),
            }),
            error: function (result) {
                if (result.responseJSON.status === 500) {
                    alert("요청처리를 실패하였습니다.");
                    location.reload();
                    return;
                }
                alert(result.responseJSON.message);
                location.reload();
            }
        })
    }

    function verifyCode() {
        $.ajax({
            type: "POST",
            url: "<c:url value="/ua/ul/unlockAccountAjax.do"/>",
            contentType: "application/json",
            data: JSON.stringify({
                userId: userId.val(),
                userNm: name.val(),
                phoneNumber: phoneNumber.val().replace(/-/g, ""),
                email: email.val(),
                certCd: $("#certCd").val()
            }),
            success: function (result) {
                if (result.status === "SUCCESS") {
                    alert(result.message);
                    location.href = "<c:url value="/ua/ul/loginForm.do"/>";
                }
            },
            error: function (result) {
                if (result.responseJSON.status === 500) {
                    alert("요청처리를 실패하였습니다.");
                    return;
                }
                alert(result.responseJSON.message);
            }
        })
    }
</script>
</html>
