<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>시스템관리-FAQ관리 등록/수정</title>
</head>
<script>
    const bbsInnb = "${result.bbsInnb}";
    function fnDetail() {
        document.detailFrm.action = "/ss/fm/selectFAQDetail.do";
        document.detailFrm.bbsInnb.value = bbsInnb;
        document.detailFrm.submit();
    }
    function fnList() {
        document.listFrm.action = "/ss/fm/selectFAQManageList.do";
        document.listFrm.submit();
    }
    function goBackProcess(){
        if(bbsInnb != null && bbsInnb != ''){
            fnDetail();
        }else{
            fnList();
        }
    }


    function fnProcessBbs(){
        var form = $('#frm')[0];
        var formData = new FormData(form);
        formData.append('regId', '${result.bbsInnb != null ? result.regId : loginVO.userId}');
        if($("#bbsTtl").val() === ''){
            alert("제목을 입력하세요.");
            $("#bbsTtl").focus();
            return;
        }
        if($("#bbsCn").val() === ''){
            alert("질문 내용을 입력하세요.");
            $("#bbsCn").focus();
            return;
        }
        var url = "/ss/fm/insertFAQManageForm.do";
        formData.append('useYn', 'Y');
        if('${result.bbsInnb}' !== '') {
            formData.append('mdfcnId', '${loginVO.userId}');
            url = "/ss/fm/updateFAQManageForm.do";
        }
        $.ajax({
            url: url,
            type: 'POST',
            data: formData,
            dataType: 'json',
            processData: false,
            contentType: false,
            success: function (result) {
                if (result.status === 'SUCCESS') {
                    alert(result.message);
                    if ( '${result.bbsInnb}' === '') {
                        location.href = '/ss/fm/selectFAQManageList.do';
                    }else{
                        fnDetail();
                    }
                } else {
                    alert(result.message);
                }
            }
        });
    }
</script>
<body>
<div class="site-wrap">
    <!-- container START -->
    <div class="cont-wrap p0">
        <form id="frm" name="frm" method="post">
            <input type="hidden" name="bbsInnb" id="bbsInnb" value="${result.bbsInnb}" />
            <div class="detail-cont">
                <div class="cont">
                    <div class="flex jc-between">
                        <h3 class="title-lv3">FAQ 정보</h3>
                        <p class="required-ment">필수입력</p>
                    </div>

                    <div class="input-form">
                        <table class="grid-list-b">
                            <colgroup>
                                <col width="7%" />
                                <col width="18%" />
                                <col width="3%" />
                                <col width="22%" />
                                <col width="5%" />
                                <col width="20%" />
                                <col width="5%" />
                                <col width="20%" />
                            </colgroup>
                            <tbody>
                            <tr>
                                <th class="va-m">작성자 이름</th>
                                <td class="va-m">${result.bbsInnb != null ? result.userNm : loginVO.userNm}</td>
                                <th class="va-m">ID</th>
                                <td class="va-m" id="regId" name="regId">${result.regId != null ? result.regId : loginVO.userId}</td>
                                <th class="va-m">이메일</th>
                                <td class="va-m">
                                    <c:choose>
                                        <c:when test="${not empty result.bbsInnb}">
                                            <c:choose>
                                                <c:when test="${not empty result.emlAddr}">
                                                    ${result.emlAddr}
                                                </c:when>
                                                <c:otherwise>
                                                    -
                                                </c:otherwise>
                                            </c:choose>
                                        </c:when>
                                        <c:otherwise>
                                            <c:choose>
                                                <c:when test="${not empty loginVO.email}">
                                                    ${loginVO.email}
                                                </c:when>
                                                <c:otherwise>
                                                    -
                                                </c:otherwise>
                                            </c:choose>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <th class="va-m">등록일</th>
                                <td class="va-m" id="regDt" name="regDt">
                                    <c:choose>
                                    <c:when test="${not empty result.bbsInnb}">
                                        ${result.regDt}
                                    </c:when>
                                    <c:otherwise>
                                        <fmt:formatDate value="${now}" pattern="yyyy-MM-dd" />
                                    </c:otherwise>
                                    </c:choose>
                                </td>
                            </tr>
                            <tr class="small-pad">
                                <th><label for="" class="required">분류선택</label></th>
                                <td colspan="7">
                                    <div class="flex jc-start">
                                        <select class="put-basic put-select size-230" id="bbsDtlSe" name="bbsDtlSe">
                                            <c:forEach var="bbsDtlSe" items="${bbsDtlSeList}">
                                                <option value="${bbsDtlSe.cd}" <c:if test="${bbsDtlSe.cd == result.bbsDtlSe}">selected</c:if>>${bbsDtlSe.cdNm}</option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                </td>
                            </tr>
                            <tr class="small-pad">
                                <th><label for="bbsTtl" class="required">제목</label></th>
                                <td colspan="7">
                                    <div class="flex">
                                        <input type="text" id="bbsTtl" name="bbsTtl" class="put-basic put-txt" placeholder="" value="${result.bbsTtl != null ? result.bbsTtl : ''}"/>
                                    </div>
                                </td>
                            </tr>
                            <tr class="small-pad">
                                <th><label for="bbsCn" class="required">질문 내용</label></th>
                                <td colspan="7">
                                    <textarea class="put-basic put-txtarea" id="bbsCn" name="bbsCn" placeholder="내용을 입력해주세요">${result.bbsCn != null ? result.bbsCn : ''}</textarea>
                                </td>
                            </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
                <!-- /cont -->

                <div class="cont">
                    <h3 class="title-lv3">FAQ 답변등록</h3>

                    <div class="input-form">
                        <table class="grid-list-b">
                            <colgroup>
                                <col width="7%" />
                                <col width="" />
                            </colgroup>
                            <tbody>
                            <tr class="small-pad">
                                <th><label for="">답변 내용</label></th>
                                <td colspan="7">
                                    <textarea class="put-basic put-txtarea" id="bbsAns" name="bbsAns" placeholder="내용을 입력해주세요">${result.bbsAns != null ? result.bbsAns : ''}</textarea>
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
        <button type="button" class="btn btn-page gray" onclick="goBackProcess()">취소</button>
        <button type="button" class="btn btn-page" onclick="fnProcessBbs()">저장</button>
    </div>
</div>
<form id="detailFrm" name="detailFrm" method="post">
    <input type="hidden" name="bbsInnb" value="${result.bbsInnb}"/>
</form>
<form id="listFrm" name="listFrm">
    <input type="hidden" name="pageIndex" value="<c:out value="${searchVO.pageIndex }"/>"/>
    <input type="hidden" name="pageUnit" value="<c:out value="${searchVO.pageUnit }"/>"/>
    <input type="hidden" name="searchAnse" value="<c:out value="${searchVO.searchAnse }"/>"/>
    <input type="hidden" name="searchBeginRegDt" value="<c:out value="${searchVO.searchBeginRegDt }"/>"/>
    <input type="hidden" name="searchEndRegDt" value="<c:out value="${searchVO.searchEndRegDt }"/>"/>
    <input type="hidden" name="searchCondition" value="<c:out value="${searchVO.searchCondition }"/>"/>
    <input type="hidden" name="searchKeyword" value="<c:out value="${searchVO.searchKeyword }"/>"/>
    <input type="hidden" name="searchBbsDtlSe" value="<c:out value="${searchVO.searchBbsDtlSe }"/>"/>
</form>
    <!-- /container END -->
</body>
</html>
