<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>시스템관리-사용자정보관리 상세</title>
</head>
<body>
<!-- container START -->
    <div class="contents">

        <div class="cont-wrap p0">
            <form name="frm">
                <div class="detail-cont">
                    <div class="cont">
                        <h3 class="title-lv3">사용자 기본정보</h3>
                        <div class="input-form">
                            <table class="grid-list-b type3">
                                <colgroup>
                                    <col width="7%" />
                                    <col width="43%" />
                                    <col width="8%" />
                                    <col width="42%" />
                                </colgroup>
                                <tbody>
                                <tr class="small-pad">
                                    <th><label for="" class="">사용자 유형</label></th>
                                    <td>${userManageVO.authrtNm}</td>
                                    <th>활성화</th>
                                    <td>
                                        <div class="btn-switch-wrap">
                                            <input type="checkbox" id="switch-1"
                                                ${userManageVO.sttsCd eq 'ACTIVATE' ? 'checked="checked"' : ''} />
                                            <label for="switch-1" class="switch-label"></label>
                                        </div>
                                    </td>
                                </tr>
                                <tr class="small-pad">
                                    <th>사용자 그룹</th>
                                    <td>Operator</td>
                                    <th><label for="telNo" class="">연락처</label></th>
                                    <td>
                                        <div class="flex jc-start">
                                            <input type="text" id="telNo" class="put-basic put-txt size-230" placeholder="" maxlength="13" value="${userManageVO.telNo != null ? userManageVO.telNo : ''}" />
                                        </div>
                                    </td>
                                    <%--<th>접속 기간 제한</th>--%>
                                    <%--<td>
                                        <div class="flex jc-start radio-wrap">
                                            <span>
                                            <input type="radio" name="radio4" id="radio-41" class="put-radio" checked />
                                            <label for="radio-41" class="radio-label">미사용</label>
                                            </span>

                                            <span>
                                                <input type="radio" name="radio4" id="radio-42" class="put-radio" />
                                                <label for="radio-42" class="radio-label">사용</label>
                                            </span>
                                            <div class="flex jc-start date-wrap gap5">
                                                <input type="date" id="" class="put-basic put-txt size-130" placeholder="" disabled />
                                                <span class="put-between">~</span>
                                                <input type="date" id="" class="put-basic put-txt size-130" placeholder="" disabled />
                                            </div>
                                        </div>
                                    </td>--%>
                                </tr>
                                <tr class="small-pad">
                                    <th><label for="" class="">사용자 ID</label></th>
                                    <td id="userId">${userManageVO.userId}</td>

                                    <th><label for="" class="">E-Mail</label></th>
                                    <td>
                                        <div class="flex jc-start">
                                            <input type="text" id="emlAddr" class="put-basic put-txt size-230" placeholder="" value="${userManageVO.emlAddr  != null ? userManageVO.emlAddr : ''}"} />
                                        </div>
                                    </td>
                                </tr>
                                <tr>
                                    <th>사용자 이름</th>
                                    <td id="userNm">${userManageVO.userNm}</td>
                                    <th>Access Token</th>
                                    <td>-</td>
                                </tr>
                                <tr>
                                    <th>서비스 이름</th>
                                    <td colspan="4">
                                        <%--<div>
                                            <c:set var="count" value="0"/>
                                            <c:forEach var="service" items="${serviceList}" varStatus="status">
                                                <c:if test="${status.index % 5 == 0}">
                                                    <div class="check-wrap">
                                                </c:if>

                                                <input type="checkbox" name="" id="chk-${service.srvcId}" class="put-check">
                                                <label for="chk-${service.srvcId}" class="check-label">${service.srvcNm}</label>

                                                <c:if test="${status.index % 5 == 4 or status.last}">
                                                    </div>
                                                </c:if>
                                            </c:forEach>
                                        </div>--%>
                                            <div style="display: flex; flex-wrap: wrap">
                                                <c:forEach var="service" items="${serviceList}" varStatus="status">
                                                    <div class="check-wrap mr15">
                                                        <!-- Check if service.srvcId exists in userSrvcList -->
                                                        <input type="checkbox" name="serviceCheckbox" id="chk-${service.srvcId}" class="put-check"
                                                        <c:forEach var="userService" items="${userManageVO.userSrvcList}">
                                                        <c:if test="${userService.srvcId == service.srvcId}">
                                                               checked
                                                        </c:if>
                                                        </c:forEach>
                                                        >
                                                        <label for="chk-${service.srvcId}" class="check-label">${service.srvcNm}</label>
                                                    </div>
                                                </c:forEach>
                                            </div>
                                    </td>
                                </tr>
                                </tbody>
                            </table>
                        </div>
                    </div>
                    <!-- /cont -->

                    <div class="cont">
                        <h3 class="title-lv3">로그인 이력</h3>

                        <table class="grid-list-b td-center">
                            <colgroup>
                                <col width="33%" />
                                <col width="33%" />
                                <col width="33%" />
                            </colgroup>
                            <thead>
                            <tr>
                                <th>로그인 일시</th>
                                <th>접속IP</th>
                                <th>접속 브라우저</th>
                            </tr>
                            </thead>
                            <tbody>

                            </tbody>
                        </table>

                        <!-- pagination START -->
                        <div class="pagination">
                            ${pagination}
                        </div>
                        <!-- /pagination END -->
                    </div>
                    <!-- /cont -->
                </div>
            </form>
        </div>
        <!-- .cont-wrap -->

        <div class="page-btn-wrap">
            <button type="button" class="btn btn-page red" onclick="deleteUser()">탈퇴</button>
            <button type="button" class="btn btn-page blue btn-popopen1">비밀번호 변경</button>
            <button type="button" class="btn btn-page blue" onclick="updateUserInfo()">수정</button>
            <button type="button" class="btn btn-page gray" onclick="fnList()">목록</button>
        </div>

        <form id="listFrm" name="listFrm" method="post">
            <input type="hidden" name="pageIndex" value="<c:out value="${searchVO.pageIndex }"/>"/>
            <input type="hidden" name="searchCondition" value="<c:out value="${searchVO.searchCondition }"/>"/>
            <input type="hidden" name="searchKeyword" value="<c:out value="${searchVO.searchKeyword }"/>"/>
            <input type="hidden" name="searchSttsCd" value="<c:out value="${searchVO.searchSttsCd }"/>"/>
            <input type="hidden" name="pageUnit" value="<c:out value="${searchVO.pageUnit }"/>"/>
        </form>
    </div>
