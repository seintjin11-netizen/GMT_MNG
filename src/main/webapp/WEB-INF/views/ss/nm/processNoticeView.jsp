<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>공지사항 등록/수정</title>
</head>
<script>
    var arrDeleteFile = [];
    $(document).ready(function() {
        $("#files").on("change", function(event) {
            var files = event.target.files;

            for (let i = 0; i < files.length; i++) {
                let file = files[i];

                // 새로 추가된 파일을 기존 파일 목록(`fileListContainer`)에 추가

                let newFileDiv = $("<div class='file-item new-file' style='display: flex; data-type='new'></div>");
                newFileDiv.html(`
                <span class="file-name">\${file.name}</span>
                <button type="button" class="btn-file-delete"></button>
            `);

                // 기존 파일 목록에 추가
                $("#fileListContainer").append(newFileDiv);

                // 파일 객체를 `fileListContainer`에 데이터로 저장
                newFileDiv.data("file", file);
            }

            // 파일 선택 후 input 초기화 (같은 파일을 다시 추가할 수 있도록)
            $(this).val("");
        });

        // 파일 삭제 이벤트 (이벤트 위임 방식)
        $(document).on("click", ".btn-file-delete", function() {
            var parentDiv = $(this).closest(".file-item");
            var fileType = parentDiv.data("type");

            if (fileType === "existing") {
                // 기존 파일 삭제 -> 삭제 배열에 추가
                var fileId = parentDiv.data("file-id");
                var fileSn = parentDiv.data("file-sn");

                arrDeleteFile.push({ fileId: fileId, fileSn: fileSn });
            }

            // 화면에서 제거 (새 파일과 기존 파일 모두)
            parentDiv.remove();
        });
    })

    const bbsInnb = "${result.bbsInnb}";

    function goBackProcess(){
        if(bbsInnb != null && bbsInnb != ''){
            fnDetail();
        }else{
            fnList();
        }
    }
    function fnDetail() {
        document.detailFrm.action = "/ss/nm/selectNoticeDetail.do";
        document.detailFrm.bbsInnb.value = bbsInnb;
        document.detailFrm.submit();
    }
    function fnList() {
        document.listFrm.action = "/ss/nm/selectNtcnList.do";
        document.listFrm.submit();
    }
    function fnProcess() {
        var formData = new FormData($('#frm')[0]);
        formData.append('regId', '${result.bbsInnb != null ? result.regId : loginVO.userId}');
        formData.append('useYn', 'Y');

        if($("#bbsTtl").val() === ''){
            alert("제목을 입력하세요.");
            $("#bbsTtl").focus();
            return;
        }
        if($("#bbsCn").val() === ''){
            alert("내용을 입력하세요.");
            $("#bbsCn").focus();
            return;
        }

        var url = "/ss/nm/insertNoticeManageForm.do";
        if('${result.bbsInnb}' !== '') {
            formData.append('mdfcnId', '${loginVO.userId}');
            url = "/ss/nm/updateNoticeManageForm.do";
        }
        $.ajax({
            type: "POST",
            url: url,
            data: formData,
            processData: false,
            contentType: false,
            cache: false,
            success: function (data) {
                if(data.status === 'SUCCESS') {
                    alert('저장되었습니다.');
                    fnList();
                } else {
                    alert('수정되었습니다.');
                    fnDtail();
                }
            },
            error: function (e) {
                alert('저장에 실패하였습니다.');
            }
        });
    }

    function fnDelete(){
        if(confirm("삭제 하시겠습니까?")){
            cm.ajax({url : "<c:url value='/ss/qm/deleteNoticeManageForm.do'/>", data : $(document.frm).serialize()}, fnDeleteSuccess);
        }
    }
</script>


<body>
<div class="site-wrap">
            <div class="cont-wrap p0">
                <form id="frm" name="frm" method="post">
                    <input type="hidden" name="bbsInnb" id="bbsInnb" value="${result.bbsInnb}" />
                    <div class="detail-cont">
                        <div class="cont">
                            <div class="flex jc-between">
                                <h3 class="title-lv3">공지사항 등록/수정</h3>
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
                                        <th><label for="bbsSrvcId" class="required">서비스 선택</label></th>
                                        <td colspan="7">
                                            <c:if test="${result.bbsInnb == null}">
                                                <div class="flex jc-start">
                                                    <select class="put-basic put-select size-230" id="bbsSrvcId" name="bbsSrvcId">
                                                            <%-- bbsDtlSeList 구분 선택 option 생성--%>
                                                        <option value="">선택안함</option>
                                                        <c:forEach var="srvcList" items="${srvcList}">
                                                            <option value="${srvcList.srvcId}">${srvcList.srvcNm}</option>
                                                        </c:forEach>
                                                    </select>
                                                </div>
                                            </c:if>
                                            ${result.bbsSrvcNm}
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
                                        <th><label for="bbsCn" class="required">내용</label></th>
                                        <td colspan="7">
                                            <textarea class="put-basic put-txtarea" id="bbsCn" name="bbsCn" placeholder="내용을 입력해주세요">${result.bbsCn != null ? result.bbsCn : ''}</textarea>
                                        </td>
                                    </tr>
                                    <%--<tr class="small-pad">
                                        <th class="va-m"><label for="files" class="">첨부파일</label></th>
                                        <td colspan="7">
                                            <div class="flex jc-start gap5">
                                                <input type="file" class="put-basic put-file size-230" id="files" name="attach" multiple  readonly />
                                                <label for="files" class="btn btn-put">파일 선택</label>
                                            </div>
                                            <div id="fileListContainer">
                                                <c:if test="${fileList != null && !fileList.isEmpty()}">
                                                    <c:forEach var="file" items="${fileList}">
                                                        <div class="file-item existing-file" style="display: flex;" data-type="existing" data-file-id="${file.fileId}" data-file-sn="${file.fileSn}">
                                                            <a href="#" class="file-name">${file.atchFileNm}</a>
                                                            <button type="button" class="btn-file-delete"></button>
                                                        </div>
                                                    </c:forEach>
                                                </c:if>
                                            </div>
                                            <!-- 새로 추가한 파일 목록 -->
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
                <button type="button" class="btn btn-page gray" onclick="goBackProcess()">취소</button>
                <button type="button" class="btn btn-page" onclick="fnProcess()">저장</button>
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
        </form>
    <!-- /container END -->
</body>
</html>
