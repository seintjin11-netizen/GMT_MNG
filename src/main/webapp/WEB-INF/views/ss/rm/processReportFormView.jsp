<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">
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
        document.detailFrm.action = "/ss/rm/selectReportFormDetail.do";
        document.detailFrm.bbsInnb.value = bbsInnb;
        document.detailFrm.submit();
    }
    function fnList() {
        document.listFrm.action = "/ss/rm/selectReportFormManageList.do";
        document.listFrm.submit();
    }
    function fnProcess() {
        var form = $('#frm')[0];
        var formData = new FormData(form);

        $(".file-item.new-file").each(function() {
            var file = $(this).data("file"); // 저장된 파일 객체 가져오기
            formData.append("attach", file);
        });
        formData.append("deleteFiles", JSON.stringify(arrDeleteFile));

        formData.append('regId', '${result.bbsInnb != null ? result.regId : loginVO.userId}');

        var useYn = $('input[name="radio4"]:checked').val();

        formData.append('useYn', useYn);

        if($("#bbsTtl").val() === ''){
            alert("보고서 명을 입력하세요.");
            $("#bbsTtl").focus();
            return;
        }
        if($("#bbsCn").val() === ''){
            alert("보고서 설명을 입력하세요.");

            $("#bbsCn").focus();
            return;
        }
        if ($(".file-item").length === 0) {
            alert("첨부파일을 선택해주세요.");
            return;
        }
        var url = "/ss/rm/insertReportForm.do";
        if('${result.bbsInnb}' !== '') {
            formData.append('fileId', '${result.fileId}');
            formData.append('mdfcnId', '${loginVO.userId}');
            url = "/ss/rm/updateReportForm.do";
            formData.append('deleteFileList', JSON.stringify(arrDeleteFile));

        }
        $.ajax({
            type: "POST",
            enctype: 'multipart/form-data',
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
                    alert('저장에 실패하였습니다.');
                }
            },
            error: function (e) {
                alert('저장에 실패하였습니다.');
            }
        });
    }

    function fnDelete(){
        if(confirm("삭제 하시겠습니까?")){
            cm.ajax({url : "<c:url value='/ss/rm/deleteReportForm.do'/>", data : $(document.frm).serialize()}, fnDeleteSuccess);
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
                            <h3 class="title-lv3">보고서 서식 등록</h3>
                            <p class="required-ment">필수입력</p>
                        </div>

                        <form class="input-form" id="frm" name="frm" method="post">
                            <input type="hidden" name="bbsInnb" id="bbsInnb" value="${result.bbsInnb}" />
                            <table class="grid-list-b type3">
                                <colgroup>
                                    <col width="7%" />
                                    <col width="18%" />
                                    <col width="5%" />
                                    <col width="20%" />
                                    <col width="5%" />
                                    <col width="20%" />
                                </colgroup>
                                <tbody>
                                <tr class="small-pad">
                                    <th>서식번호</th>
                                    <td colspan="5">${result.bbsInnb != null ? result.bbsInnb : '자동으로 생성됩니다.'}</td>
                                    <%--<th><label for="" class="">보고자</label></th>
                                    <td>
                                        <div class="flex jc-start radio-wrap">
                            <span>
                              <input type="radio" name="radio2" id="radio-21" class="put-radio" checked />
                              <label for="radio-21" class="radio-label">부서 전체</label>
                            </span>
                                            <span>
                              <input type="radio" name="radio2" id="radio-22" class="put-radio" />
                              <label for="radio-22" class="radio-label">직접지정</label>
                            </span>
                                        </div>
                                    </td>--%>
                                    <%--<th><label for="" class="">사용여부</label></th>
                                    <td colspan="3">
                                        <div class="flex jc-start radio-wrap">
                                            <span>
                                                <input type="radio" name="radio4" id="radio-41" class="put-radio" value="N"
                                                     <c:if test="${result.useYn == 'N'}">checked</c:if> />
                                                <label for="radio-41" class="radio-label">미사용</label>
                                            </span>

                                            <span>
                                                <input type="radio" name="radio4" id="radio-42" class="put-radio" value="Y"
                                                     <c:if test="${result.useYn == 'Y'}">checked</c:if> />
                                                <label for="radio-42" class="radio-label">사용</label>
                                            </span>
                                        </div>
                                    </td>--%>
                                </tr>
                                <tr class="small-pad">
                                <th><label for="" class="">서비스 </label></th>
                                    <td colspan="5">
                                        <div class="flex jc-start">
                                            <c:if test="${result.bbsInnb == null}">
                                                <div class="flex jc-start">
                                                    <select class="put-basic put-select size-230" id="bbsSrvcId" name="bbsSrvcId">
                                                        <option value="">선택안함</option>
                                                        <c:forEach var="srvcList" items="${srvcList}">
                                                            <option value="${srvcList.srvcId}">${srvcList.srvcNm}</option>
                                                        </c:forEach>
                                                    </select>
                                                </div>
                                            </c:if>
                                            <c:choose>
                                                <c:when test="${empty result.bbsSrvcNm}">
                                                    전체
                                                </c:when>
                                                <c:otherwise>
                                                    ${result.bbsSrvcNm}
                                                </c:otherwise>
                                            </c:choose>
                                        </div>
                                    </td>
                                </tr>
                                <tr class="small-pad">
                                    <th><label for="" class="required">분류</label></th>
                                    <td colspan="5">
                                        <div class="flex jc-start">
                                            <select class="put-basic put-select size-230" id="bbsDtlSe" name="bbsDtlSe">
                                                <c:forEach var="bbsDtlSe" items="${bbsDtlSeList}">
                                                    <option value="${bbsDtlSe.cd}" <c:if test="${bbsDtlSe.cd == result.bbsDtlSe}">selected</c:if>>${bbsDtlSe.cdNm}</option>
                                                </c:forEach>
                                            </select>
                                        </div>
                                    </td>
                                    <%--<th><label for="" class="">유형</label></th>
                                    <td colspan="3">
                                        <div class="flex jc-start radio-wrap">
                            <span>
                              <input type="radio" name="radio3" id="radio-31" class="put-radio" checked />
                              <label for="radio-31" class="radio-label">정기보고서</label>
                            </span>
                                            <div class="flex compact jc-start align-items-center gap5">
                                                <select class="put-basic put-select size-100" id="">
                                                    <option>매주</option>
                                                    <option>-</option>
                                                    <option>-</option>
                                                </select>
                                                <select class="put-basic put-select size-100" id="">
                                                    <option>1주</option>
                                                    <option>-</option>
                                                    <option>-</option>
                                                </select>
                                                <select class="put-basic put-select size-100" id="">
                                                    <option>금</option>
                                                    <option>-</option>
                                                    <option>-</option>
                                                </select>
                                            </div>
                                            <span>
                              <input type="radio" name="radio3" id="radio-32" class="put-radio" />
                              <label for="radio-32" class="radio-label">수시보고서</label>
                            </span>
                                        </div>
                                    </td>--%>
                                </tr>
                                <tr class="small-pad">
                                    <th><label for="" class="required">보고서명</label></th>
                                    <td colspan="5">
                                        <div class="flex jc-start gap5">
                                            <input type="text" id="bbsTtl" name="bbsTtl" class="put-basic put-txt" placeholder="" value="${result.bbsTtl != null ? result.bbsTtl : ''}" />
                                        </div>
                                    </td>
                                </tr>
                                <tr class="small-pad">
                                    <th class="va-t"><label for="" class="required">설명</label></th>
                                    <td colspan="5">
                                        <textarea class="put-basic put-txtarea" id="bbsCn" name="bbsCn" placeholder="내용을 입력해주세요">${result.bbsCn != null ? result.bbsCn : ''}</textarea>
                                    </td>
                                </tr>
                                <tr class="small-pad">
                                    <th><label for="files" class="required">첨부파일</label></th>
                                    <td colspan="5">
                                        <div class="flex jc-start gap5">
                                            <input type="file" class="put-basic put-file size-230" id="files" name="attach" multiple  readonly />
                                            <label for="files" class="btn btn-put">파일 선택</label>
                                        </div>
                                        <div id="fileListContainer">
                                            <c:if test="${fileList != null && !fileList.isEmpty()}">
                                                <c:forEach var="file" items="${fileList}">
                                                    <div class="file-item existing-file " style="display: flex;" data-type="existing" data-file-id="${file.fileId}" data-file-sn="${file.fileSn}">
                                                        <a href="#" class="file-name">${file.atchFileNm}</a>
                                                        <button type="button" class="btn-file-delete"></button>
                                                    </div>
                                                </c:forEach>
                                            </c:if>
                                        </div>
                                    </td>
                                </tr>
                                </tbody>
                            </table>
                        </form>
                    </div>
                </div>
            </div>
            <!-- /cont-wrap -->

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
