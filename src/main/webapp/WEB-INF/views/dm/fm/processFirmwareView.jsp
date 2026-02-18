<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>기기관리-펌웨어관리 상세</title>
</head>
<style>
    .no-sort > .dt-column-order {
        display: none;
    }
    #grid thead th:nth-child(1){
        width: 10%;
    }
    #grid thead th:nth-child(2),
    #grid thead th:nth-child(3){
        width: 20%;
    }
</style>
<script>
    var dataTable;
    $(document).ready(function(){
        fnInit();
    });

    function fnList() {
        document.listFrm.action = "<c:url value='/dm/fm/selectFirmwereListView.do'/>";
        document.listFrm.submit();
    }

    function fnDtail() {
        document.detailFrm.action = "<c:url value='/dm/fm/selectFirmwereDetailView.do'/>";
        document.detailFrm.submit();
    }
    function fnUpgradeDevListPop(btnEl) {
        const anypop = $('.layerpop1');
        const popBtn = $(btnEl);
        const popcloseBtns = anypop.find('.btn-close');

        let btnPositon = popBtn;

        if (!popBtn.hasClass('on')) {
            popBtn.addClass('on').removeClass('off');
            anypop.attr('tabindex', 0).fadeIn().focus();
        }

        fnInit();
        fnUpgradeDevList();
    }
    function fnInit(){
        if ($.fn.DataTable.isDataTable('#grid')) {
            dataTable.destroy();
            $('#grid').empty();
        }

        dataTable = new DataTable('#grid', {
            searching: false,
            lengthChange: false,
            dom: 'lifrtp',
            paging: false,
            ordering: true,
            pageLength: '<c:out value="${searchVO.pageUnit}"/>' ?? '5',
            language: {
                info: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`
            },
            columns: [
                {data: null,
                    title: `<div class="check-wrap">
                                <span>
                                    <input type="checkbox" id="selectAll" class="put-check" onclick="fnSelectAll(this);"/>
                                    <label for="selectAll" class="check-label"></label>
                                </span>
                            </div>`,
                    render: function (data, type, row) {
                        return `<div class="check-wrap">
                                    <span>
                                        <input type="checkbox" name="" id="\${row.dvcId}" onclick="fnSelectValid();" class="put-check"/>
                                        <label for="\${row.dvcId}" class="check-label"></label>
                                    </span>
                                </div>`;
                    },
                },
                { data: 'dvcGroupNm', title: '디바이스 그룹'},
                { data: 'dvcId', title: '디바이스 ID'},
                { data: 'dvcNm', title: '디바이스 이름'},
                { data: 'dvcType', title: '디바이스 유형'},
            ],
            columnDefs: [
                { targets: 0, className: 'dt-head-center dt-body-center no-sort', orderable: false},
                { targets: 1, className: 'dt-head-center dt-body-center no-sort', orderable: false },
                { targets: 2, className: 'dt-head-center dt-body-center no-sort', orderable: false },
                { targets: 3, className: 'dt-head-center dt-body-center no-sort', orderable: false },
                { targets: 4, className: 'dt-head-center dt-body-center no-sort', orderable: false }
            ],
        });

    }
    function fnSearch() {
        document.frm.searchCondition.value = document.getElementById('searchCondition').value;
        document.frm.searchKeyword.value = document.getElementById('searchKeyword').value;
        document.frm.pageIndex.value = 1;

        fnUpgradeDevList();
    }
    function fnUpgradeDevList(){

        cm.ajax({
            url: "/dm/fm/selectUpgradeDvcList.do",
            type: 'POST',
            data: $(document.frm).serialize()
        }, function (result) {

            if (!result || !result.resultList) {
                console.error("서버에서 올바른 데이터를 받지 못했습니다.", result);
                return;
            }

            $(".pagination").html(result.pagination);

            $.each(result.resultList, function(i, row){
                row.rnum = cm.nullEscape(result.resultCnt - row.rnum + 1);
            });
            document.querySelector('#selectAll').checked = false;
            // 기존 DataTable 유지한 채 데이터만 갱신
            dataTable.clear();
            dataTable.rows.add(result.resultList);
            dataTable.draw();
        }, function (error) {
            console.log(error);
        });
    }

    function fnPaging(pageNo) {
        document.frm.pageIndex.value = pageNo;
        fnUpgradeDevList();
    }

    function fnSelectAll(e) {
        let tableEl = e.closest('table');
        let inputEls = tableEl.querySelectorAll('input[type="checkbox"]');

        if (tableEl.id == 'grid') {
            inputEls.forEach((el) => {
                el.checked = e.checked;
            });
        }
    }
    
    function fnSelectValid() {
        let tableEl = document.getElementById('grid');
        let allCheckEl = document.getElementById('selectAll');
        let inputEls = tableEl.querySelectorAll('#grid tbody input[type="checkbox"]');

        let checkValid = true;
        inputEls.forEach((el) => {
            if (!el.checked) {
                checkValid = false;
            }
        });

        allCheckEl.checked = checkValid;
    }
    function fnAddFrmwDvc(){

        let tableEl = document.getElementById('grid');
        let inputEls = tableEl.querySelectorAll('#grid tbody input[type="checkbox"]');

        let selectedRows = [];
        inputEls.forEach((el) => {
            if (el.checked) {
                let row = el.closest('tr');
                let rowData = {
                    //checkbox: `<input type="checkbox">`,
                    dvcGroupNm: row.cells[1].innerText,
                    dvcId: row.cells[2].innerText,
                    dvcNm: row.cells[3].innerText,
                    dvcType: row.cells[4].innerText,
                    deleteButton: `<button type="button" class="btn btn-file-delete" onclick="fnDeleteRow('\${row.cells[2].innerText}')"></button>`
                };
                selectedRows.push(rowData);
            }
        });
        $('.layerpop1').fadeOut();
        let button = document.querySelector('.btn.btn-put.btn-popopen1');
        button.classList.remove('on');
        button.classList.add('off');

        let targetTableBody = document.querySelector('.grid-list-a tbody');
        targetTableBody.innerHTML = '';

        selectedRows.forEach((rowData) => {
            let newRow = document.createElement('tr');
            newRow.setAttribute('data-dvc-id', rowData.dvcId);
            newRow.innerHTML = `
            <td>\${rowData.dvcGroupNm}</td>
            <td>\${rowData.dvcId}</td>
            <td>\${rowData.dvcNm}</td>
            <td>\${rowData.dvcType}</td>
            <td>\${rowData.deleteButton}</td>
        `;
            targetTableBody.appendChild(newRow);
        });
    }
    function fnDeleteRow(dvcId) {
        let tableEl = document.querySelector('.grid-list-a tbody');
        let rows = tableEl.querySelectorAll('tr');

        rows.forEach((row) => {
            if (row.getAttribute('data-dvc-id') === dvcId) {
                row.remove();
            }
        });
        if (tableEl.querySelectorAll('tr').length === 0) {
            let noDataRow = document.createElement('tr');
            noDataRow.innerHTML = `<td colspan="5">등록된 정보가 없습니다.</td>`;
            tableEl.appendChild(noDataRow);
        }
    }

    function fnUpGradExcn() {
        let tableEl = document.querySelector('.grid-list-a tbody');
        let rows = tableEl.querySelectorAll('tr');
        if (rows.length === 1 && rows[0].innerText === '등록된 정보가 없습니다.') {
            alert("기기를 추가해주세요.");
            return;
        }
        let frmwVerId = document.frm.frmwVerId.value;
        let dvcIds = [];
        rows.forEach((row) => {
            if (row.getAttribute('data-dvc-id')) {
                dvcIds.push({ dvcId: row.getAttribute('data-dvc-id') });
            }
        });
        cm.ajax({
            url: "/dm/fm/upGradFrmwJob.do",
            type: 'POST',
            contentType: "application/json",
            data:  JSON.stringify({
                frmwVerId: frmwVerId,
                firmwareDvcList: dvcIds
            })
        }, function (result) {
            if (result.status == "success") {
                alert("업그레이드 즉시 실행이 완료되었습니다.");
                document.frm.action = "<c:url value='/dm/fm/selectFirmwereDetailView.do'/>";
                document.frm.submit();
            } else {
                alert("업그레이드 즉시 실행에 실패하였습니다.");
            }
        }, function (error) {
            alert("업그레이드 즉시 실행 중 오류 발생");
            console.log(error);
        })
    }
</script>
<body>
<div class="site-wrap">
    <form class="search-form" id="frm" name="frm"  method="post">
        <input type="hidden" name="srvcId" value="${result.srvcId}">
        <input type="hidden" name="frmwVerId" value="${result.frmwVerId}">
        <input type="hidden" name="frmwVer" value="${result.frmwVer}">
        <input type="hidden" name="frmwId" value="${result.frmwId}">
        <input type="hidden" name="pageIndex" value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}">
        <input type="hidden" name="pageUnit" value="5"/>
        <input type="hidden" name="searchCondition" value=""/>
        <input type="hidden" name="searchKeyword" value=""/>
    </form>
    <div class="cont-wrap">
        <c:out value="${searchVO.searchFrmwVer }"/>
        <h2 class="title-lv2">${result.frmwNm}</h2>
        <div class="detail-cont">
            <div class="cont">
                <h3 class="title-lv3">기본정보</h3>

                <table class="grid-list-b">
                    <colgroup>
                        <col width="8%" />
                        <col width="25%" />
                        <col width="10%" />
                        <col width="23%" />
                        <col width="8%" />
                        <col width="25%" />
                    </colgroup>
                    <tbody>
                    <tr class="small-pad">
                        <th>서비스</th>
                        <td>${result.srvcNm}</td>
                        <th>펌웨어 이름</th>
                        <td>${result.frmwNm}</td>
                        <th>펌웨어 상태</th>
                        <td>
                            <c:choose>
                                <c:when test="${result.frmwUseYn == 'Y'}">
                                    <div class="flex jc-start align-items-center gap10">
                                        <span class="legend normal">사용가능</span>
                                    </div>
                                </c:when>
                                <c:otherwise>
                                    <div class="flex jc-start align-items-center gap10">
                                        <span class="legend abnormal">사용불가능</span>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                    <tr class="small-pad">
                        <th>펌웨어 버전</th>
                        <td>${result.frmwVer}</td>
                        <th>펌웨어 최종수정일</th>
                        <td>${result.mdfcnDt}</td>
                        <th>펌웨어 파일명</th>
                        <td>
                            <div class="flex jc-start align-items-center gap10">
                                ${result.frmwFileId}
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <th>펌웨어 설명</th>
                        <td colspan="5">
                            <c:choose>
                                <c:when test="${not empty result.frmwExpln}">
                                    ${result.frmwExpln}
                                </c:when>
                                <c:otherwise>
                                    -
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                    </tbody>
                </table>
            </div>
            <div class="cont">
                <h3 class="title-lv3">펌웨어 업그레이드</h3>
                <table class="grid-list-b">
                    <colgroup>
                        <col width="15%" />
                        <col width="85%" />
                    </colgroup>
                    <tbody>
                    <tr class="small-pad">
                        <th>펌웨어 업그레이드 실행</th>
                        <td>
                            <div>
                                <input id="radioId" type="radio" checked>
                                <label for="radioId">업그레이드 즉시 실행</label>
                            </div>
                        </td>
                    </tr>
                    <tr class="small-pad">
                        <th>업그레이드 대상 디바이스</th>
                        <td>
                            <div class="flex jc-start align-items-center gap10">
                                <button class="btn btn-put btn-popopen1 off" onclick="fnUpgradeDevList();">디바이스 추가</button>
                            </div>
                        </td>
                    </tr>
                    </tbody>
                </table>
            </div>
            <div class="cont">
                <table class="grid-list-a">
                    <colgroup>
                        <col>
                        <col>
                        <col>
                        <col>
                    </colgroup>
                    <thead>
                    <tr class="lg-pad">
                        <%--<th>
                            <div class="check-wrap">
                                    <span>
                                      <input type="checkbox" name="" id="chk-all" class="put-check" onclick="fnAllChk(this, '.grid-list-a tbody')">
                                      <label for="chk-all" class="check-label"></label>
                                    </span>
                            </div>
                        </th>--%>
                        <th>디바이스 그룹</th>
                        <th>디바이스 ID</th>
                        <th>디바이스 이름</th>
                        <th>디바이스 유형</th>
                        <th>삭제</th>
                    </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td colspan="5">등록된 정보가 없습니다.</td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <!-- /cont -->
        </div>
    </div>
    <!-- .cont-wrap -->
    <form class="search-form" id="listFrm" name="listFrm"  method="post">
        <input type="hidden" name="pageIndex" value="<c:out value="${searchVO.pageIndex }"/>"/>
        <input type="hidden" name="pageUnit" value="<c:out value="${searchVO.pageUnit }"/>"/>
        <input type="hidden" name="searchFrmwVerUseYn" value="<c:out value="${searchVO.searchFrmwVerUseYn }"/>"/>
        <input type="hidden" name="searchBeginRegDt" value="<c:out value="${searchVO.searchBeginRegDt }"/>"/>
        <input type="hidden" name="searchEndRegDt" value="<c:out value="${searchVO.searchEndRegDt }"/>"/>
        <input type="hidden" name="searchFrmwVer" value="<c:out value="${searchVO.searchFrmwVer }"/>"/>
        <input type="hidden" name="searchSrvcId" value="<c:out value="${searchVO.searchSrvcId }"/>"/>
        <input type="hidden" name="searchfrmwNm" value="<c:out value="${searchVO.searchfrmwNm }"/>"/>
    </form>
    <form class="search-form" id="detailFrm" name="detailFrm"  method="post">
        <input type="hidden" name="frmwVerId" value="${result.frmwVerId}">
        <input type="hidden" name="frmwId" value="${result.frmwId}">
    </form>
    <div class="page-btn-wrap">
        <button type="button" class="btn btn-page gray" onclick="fnList()">목록</button>
        <button type="button" class="btn btn-page red" onclick="fnDtail()" >취소</button>
        <button type="button" class="btn btn-page blue" onclick="fnUpGradExcn()">업그레이드 즉시 실행</button>
    </div>

    <!-- 모달(레이어) 팝업 : 기본크기 -->
    <article class="modal-wrap layerpop1">
        <div class="layerpop-container h67">
            <!-- 모달 팝업 -->
            <header class="modal-header">
                <img class="logo" src="/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼" />
                <button type="button" class="btn btn-close">닫기</button>
            </header>

            <form class="modal-body">
                <div class="modal-cont">
                    <h3 class="title-lv3">디바이스 조회</h3>

                    <div class="search-form">
                        <div class="search-form-rows flex">
                            <div class="row flex align-items-center">
                                <div class="flex jc-start put-label">
                                    <label class="flex" for="">검색</label>
                                </div>
                                <div class="flex jc-start gap5">
                                    <select class="put-basic put-select size-100" name="searchCondition" id="searchCondition">
                                        <option value="1">전체</option>
                                        <option value="2">디바이스 ID</option>
                                        <option value="3">디바이스 명</option>
                                    </select>
                                    <input type="text" class="put-basic put-txt" name="searchKeyword" id="searchKeyword" placeholder="검색어를 입력해주세요." />
                                    <button type="button" class="btn btn-basic blue btn-search" onclick="fnSearch();">검색</button>
                                </div>
                            </div>
                        </div>
                        <!-- /search-form-rows -->
                    </div>
                    <!-- /search-form -->

                    <div class="result-wrap">
                        <div class="grid-wrap overflow-x">
                            <table class="grid-list-b td-center mw100" id="grid">
                                <%--<colgroup>
                                    <col />
                                    <col />
                                    <col />
                                    <col />
                                    <col />
                                </colgroup>
                                <thead>
                                <tr>
                                    <th>디바이스 그룹</th>
                                    <th>디바이스 ID</th>
                                    <th>디바이스 이름</th>
                                    <th>디바이스 유형</th>
                                </tr>
                                </thead>
                                <tbody>
                                <tr>
                                    <td class="tl">-</td>
                                    <td class="tl">DOP-PSLMS23-355287110168956</td>
                                    <td>2024-08-19 09:17:59</td>
                                    <td></td>
                                </tr>
                                </tbody>--%>
                            </table>
                        </div>

                        <!-- pagination START -->
                        <div class="pagination"></div>
                        <!-- /pagination END -->
                    </div>
                    <!-- /result-wrap -->
                </div>
                <!-- /modal-cont -->
            </form>

            <footer class="modal-footer btn-wrap center gap10">
                <button type="button" class="btn btn-page gray btn btn-close" >취소</button>
                <button type="button" class="btn btn-page navy" onclick="fnAddFrmwDvc()">확인</button>
            </footer>
        </div>
    </article>
</div>


    <!-- /container END -->

</body>

<!-- FontAwesom Icon Free Ver 6.4.0 -->

<script>
    let pop1 = modalpopUp($('.layerpop1'), $('.btn-popopen1'));
</script>
</html>
