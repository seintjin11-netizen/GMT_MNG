

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>
<script>
    $(document).ready(function() {

        var firstMenuId = $(".depth1 .name").first().attr("id");
        if (firstMenuId) {
            detailMenu(document.getElementById(firstMenuId));
        }
    });

    function detailMenu(dataId){
        let menuid = dataId.id;
        $(".put-check").prop('checked', false);
        $.ajax({
            url: "${contextPath}/ss/ma/selectMenuDetail.do",
            type: "POST",
            data: { menuid: menuid },
            success: function(res) {
                for (let key in res.menuDtail) {
                    if (key === "menuIndctYn") {
                        if (res.menuDtail[key] === 'Y') {
                            $("#radio-41").prop('checked', true);
                        } else {
                            $("#radio-42").prop('checked', true);
                        }
                    }else if (key === "authrtCd") {

                        if (res.menuDtail[key] !== null && res.menuDtail[key] !== "") {
                            var authrtList = res.menuDtail[key].split(",");
                            authrtList.forEach(function(authrtCd) {
                                var checkbox = $("#" + authrtCd);
                                if (checkbox.length > 0) {
                                    checkbox.prop('checked', true);
                                }
                            });
                        }else{
                            $(".put-check").prop('checked', false);
                        }
                    }
                    else if (key === "menuSn") {
                        $("#"+key).val(res.menuDtail[key]);
                    } else {
                        $("#"+key).val(res.menuDtail[key]);
                    }
                }
            },
            error: function(error) {
                console.log(error);
            }
        });
    }

    function processCmmnMenu(){
        /*if($("#upMenuId").val() === "#"){
            alert("하위메뉴를 선택해주세요.");
            return;
        }*/
        var authorList = [];
        $('.put-check:checked').each(function() {
            authorList.push($(this).attr('id'));
        });
        if(authorList.length === 0){
            alert("권한을 선택해주세요.");
            return;
        }
        let menuId = $('#menuId').val();
        data = {};
        data.menuId = menuId;
        data.menuNm = $('#menuNm').val();
        data.menuSn = $('#menuSn').val();
        data.upMenuId = $('#upMenuId').val();
        data.menuIndctYn = $('input[type=radio]:checked').val();
        data.menuUrl = $('#menuUrl').val();
        data.authorList = authorList;

        $.ajax({
            url: '${contextPath}/ss/ma/processCmmnMenu.do',
            type: 'POST',
            contentType: 'application/json',
            data: JSON.stringify(data),
            success: function(res) {
                if(res.result === "success"){
                    if(menuId && menuId.trim() !== "") {
                        alert('<spring:message code="modify.confirm.success"/>');
                    } else {
                        alert('<spring:message code="add.confirm.success"/>');
                    }
                    location.reload();
                }
            },
            error: function(error) {
                console.error( error);
            }
        });
    }


    function insertFrom(){
        //depth4에서 데이터 선택하면 리턴
        let menuId = $("#menuId").val();

        // Check if the selected menu is from depth4
        if ($("#" + menuId).closest("ul").hasClass("depth4")) {
            alert('추가 불가능 메뉴입니다.');
            return;
        }
        $("#upMenuId").val(menuId);
        $("#upMenuNm").val($("#menuNm").val());
        /*if($("#upMenuId").val() === "#"){
            alert("하위메뉴를 선택해주세요.");
            return;
        }*/
        /*var targetSpan = $("#" + menuId);
        if (targetSpan.length > 0) {
            var parentLi = targetSpan.closest("li");
            var depth3List = parentLi.find(".depth3");

            if (depth3List.length > 0) {
                var depth3Items = depth3List.find("li");
            }
            if (depth3List.length === 0) {

            }
        }*/
        $("#menuId").val("");
        $("#menuNm").val("");
        $("#menuSn").val("1");
        $("#menuUrl").val("");
        $("#radio-41").prop('checked', true);
        $("input[name='chk-122']").prop('checked', false);
    }

    function deleteMenu(){
        if($("#upMenuId").val() === "#"){
            alert("최상단 메뉴는 불가능한 메뉴입니다.");
            return;
        }
        var menuId = $("#menuId").val();
        let depth3SpanIds = getDepth3SpanIds(menuId);
        depth3SpanIds.push(menuId);
        let confirmMessage = depth3SpanIds.length > 1 ? "하위 메뉴가 존재합니다. 삭제하시겠습니까?" :'<spring:message code="delete.confirm"/>';
        if (!confirm(confirmMessage)) {
            return;
        }
        let data = { menuList: depth3SpanIds };
        $.ajax({
            url: '${contextPath}/ss/ma/deleteCmmnMenu.do',
            type: 'POST',
            contentType: 'application/json',
            data: JSON.stringify(data),
            success: function (data) {
                if (data.result === "success") {
                    alert('<spring:message code="delete.confirm.success"/>');
                    location.reload();
                }
            },
            error: function (error) {
                console.error(error);
            }
        });
    }
    function getDepth3SpanIds(menuId) {
        var targetSpan = $("#" + menuId);
        if (targetSpan.length > 0) {
            var parentLi = targetSpan.closest("li");
            var depth3List = parentLi.find(".depth3");

            if (depth3List.length > 0) {
                var depth3SpanIds = [];
                depth3List.find("span.name").each(function() {
                    depth3SpanIds.push($(this).attr("id"));
                });
                return depth3SpanIds;
            }
        }
        return [];
    }
