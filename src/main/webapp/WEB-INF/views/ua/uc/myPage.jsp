<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<style>
    .error-input {
        border: 1px solid red !important;
    }
    .error-message {
        color: red;
        font-size: 12px;
        margin-left: 10px;
        align-self: flex-end;
    }
</style>

<div class="cont-wrap p0">
    <form id="updateForm">
        <div class="detail-cont">
            <div class="cont">
                <h3 class="title-lv3">기본정보</h3>

                <div class="input-form">
                    <table class="grid-list-b type3">
                        <colgroup>
                            <col width="7%"/>
                            <col width="43%"/>
                            <col width="8%"/>
                            <col width="42%"/>
                        </colgroup>
                        <tbody>
                        <tr class="small-pad">
                            <th><label for="" class="">사용자 유형</label></th>
                            <td>운영자</td>
                            <th><label for="phoneNumber" class="required">연락처</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <label>
                                        <input type="text" id="phoneNumber" name="phoneNumber"
                                               class="put-basic put-txt size-230"
                                               placeholder="" maxlength="13"
                                               value=${loginVO.phoneNumber}>
                                    </label>
                                    <span id="phoneNumberError" class="error-message"></span>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th>사용자 그룹</th>
                            <td>Operator</td>
                            <th>접속 기간 제한</th>
                            <td>-</td>
                        </tr>
                        <tr class="small-pad">
                            <th><label for="userId" class="">사용자 ID</label></th>
                            <input type="hidden" id="userId" name="userId" value=${loginVO.userId}>
                            <input type="hidden" id="mdfcnId" name="mdfcnId" value=${loginVO.mdfcnId}>
                            <td>${loginVO.userId}</td>
                            <th><label for="email" class="required">E-Mail</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" id="email" name="email" class="put-basic put-txt size-230"
                                           placeholder=""
                                           value=${loginVO.email}>
                                    <span id="emailError" class="error-message"></span>
                                </div>
                            </td>
                        </tr>
                        <tr class="small-pad">
                            <th><label for="name" class="required">사용자 이름</label></th>
                            <td>
                                <input type="text" id="name" name="name" class="put-basic put-txt size-230"
                                       placeholder=""
                                       value=${loginVO.userNm}>
                            </td>
                            <th>Access Token</th>
                            <td>-</td>
                        </tr>
                        <tr>
                            <th>서비스 이름</th>
                            <td colspan="<c:out value="${fn:length(serviceList)}"/>">
                                <c:choose>
                                    <c:when test="${empty serviceList}">
                                        이용 가능한 서비스가 존재하지 않습니다.
                                    </c:when>
                                    <c:otherwise>
                                        <c:forEach var="item" items="${serviceList}" varStatus="status">
                                            <c:out value="${item.srvcNm}"/><c:if test="${!status.last}">, </c:if>
                                        </c:forEach>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /cont -->
        </div>
    </form>
</div>
<!-- .cont-wrap -->

<div class="page-btn-wrap">
    <button type="button" onclick="withdraw()" class="btn btn-page red">탈퇴</button>
    <button type="button" class="btn btn-page blue btn-popopen1">비밀번호 변경</button>
    <button type="button" onclick="updateInfo()" class="btn btn-page blue">수정</button>
</div>

<!-- 모달(레이어) 팝업 : 기본크기 -->
<article class="modal-wrap layerpop1">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body">
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3">비밀번호변경</h3>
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
                            <th><label for="currentPassword" class="required">현재 비밀번호</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <label>
                                        <input type="password" id="currentPassword" class="put-basic put-txt size-230"
                                               placeholder=""/>
                                    </label>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="chgPassword" class="required">새 비밀번호</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <label>
                                        <input type="password" id="chgPassword" class="put-basic put-txt size-230"
                                               placeholder=""/>
                                    </label>
                                    <ul class="unorder-list">
                                        <li class="color-orange">8~20자 영문, 숫자, 특수문자 사용 가능</li>
                                    </ul>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="cfmPassword" class="required">새 비밀번호 확인</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <label>
                                        <input type="password" id="cfmPassword" class="put-basic put-txt size-230"
                                               placeholder=""/>
                                    </label>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /modal-cont -->
        </form>

        <footer class="modal-footer btn-wrap center gap10">
            <button type="button" class="btn btn-page gray btn-close">취소</button>
            <button type="button" class="btn btn-page navy" onclick="updatePassword()">변경</button>
        </footer>
    </div>
</article>

