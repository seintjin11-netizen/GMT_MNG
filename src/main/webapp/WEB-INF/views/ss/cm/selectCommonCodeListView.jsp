<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>
<style>
    .grid-list-a thead {
        position: sticky;
        top: 0;
        background-color: white; /* 헤더 배경색 설정 */
        z-index: 1;
    }
    .grid-wrap {
        width: 100%;
        max-height: 61vh;
        overflow-y: auto;
    }
    .grid-list-a {
        width: 100%;
        border-collapse: collapse;
    }
</style>
<script>
    $(document).ready(function() {
        $('table.grid-list-a tbody tr').on('click', function() {
            $('table.grid-list-a tbody tr').removeClass('selected');
            $(this).addClass('selected');
        });
        checkAll();
    });

function selectCmCode(data){
    $('#cmmn-chk-all').prop('checked', false);
    let groupCd = data;
    $("#codeTable tbody").empty();
    $.ajax({
        url: "${contextPath}/ss/cm/selectCmmnCodeList.do",
        type: "POST",
        data: { groupCd: groupCd },
        success: function(res) {
            let row = ``;
            if(res.cmmnCodeList.length > 0 && res.cmmnCodeList){
                res.cmmnCodeList.forEach((item, index) => {
                    row += `
                    <tr>
                        <td>
                            <div class="check-wrap">
                                <span>
                                    <input type="checkbox" name="cmmn-chk" id="cchk-\${item.comCd}" class="put-check"/>
                                    <label for="cchk-\${item.comCd}" class="check-label"></label>
                                </span>
                            </div>
                        </td>
                        <td>\${item.comCd}</td>
                        <td>\${item.comCdNm}</td>
                        <td>\${item.cdExpln || ''}</td>
                        <td>\${item.useYnNm}</td>
                    </tr>`;
                })
            }else {
                row += `
                    <tr>
                        <td colspan="5" style="text-align:center; padding: 10px;"><spring:message code="info.nodata.msg"/></td>
                    </tr>
                    `;
            }
            $("#codeTable tbody").html(row);
        },
        error: function (error) {
            console.log(error);
        }
    })
}
function checkAll(){
    $('#group-chk-all').change(function() {
        $('input[name="group-chk"]').prop('checked', this.checked);
    });
    $('#cmmn-chk-all').change(function() {
        $('input[name="cmmn-chk"]').prop('checked', this.checked);
    });

    $('input[name="group-chk"]').change(function() {
        if($('input[name="group-chk"]').length === $('input[name="group-chk"]:checked').length){
            $('#group-chk-all').prop('checked', true);
        }else{

            $('#group-chk-all').prop('checked', false);
        }
    });
    $(document).on("change", 'input[name="cmmn-chk"]', function() {
        if($('input[name="cmmn-chk"]').length === $('input[name="cmmn-chk"]:checked').length){
            $('#cmmn-chk-all').prop('checked', true);
        }else{

            $('#cmmn-chk-all').prop('checked', false);
        }
    });
}
function groupPop(flag){
    let checkedBoxes;
    if(flag ==="u"){
        checkedBoxes = $("input[name='group-chk']:checked");
        $(".group-model-header").text("코드 수정");
        $(".navy").text("수정");
        $("#groupCd").attr("readonly",true);
        if (checkedBoxes.length === 0) {
            alert("체크박스를 선택해주세요.");
            return;
        } else if (checkedBoxes.length > 1) {
            alert("한 개만 선택해주세요.");
            return;
        }
        let selectChk = checkedBoxes.attr("id");
        let groupCd = selectChk.replace("gchk-", "");

        $.ajax({
            url: "${contextPath}/ss/cm/selectGroupCodeOne.do",
            type: "POST",
            data: {groupCd: groupCd},
            success: function(res) {
                if(res.result === "success"){
                    for (let key in res.groupCdVo) {
                        if (key === "useYn") {
                            if (res.groupCdVo[key] === 'Y') {
                                $("#radio-22").prop('checked', true);
                            } else {
                                $("#radio-21").prop('checked', true);
                            }
                        }else{
                            $("#"+key).val(res.groupCdVo[key]);
                        }
                    }
                    dataModal($('.layerpop1'));
                }
            },error: function (error) {
                console.log(error);
            }
        })
    }else{
        $(".group-model-header").text("등록");
        $("#radio-21").prop('checked', true);
        $("#groupCd").attr("readonly",false);
        $('.modal-body input[type=text]').val('');
        $(".navy").text("등록");
        dataModal($('.layerpop1'));
    }
}
    function cmmnPop(flag){
        let checkedBoxes;
        let data = {};
        let selectedId = $('.selected').attr('id');
        if(!selectedId){
            alert("코드 목록을 선택해 주세요");
            return;
        }
        if(flag ==="u"){
            checkedBoxes = $("input[name='cmmn-chk']:checked");
            $(".cmmn-model-header").text("상세 코드 수정");
            $(".navy").text("수정");
            if (checkedBoxes.length === 0) {
                alert("체크박스를 선택해주세요.");
                return;
            } else if (checkedBoxes.length > 1) {
                alert("한 개만 선택해주세요.");
                return;
            }else{
                let selectChk= checkedBoxes.attr("id");
                data.code = selectChk.replace("cchk-", "");
            }
            $("#comCd").attr("readonly",true);
        }else{
            data.code = $('.selected').attr('id');
            $(".cmmn-model-header").text("등록");
            $("#comCd").attr("readonly",false);
            $("#radio-31").prop('checked', true);
            $(".navy").text("등록");
        }
        $("#cmGroupCd").attr("readonly",true);
        $("#cmGroupCdNm").attr("readonly",true);
        data.flag = flag;
        $.ajax({
            url: "${contextPath}/ss/cm/selectCmmnCodeOne.do",
            type: "POST",
            data: JSON.stringify(data),
            contentType: "application/json",
            success: function(res) {
                if(res.cmmnCodeVO === null){
                    $("#cmGroupCd").val(selectedId);
                    $("#cmGroupCdNm").val($('.selected').find('td:eq(3)').text());
                    dataModal($('.layerpop2'));
                } else if(res.result === "success"){
                    if(flag === "u"){
                        for (let key in res.cmmnCodeVO) {
                            if (key === "useYn") {
                                if (res.cmmnCodeVO[key] === 'Y') {
                                    $("#radio-32").prop('checked', true);
                                } else {
                                    $("#radio-31").prop('checked', true);
                                }
                            }else{
                                $("#"+key).val(res.cmmnCodeVO[key]);
                            }
                        }
                    }else{
                        $('.modal-body input[type=text]').val('');
                        $("#cmGroupCd").val(res.cmmnCodeVO.cmGroupCd);
                        $("#cmGroupCdNm").val(res.cmmnCodeVO.cmGroupCdNm);
                    }
                    dataModal($('.layerpop2'));
                }
            },error: function (error) {
                console.log(error);
            }
        })
    }

