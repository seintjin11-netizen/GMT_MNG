<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">
<script>
    function fnList() {
        document.listFrm.action = "/ss/rm/selectReportFormManageList.do";
        document.listFrm.submit();
    }

    function fnProcessView() {
        var form = document.createElement("form");
        form.setAttribute("method", "post");
        form.setAttribute("action", "/ss/rm/processBbsView.do");

        var bbsInnbField = document.createElement("input");
        bbsInnbField.setAttribute("type", "hidden");
        bbsInnbField.setAttribute("name", "bbsInnb");
        bbsInnbField.setAttribute("value", "${result.bbsInnb}");
        form.appendChild(bbsInnbField);

        document.body.appendChild(form);
        form.submit();
    }
    function fnDeletebbs(bbsInnb){
        if (confirm("보고서 서식을 삭제하시겠습니까?")) {
            cm.ajax({
                url: '/ss/rm/deleteReportForm.do',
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
                <h2 class="title-lv2">${result.bbsTtl}</h2>

                <div class="detail-cont">
                    <div class="cont">
                        <h3 class="title-lv3">기본 정보</h3>
                        <div class="grid-wrap">
                            <table class="grid-list-b">
                                <colgroup>
                                    <col width="7%" />
                                    <col width="18%" />
                                    <col width="5%" />
                                    <col width="20%" />
                                    <col width="5%" />
                                    <col width="20%" />
                                </colgroup>
                                <tbody>
                                <tr>
                                    <th>서식번호</th>
                                    <td>${result.bbsInnb}</td>

                                    <th>보고자</th>
                                    <td>${result.userNm}</td>
                                    <th>등록일</th>
                                    <td>${result.regDt}</td>
                                    <%--<th>사용여부</th>
                                    <td>
                                        <c:choose>
                                            <c:when test="${result.useYn == 'Y'}">사용</c:when>
                                            <c:otherwise>미사용</c:otherwise>
                                        </c:choose>
                                    </td>--%>
                                </tr>
                                <tr>
                                    <th>서비스</th>
                                    <td>
                                        <c:choose>
                                            <c:when test="${result.bbsSrvcNm == null}">전체</c:when>
                                            <c:otherwise>${result.bbsSrvcNm}</c:otherwise>
                                        </c:choose>
                                    </td>
                                    <th>분류</th>
                                    <td colspan="3">${result.bbsDtlSeNm}</td>
                                </tr>
                                <tr>
                                    <th>보고서명</th>
                                    <td colspan="5">${result.bbsTtl}</td>
                                </tr>
                                <tr>
                                    <th class="va-t">설명</th>
                                    <td colspan="5">
                                        ${result.bbsCn}
                                    </td>
                                </tr>
                                <tr>
                                    <th>첨부파일</th>
                                    <td colspan="5">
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

                    <%--<div class="cont">
                        <h4 class="title-lv4">미리보기</h4>

                        <div class="report-wrap">
                            <h3 class="report-tit">장애 대응 조치 보고서</h3>

                            <div class="grid-list-d">
                                <dl>
                                    <dt>건명</dt>
                                    <dd>-</dd>
                                    <dt>발행부서</dt>
                                    <dd>-</dd>
                                    <dt>검토, 대책부서</dt>
                                    <dd>-</dd>
                                </dl>
                                <dl>
                                    <dt>기종</dt>
                                    <dd>-</dd>
                                    <dt>발행일</dt>
                                    <dd>-</dd>
                                    <dt>부서</dt>
                                    <dd>-</dd>
                                </dl>
                                <dl>
                                    <dt>LOT수량</dt>
                                    <dd>-</dd>
                                    <dt>시료수</dt>
                                    <dd>-</dd>
                                    <dt>불량수</dt>
                                    <dd>-</dd>
                                    <dt>LOT수</dt>
                                    <dd>-</dd>
                                    <dt>고객명</dt>
                                    <dd>-</dd>
                                </dl>
                                <dl class="big">
                                    <dt>현상</dt>
                                    <dd>-</dd>
                                </dl>
                                <dl class="big">
                                    <dt>발생원인</dt>
                                    <dd>-</dd>
                                </dl>
                                <dl class="big">
                                    <dt>
                                        계정조치
                                        <br />
                                        사&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;항
                                    </dt>
                                    <dd>-</dd>
                                </dl>
                                <dl class="big">
                                    <dt>비고</dt>
                                    <dd>-</dd>
                                </dl>
                            </div>
                        </div>
                    </div>--%>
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
