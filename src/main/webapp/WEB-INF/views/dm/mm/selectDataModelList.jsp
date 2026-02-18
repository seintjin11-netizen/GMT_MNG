<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html lang="ko">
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
    // 서비스 데이터 모델 리스트
    let dataMdlArr = [];
    // 데이터 모델 필드 리스트
    let dataMdlFldArr = [];
    // 삭제할 데이터 모델 ID 배열
    let delDataMdlIdArr = [];
    // 삭제할 데이터 모델 필드 ID 배열
    let delDataFldIdArr = [];
    // 데이터 모델 순번
    let dataMdlIdx = '<c:out value="${dataMdlIdx}"/>';
    // 데이터 모델 필드 순번
    let dataFldIdx = 0;
    // 수정, 등록할 데이터 모델 순번
    let targetDataMdlIdx = -1;

    let flag = '';
    $(document).ready(function(){
        $("frm").on("submit", function(e) {
            e.preventDefault(); // 폼 기본 제출 동작 막기
        });
        fnDataModelList();
    });

    //데이터 모델 목록
    function fnDataModelList() {

        $.ajax({
            url: "<c:url value='/dm/mm/selectDataModelListAjax.do'/>",
            dataType: 'json',
            data: $(document.frm).serialize(),
            success: function(data) {
                dataMdlArr = data.dataModelList || [];
                var tableBody = $('.grid-list-a tbody');
                tableBody.empty();
                if(data.dataModelList.length == 0) {
                    var row = '<tr><td colspan="4">데이터 모델이 없습니다.</td></tr>';
                    tableBody.append(row);
                }else {
                    $.each(data.dataModelList, function (index, item) {
                        var row = '<tr onclick=\'fnDataFieldList(' + JSON.stringify(item) + ', this)\'>'
                            + '<td><div class="check-wrap">'
                            + '<span>'
                            + '<input type="hidden" name="srvcDataMdlId" value="' + item.srvcDataMdlId + '" />'
                            //+ '<input type="hidden" name="srvcDataMdlId" id="srvcDataMdlId" value="' + item.srvcDataMdlId + '" />'
                            + '<input type="checkbox"  id="chk-' + index + '" onclick="fnChkValid(this, \'chk-all\')" class="put-check" />'
                            + '<label for="chk-' + index + '" class="check-label"></label>'
                            + '</span>'
                            + '</div></td>'
                            + '<td>' + item.srvcNm + '</td>'
                            + '<td>' + item.dataMdlNm + '</td>'
                            + '<td>' + item.cntanrNm + '</td>'
                            + '</tr>';
                        tableBody.append(row);
                    });
                }
            },
            error: function (xhr, status, error) {
                console.error('Error fetching data models:', error);
            }
        });
    }

    function fnSearch(){
        fnDataModelList();
    }

    // 데이터 필드 목록
    function fnDataFieldList(rowElement,trElement) {
        dataFldIdx = 0;
        dataMdlFldArr= [];
        delDataFldIdArr=[];
        document.querySelectorAll('.grid-list-a tbody tr').forEach(tr => {
            tr.classList.remove('selected');
        });

        trElement.classList.add('selected');
        $(".gray-box .title-lv3").text("["+rowElement.srvcNm+"] 데이터 필드 모델 리스트");
        var tableBody = $('.grid-wrap .input-form .grid-list-b tbody');
        tableBody.empty();
        dataMdlFldArr = rowElement.modelFieldVOList || [];
        if (!rowElement.modelFieldVOList || rowElement.modelFieldVOList.length === 0) {
            var row = '<tr><td colspan="4">필드 데이터가 없습니다.</td></tr>';
            tableBody.append(row);
        } else {
            $.each(rowElement.modelFieldVOList, function(i, field) {
                var radioChecked = {
                    'STRING': '',
                    'INTEGER': '',
                    'FLOAT': '',
                    'BOOLEAN': ''
                };
                radioChecked[field.dataFrmtSeCd] = 'checked';
                var row =
                    `<tr>
                        <td>
                        <div class="check-wrap">
                            <span>
                                <input type="checkbox" id="chk-field-\${dataFldIdx}" onclick="fnChkValid(this, 'chk-all-field')" class="put-check" />
                                <label for="chk-field-\${dataFldIdx}" class="check-label"></label>
                            </span>
                        </div>
                    </td>

                    <input type="hidden" name="dataMdlFldId" value="\${field.dataMdlFldId || ''}">
                    <td><input type="text" name="dataFld" class="put-basic put-txt" placeholder="" value="\${field.dataFld || ''}"></td>
                    <td><input type="text" name="dataFldNm" class="put-basic put-txt" placeholder="" value="\${field.dataFldNm || ''}"></td>
                    <td>
                        <div class="flex jc-start radio-wrap small-gap">
                            <span>
                                <input type="radio" name="dataFrmtSeCd-\${dataFldIdx}" id="radio-\${dataFldIdx}-1" value="STRING" class="put-radio" \${radioChecked['STRING']} />
                                <label for="radio-\${dataFldIdx}-1" class="radio-label">String</label>
                            </span>
                            <span>
                                <input type="radio" name="dataFrmtSeCd-\${dataFldIdx}" id="radio-\${dataFldIdx}-2" value="INTEGER" class="put-radio" \${radioChecked['INTEGER']} />
                                <label for="radio-\${dataFldIdx}-2" class="radio-label">Integer</label>
                            </span>
                            <span>
                                <input type="radio" name="dataFrmtSeCd-\${dataFldIdx}" id="radio-\${dataFldIdx}-3" value="FLOAT" class="put-radio" \${radioChecked['FLOAT']} />
                                <label for="radio-\${dataFldIdx}-3" class="radio-label">Float</label>
                            </span>
                            <span>
                                <input type="radio" name="dataFrmtSeCd-\${dataFldIdx}" id="radio-\${dataFldIdx}-4" value="BOOLEAN" class="put-radio" \${radioChecked['BOOLEAN']} />
                                <label for="radio-\${dataFldIdx}-4" class="radio-label">Boolean</label>
                            </span>
                        </div>
                    </td>
                </tr>`;
                tableBody.append(row);
                dataFldIdx++;
            });
        }
        document.querySelector('#chk-all-field').checked = false;
    }
    //전체 체크
    function fnAllChk(el, target) {
        let chkInputs = document.querySelectorAll(target + ' input[type="checkbox"]');
        chkInputs.forEach((input) => {
            input.checked = el.checked;
        });
    }
    //단일 체크
    function fnChkValid(chkEl, targetId) {
        let chkValid = true;
        chkEl.closest('tbody').querySelectorAll('input[type="checkbox"]').forEach((chkEl) => {
            if (!chkEl.checked) {
                chkValid = false;
                return false;
            }
        });
        let targetEl = document.querySelector('#' + targetId);
        targetEl.checked = chkValid;
    }

    // 데이터 필드 row 추가
    function fnAddDataFld() {
        let selectedTr = document.querySelector('.grid-list-a tbody tr.selected');
        if (!selectedTr) {
            alert("데이터 모델을 선택해 주세요");
            return;
        }
        const popDataMdlFldBodyEl = document.querySelector('.grid-list-b tbody');

        let noDataMessageTr = popDataMdlFldBodyEl.querySelector('tr td[colspan="4"]');
        if (noDataMessageTr && noDataMessageTr.textContent.includes("필드 데이터가 없습니다.")) {
            noDataMessageTr.parentElement.remove();
        }

        let trEl = document.createElement('tr');
        let trInnerHtml = `
        <td>
            <div class="check-wrap">
                <span>
                    <input type="checkbox" id="chk-field-\${dataFldIdx}" class="put-check" onclick="fnChkValid(this, 'chk-all-field')"/>
                    <label for="chk-field-\${dataFldIdx}" class="check-label"></label>
                </span>
            </div>
        </td>
        <td>
            <input type="text" name="dataFld" class="put-basic put-txt" placeholder=""/>
        </td>
        <td>
            <input type="text" name="dataFldNm" class="put-basic put-txt" placeholder=""/>
        </td>
        <td>
            <div class="flex jc-start radio-wrap small-gap">
                <c:forEach items="${cmmnCodeList}" var="dataFrmtSeCd" varStatus="status">
                    <span>
                        <input type="radio" name="dataFrmtSeCd-\${dataFldIdx}" id="radio-\${dataFldIdx}-${status.count}" value="${dataFrmtSeCd.comCd}" class="put-radio" />
                        <label for="radio-\${dataFldIdx}-${status.count}" class="radio-label">${dataFrmtSeCd.comCdNm}</label>
                    </span>
                </c:forEach>
            </div>
        </td>
        `;
        trEl.innerHTML = trInnerHtml;
        popDataMdlFldBodyEl.appendChild(trEl);
        document.querySelector('#chk-all').checked = false;
        dataFldIdx++;
    }

    //데이터 모달 수정/등록
    function fnDataMdlPop(btnEl) {
        const anypop = $('.layerpop1');
        const popBtn = $(btnEl);
        const editBool = popBtn.hasClass('edit');
        let checkEls = document.querySelectorAll('.grid-list-a tbody input[type="checkbox"]:checked');

        if (editBool) {
            if (checkEls && checkEls.length == 0) {
                alert('수정할 데이터 모델을 선택해주세요.');
                return false;
            } else if (checkEls && checkEls.length > 1) {
                alert('수정할 데이터 모델을 1가지만 선택해주세요.');
                return false;
            }
        }

        const popcloseBtns = anypop.find('.btn-close');
        let btnPositon = popBtn;

        $('.modal-body input[type="text"], .modal-body input[type="number"]').val('');
        $('.modal-body input[name="selectSrvcId"]').val('');

        if (!popBtn.hasClass('on')) {
            popBtn.addClass('on').removeClass('off');
            anypop.attr('tabindex', 0).fadeIn().focus();
        }

        if (editBool) {
            $(".title-lv3").text('데이터 모델 리스트 수정');
            $("#btnSave").text("수정");
            let dataMdlSn = checkEls[0].id.replace('chk-', '');
            targetDataMdlIdx = dataMdlSn;

            let dataMdlObj = dataMdlArr[dataMdlSn];

            let srvcIdEl = anypop.find('#selectSrvcId');
            let dataMdlNmEl = anypop.find('#dataMdlNm');
            let cntanrNmEl = anypop.find('#cntanrNm');
            let dataMdlFldBodyEl = document.querySelector('.layerpop1 .grid-list-b tbody');

            srvcIdEl.val(dataMdlObj.srvcId).prop('disabled', true);
            dataMdlNmEl.val(dataMdlObj.dataMdlNm);
            cntanrNmEl.val(dataMdlObj.cntanrNm);
        }else{
            $(".title-lv3").text('데이터 모델 리스트 등록');
            $("#btnSave").text("등록");
            targetDataMdlIdx = -1;
        }

        $(popcloseBtns).each((_, popcloseBtn) => {
            $(popcloseBtn).on('click', function () {
                anypop.fadeOut().addClass('off');
                popBtn.removeClass('on').addClass('off');

                btnPositon.focus();
            });
        })
    }

    function fnProcessDataMdl() {
        // 추가인 경우
        if (!dataMdlValid()) {
            return false;
        }
        const dataMdlPopEl = $('.layerpop1');
        const srvcId = dataMdlPopEl.find('#selectSrvcId');

        dataFldArr = [];
        //const dataMdlFldTrEl = dataMdlPopEl.find('#.grid-list-b tbody tr');
        let dataModelManageVO = {
            'dataMdlNm': $(dataMdlPopEl).find('#dataMdlNm').val(),
            'cntanrNm': $(dataMdlPopEl).find('#cntanrNm').val(),
            'bscMdlYn': 'N',
            'srvcId' : srvcId.val()
        };
        let dataMdlChks = document.querySelectorAll('.grid-list-a tbody input[type="checkbox"]:checked');

        if (dataMdlChks.length > 0) {
            let checkedBox = dataMdlChks[0];

            let hiddenInput = checkedBox.previousElementSibling;

            if (hiddenInput && hiddenInput.type === "hidden") {
                let srvcDataMdlId = hiddenInput.value;

                dataModelManageVO.srvcDataMdlId = srvcDataMdlId;
            }
        }


        if (confirm("<spring:message code="process.confirm"/>")) {
            cm.ajax({
                url : "<c:url value='/dm/mm/processDataModelAjax.do'/>",
                type: "POST",
                // data : sendData,
                data: JSON.stringify(dataModelManageVO),
                contentType: 'application/json',
                dataType: 'json',
            }, fnProcessSuccess);
        }
    }

    // 서비스 등록/수정 성공 시 리턴 함수
    function fnProcessSuccess(result) {
        if (result.status === 'SUCCESS') {
            alert('<spring:message code="process.confirm.success"/>');
            location.reload();
        } else {
            alert(result.message);
        }
    }

    function dataMdlValid() {
        let result = true;
        document.querySelectorAll('.layerpop1 input[type="text"]').forEach((validItem) => {
            if (validItem.value == null || validItem.value == '' || validItem.value.trim() === '') {
                result = false;
                alert('해당 값은 필수 항목입니다.');
                validItem.focus();
                return false;
            }
        });

        return result;
    }
    function dataFldValid() {
        let result = true;
        document.querySelectorAll('.grid-wrap .grid-list-b tbody tr').forEach((row) => {
            let textInputs = row.querySelectorAll('input[type="text"]');
            let radioInputs = row.querySelectorAll('input[type="radio"]');
            let radioChecked = Array.from(radioInputs).some(radio => radio.checked);

            textInputs.forEach((validItem) => {
                if (validItem.value == null || validItem.value == '' || validItem.value.trim() === '') {
                    result = false;
                    alert('해당 값은 필수 항목입니다.');
                    validItem.focus();
                    return false;
                }
            });

            if(radioInputs.length > 0){
                if (!radioChecked) {
                    result = false;
                    alert('Data Format 항목을 선택해 주세요.');
                    radioInputs[0].focus();
                    return false;
                }
            }

        });

        return result;
    }
    // 데이터 모델 row 리스트 삭제
    function fnDeleteDataModelList() {
        delDataMdlIdArr = [];
        delDataFldIdArr = [];
        const dataModelChks = document.querySelectorAll('.grid-list-a tbody input[type="checkbox"]:checked');
        let dataModelManageVO = {};
        dataModelChks.forEach((delItem) => {
            let delIndex = delItem.id.replace('chk-', '');
            let delDataMdlObj = dataMdlArr[delIndex];
            if (delDataMdlObj.srvcDataMdlId) {
                delDataMdlIdArr.push(delDataMdlObj.srvcDataMdlId);
            }
            if (delDataMdlObj.modelFieldVOList && delDataMdlObj.modelFieldVOList.length > 0) {
                delDataMdlObj.modelFieldVOList.forEach((delFldItem) => {
                    delDataFldIdArr.push(delFldItem.dataMdlFldId);
                });
            }
            dataModelManageVO.delDataMdlIdList = delDataMdlIdArr;
            dataModelManageVO.delDataFldIdList = delDataFldIdArr;
        });
        if (confirm("<spring:message code="delete.confirm"/>")) {
            cm.ajax({
                url : "<c:url value='/dm/mm/deleteDataMdlListAjax.do'/>",
                type: "POST",
                // data : sendData,
                data: JSON.stringify(dataModelManageVO),
                contentType: 'application/json',
                dataType: 'json',
            },function (result){
                if (result.status === 'SUCCESS') {
                    alert('<spring:message code="delete.confirm.success"/>');
                    //document.moveFrm.ri.value = result.result.ri;
                    //fnMove('detail');
                    location.reload();
                } else {
                    alert(result.message);
                }
            });
        }
    }
    // 데이터 모델 필드 row 리스트 삭제
    function fnDeleteDataFldList() {
        const dataFldChks = document.querySelectorAll('.grid-list-b tbody input[type="checkbox"]:checked');
        console.log('dataFldChks -> ', dataFldChks);

        dataFldChks.forEach((delItem) => {
            let delIndex = delItem.id.replace('chk-field-', '');
            let delDataMdlFldObj = dataMdlFldArr[delIndex];
            if (delDataMdlFldObj && delDataMdlFldObj.dataMdlFldId) {
                delDataFldIdArr.push(delDataMdlFldObj.dataMdlFldId);
            }
        delItem.closest('tr').remove();
        });

        let dataFldTrEl = document.querySelectorAll('.grid-wrap .grid-list-b tbody tr');
        if (dataFldTrEl.length === 0) {
            let noDataMessageTr = document.createElement('tr');
            noDataMessageTr.innerHTML = '<td colspan="4">필드 데이터가 없습니다.</td>';
            document.querySelector('.grid-list-b tbody').appendChild(noDataMessageTr);
        }

    }
    // 데이터 모델 필드 저장, 수정, 삭제
    function fnProcessDataMdlField() {
        let dataFldTrEl = document.querySelectorAll('.grid-wrap .grid-list-b tbody tr');
        let srvcDataMdlId;

        let hasData = Array.from(dataFldTrEl).some(tr => tr.querySelector('input[name="dataFld"]'));

        if (!hasData && delDataFldIdArr.length === 0) {
            alert("저장할 데이터가 없습니다.");
            return;
        }

        if (document.querySelectorAll('.selected').length === 0) {
            alert("데이터 모델을 선택해 주세요");
            return;
        }

        srvcDataMdlId = $(".selected input[name='srvcDataMdlId']").val();

        if (!dataFldValid()) {
            return false;
        }

        let dataModelManageVO = {
            modelFieldVOList: [],
            delDataFldIdList: delDataFldIdArr
        };



        dataFldTrEl.forEach((dataMdlFld, index) => {
            let selectedRadio = dataMdlFld.querySelector(`input[type="radio"]:checked`);
            let dataMdlFldId = dataMdlFld.querySelector('input[name="dataMdlFldId"]');

            const val = dataMdlFld.querySelector('input[name="dataFld"]')?.value;

            if(val != null && val.trim() !== ''){
                let dataFldObj = {
                    'dataFld': dataMdlFld.querySelector('input[name="dataFld"]').value,
                    'dataFldNm': dataMdlFld.querySelector('input[name="dataFldNm"]').value,
                    'dataFrmtSeCd': selectedRadio ? selectedRadio.value : '',
                };

                if (dataMdlFldId) {
                    dataFldObj.dataMdlFldId = dataMdlFldId.value;
                }else{
                    dataFldObj.srvcDataMdlId = srvcDataMdlId;
                }
                dataMdlFldArr.push(dataFldObj);
                dataModelManageVO.modelFieldVOList.push(dataFldObj);
            }

        });
        if (confirm("<spring:message code="process.confirm"/>")) {
            cm.ajax({
                url : "/dm/mm/processDataModelFldAjax.do",
                type: "POST",
                data: JSON.stringify(dataModelManageVO),
                contentType: 'application/json',
                dataType: 'json',
            }, function (result){
                if (result.status === 'SUCCESS') {
                    alert('<spring:message code="process.confirm.success"/>');
                    location.reload();
                } else {
                    alert(result.message);
                }
            }, function (xhr, status, error) {
                console.error('Error processing data model field:', error);
            }
            );
        }
    }

    // 기기 목록 엑셀 다운로드
    function fnExcelDownload() {

        cm.fnLoading(true);
        $.ajax({
            url: '/dm/mm/downloadDataModelListExcelAjax.do',
            type: 'POST',
            data: $(document.frm).serialize(),
            xhrFields: {
                responseType: 'blob' // 서버에서 Blob 형태로 파일을 받음
            },
            success: function(response) {
                // Blob으로 받은 데이터를 처리하여 다운로드 시작
                let downloadLink = document.createElement("a");
                let blob = response;
                let url = window.URL.createObjectURL(blob);

                let today = new Date();
                let year = today.getFullYear();
                let month = (today.getMonth() + 1).toString().padStart(2, '0'); // 1월은 0부터 시작하므로 +1
                let day = today.getDate().toString().padStart(2, '0');
                let currentDate = `\${year}\${month}\${day}`; // 날짜 포맷 (예: 20241209)

                downloadLink.href = url;
                downloadLink.download = `데이터모델목록_\${currentDate}.xlsx`;
                document.body.appendChild(downloadLink); // 링크 DOM에 추가
                downloadLink.click();
                downloadLink.remove();

                cm.fnLoading(false);
            },
            error: function(xhr, status, error) {
                alert("엑셀 다운로드 중 오류가 발생했습니다.");
                cm.fnLoading(false);
            }
        });
    }