function createGroupCd(e){
    data = {};
    if(e.innerText === "등록"){
        data.saveSe = "c"
    }else{
        data.saveSe = "u"
    }

    if(data.saveSe === "c" && !$('#groupCd').val()){
        alert("코드를 입력해주세요.");
        return;
    }

    if(data.saveSe === "c" && !$('input[name=radio2]:checked').val()){
        alert("사용여부를 선택해주세요.");
        return;
    }
    if(!$('#groupCdNm').val()){
        alert("코드명을 입력해주세요.");
        return;
    }
    if(!$('#groupCd').val().trim() || !$('#groupCdNm').val().trim()){
        alert("코드와 코드명은 공백만 입력할 수 없습니다.");
        return;
    }


    data.groupCd = $('#groupCd').val();
    data.groupCdNm =  $('#groupCdNm').val();
    data.useYn = $('input[name=radio2]:checked').val();
    $.ajax({
        type: "POST",
        url: "${contextPath}/ss/cm/processCmmnGrpCode.do",
        data: JSON.stringify(data),
        contentType: "application/json",
        success: function(data) {
            if(data.result === "success"){
                if(data.flag === "u"){
                    alert('<spring:message code="modify.confirm.success"/>');
                }else{
                    alert('<spring:message code="add.confirm.success"/>');
                }
                $('.layerpop1').fadeOut();
                location.reload();
            }
        },
        error: function(error) {
            console.log(error);
        }
    })
}
function createCode(e){
    data = {};
    if(e.innerText === "등록"){
        data.saveSe = "c"
    }else{
        data.saveSe = "u"
    }
    if(data.saveSe === "c" && !$('#comCd').val() || $('#comCd').val().trim() === ""){
        alert("상세코드를 입력해주세요.");
        return;
    }
    //상세코드명
    if(!$('#comCdNm').val()|| $('#comCdNm').val().trim() === ""){
        alert("상세코드명을 입력해주세요.");
        return;
    }
    if(data.saveSe === "c" && !$('input[name=radio3]:checked').val()){
        alert("사용여부를 선택해주세요.");
        return;
    }
    data.groupCd = $('#cmGroupCd').val();
    data.groupCdNm =  $('#cmGroupCdNm').val();
    data.comCdNm =  $('#comCdNm').val();
    data.comCd =  $('#comCd').val();
    data.cdExpln =  $('#cdExpln').val();
    data.useYn = $('input[name=radio3]:checked').val();
    $.ajax({
        type: "POST",
        url: "${contextPath}/ss/cm/processCmmnCode.do",
        data: JSON.stringify(data),
        contentType: "application/json",
        success: function(data) {
            if(data.result === "success"){
                if(data.flag === "u"){
                    alert('<spring:message code="modify.confirm.success"/>');
                }else{
                    alert('<spring:message code="add.confirm.success"/>');
                }
                selectCmCode($('#cmGroupCd').val());
                $("#cmGroupCd").val("");
                $("#cmGroupCdNm").val("");
                $("#comCdNm").val("");
                $("#comCd").val("");
                $("#cdExpln").val("");
                $("#radio-31").prop('checked', true);
                $('.layerpop2').fadeOut();
            }
        },
        error: function(error) {
            console.log(error);
            alert(error.responseJSON.message);
        }
    })
}
function deleteGroupCode(){
    data={};
    let checkedGroupCds = [];

    $('input[name="group-chk"]:checked').each(function() {
        let selectChk = $(this).attr("id");
        let groupCd = selectChk.replace("gchk-", "");
        checkedGroupCds.push(groupCd);
    });

    if (checkedGroupCds.length === 0) {
        alert("선택된 항목이 없습니다.");
        return;
    }
    data.groupCdList = checkedGroupCds;
    if(!confirm("그룹코드 내 하위코드도 전체 삭제됩니다. 삭제하시겠습니까?")){
    }else{
        $.ajax({
            type: "POST",
            url: "${contextPath}/ss/cm/deleteCmmnGrpCode.do",
            data: JSON.stringify(data),
            contentType: "application/json",
            success: function(data) {
                if(data.result === "success"){
                    alert('<spring:message code="delete.confirm.success"/>');
                }
                location.reload();

            },error: function(error) {
                console.log(error);
            }
        })
    }
}
function deleteCode(){
    let selectedId = $('.selected').attr('id');
    data={};
    let checkedComCds = [];
    $('input[name="cmmn-chk"]:checked').each(function() {
        let selectChk = $(this).attr("id");
        let comCd = selectChk.replace("cchk-", "");
        checkedComCds.push(comCd);
    });
    data.comCdList = checkedComCds;
    $.ajax({
        type: "POST",
        url: "${contextPath}/ss/cm/deleteCmmnCode.do",
        data: JSON.stringify(data),
        contentType: "application/json",
        success: function(data) {
            if(data.result === "success"){
                alert('<spring:message code="delete.confirm.success"/>');
            }
            selectCmCode(selectedId);


        },error: function(error) {
            console.log(error);
        }
    })

}
</script>
<body>
<!-- container START -->
<div class="cont-wrap menu-wrap">
    <h3 class="title-lv3">그룹 코드</h3>

    <form class="search-form" action="/ss/cm/selectCmmnCodeManage.do">
        <div class="search-form-rows flex jc-start">
            <div class="row flex w50 compact align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex">검색</label>
                </div>
                <div class="flex jc-start gap5">
                    <div class="flex gap5">
                        <select class="put-basic put-select size-100" id="searchType" name="searchType">
                            <option value="all"${searchType == 'all' ? 'selected' : ''}>전체</option>
                            <option value="code" ${searchType == 'code' ? 'selected' : ''}>코드</option>
                            <option value="codeNm" ${searchType == 'codeName' ? 'selected' : ''}>코드명</option>
                        </select>
                        <input type="text" class="put-basic put-txt" id="searchKeyword" name="searchKeyword" placeholder="검색어를 입력하세요" value="${searchKeyword}" />
                        <button type="submit" class="btn btn-basic blue btn-search">검색</button>
                    </div>
                </div>
            </div>
        </div>
        <!-- /search-form-rows -->
    </form>
                <!-- ./search-form -->
                <%--<c:out value="${grpCdList}"/>--%>
    <div class="half-wrap">
        <div class="cont line-box">
            <div class="tit-wrap">
                <h3 class="title-lv3">코드목록</h3>
                <button type="button" class="btn btn-line-icon delete" onclick="deleteGroupCode()">삭제</button>
            </div>

            <div class="grid-wrap">
                <table class="grid-list-a">
                    <colgroup>
                        <col width="5%" />
                        <col width="8%" />
                        <col />
                        <col />
                        <col />
                    </colgroup>
                    <thead>
                    <tr>
                        <th>
                            <div class="check-wrap">
                                <span>
                                  <input type="checkbox"  id="group-chk-all" class="put-check" />
                                  <label for="group-chk-all" class="check-label"></label>
                                </span>
                            </div>
                        </th>
                        <th>번호</th>
                        <th>코드</th>
                        <th>코드명</th>
                        <th>사용여부</th>
                    </tr>
                    </thead>
                    <tbody>

                    <c:if test="${empty groupCdList}">
                        <tr>
                            <td colspan="5">데이터가 존재하지 않습니다.</td>
                        </tr>
                    </c:if>
                    <c:if test="${not empty groupCdList}">
                        <c:forEach var="groupCdList" items="${groupCdList}" varStatus="status">
                            <tr id="${groupCdList.groupCd}" onclick="selectCmCode('${groupCdList.groupCd}')">
                                <td>
                                    <div class="check-wrap">
                                    <span>
                                      <input type="checkbox" name="group-chk" id="gchk-${groupCdList.groupCd}" class="put-check" onclick="event.stopPropagation();" />
                                      <label for="gchk-${groupCdList.groupCd}" class="check-label"></label>
                                    </span>
                                    </div>
                                </td>
                                <td>${groupCdList.rnum}</td>
                                <td>${groupCdList.groupCd}</td>
                                <td>${groupCdList.groupCdNm}</td>
                                <td>${groupCdList.useYnNm}</td>
                            </tr>
                        </c:forEach>
                    </c:if>
                    </tbody>
                </table>
            </div>
            <!-- /grid-wrap -->

            <div class="btn-wrap right gap10 mt10">
                <button type="button" class="btn btn-section edit" onclick="groupPop('u')">수정</button>
                <button type="button" class="btn btn-section btn-popopen1"  onclick="groupPop('c')">등록</button>
            </div>
        </div>
        <!-- /cont -->

        <div class="cont gray-box">
            <div class="tit-wrap">
                <h3 class="title-lv3">상세코드</h3>
                <button type="button" class="btn btn-line-icon delete" onclick="deleteCode()">삭제</button>
            </div>

            <div class="grid-wrap">
                <div class="input-form">
                    <table id="codeTable" class="grid-list-b type3 td-center">
                        <colgroup>
                            <col />
                            <col />
                            <col />
                            <col />
                            <col />
                        </colgroup>
                        <thead>
                        <tr>
                            <th>
                                <div class="check-wrap">
                                  <span>
                                    <input type="checkbox"  id="cmmn-chk-all" class="put-check" />
                                    <label for="cmmn-chk-all" class="check-label"></label>
                                  </span>
                                </div>
                            </th>
                            <th>상세코드</th>
                            <th>상세코드명</th>
                            <th>코드설명</th>
                            <th>사용여부</th>
                        </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td colspan="5" style="text-align:center; padding: 10px;">데이터가 존재하지 않습니다.</td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /grid-wrap -->

            <div class="btn-wrap right gap10 mt10">
                <button type="button" class="btn btn-section edit" onclick="cmmnPop('u')">수정</button>
                <button type="button" class="btn btn-section btn-popopen2" onclick="cmmnPop('c')">등록</button>
            </div>
        </div>
        <!-- /cont -->
    </div>
        <!-- .cont-wrap -->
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
                            <h3 class="title-lv3 group-model-header">코드 등록</h3>
                            <p class="required-ment">필수입력</p>
                        </div>

                        <div class="input-form">
                            <table class="grid-list-b">
                                <colgroup>
                                    <col width="13%" />
                                    <col width="" />
                                </colgroup>
                                <tbody>
                                <tr>
                                    <th><label for="groupCd" class="required">코드</label></th>
                                    <td>
                                        <div class="flex jc-start">
                                            <input type="text" id="groupCd" class="put-basic put-txt" placeholder="" />
                                        </div>
                                    </td>
                                </tr>
                                <tr>
                                    <th class="va-m"><label for="groupCdNm" class="required">코드명</label></th>
                                    <td>
                                        <div class="flex jc-start gap5">
                                            <input type="text" id="groupCdNm" class="put-basic put-txt" placeholder="" />
                                        </div>
                                    </td>
                                </tr>
                                <tr>
                                    <th><label for="" class="required">사용여부</label></th>
                                    <td>
                                        <div class="flex jc-start radio-wrap">
                                  <span>
                                    <input type="radio" name="radio2" id="radio-21" class="put-radio" checked value="N"/>
                                    <label for="radio-21" class="radio-label">미사용</label>
                                  </span>
                                  <span>
                                    <input type="radio" name="radio2" id="radio-22" class="put-radio" value="Y"/>
                                    <label for="radio-22" class="radio-label">사용</label>
                                  </span>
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
                    <button type="button" class="btn btn-page navy" onclick="createGroupCd(this)">등록</button>
                </footer>
            </div>
    </article>
    <!-- 모달(레이어) 팝업 : 기본크기 -->
    <article class="modal-wrap layerpop2">
        <div class="layerpop-container">
            <!-- 모달 팝업 -->
            <header class="modal-header">
                <img class="logo" src="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼" />
                <button type="button" class="btn btn-close">닫기</button>
            </header>

            <form class="modal-body">
                <div class="modal-cont">
                    <div class="flex jc-between">
                        <h3 class="title-lv3 cmmn-model-header">상세코드 등록</h3>
                        <p class="required-ment">필수입력</p>
                    </div>

                    <div class="input-form">
                        <table class="grid-list-b">
                            <colgroup>
                                <col width="13%" />
                                <col width="" />
                            </colgroup>
                            <tbody>
                            <tr>
                                <th class="va-m"><label for="cmGroupCd" class="">코드</label></th>
                                <td>
                                    <div class="flex jc-start">
                                        <input type="text" id="cmGroupCd" class="put-basic put-txt" placeholder="" />
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <th class="va-m"><label for="cmGroupCdNm" class="">코드명</label></th>
                                <td>
                                    <div class="flex jc-start">
                                        <input type="text" id="cmGroupCdNm" class="put-basic put-txt" placeholder="" />
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <th><label for="comCd" class="required">상세코드</label></th>
                                <td>
                                    <div class="flex jc-start">
                                        <input type="text" id="comCd" class="put-basic put-txt" placeholder="" />
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <th class="va-m"><label for="comCdNm" class="required">상세코드명</label></th>
                                <td>
                                    <div class="flex jc-start">
                                        <input type="text" id="comCdNm" class="put-basic put-txt" placeholder="" />
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <th class="va-m"><label for="cdExpln" class="">코드 설명</label></th>
                                <td>
                                    <div class="flex jc-start">
                                        <input type="text" id="cdExpln" class="put-basic put-txt" placeholder="" />
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <th><label for="" class="required">사용여부</label></th>
                                <td>
                                    <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="radio3" id="radio-31" class="put-radio" checked value="N"/>
                                <label for="radio-31" class="radio-label">미사용</label>
                              </span>
                                        <span>
                                <input type="radio" name="radio3" id="radio-32" class="put-radio" value="Y" />
                                <label for="radio-32" class="radio-label">사용</label>
                              </span>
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
                <button type="button" class="btn btn-page navy" onclick="createCode(this)">등록</button>
            </footer>
        </div>
    </article>
</div>
    <!-- /container END -->
</body>
</html>