<!-- 모달(레이어) 팝업 : 기본크기 -->
<article class="modal-wrap layerpop1">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼" />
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
                            <col width="20%" />
                            <col width="" />
                        </colgroup>
                        <tbody>
                        <%--<tr>
                            <th><label for="" class="required">현재 비밀번호</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="password" id="" class="put-basic put-txt size-230" placeholder="" />
                                </div>
                            </td>
                        </tr>--%>
                        <tr>
                            <th><label for="chgPassword" class="required">새 비밀번호</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <input type="password" id="chgPassword" class="put-basic put-txt size-230" placeholder="" />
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
                                    <input type="password" id="cfmPassword" class="put-basic put-txt size-230" placeholder="" />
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
            <button type="button" class="btn btn-page navy" onclick="updatePass()">등록</button>
        </footer>
    </div>
</article>
<!-- /container END -->
</body>
<script>
    $(document).ready(function() {
        fnLoginHistoryList(1);
        modalpopUp($(".layerpop1"), $(".btn-popopen1"));
        $("#telNo").on("keyup", function() {
            let telNo = $(this).val().replace(/[^0-9]/g, ""); // 숫자만 남기기
            if (telNo.length > 3 && telNo.length <= 7) {
                telNo = telNo.replace(/(\d{3})(\d+)/, "$1-$2");
            } else if (telNo.length > 7) {
                telNo = telNo.replace(/(\d{3})(\d{4})(\d+)/, "$1-$2-$3");
            }
            $(this).val(telNo); // 하이픈 추가된 값 설정
        });
    });

    const userId = "${userManageVO.userId}";
    function fnLoginHistoryList(pageNo){
        //var userId = "${userManageVO.userId}";
        data ={
            userId :userId,
            pageIndex :pageNo,
        }
        $.ajax({
            url: "${contextPath}/ss/am/selectLoginHistoryListAjax.do",
            type: 'POST',
            contentType: 'application/json',
            data: JSON.stringify(data),
            dataType: 'json',
            success: function (res) {
                let row = ``;
                if(res.loginHistoryList.length > 0 && res.loginHistoryList){
                    res.loginHistoryList.forEach((item, index) => {
                        row += `
                    <tr>
                        <td>\${item.lgnDt}</td>
                        <td>\${item.lgnIp}</td>
                        <td>\${item.lgnBrwsr}</td>
                    </tr>`;
                    })
                }else {
                    row += `
                    <tr>
                        <td colspan="3" style="text-align:center; padding: 10px;">데이터가 존재하지 않습니다.</td>
                    </tr>
                    `;
                }
                $(".td-center tbody").html(row);
                $(".pagination").html(res.pagination);
            },error: function(e) {
                console.log(e);
            }
        });
    }

    function fnPaging(pageNo) {
        fnLoginHistoryList(pageNo);
    }

    function updateUserInfo(){
        let switchStatus = $("#switch-1").prop("checked") ? 'ACTIVATE' : 'DEACTIVATE';
        let userSrvcList = [];
        let serviceCheckboxes = $('input[name="serviceCheckbox"]:checked');
        serviceCheckboxes.each(function() {
            userSrvcList.push({
                srvcId: this.id.replace('chk-', ''),
                userId: userId
            });
        });
        if (userSrvcList.length === 0) {
            alert("서비스는 필수로 선택되어야 합니다.");
            return;
        }
        const telNoValue = $("#telNo");
        let telNo = telNoValue.val();

        if (!/^01[016789]-\d{3,4}-\d{4}$/.test(telNo)) {
            alert("올바르지 않은 연락처 형식입니다.");
            telNoValue.focus();
            return;
        }
        const emlAddr= $("#emlAddr");

        if (telNo === "") {
            alert("연락처는 필수로 입력되어야 합니다.")
            $("#telNo").focus();
            return;
        }

        if (emlAddr.val() === "") {
            alert("이메일은 필수로 입력되어야 합니다.")
            emlAddr.focus();
            return;
        }
        let data = {
            userId: userId,
            telNo: telNo.replace(/-/g, ''),
            emlAddr: emlAddr.val(),
            sttsCd: switchStatus,
            userSrvcList: userSrvcList
        };

        if (confirm("<spring:message code="modify.confirm"/>")){
            $.ajax({
                url: "${contextPath}/ss/um/ManageUpdateUserInfo.do",
                type: 'POST',
                contentType: 'application/json',
                data: JSON.stringify(data),
                success: function (res) {
                    window.location.reload();
                },
                error: function (e) {
                    alert(e.responseJSON.message);
                }
            })
        }
    }

    function deleteUser(){
        let data = {
            userId: userId,
            name: $("#userNm").text()
        }
        if (confirm("탈퇴 하시겠습니까?")){
            $.ajax({
                type: "POST",
                url: "${contextPath}/ua/uc/withdraw.do",
                contentType: 'application/json',
                data: JSON.stringify(data),
                success: function (result) {
                    alert(result.message);
                    if(userId === "${loginUser}"){
                        window.location.href = "${contextPath}/ua/ul/actionLogout.do"
                     }else{
                        window.location.href = "${contextPath}/ss/um/selectUserManageListView.do"

                    }
                }
            })
        }
    }
    function userPasswordInit(){
        let initPass = encryptPwd("${initPw}",userId);
        let data ={};
        data.userId = userId;
        data.pswdEncpt =initPass;
        $.ajax({
            type: "POST",
            url: "${contextPath}/ss/um/updateUserPasswordInitl.do",
            contentType: 'application/json',
            data: JSON.stringify(data),
            success: function (result) {
                alert(result.message);
            },
            error: function (e) {
                console.log(e);
            }
        });
    }
    const chgPassword = $("#chgPassword");
    const cfmPassword = $("#cfmPassword");

    function updatePass(){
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
        chgPassword.val(encryptPwd(chgPassword.val(), userId));
        cfmPassword.val(encryptPwd(cfmPassword.val(), userId));

        $.ajax({
            type: "POST",
            url: "${contextPath}/ss/um/ManageUpdateUserPassword.do",
            contentType: 'application/json',
            data: JSON.stringify({
                chgPassword: chgPassword.val(),
                cfmPassword: cfmPassword.val(),
                userId: userId
            }),
            success: function (result) {
                alert(result.message);
                $('.layerpop1').fadeOut();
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
        chgPassword.val('');
        cfmPassword.val('');
        chgPassword.focus();
    }
    function fnList(){
        document.listFrm.action = "<c:url value='/ss/um/selectUserManageListView.do'/>";
        document.listFrm.submit();
    }
</script>
</html>