</script>
<body>
<!-- container START -->
<%--            <c:out value="${menuList}"></c:out>--%>
<div class="cont-wrap menu-wrap">
    <div class="half-wrap">
        <div class="cont line-box">
            <div class="tit-wrap">
                <h3 class="title-lv3">메뉴구조</h3>
                <button type="button" class="btn btn-line-icon" onclick="insertFrom()">
                    <i class="fa-solid fa-plus"></i>
                </button>
            </div>
            <div class="scroll-wrap">
                <div class="file-path">
                    <ul class="depth1">
                        <c:forEach var="menu" items="${menuList}">
                            <li>
                                <a href="#none" class="open">
                                    <span class="name" id="${menu.menuId}" onclick="detailMenu(this)">${menu.menuNm}</span>
                                </a>
                                <c:if test="${not empty menu.children}">
                                    <ul class="depth2">
                                        <c:forEach var="child" items="${menu.children}">
                                            <li>
                                                <a href="#none" class="">
                                                    <span class="name" id="${child.menuId}" onclick="detailMenu(this)">${child.menuNm}</span>
                                                </a>
                                                <c:if test="${not empty child.children}">
                                                    <ul class="depth3">
                                                        <c:forEach var="subChild" items="${child.children}">
                                                            <li>
                                                                <a href="#none">
                                                                    <span class="name" id="${subChild.menuId}" onclick="detailMenu(this)">${subChild.menuNm}</span>
                                                                </a>
                                                                <c:if test="${not empty subChild.children}">
                                                                    <ul class="depth4">
                                                                        <c:forEach var="subSubChild" items="${subChild.children}">
                                                                            <li>
                                                                                <a href="#none">
                                                                                    <span class="name" id="${subSubChild.menuId}" onclick="detailMenu(this)">${subSubChild.menuNm}</span>
                                                                                </a>
                                                                            </li>
                                                                        </c:forEach>
                                                                    </ul>
                                                                </c:if>
                                                            </li>
                                                        </c:forEach>
                                                    </ul>
                                                </c:if>
                                            </li>
                                        </c:forEach>
                                    </ul>
                                </c:if>
                            </li>
                        </c:forEach>
                    </ul>
                </div>
            </div>
        </div>
        <!-- /cont -->

        <div class="cont gray-box">
            <h3 class="title-lv3">메뉴 정보</h3>

            <div class="input-form table-wrap mt20">
                <table class="grid-list-b type3">
                    <colgroup>
                        <col width="12%" />
                        <col />
                    </colgroup>
                    <tbody>
                    <%--<tr class="small-pad">
                        <th>메뉴ID</th>
                        <td>
                            <div class="flex jc-start">
                                <input type="text" id="menuId" class="put-basic put-txt" placeholder="" value="" />
                            </div>
                        </td>
                    </tr>--%>
                    <tr class="small-pad">
                        <th>메뉴명</th>
                        <td>
                            <div class="flex jc-start">
                                <input type="hidden" id="menuId" class="put-basic put-txt" placeholder="" value="" />
                                <input type="text" id="menuNm" class="put-basic put-txt" placeholder="" value="" />
                            </div>
                        </td>
                    </tr>
                    <%-- 메뉴 설명 주석 --%>
                    <%--<tr class="small-pad">
                        <th>메뉴설명</th>
                        <td>
                            <div class="flex jc-start">
                                <input type="text" id="" class="put-basic put-txt" placeholder="" value="서비스 관리 하부 서비스 관리" />
                            </div>
                        </td>
                    </tr>--%>
                    <tr class="small-pad">
                        <th>메뉴url</th>
                        <td>
                            <div class="flex jc-start">
                                <input type="text" id="menuUrl" class="put-basic put-txt" placeholder="" value=""/>
                            </div>
                        </td>
                    </tr>
                    <tr class="small-pad">
                        <th>메뉴순서</th>
                        <td>
                            <div class="flex jc-start">
                                <input type="number" id="menuSn" class="put-basic put-number with-btn size-60" value="" />
                            </div>
                        </td>
                    </tr>
                    <tr class="small-pad">
                        <th>상위메뉴</th>
                        <td>
                            <div class="flex jc-start">
                                <input type="text" id="upMenuNm" class="put-basic put-txt" readonly value="" />
                                <input type="text" id="upMenuId" class="put-basic put-txt" readonly value="" />
                            </div>
                        </td>
                    </tr>
                    <%--<tr class="small-pad">
                        <th>프로그램</th>
                        <td>
                            <div class="flex jc-start">
                                <select class="put-basic put-select size-220" id="">
                                    <option>서비스관리</option>
                                    <option>-</option>
                                    <option>-</option>
                                </select>
                            </div>
                        </td>
                    </tr>--%>
                    <tr class="small-pad">
                        <th>표시여부</th>
                        <td>
                            <div class="flex jc-start radio-wrap">
                                                <span>
                                                  <input type="radio" name="radio4" id="radio-41" class="put-radio" checked value="Y" />
                                                  <label for="radio-41" class="radio-label">표시</label>
                                                </span>
                                <span>
                                                  <input type="radio" name="radio4" id="radio-42" class="put-radio" value="N" />
                                                  <label for="radio-42" class="radio-label">미표시</label>
                                                </span>
                            </div>
                        </td>
                    </tr>
                    <tr class="small-pad">
                        <th>권한</th>
                        <td>
                            <div class="flex jc-start radio-wrap">
                                <c:forEach var="author" items="${authorList}">
                                                    <span>
                                                        <input type="checkbox" name="chk-122" id="${author.authrtCd}" class="put-check" checked />
                                                        <label for="${author.authrtCd}" class="check-label">${author.authrtNm}</label>
                                                    </span>
                                </c:forEach>
                            </div>
                        </td>
                    </tr>
                    </tbody>
                </table>
                <div class="btn-wrap right gap10 mt10 mr10">
                    <button type="button" class="btn btn-section edit" onclick="deleteMenu()">삭제</button>
                    <button type="button" class="btn btn-section" onclick="processCmmnMenu()">저장</button>
                </div>
            </div>
        </div>
        <!-- /cont -->
    </div>
    <!-- .cont-wrap -->
</div>
<!-- /container END -->

</body>

</html>
