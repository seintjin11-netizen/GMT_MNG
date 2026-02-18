<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>시스템관리-관리자매뉴얼관리 등록/수정</title>
</head>
<script>
    var arrDeleteFile = [];
    $(document).ready(function() {
        $("#files").on("change", function(event) {
            var files = event.target.files;

            for (let i = 0; i < files.length; i++) {
                let file = files[i];

                // 새로 추가된 파일을 기존 파일 목록(`fileListContainer`)에 추가
                let newFileDiv = $("<div class='file-item new-file' style='display: flex;' data-type='new'></div>");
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
    function goBackProcess(){
        let bbsInnb = $("#bbsInnb").val();
        if(bbsInnb != null && bbsInnb != ''){
            fnDetail();
        }else{
           fnList();
        }
    }
    function fnDetail() {
        document.detailFrm.action = "/ss/gm/selectGuideDetail.do";
        document.detailFrm.submit();
    }
    function fnList() {
        document.listFrm.action = "/ss/gm/selectGuideManageList.do";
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
        var url = "/ss/gm/insertGuideManageForm.do";
        if('${result.bbsInnb}' !== '') {
            formData.append('fileId', '${result.fileId}');
            formData.append('mdfcnId', '${loginVO.userId}');
            url = "/ss/gm/updateGuideManageForm.do";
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
            cm.ajax({url : "<c:url value='/ss/qm/deleteGuideManageForm.do'/>", data : $(document.frm).serialize()}, fnDeleteSuccess);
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
                    <h3 class="title-lv3">기본정보</h3>
                    <p class="required-ment">필수입력</p>
                </div>

                <form class="input-form" id="frm" name="frm" method="post">
                    <table class="grid-list-b type3">
                        <input type="hidden" name="bbsInnb" id="bbsInnb" value="${result.bbsInnb}" />
                        <colgroup>
                            <col width="7%" />
                            <col />
                        </colgroup>
                        <tbody>
                        <tr class="small-pad">
                            <th><label for="" class="required">분류</label></th>
                            <td>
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
                            <th><label for="" class="required">제목</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" id="bbsTtl" name="bbsTtl" class="put-basic put-txt" placeholder="" value="${result.bbsTtl != null ? result.bbsTtl : ''}"/>
                                </div>
                            </td>
                        </tr>
                        <tr class="small-pad">
                            <th class="va-t"><label for="" class="required">내용</label></th>
                            <td>
                                <textarea class="put-basic put-txtarea" id="bbsCn" name="bbsCn" placeholder="내용을 입력해주세요">${result.bbsCn != null ? result.bbsCn : ''}</textarea>
                            </td>
                        </tr>
                        <tr class="small-pad">
                            <th><label for="" class="">첨부파일</label></th>
                            <td>
                                <div class="flex jc-start gap5">
                                    <input type="file" class="put-basic put-file size-230" id="files" name="attach" multiple readonly />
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
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </form>
            </div>
            <!-- /cont -->
        </div>
    </div>
    <!-- /cont-wrap -->

    <div class="page-btn-wrap">
        <button type="button" class="btn btn-page gray" onclick="goBackProcess()">취소</button>
        <button type="button" class="btn btn-page" onclick="fnProcess()">저장</button>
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
<form id="detailFrm" name="detailFrm" method="post">
    <input type="hidden" name="bbsInnb" value="${result.bbsInnb}"/>
</form>
    <!-- /container END -->
</body>
</html>
