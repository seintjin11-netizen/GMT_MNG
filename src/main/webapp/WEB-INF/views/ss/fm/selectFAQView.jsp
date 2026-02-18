<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>시스템관리-FAQ관리 상세</title>
</head>
<script>
    function fnList() {
        document.listFrm.action = "/ss/fm/selectFAQManageList.do";
        document.listFrm.submit();
    }
    function fnProcessView(){
        var form = document.createElement("form");
        form.setAttribute("method", "post");
        form.setAttribute("action", "/ss/fm/processBbsView.do");

        var bbsInnbField = document.createElement("input");
        bbsInnbField.setAttribute("type", "hidden");
        bbsInnbField.setAttribute("name", "bbsInnb");
        bbsInnbField.setAttribute("value", "${result.bbsInnb}");
        form.appendChild(bbsInnbField);

        document.body.appendChild(form);
        form.submit();
    }

    function fnDeletebbs(bbsInnb){
        if (confirm("게시글을 삭제하시겠습니까?")) {
            cm.ajax({
                url: '/ss/fm/deleteFAQManageForm.do',
                type: 'POST',
                contentType: 'application/json',
                dataType: 'json',
                data: JSON.stringify({
                    bbsInnb: bbsInnb,
                    useYn : 'N'
                }),

            }, function (result) {
                if (result.status === 'SUCCESS') {
                    alert(result.message);
                    fnList();
                } else {
                    alert(result.message);
                }
            });
        }
    }
</script>
<body>
<div class="site-wrap">
<!-- container START -->
    <div class="cont-wrap p0">
        <div class="detail-cont">
            <div class="cont">
                <h3 class="title-lv3">FAQ 정보</h3>

                <div class="grid-wrap">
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
                            <th>작성자 이름</th>
                            <td>${result.userNm}</td>
                            <th>ID</th>
                            <td>${result.regId}</td>
                            <th>이메일</th>
                            <td>
                                <c:choose>
                                    <c:when test="${not empty result.emlAddr}">
                                        ${result.emlAddr}
                                    </c:when>
                                    <c:otherwise>
                                        -
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <th>등록일</th>
                            <td>${result.regDt}</td>
                        </tr>
                        <tr>
                            <th>분류</th>
                            <td colspan="7">${result.bbsDtlSeNm}</td>
                        </tr>
                        <tr>
                            <th>제목</th>
                            <td colspan="7">${result.bbsTtl}</td>
                        </tr>
                        <tr>
                            <th class="va-t">질문 내용</th>
                            <td colspan="7">
                                ${result.bbsCn}
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">FAQ 답변등록</h3>

                <div class="grid-wrap">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="7%" />
                            <col width="" />
                        </colgroup>
                        <tbody>
                        <tr>
                            <th class="va-t">답변 내용</th>
                            <td colspan="7">
                                <c:if test="${empty result.bbsAns}">
                                    <span>답변이 없습니다.</span>
                                </c:if>
                                ${result.bbsAns}
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /cont -->
        </div>
    </div>
    <!-- .cont-wrap -->

    <div class="page-btn-wrap">
        <c:if test="${loginUser.authorCode eq 'admin'}">
            <button type="button" class="btn btn-page red" onclick="fnDeletebbs('${result.bbsInnb}')">삭제</button>
            <button type="button" class="btn btn-page blue" onclick="fnProcessView()">수정</button>
        </c:if>
        <button type="button" class="btn btn-page gray" onclick="fnList()">목록</button>
    </div>
</div>
<form id="listFrm" name="listFrm">
    <input type="hidden" name="pageIndex" value="<c:out value="${searchVO.pageIndex }"/>"/>
    <input type="hidden" name="pageUnit" value="<c:out value="${searchVO.pageUnit }"/>"/>
    <input type="hidden" name="searchAnse" value="<c:out value="${searchVO.searchAnse }"/>"/>
    <input type="hidden" name="searchBeginRegDt" value="<c:out value="${searchVO.searchBeginRegDt }"/>"/>
    <input type="hidden" name="searchEndRegDt" value="<c:out value="${searchVO.searchEndRegDt }"/>"/>
    <input type="hidden" name="searchCondition" value="<c:out value="${searchVO.searchCondition }"/>"/>
    <input type="hidden" name="searchKeyword" value="<c:out value="${searchVO.searchKeyword }"/>"/>
</form>
    <!-- /container END -->
</body>
</html>
