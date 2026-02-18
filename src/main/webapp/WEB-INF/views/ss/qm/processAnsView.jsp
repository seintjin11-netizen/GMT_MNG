<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>시스템관리-Q&A관리 답변등록/수정</title>

</head>
<script>
    const bbsInnb = "${result.bbsInnb}";
    function fnDtail() {
        document.detailFrm.action = "/ss/qm/selectQuestionDetail.do";
        document.detailFrm.bbsInnb.value = bbsInnb;
        document.detailFrm.submit();
    }
    function fnProcessAns(){
        let bbsAns = document.getElementById('bbsAns').value;
        if(bbsAns == null || bbsAns == ''){
            alert('답변 내용을 입력해주세요.');
            return;
        }
        cm.ajax({
            url: '/ss/qm/updateAns.do',
            type: 'POST',
            data: JSON.stringify({
                bbsInnb: bbsInnb,
                bbsAns: bbsAns
            }),
            contentType: 'application/json',
            dataType: 'json',
            },fnProcessAnsSuccess);
    }
    function fnProcessAnsSuccess(result) {
        if (result.status === 'SUCCESS') {
            alert(result.message);
            fnDtail();
        } else {
            alert(result.message);
        }
    }
</script>
<body>
<div class="site-wrap">


            <div class="cont-wrap p0">
                <form>
                    <div class="detail-cont">
                        <div class="cont">
                            <h3 class="title-lv3">Q&A 질문</h3>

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
                                        <td>${result.emlAddr}</td>
                                        <th>등록일</th>
                                        <td>${result.regDt}</td>
                                    </tr>
                                    <tr>
                                        <th>구분</th>
                                        <td colspan="7">${result.bbsDtlSe}</td>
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
                                            <c:if test="${fileList} == null">
                                                첨부파일이 없습니다.
                                            </c:if>
                                            <c:forEach var="file" items="${fileList}">
                                                <a href="#" class="file-name" download="" onclick="fnFileDownload('<c:out value='${file.fileId}'/>', '<c:out value='${file.fileSn}'/>')" >${file.atchFileNm}</a><br />
                                            </c:forEach>
                                        </td>
                                    </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                        <!-- /cont -->

                        <div class="cont">
                            <div class="flex jc-between">
                                <h3 class="title-lv3">Q&A 답변등록</h3>
                                <p class="required-ment">필수입력</p>
                            </div>

                            <div class="input-form">
                                <table class="grid-list-b">
                                    <colgroup>
                                        <col width="7%" />
                                        <col width="" />
                                    </colgroup>
                                    <tbody>
                                    <tr class="small-pad">
                                        <th><label for="" class="required">답변 내용</label></th>
                                        <td colspan="7">
                                            <textarea class="put-basic put-txtarea" id="bbsAns" placeholder="내용을 입력해주세요">${result.bbsAns != null ? result.bbsAns : ''}</textarea>
                                        </td>
                                    </tr>
                                    <%--<tr class="small-pad">
                                        <th class="va-m"><label for="" class="">첨부파일</label></th>
                                        <td colspan="7">
                                            <div class="flex jc-start gap5">
                                                <input type="file" class="put-basic put-file size-230" id="putFile" readonly />
                                                <label for="putFile" class="btn btn-put">파일 선택</label>
                                            </div>
                                        </td>
                                    </tr>--%>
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
                <%--<button type="button" class="btn btn-page red">삭제</button>--%>
                <button type="button" class="btn btn-page gray" onclick="fnDtail()">취소</button>
                <button type="button" class="btn btn-page" onclick="fnProcessAns()">저장</button>
            </div>
        </div>
        <form id="detailFrm" name="detailFrm" method="post">
            <input type="hidden" name="bbsInnb" value="${result.bbsInnb}"/>
        </form>
    <!-- /container END -->
</body>
</html>