</script>
<body>
<div class="site-wrap">
    <!-- container START -->
    <div class="cont-wrap half-wrap">
        <div class="cont line-box">
            <%--<h3 class="title-lv3">데이터 모델 리스트</h3>--%>
            <form class="search-form" name="frm" id="frm" onsubmit="return false;">
                <div class="search-form-rows flex">
                    <div class="row flex align-items-center">
                        <div class="flex jc-start put-label">
                            <label class="flex" for="">검색</label>
                        </div>
                        <div class="flex jc-start gap5">
                            <div class="flex gap5">
                                <select class="put-basic put-select size-100" id="searchSe" name="searchSe">
                                    <option value="">전체</option>
                                    <option value="SRVC_NM">서비스명</option>
                                    <option value="DATA_FILD_NM">필드명</option>
                                </select>
                                <input type="text" class="put-basic put-txt" id="searchKeyword" name="searchKeyword" placeholder="검색어를 입력하세요" />
                                <button type="button" class="btn btn-basic blue btn-search" onclick="fnSearch();">검색</button>
                            </div>
                        </div>
                    </div>
                </div>
                <!-- /search-form-rows -->
            </form>
            <!-- ./search-form -->

            <div class="result-wrap">
                <div class="result-top">
                    <div class="btn-wrap gap10">
                        <button type="button" class="btn btn-line-icon delete" onclick="fnDeleteDataModelList();">삭제</button>
                        <button type="button" class="btn btn-line with-icon download" onclick="fnExcelDownload();">다운로드</button>
                    </div>
                </div>
                <!-- /result-top -->

                <div class="grid-wrap">
                    <table class="grid-list-a">
                        <colgroup>
                            <col />
                            <col />
                            <col />
                            <col />
                        </colgroup>
                        <thead>
                        <tr class="lg-pad">
                            <th>
                                <div class="check-wrap">
                                    <span>
                                      <input type="checkbox" name="" id="chk-all" class="put-check" onclick="fnAllChk(this, '.grid-list-a tbody')"/>
                                      <label for="chk-all" class="check-label"></label>
                                    </span>
                                </div>
                            </th>
                            <th>서비스</th>
                            <th>Data Model</th>
                            <th>Container</th>
                        </tr>
                        </thead>
                        <tbody>
                        </tbody>
                    </table>
                </div>
                <!-- /grid-wrap -->

                <div class="btn-wrap right gap10 mt10">
                    <button type="button" class="btn btn-section edit off" onclick="fnDataMdlPop(this);">수정</button>
                    <button type="button" class="btn btn-section off" onclick="fnDataMdlPop(this);">추가</button>
                </div>
            </div>
            <!-- /result-wrap -->
        </div>
        <!-- /cont -->

        <div class="cont">
            <div class="gray-box">
                <h3 class="title-lv3">데이터 필드 리스트</h3>

                <div class="result-wrap">
                    <div class="result-top mt10">
                        <div class="btn-wrap gap10">
                            <button type="button" class="btn btn-line-icon delete" onclick="fnDeleteDataFldList()">삭제</button>
                            <%--<button type="button" class="btn btn-line-icon edit">수정</button>--%>
                        </div>

                        <button type="button" class="btn btn-line-icon" onclick="fnAddDataFld()">
                            <i class="fa-solid fa-plus"></i>
                        </button>
                    </div>
                    <!-- /result-top -->

                    <div class="grid-wrap">
                        <div class="input-form">
                            <table class="grid-list-b type2 td-center">
                                <colgroup>
                                    <col />
                                    <col width="25%" />
                                    <col width="25%" />
                                    <col width="45%" />
                                </colgroup>
                                <thead>
                                <tr>
                                    <th>
                                        <div class="check-wrap">
                                            <span>
                                              <input type="checkbox" name="" id="chk-all-field" class="put-check" onclick="fnAllChk(this,'.grid-list-b tbody')"/>
                                              <label for="chk-all-field" class="check-label"></label>
                                            </span>
                                        </div>
                                    </th>
                                    <th>Data Field</th>
                                    <th>Data Field 이름</th>
                                    <th>Data Format</th>
                                </tr>
                                </thead>
                                <tbody>
                                <tr><td colspan="4">필드 데이터가 없습니다.</td></tr>
                                <%--<tr>
                                    <td>
                                        <div class="check-wrap">
                                            <span>
                                              <input type="checkbox" name="" id="chk-21" class="put-check" />
                                              <label for="chk-21" class="check-label"></label>
                                            </span>
                                        </div>
                                    </td>
                                    <td><input type="text" id="" class="put-basic put-txt" placeholder="" value="XHST-STTS" /></td>
                                    <td><input type="text" id="" class="put-basic put-txt" placeholder="" value="배기모터 작동상태" /></td>
                                    <td>
                                        <div class="flex jc-start radio-wrap small-gap">
                                        <span>
                                          <input type="radio" name="radio" id="radio-11" class="put-radio" checked />
                                          <label for="radio-11" class="radio-label">String</label>
                                        </span>
                                                            <span>
                                          <input type="radio" name="radio" id="radio-12" class="put-radio" />
                                          <label for="radio-12" class="radio-label">Integer</label>
                                        </span>
                                                            <span>
                                          <input type="radio" name="radio" id="radio-13" class="put-radio" />
                                          <label for="radio-13" class="radio-label">Float</label>
                                        </span>
                                                            <span>
                                          <input type="radio" name="radio" id="radio-14" class="put-radio" />
                                          <label for="radio-14" class="radio-label">Boolean</label>
                                        </span>
                                        </div>
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <div class="check-wrap">
                        <span>
                          <input type="checkbox" name="" id="chk-31" class="put-check" />
                          <label for="chk-31" class="check-label"></label>
                        </span>
                                        </div>
                                    </td>
                                    <td><input type="text" id="" class="put-basic put-txt" placeholder="" value="NTK-STTS" /></td>
                                    <td><input type="text" id="" class="put-basic put-txt" placeholder="" value="흡기모터 작동상태" /></td>
                                    <td>
                                        <div class="flex jc-start radio-wrap small-gap">
                                            <span>
                                              <input type="radio" name="radio2" id="radio-21" class="put-radio" checked />
                                              <label for="radio-21" class="radio-label">String</label>
                                            </span>
                                                                <span>
                                              <input type="radio" name="radio2" id="radio-22" class="put-radio" />
                                              <label for="radio-22" class="radio-label">Integer</label>
                                            </span>
                                                                <span>
                                              <input type="radio" name="radio2" id="radio-23" class="put-radio" />
                                              <label for="radio-23" class="radio-label">Float</label>
                                            </span>
                                                                <span>
                                              <input type="radio" name="radio2" id="radio-24" class="put-radio" />
                                              <label for="radio-24" class="radio-label">Boolean</label>
                                            </span>
                                        </div>
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <div class="check-wrap">
                                            <span>
                                              <input type="checkbox" name="" id="chk-41" class="put-check" />
                                              <label for="chk-41" class="check-label"></label>
                                            </span>
                                        </div>
                                    </td>
                                    <td><input type="text" id="" class="put-basic put-txt" placeholder="" value="NTK-STTS" /></td>
                                    <td><input type="text" id="" class="put-basic put-txt" placeholder="" value="흡기모터 작동상태" /></td>
                                    <td>
                                        <div class="flex jc-start radio-wrap small-gap">
                                            <span>
                                              <input type="radio" name="radio3" id="radio-31" class="put-radio" checked />
                                              <label for="radio-31" class="radio-label">String</label>
                                            </span>
                                                                <span>
                                              <input type="radio" name="radio3" id="radio-32" class="put-radio" />
                                              <label for="radio-32" class="radio-label">Integer</label>
                                            </span>
                                                                <span>
                                              <input type="radio" name="radio3" id="radio-33" class="put-radio" />
                                              <label for="radio-33" class="radio-label">Float</label>
                                            </span>
                                                                <span>
                                              <input type="radio" name="radio3" id="radio-34" class="put-radio" />
                                              <label for="radio-34" class="radio-label">Boolean</label>
                                            </span>
                                        </div>
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <div class="check-wrap">
                        <span>
                          <input type="checkbox" name="" id="chk-51" class="put-check" />
                          <label for="chk-51" class="check-label"></label>
                        </span>
                                        </div>
                                    </td>
                                    <td><input type="text" id="" class="put-basic put-txt" placeholder="" value="NTK-STTS" /></td>
                                    <td><input type="text" id="" class="put-basic put-txt" placeholder="" value="흡기모터 작동상태" /></td>
                                    <td>
                                        <div class="flex jc-start radio-wrap small-gap">
                        <span>
                          <input type="radio" name="radio4" id="radio-41" class="put-radio" checked />
                          <label for="radio-41" class="radio-label">String</label>
                        </span>
                                            <span>
                          <input type="radio" name="radio4" id="radio-42" class="put-radio" />
                          <label for="radio-42" class="radio-label">Integer</label>
                        </span>
                                            <span>
                          <input type="radio" name="radio4" id="radio-43" class="put-radio" />
                          <label for="radio-43" class="radio-label">Float</label>
                        </span>
                                            <span>
                          <input type="radio" name="radio4" id="radio-44" class="put-radio" />
                          <label for="radio-44" class="radio-label">Boolean</label>
                        </span>
                                        </div>
                                    </td>
                                </tr>--%>
                                </tbody>
                            </table>
                        </div>
                    </div>
                    <!-- /grid-wrap -->

                    <div class="btn-wrap right gap10 mt10">
                        <button type="button" class="btn btn-section" onclick="fnProcessDataMdlField()">저장</button>
                    </div>
                </div>
                <!-- /result-wrap -->
            </div>
        </div>
        <!-- /cont -->
    </div>
    <!-- .cont-wrap -->
</div>
    <!-- /container END -->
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
                    <h3 class="title-lv3">데이터 모델 리스트 등록</h3>
                    <p class="required-ment">필수입력</p>
                </div>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="15%" />
                            <col width="" />
                        </colgroup>
                        <tbody>
                        <tr>
                            <th><label for="selectSrvcId" class="required">서비스</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <select class="put-basic put-select size-230" name="selectSrvcId" id="selectSrvcId">
                                        <c:forEach var="srvc" items="${serviceList}">
                                            <option value="${srvc.srvcId}">${srvc.srvcNm}</option>
                                        </c:forEach>
                                    </select>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="" class="required">Data Model</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" id="dataMdlNm" class="put-basic put-txt" placeholder="" />
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="" class="required">Container</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" id="cntanrNm" class="put-basic put-txt" placeholder="" />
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
            <button type="button" id="btnSave" class="btn btn-page navy" onclick="fnProcessDataMdl()"></button>
        </footer>
    </div>
</article>
</body>
</html>
