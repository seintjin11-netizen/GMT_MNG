<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>시스템관리-관리자매뉴얼관리 상세</title>
</head>
<script>
    function fnList() {
        document.listFrm.action = "/ss/gm/selectGuideManageList.do";
        document.listFrm.submit();
    }
    function fnProcessView(){
        var form = document.createElement("form");
        form.setAttribute("method", "post");
        form.setAttribute("action", "/ss/gm/processBbsView.do");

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
                url: '/ss/gm/deleteGuideManageForm.do',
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
</script>
<body>
<div class="site-wrap">
    <!-- container START -->
    <div class="cont-wrap">
        <h2 class="title-lv2">관리자 매뉴얼</h2>

        <div class="detail-cont">
            <div class="cont">
                <h3 class="title-lv3">기본정보</h3>

                <table class="grid-list-b">
                    <colgroup>
                        <col width="5%" />
                        <col width="20%" />
                        <col width="5%" />
                        <col width="20%" />
                        <col width="5%" />
                        <col width="20%" />
                        <col width="5%" />
                        <col width="20%" />
                    </colgroup>
                    <tbody>
                    <tr>
                        <th>분류</th>
                        <td>${result.bbsDtlSeNm}</td>
                        <th>등록자</th>
                        <td>${result.regId}</td>
                        <th>등록일자</th>
                        <td colspan="4">${result.regDt}</td>
                    </tr>
                    <tr>
                        <th>제목</th>
                        <td colspan="7">${result.bbsTtl}</td>
                    </tr>
                    <tr>
                        <th class="va-t">내용</th>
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
            <!-- /cont -->
        </div>
    </div>
    <!-- /cont-wrap -->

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
    <input type="hidden" name="searchBbsDtlSe" value="<c:out value="${searchVO.searchBbsDtlSe }"/>"/>
</form>
    <!-- /container END -->
</body>
</html>