<%
    // 세션에 메시지가 존재한다면 알림창을 표시한다.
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
        checkPhoneNumberIsEmpty();
        checkEmailIsEmpty();
        const phoneNumber = $("#phoneNumber");

        const formattedNumber = phoneNumber.val().replace(/[^0-9]/g, '')
            .replace(/^(02)(\d{3,4})(\d{4})$/, "$1-$2-$3")
            .replace(/^(\d{3})(\d{4})(\d{4})$/, "$1-$2-$3");

        phoneNumber.val(formattedNumber);
    });

    function checkPhoneNumberIsEmpty() {
        const phoneNumber = $("#phoneNumber");
        const phoneNumberError = $("#phoneNumberError");

        if (phoneNumber.val() === "") {
            phoneNumber.addClass("error-input");
            phoneNumberError.html("연락처가 없으면 아이디/비밀번호 찾기를 이용할 수 없습니다.");
        } else {
            phoneNumber.removeClass("error-input");
            phoneNumberError.html("");
        }
    }

    function checkEmailIsEmpty() {
        const email = $("#email");
        const emailError = $("#emailError");

        if (email.val() === "") {
            email.addClass("error-input");
            emailError.html("이메일이 없으면 아이디/비밀번호 찾기를 이용할 수 없습니다.");
        } else {
            email.removeClass("error-input");
            emailError.html("");
        }
    }

    // 기본 모달팝업
    modalpopUp($(".layerpop1"), $(".btn-popopen1"));

    $("#phoneNumber").keyup(function () {
        $(this).val($(this).val().replace(/[^0-9]/g, '')
            .replace(/^(02)(\d{0,3})(\d{0,4})$/, "$1-$2-$3") // 02-xxx-xxxx
            .replace(/^(02)(\d{0,4})(\d{0,4})$/, "$1-$2-$3") // 02-xxxx-xxxx
            .replace(/^(\d{0,3})(\d{0,4})(\d{0,4})$/g, "$1-$2-$3")
            .replace(/(-{1,2})$/g, ""));
        checkPhoneNumberIsEmpty();
    })

    $("#email").keyup(function () {
        checkEmailIsEmpty();
    })

    const userId = $("#userId");
    const name = $("#name");

    // 사용자 정보 수정
    function updateInfo() {
        const phoneNumber = $("#phoneNumber");
        const email = $("#email");
        const mdfcnId = $("#mdfcnId");

        if (name.val() === "") {
            alert("이름은 필수로 입력되어야 합니다.")
            name.focus();
            return;
        }

        if (phoneNumber.val() === "") {
            alert("연락처는 필수로 입력되어야 합니다.")
            phoneNumber.focus();
            return;
        }

        if (email.val() === "") {
            alert("이메일은 필수로 입력되어야 합니다.")
            email.focus();
            return;
        }

        if (confirm("정보를 수정하시겠습니까?")) {
            $.ajax({
                type: "POST",
                url: "${contextPath}/ua/uc/updateUserInfo.do",
                contentType: 'application/json',
                data: JSON.stringify({
                    userId: userId.val(),
                    name: name.val(),
                    phoneNumber: phoneNumber.val().replace(/-/g, ""),
                    email: email.val(),
                    mdfcnId: mdfcnId.val()
                }),
                success: function (result) {
                    alert(result.message);
                    window.location.reload();
                },
                error: function (result) {
                    const response = result.responseJSON;
                    if (response.code === 400) {
                        alert(response.message);
                        return;
                    }
                    // BindException 에러 메시지의 첫 번째 에러를 파싱하여 알림을 표시한다.
                    const firstMessage = response.message.split(",")[0].trim();
                    const parts = firstMessage.split(" ");
                    const message = parts.join(" ");
                    alert(message);
                }
            })
        }
    }

    const currentPassword = $("#currentPassword");
    const chgPassword = $("#chgPassword");
    const cfmPassword = $("#cfmPassword");

    // FE 에서 1차 검증을 한다.
    function updatePassword() {
        if (isPasswordInvalid(currentPassword)) {
            alertAndClearPassword(currentPassword);
            return;
        }

        if (isPasswordInvalid(chgPassword)) {
            alertAndClearPassword(chgPassword);
            return;
        }

        if (isPasswordInvalid(cfmPassword)) {
            alertAndClearPassword(cfmPassword);
            return;
        }

        if (chgPassword.val() !== cfmPassword.val()) {
            alert("변경할 비밀번호가 일치하지 않습니다.");
            cfmPassword.val('');
            return;
        }

        currentPassword.val(encryptPwd(currentPassword.val(), userId.val()));
        chgPassword.val(encryptPwd(chgPassword.val(), userId.val()));
        cfmPassword.val(encryptPwd(cfmPassword.val(), userId.val()));

        $.ajax({
            type: "POST",
            url: "${contextPath}/ua/uc/updatePassword.do",
            contentType: 'application/json',
            data: JSON.stringify({
                currentPassword: currentPassword.val(),
                chgPassword: chgPassword.val(),
                cfmPassword: cfmPassword.val()
            }),
            success: function (result) {
                alert(result.message);
                window.location.href = "${contextPath}/ua/ul/actionLogout.do"
            },
            error: function (result) {
                alert(result.responseJSON.message);
                clearAllPasswordInput();
            }
        })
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

    function clearAllPasswordInput() {
        currentPassword.val('');
        chgPassword.val('');
        cfmPassword.val('');
        currentPassword.focus();
    }

    // 계정 탈퇴
    function withdraw() {
        if (confirm("탈퇴 하시겠습니까?\n관련 데이터는 삭제되지 않습니다.")) {
            $.ajax({
                type: "POST",
                url: "${contextPath}/ua/uc/withdraw.do",
                contentType: 'application/json',
                data: JSON.stringify({
                    userId: userId.val(),
                    name: name.val()
                }),
                success: function (result) {
                    alert(result.message);
                    window.location.href = "${contextPath}/ua/ul/loginForm.do"
                }
            })
        }
    }

</script>
