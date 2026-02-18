<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>기기관리-펌웨어관리 목록</title>
</head>
<style>
    /* Don't show Table Header Checkbox Area Ordering */
    .no-sort > .dt-column-order {
        display: none;
    }
</style>
<script>
    sessionStorage.setItem("contextpath", "${pageContext.request.contextPath}");
    var domain = '';
    var dataTable;
    const date = new Date();
    const today = convertDateFormat(date);
    var userAuthor = "${userAuthor}";

    $(document).ready(function(){
        fnInit();
        $('.search-form').on('submit', function(event) {
            event.preventDefault();
        });
        selectDate();
    })

    function fnInit(){
        dataTable = new DataTable('#grid', {
            searching:true,
            lengthChange:false,
            dom: 'lrtp',
            paging: true,
            ordering:true,
            pageLength: '<c:out value="${searchVO.pageUnit}"/>' ?? '10',
            language: {
                info: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`
            },
            columns: [
                {
                    data: null,
                    title: `<div class="check-wrap">
                                <span>
                                    <input type="checkbox" id="selectAll" class="put-check"  onclick="fnSelectAll(this);"/>
                                    <label for="selectAll" class="check-label"></label>
                                </span>
                            </div>`,
                    render: function (data, type, row) {
                        return `<div class="check-wrap">
                                    <span>
                                        <input type="checkbox" name="" id="\${row.frmwVerId}" data-frmwId="\${row.frmwId}" data-frmwVerId="\${row.frmwVerId}" onclick="fnSelectValid();" class="put-check"/>
                                        <label for="\${row.frmwVerId}" class="check-label"></label>
                                    </span>
                                </div>`;
                    },
                },
                { data: 'srvcNm', title: '서비스' },
                { data: 'frmwNm', title: '펌웨어 이름' },
                { data: 'frmwVer', title: '펌웨어 버전' },
                {
                    data: 'frmwUseYn',
                    title: '펌웨어 상태',
                    render: function (data, type, row) {
                        if (data === 'Y') {
                            return ` <div class="flex"><span class="legend normal icon-only">정상</span></div>`;
                        } else {
                            return `<div class="flex"><span class="legend abnormal icon-only">비정상</span></div>`;
                        }
                    }
                },
                { data: 'frmwFileNm', title: '펌웨어 파일명' },
                { data: 'regDt', title: '펌웨어 등록일' },
                { data: 'mdfcnDt', title: '펌웨어 수정일' },
            ],
            columnDefs: [
                {targets:0, className:'dt-head-center dt-body-center no-sort', orderable: false},
                {targets:1, className:'dt-head-center dt-body-center'},
                {targets:2, className:'dt-head-center dt-body-center'},
                {targets:3, className:'dt-head-center dt-body-center'},
                {targets:4, className:'dt-head-center dt-body-center'},
                {targets:5, className:'dt-head-center dt-body-center'},
                {targets:6, className:'dt-head-center dt-body-center'},
                {targets:7, className:'dt-head-center dt-body-center'},
            ],
        });


        dataTable.on('click', 'tbody tr', (e) => {
            if (!(e.target.tagName == 'LABEL' || (e.target.tagName == 'INPUT' && e.target.type == 'checkbox'))) {
                var data = dataTable.row(e.currentTarget).data();
                fnDetail(data);
            }
        });
        fnSelectList();
    }

    function fnSelectList(){
        sessionStorage.setItem('targetDomain', '');	// 초기화

        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());
        dataTable.page.len($('#pageUnit option:selected').val()).draw();
        document.querySelector('input[id="selectAll"]').checked = false;
        cm.ajax(
            {
                url : ctx + "/dm/fm/selectFirmwereListAjax.do",
                data : $(document.frm).serialize()
            },
            function(result){

                //게시물 건수 정보 설정
                var resultCnt = result.resultCnt ? result.resultCnt : 0;
                var currentPageNo = result.paginationInfo?.currentPageNo ? result.paginationInfo.currentPageNo : 0;
                var totalPageCount = result.paginationInfo?.totalPageCount ? result.paginationInfo.totalPageCount : 0;

                //페이징 설정
                // $(".pagination-wrap .pagination").html(result.pagination);
                $(".pagination").html(result.pagination);

                //데이터테이블 ROW 데이터 설정
                $.each(result.resultList, function(i,row){
                    row.rnum = cm.nullEscape(resultCnt - row.rnum + 1);
                });

                dataTable.clear();
                dataTable.rows.add(result.resultList);
                dataTable.draw();

            }
        );
    }
    function fnPaging(pageNo) {
        document.frm.pageIndex.value = pageNo;

        fnSelectList();
    }

    function fnSearch() {
        document.frm.pageIndex.value = 1;

        fnSelectList();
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

    function fnSearchInit() {
        $(".search-form").find('input, select').each(
            function(i, v) {
                if ($(this).prop('tagName') === 'INPUT')
                    $(this).val("");
                if ($(this).prop('tagName') === 'SELECT')
                    $(this).find("option:eq(0)").prop('selected', true);
            });
        fnSearch();
    }

    function selectDate(param) {
        if (param === "today") {
            const today = convertDateFormat(date);

            $("#searchBeginRegDt").val(today);
            $("#searchEndRegDt").val(today);
            return;
        }

        if (param === "week") {
            let week = new Date();
            week.setDate(date.getDate() - 7);
            week = convertDateFormat(week);

            $("#searchBeginRegDt").val(week);
            $("#searchEndRegDt").val(today);
            return;
        }

        if (param === "month") {
            let month = new Date();
            month.setMonth(date.getMonth() - 1);
            month = convertDateFormat(month);

            $("#searchBeginRegDt").val(month);
            $("#searchEndRegDt").val(today);
        }
    }

    function fnDetail (data){
        document.frm.frmwId.value = data.frmwId;
        document.frm.frmwVerId.value = data.frmwVerId;
        document.frm.action = "<c:url value='/dm/fm/selectFirmwereDetailView.do'/>";
        document.frm.submit();
    }
    function fnFrmwInsertModal() {
        document.getElementById('radio-21').checked = true;
        document.getElementById('serviceSelect').selectedIndex = 0;
        radioBtn();
    }

    function radioBtn() {
        const isNewChecked = document.getElementById('radio-21').checked;
        const frmwNmContainer = document.getElementById('frmwNmContainer');
        const frmwVerCheckDiv = document.getElementById('frmwVerCheckDiv');
        document.getElementById('serviceSelect').selectedIndex = 0;
        if (isNewChecked) {
            frmwNmContainer.innerHTML = `
            <input type="text" id="frmwNm" name="frmwNm" class="put-basic put-txt size-230" placeholder="" />
            <button type="button" id="duplicateCheckButton" onclick="fnDuplicateCheckButton()" class="btn btn-put">중복확인</button>
        `;
            frmwVerCheckDiv.style.display = 'none';
        } else {
            frmwNmContainer.innerHTML = `
            <select class="put-basic put-select size-230" name="frmwId" onchange="fnFrmwNmSelect(this)" id="frmwNmSelect">
                <option value="">펌웨어 선택</option>
            </select>
        `;
            frmwVerCheckDiv.style.display = 'ruby';
        }
        // 초기화 작업
        if (document.getElementById('frmwNm')) {
            document.getElementById('frmwNm').value = '';
        }
        if (document.getElementById('frmwVer')) {
            document.getElementById('frmwVer').value = '';
        }
        if (document.getElementById('putFile')) {
            document.getElementById('putFile').value = '';
        }
        const textarea = document.querySelector('.put-basic.put-txtarea');
        if (textarea) {
            textarea.value = '';
        }
        const unorderList = frmwVerCheckDiv.querySelector('.unorder-list');
        if (unorderList) {
            unorderList.innerHTML = '';
        }
    }

    function selectServiceId(el){
        if(el.value === ""){
            return;
        }
        const selectedValue = el.value;
        cm.ajax({
                url : ctx + "/dm/fm/selectFrmwNmList.do",
                data : {srvcId: selectedValue},
            },
            function(result){
                if(document.getElementById('radio-22').checked){
                    const frmwNmSelect = document.getElementById('frmwNmSelect');
                    frmwNmSelect.innerHTML = '<option value="">펌웨어 선택</option>';
                    result.frmwNmList.forEach(frmw => {
                        const option = document.createElement('option');
                        option.value = frmw.frmwId;
                        option.textContent = frmw.frmwNm;
                        frmwNmSelect.appendChild(option);
                    });
                }
            })
    }

    function fnFrmwNmSelect(el){
        let selectedValue = document.getElementById('serviceSelect').value;
        let selectFrmwValue = el.value
        cm.ajax({
                url : ctx + "/dm/fm/selectFrmwMaxVerAjax.do",
                data : {srvcId: selectedValue,
                        frmwId: selectFrmwValue},
            },
            function(result){
                if(result.result === null){
                    alert("해당 서비스에 등록된 펌웨어가 없습니다.");
                }else{
                    const frmwVerCheckDiv = document.getElementById('frmwVerCheckDiv');
                    const unorderList = frmwVerCheckDiv.querySelector('.unorder-list');
                    unorderList.innerHTML = `<li class="color-red" id=maxFrmwVer>해당 서비스의 가장 높은 펌웨어 버전은 \${result.result.frmwVer} 입니다.</li>`;
                }
            })
    }
    let isDuplicateChecked = false;
    function fnDuplicateCheckButton() {
        const frmwNm = document.getElementById('frmwNm');
        const serviceSelect = document.getElementById('serviceSelect').value;
        if (serviceSelect === '') {
            alert('서비스를 선택해주세요.');
            return;
        }
        if (frmwNm.value === '' || frmwNm.value.trim() === '') {
            alert('펌웨어 이름을 입력해주세요.');
            return;
        }
        cm.ajax({
            url: ctx + "/dm/fm/frmwNmDuplicate.do",
            data: { frmwNm: frmwNm.value, srvcId: serviceSelect },
        }, function(result) {
            if (result === 1) {
                alert('중복된 펌웨어 이름입니다.');
                frmwNm.value = '';
            } else {
                alert('사용 가능한 펌웨어 이름입니다.');
                isDuplicateChecked = true;
            }
        });
    };

    function fnInsertFrmw(){
        if (!fnFrmwVerValidation()) {
            return;
        }
        const isUpdateChecked = document.getElementById('radio-22').checked;
        const flag = isUpdateChecked ? 'u' : 'n';

        if (flag === 'u' && !fnFrmwVerCheck(false)) {
            alert("펌웨어 검사를 진행해 주세요.")
            return;
        }

        const putFile = document.getElementById('putFile');
        if (putFile.files.length === 0) {
            alert('펌웨어 파일을 첨부해주세요.');
            return;
        }
        const formData = new FormData(document.getElementById('frmwInsertForm'));
        formData.append('flag', flag);
        cm.ajax({
            url : ctx + "/dm/fm/insertFrmwere.do",
            data :formData,
            processData: false,
            contentType: false
        }, function(result){
            if(result.status === 'SUCCESS'){
                alert("펌웨어 등록이 완료되었습니다.");
                $('.layerpop1').fadeOut();
                fnSelectList();
            }else{
                alert("펌웨어 등록에 실패하였습니다.");
            }
        })

    }

    function fnFrmwVerValidation(){
        const frmwVer = document.getElementById('frmwVer');
        const serviceSelect = document.getElementById('serviceSelect').value;
        const isNewChecked = document.getElementById('radio-21').checked;
        const isUpdateChecked = document.getElementById('radio-22').checked;
        if (serviceSelect === '') {
            alert('서비스를 선택해주세요.');
            return false;
        }
        if(isUpdateChecked){
            const frmwNmSelect = document.getElementById('frmwNmSelect').value;
            if(frmwNmSelect === ''){
                alert('펌웨어를 선택해 주세요')
                return false;
            }
        }
        if(isNewChecked){
            const frmwNm = document.getElementById('frmwNm');
            if (frmwNm.value === '') {
                alert('펌웨어 이름을 입력해주세요.');
                return false;
            }
            if (!isDuplicateChecked) {
                alert('펌웨어 이름 중복 검사를 먼저 진행해주세요.');
                return false;
            }
        }
        if (frmwVer.value === '') {
            alert('펌웨어 버전을 입력해주세요.');
            return false;
        }
        if (!/^\d+\.\d+\.\d+$/.test(frmwVer.value)) {
            alert('펌웨어 버전은 숫자와 마침표로 구성되어야 합니다.');
            return false;
        }
        return true;
    }

    function fnFrmwVerCheck(showAlert = true) {
        const frmwVer = document.getElementById('frmwVer').value.trim();
        const maxFrmwVer = document.getElementById('maxFrmwVer').innerText.match(/\d+(\.\d+){1,2}/)?.[0] ?? '0.0.0';

        const v1 = frmwVer.split('.').map(Number);
        const v2 = maxFrmwVer.split('.').map(Number);


        for (let i = 0; i < 3; i++) {
            const n1 = v1[i] || 0;
            const n2 = v2[i] || 0;
            if (n1 < n2) {
                if (showAlert) alert("입력한 버전이 최대 버전보다 낮거나 같습니다.");
                return false;
            }
            if (n1 > n2) {
                if (showAlert) alert("업데이트 가능한 펌웨어 버전입니다.");
                return true;
            }
        }
        if (showAlert) alert("입력한 버전이 최대 버전과 같습니다.");
        return false;
    }
    document.querySelectorAll('.btn-close').forEach(button => {
        button.addEventListener('click', () => {
            isDuplicateChecked = false;
        });
    });


    function fnExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: '/dm/fm/downloadFrmwExcelAjax.do',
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
                downloadLink.download = `펌웨어 관리\${currentDate}.xlsx`;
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

    function fnDeleteList(){
        let tableEl = document.getElementById('grid');
        let inputEls = tableEl.querySelectorAll('#grid tbody input[type="checkbox"]:checked');
        if (inputEls.length > 0) {
            if (confirm("<spring:message code="delete.confirm"/>")) {
                let userId = '<c:out value="${sessionScope.loginVO.userId}"/>';
                let deletebbsInnbArr = [];
                inputEls.forEach(inputEl => {
                    let deleteObj = {
                        'frmwId': inputEl.getAttribute('data-frmwId'),
                        'frmwVerId': inputEl.getAttribute('data-frmwVerId'),
                        'mdfcnId': userId,
                    };
                    deletebbsInnbArr.push(deleteObj);
                });

                cm.ajax({
                    url: "<c:url value="/dm/fm/deleteFrmwListAjax.do"/>",
                    data: JSON.stringify(deletebbsInnbArr),
                    contentType : "application/json; charset=utf-8"
                }, fnDeleteSuccess);
            }
        } else {
            alert('<spring:message code="delete.noData.selected"/>');
            return false;
        }
    }
    function fnDeleteSuccess(){
        alert('<spring:message code="delete.confirm.success"/>');
        fnSelectList();
    }
</script>
<body>
<div class="site-wrap">
            <div class="cont-wrap">
                <form class="search-form" id="frm" name="frm"  method="post">
                    <input type="hidden" name="frmwId">
                    <input type="hidden" name="frmwVerId">
                    <input type="hidden" name="pageIndex" value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}">
                    <input type="hidden" name="pageUnit" value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>
                    <div class="search-form-rows flex">
                        <div class="row flex w20 align-items-center">
                            <div class="flex jc-start put-label">
                                <label class="flex" for="">펌웨어 상태</label>
                            </div>
                            <div class="flex jc-start">
                                <select class="put-basic put-select size-100" name="searchFrmwVerUseYn" id="searchFrmwVerUseYn">
                                    <option value="">전체</option>
                                    <option value="Y">정상</option>
                                    <option value="N">비정상</option>
                                </select>
                            </div>
                        </div>

                        <div class="row flex w20 align-items-center">
                            <div class="flex jc-start put-label">
                                <label class="flex" for="">펌웨어 버전</label>
                            </div>
                            <div class="flex jc-start">
                                <input type="text" class="put-basic put-txt" name="searchFrmwVer" id="searchFrmwVer" placeholder="0.0.0" />
                            </div>
                        </div>

                        <div class="row w60 align-items-center">
                            <div class="flex jc-start put-label">
                                <label class="flex" for="">조회기간</label>
                            </div>
                            <div class="flex jc-start date-wrap gap5">
                                <input type="date" id="searchBeginRegDt" name="searchBeginRegDt" class="put-basic size-130 put-date" />
                                <span class="put-between">~</span>
                                <input type="date" id="searchEndRegDt" name="searchEndRegDt" class="put-basic size-130 put-date" />
                                <button type="button" class="btn btn-date" onclick="selectDate('today')">오늘</button>
                                <button type="button" class="btn btn-date" onclick="selectDate('week')">1주일</button>
                                <button type="button" class="btn btn-date" onclick="selectDate('month')">1개월</button>
                            </div>
                        </div>
                    </div>
                    <!-- /search-form-rows -->

                    <div class="search-form-rows flex">
                        <div class="row flex align-items-center">
                            <div class="flex jc-start put-label">
                                <label class="flex" for="">검색</label>
                            </div>
                            <div class="flex jc-start gap15">
                                <div class="flex gap5">
                                    <select class="put-basic put-select size-220" name="searchSrvcId" id="searchSrvcId">
                                        <option value="">서비스 전체</option>
                                        <c:forEach var="service" items="${serviceList}">
                                            <option value="${service.srvcId}">${service.srvcNm}</option>
                                        </c:forEach>
                                    </select>
                                    <input type="text" class="put-basic put-txt" name="searchfrmwNm" id="searchfrmwNm" placeholder="펌웨어 이름을 입력해주세요." />
                                </div>
                                <div class="btn-wrap search-btn-wrap gap5 mr90">
                                    <button type="button" class="btn btn-basic gray" onclick="fnSearchInit();">초기화</button>
                                    <button type="submit" class="btn btn-basic blue btn-search" onclick="fnSearch();">검색</button>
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
                            <button type="button" class="btn btn-line-icon delete" onclick="fnDeleteList()">삭제</button>
                            <button type="button" class="btn btn-line with-icon download" onclick="fnExcelDownload()">다운로드</button>
                        </div>

                        <div class="table-info">
                            <div class="flex info-wrap">
                                <h5 class="tit">보기</h5>
                                <select class="put-basic put-select min-w110" id="pageUnit" onchange="fnSearch();">
                                    <option value="10"<c:out value="${(empty searchVO.pageUnit or searchVO.pageUnit eq 10) ? ' selected' : ''}"/>>10개씩</option>
                                    <option value="25"<c:out value="${searchVO.pageUnit eq 25 ? ' selected' : ''}"/>>25개씩</option>
                                    <option value="50"<c:out value="${searchVO.pageUnit eq 50 ? ' selected' : ''}"/>>50개씩</option>
                                </select>
                            </div>

                            <div class="flex info-wrap">
                                <h5 class="tit">범례</h5>
                                <div class="legend-wrap">
                                    <span class="legend normal">사용가능</span>
                                    <span class="legend abnormal">불가능</span>
                                </div>
                            </div>
                        </div>
                    </div>
                    <!-- /result-top -->

                    <div class="grid-wrap">
                        <table class="grid-list-a" id="grid">
                            <%--<colgroup>
                                <col />
                                <col />
                                <col />
                                <col />
                                <col />
                                <col />
                                <col />
                                <col />
                            </colgroup>
                            <thead>
                            <tr>
                                <th>
                                    <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-all" class="put-check" />
                            <label for="chk-all" class="check-label"></label>
                          </span>
                                    </div>
                                </th>
                                <th>
                                    <div class="sort-wrap">
                                        <span>서비스</span>
                                        <div class="sort-btn-wrap">
                                            <button type="button" class="btn-icon sort asc">
                                                <i class="fa-solid fa-angle-up"></i>
                                            </button>
                                            <button type="button" class="btn-icon sort desc">
                                                <i class="fa-solid fa-angle-down"></i>
                                            </button>
                                        </div>
                                    </div>
                                </th>
                                <th>
                                    <div class="sort-wrap">
                                        <span>펌웨어 이름</span>
                                        <div class="sort-btn-wrap">
                                            <button type="button" class="btn-icon sort asc">
                                                <i class="fa-solid fa-angle-up"></i>
                                            </button>
                                            <button type="button" class="btn-icon sort desc">
                                                <i class="fa-solid fa-angle-down"></i>
                                            </button>
                                        </div>
                                    </div>
                                </th>
                                <th>
                                    <div class="sort-wrap">
                                        <span>펌웨어 버전</span>
                                        <div class="sort-btn-wrap">
                                            <button type="button" class="btn-icon sort asc">
                                                <i class="fa-solid fa-angle-up"></i>
                                            </button>
                                            <button type="button" class="btn-icon sort desc">
                                                <i class="fa-solid fa-angle-down"></i>
                                            </button>
                                        </div>
                                    </div>
                                </th>
                                <th>
                                    <div class="sort-wrap">
                                        <span>펌웨어 상태</span>
                                        <div class="sort-btn-wrap">
                                            <button type="button" class="btn-icon sort asc">
                                                <i class="fa-solid fa-angle-up"></i>
                                            </button>
                                            <button type="button" class="btn-icon sort desc">
                                                <i class="fa-solid fa-angle-down"></i>
                                            </button>
                                        </div>
                                    </div>
                                </th>
                                <th>
                                    <div class="sort-wrap">
                                        <span>펌웨어 파일명</span>
                                        <div class="sort-btn-wrap">
                                            <button type="button" class="btn-icon sort asc">
                                                <i class="fa-solid fa-angle-up"></i>
                                            </button>
                                            <button type="button" class="btn-icon sort desc">
                                                <i class="fa-solid fa-angle-down"></i>
                                            </button>
                                        </div>
                                    </div>
                                </th>
                                <th>
                                    <div class="sort-wrap">
                                        <span>펌웨어 등록일</span>
                                        <div class="sort-btn-wrap">
                                            <button type="button" class="btn-icon sort asc">
                                                <i class="fa-solid fa-angle-up"></i>
                                            </button>
                                            <button type="button" class="btn-icon sort desc">
                                                <i class="fa-solid fa-angle-down"></i>
                                            </button>
                                        </div>
                                    </div>
                                </th>
                                <th>
                                    <div class="sort-wrap">
                                        <span>펌웨어 수정일</span>
                                        <div class="sort-btn-wrap">
                                            <button type="button" class="btn-icon sort asc">
                                                <i class="fa-solid fa-angle-up"></i>
                                            </button>
                                            <button type="button" class="btn-icon sort desc">
                                                <i class="fa-solid fa-angle-down"></i>
                                            </button>
                                        </div>
                                    </div>
                                </th>
                            </tr>
                            </thead>
                            <tbody>
                            <tr>
                                <td>
                                    <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-1" class="put-check" />
                            <label for="chk-1" class="check-label"></label>
                          </span>
                                    </div>
                                </td>
                                <td><span class="txt-overflow">김천시청 센서시설</span></td>
                                <td>onpoom_fota</td>
                                <td>1.1.2</td>
                                <td>
                                    <div class="flex">
                                        <span class="legend normal icon-only">정상</span>
                                    </div>
                                </td>
                                <td>sample_main.bin</td>
                                <td>2024-05-25 12:22:59</td>
                                <td>2024-05-25 12:22:59</td>
                            </tr>
                            <tr>
                                <td>
                                    <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-12" class="put-check" />
                            <label for="chk-12" class="check-label"></label>
                          </span>
                                    </div>
                                </td>
                                <td><span class="txt-overflow">김천시청 센서시설</span></td>
                                <td>onpoom_fota</td>
                                <td>1.1.2</td>
                                <td>
                                    <div class="flex">
                                        <span class="legend abnormal icon-only">비정상</span>
                                    </div>
                                </td>
                                <td>sample_main.bin</td>
                                <td>2024-05-25 12:22:59</td>
                                <td>2024-05-25 12:22:59</td>
                            </tr>
                            <tr>
                                <td>
                                    <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-13" class="put-check" />
                            <label for="chk-13" class="check-label"></label>
                          </span>
                                    </div>
                                </td>
                                <td><span class="txt-overflow">김천시청 센서시설</span></td>
                                <td>onpoom_fota</td>
                                <td>1.1.2</td>
                                <td>1.1.2</td>
                                <td>
                                    <div class="flex">
                                        <span class="legend abnormal icon-only">비정상</span>
                                    </div>
                                </td>
                                <td>sample_main.bin</td>
                                <td>2024-05-25 12:22:59</td>
                                <td>2024-05-25 12:22:59</td>
                            </tr>
                            </tbody>--%>
                        </table>
                    </div>
                    <!-- /grid-wrap -->

                    <!-- pagination START -->
                    <%--<div class="pagination"></div>--%>
                    <!-- /pagination END -->

                    <div class="btn-wrap right mt10">
                        <button type="button" class="btn btn-page navy btn-popopen1 off" onclick="fnFrmwInsertModal()" >펌웨어 등록</button>
                    </div>
                </div>
                <!-- /result-wrap -->
            </div>
            <!-- .cont-wrap -->

            <!-- 모달(레이어) 팝업 : 기본크기 -->
            <article class="modal-wrap layerpop1">
                <div class="layerpop-container h63">
                    <!-- 모달 팝업 -->
                    <header class="modal-header">
                        <img class="logo" src="/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼" />
                        <button type="button" class="btn btn-close">닫기</button>
                    </header>

                    <form class="modal-body" id="frmwInsertForm" name="frmwInsertForm" method="post" enctype="multipart/form-data" >
                        <div class="modal-cont">
                            <div class="flex jc-between">
                                <h3 class="title-lv3">펌웨어 등록</h3>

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
                                        <th class="va-m"><label for="" class="">등록유형</label></th>
                                        <td>
                                            <div class="flex jc-start radio-wrap">
                                              <span>
                                                <input type="radio" name="radio2" id="radio-21" class="put-radio" onclick="radioBtn()" checked />
                                                <label for="radio-21" class="radio-label">신규</label>
                                              </span>
                                                <span>
                                                <input type="radio" name="radio2" id="radio-22" class="put-radio" onclick="radioBtn()" />
                                                <label for="radio-22" class="radio-label">버전 업데이트</label>
                                              </span>
                                            </div>
                                        </td>
                                    </tr>
                                    <tr>
                                        <th><label for="" class="required">서비스</label></th>
                                        <td>
                                            <div class="flex jc-start">
                                                <select class="put-basic put-select size-230" name="srvcId" onchange="selectServiceId(this)" id="serviceSelect">
                                                    <option value="">서비스 선택</option>
                                                    <c:forEach var="service" items="${serviceList}">
                                                        <option value="${service.srvcId}">${service.srvcNm}</option>
                                                    </c:forEach>
                                                </select>
                                            </div>
                                        </td>
                                    </tr>
                                    <tr>

                                        <th><label for="" class="required">펌웨어 이름</label></th>
                                        <td>
                                            <%--<div class="flex jc-start gap5">
                                                <input type="text" id="frmwNm" class="put-basic put-txt size-230" placeholder="" />
                                                <button type="button" id="duplicateCheckButton" class="btn btn-put">중복확인</button>
                                            </div>--%>
                                            <div class="flex jc-start gap5" id="frmwNmContainer">
                                                <input type="text" id="frmwNm" name="frmwNm" class="put-basic put-txt size-230" placeholder="" />
                                                <button type="button" id="duplicateCheckButton" onclick="fnDuplicateCheckButton()" class="btn btn-put">중복확인</button>
                                                <%--<select class="put-basic put-select size-230" onchange="selectFrmwNm(this)" id="frmwNmSelect">
                                                    <option value="">펌웨어 선택</option>
                                                    <c:forEach var="frmw" items="${frmwNmList}">
                                                        <option value="${frmw.frmwId}">${frmw.frmwNm}</option>
                                                    </c:forEach>
                                                </select>--%>

                                            </div>
                                        </td>
                                    </tr>
                                    <!--  버전 업데이트 일때 -->
                                    <!-- <tr>
                                      <th><label for="" class="required">펌웨어 이름</label></th>
                                      <td>
                                        <div class="flex jc-start">
                                          <select class="put-basic put-select size-230" id="">
                                            <option>선택</option>
                                            <option>-</option>
                                            <option>-</option>
                                          </select>
                                        </div>
                                      </td>
                                    </tr> -->
                                    <tr>
                                        <th><label for="" class="required">펌웨어 버전</label></th>
                                        <td>
                                            <div class="flex flex-wrap jc-start gap5">
                                                <input type="text" id="frmwVer" name="frmwVer" class="put-basic put-txt size-230" placeholder="0.0.0" />
                                                <div class="flex gap5" id="frmwVerCheckDiv" >
                                                    <button type="button" class="btn btn-put" onclick="fnFrmwVerCheck()">확인</button>
                                                    <ul class="unorder-list">

                                                    </ul>
                                                </div>
                                                <ul class="unorder-list">
                                                    <li class="color-orange">숫자, 마침표 포함 5자리까지만 생성 가능</li>
                                                </ul>
                                            </div>
                                        </td>
                                    </tr>
                                    <tr>
                                        <th><label for="" class="required">펌웨어 파일명</label></th>
                                        <td>
                                            <div class="flex jc-start gap5">
                                                <input type="file" class="put-basic put-file size-230" id="putFile" name="attach" readonly />
                                                <label for="putFile" class="btn btn-put">파일 선택</label>
                                            </div>
                                        </td>
                                    </tr>
                                    <tr>
                                        <th><label for="" class="">펌웨어 설명</label></th>
                                        <td>
                                            <textarea class="put-basic put-txtarea" name="frmwExpln" placeholder="설명을 입력해주세요"></textarea>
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
                        <button type="button" class="btn btn-page navy" onclick="fnInsertFrmw()">완료</button>
                    </footer>
                </div>
            </article>
        </div>
    <!-- /container END -->
</body>

<script>
    let pop1 = modalpopUp($('.layerpop1'), $('.btn-popopen1'));
</script>
</html>
