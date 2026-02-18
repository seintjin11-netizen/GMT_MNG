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
    <title>비밀번호찾기</title>

    <link rel="stylesheet" href="<c:out value="${contextPath}/static/css/_guide.css"/>" type="text/css"/>
    <link rel="stylesheet" href="<c:out value="${contextPath}/static/css/_client.css"/>" type="text/css"/>
</head>
<body>
<div class="site-wrap login">
    <div class="login-form join">
        <form id="findPwForm" action="<c:out value="${contextPath}/ua/ul/findPwResult.do"/>" method="POST">
            <div class="member-cont">
                <h2 class="tit">비밀번호 찾기</h2>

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
                            <th><label for="email" class="required">E-Mail</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <input type="text" id="email" name="email" class="put-basic put-txt size-320"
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
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /modal-cont -->

            <div class="btn-wrap center gap10">
                <button type="button" onclick="location.href='${contextPath}/ua/ul/loginForm.do'"
                        class="btn btn-page gray">취소
                </button>
                <button type="button" onclick="findPw()" class="btn btn-page navy">확인</button>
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

<!-- Crypto JS -->
<script src="${contextPath}/static/js/cryptojs/core.js"></script>
<script src="${contextPath}/static/js/cryptojs/sha256.js"></script>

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

    function findPw() {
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
            url: "${contextPath}/ua/ul/validateFindPwForm.do",
            contentType: "application/json",
            data: JSON.stringify({
                userId: userId.val(),
                userNm: name.val(),
                phoneNumber: phoneNumber.val().replace(/-/g, ""),
                email: email.val(),
            }),
            success: function (result) {
                if (result.status === "SUCCESS") {
                    $("#tempPswd").remove();
                    $("#pswdEncpt").remove();
                    const input = $("<input>")
                        .attr("type", "hidden")
                        .attr("id", "tempPswd")
                        .attr("name", "tempPswd")
                        .val(generatePassword());
                    form.append(input);

                    const pswdEncptInput = $("<input>")
                        .attr("type", "hidden")
                        .attr("id", "pswdEncpt")
                        .attr("name", "pswdEncpt")
                        .val(encryptPwd($("#tempPswd").val(), userId.val()));
                    form.append(pswdEncptInput);
                    $("#pswdEncpt").val(encryptPwd($("#tempPswd").val(), userId.val()));
                    $("#findPwForm").submit();
                }
            },
            error: function (result) {
                alert(result.responseJSON.message);
            }
        })
    }
</script>
</html>
