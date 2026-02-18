<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>시스템관리-Q&A관리 목록</title>
</head>
<script>
    function fnList() {
        document.listFrm.action = "/ss/qm/selectQuestionManageList.do";
        document.listFrm.submit();
    }
    // 파일 다운로드
    function fnFileDownload(fileId, fileSn) {
        const form = document.createElement("form");
        form.setAttribute("action", "/cc/fm/fileDownload.do");
        form.setAttribute("method", "post");
        form.setAttribute("enctype", "multipart/form-data");
        form.setAttribute("target", "_self");
        const fileIdInput = document.createElement("input");
        fileIdInput.setAttribute("type", "hidden");
        fileIdInput.setAttribute("name", "fileId");
        fileIdInput.setAttribute("value", fileId);
        form.appendChild(fileIdInput);

        const fileSnInput = document.createElement("input");
        fileSnInput.setAttribute("type", "hidden");
        fileSnInput.setAttribute("name", "fileSn");
        fileSnInput.setAttribute("value", fileSn);
        form.appendChild(fileSnInput);
        document.body.appendChild(form);
        form.submit();
        document.body.removeChild(form);
    }

    function fnProcessView() {
        var form = document.createElement("form");
        form.setAttribute("method", "post");
        form.setAttribute("action", "/ss/qm/processBbsView.do");

        var bbsInnbField = document.createElement("input");
        bbsInnbField.setAttribute("type", "hidden");
        bbsInnbField.setAttribute("name", "bbsInnb");
        bbsInnbField.setAttribute("value", "${result.bbsInnb}");
        form.appendChild(bbsInnbField);

        document.body.appendChild(form);
        form.submit();
    }

    function fnAnsProcessView(){
        var form = document.createElement("form");
        form.setAttribute("method", "post");
        form.setAttribute("action", "/ss/qm/processAnsView.do");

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
                url: '/ss/qm/deleteQuestionManageForm.do',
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
    function deleteAns (bbsInnb){
        if (confirm("답변을 삭제하시겠습니까?")) {
            cm.ajax({
                url: '/ss/qm/deletebbsAns.do',
                type: 'POST',
                contentType: 'application/json',
                dataType: 'json',
                data: JSON.stringify({
                    bbsInnb: bbsInnb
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
                        <div class="flex jc-between">
                            <h3 class="title-lv3">Q&A 질문</h3>
                        </div>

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
                                    <th>구분</th>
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
                                <tr>
                                    <th>첨부파일</th>
                                    <td colspan="7">
                                        <c:if test="${empty fileList}">
                                            첨부파일이 없습니다.
                                        </c:if>
                                        <c:if test="${not empty fileList}">
                                            <c:forEach var="file" items="${fileList}">
                                                <a class="file-name" onclick="fnFileDownload('${file.fileId}' ,'${file.fileSn}');" >${file.atchFileNm}</a><br />
                                            </c:forEach>
                                        </c:if>
                                    </td>
                                </tr>
                                </tbody>
                            </table>
                        </div>
                    </div>
                    <!-- /cont -->

                    <div class="cont">
                        <h3 class="title-lv3">Q&A 답변</h3>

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
                                <%--<tr>
                                    <th>첨부파일</th>
                                    <td colspan="7">
                                        <a href="#" class="file-name" download="">파일이름.jpg</a>
                                    </td>
                                </tr>--%>
                                </tbody>
                            </table>
                        </div>
                    </div>
                    <!-- /cont -->
                </div>
            </div>
            <!-- .cont-wrap -->

            <div class="page-btn-wrap">
                <button type="button" class="btn btn-page gray" onclick="fnList()">목록</button>

                <!-- 일반 사용자 (user) -->
                <c:if test="${result.regId eq loginUser.userId}">
                    <c:if test="${empty result.bbsAns}">
                        <button type="button" class="btn btn-page blue" onclick="fnProcessView()">수정</button>
                    </c:if>
                    <button type="button" class="btn btn-page red" onclick="fnDeletebbs('${result.bbsInnb}')">삭제</button>
                </c:if>

                <!-- 관리자 (admin) -->
                <c:if test="${loginUser.authorCode eq 'admin'}">
                    <c:choose>
                        <c:when test="${empty result.bbsAns}">
                            <button type="button" class="btn btn-page" onclick="fnAnsProcessView()">답변 등록</button>
                        </c:when>
                        <c:otherwise>
                            <button type="button" class="btn btn-page blue" onclick="fnAnsProcessView()">답변 수정</button>
                            <button type="button" class="btn btn-page red" onclick="deleteAns('${result.bbsInnb}')">답변 삭제</button>
                        </c:otherwise>
                    </c:choose>
                </c:if>
            </div>
        </div>
        <form id="listFrm" name="listFrm" method="post">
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
