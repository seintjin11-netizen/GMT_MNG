<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<style>
    /* Don't show Table Header Checkbox Area Ordering */
    .no-sort > .dt-column-order {
        display: none;
    }
</style>

<div class="cont-wrap">
    <form class="search-form" id="frm" name="frm" method="post">
        <input type="hidden" name="ri" />
        <input type="hidden" name="dvcId"/>
        <input type="hidden" name="srvcRi"/>
        <input type="hidden" name="dvcGroupId"/>
        <input type="hidden" name="dvcActvtnYn"/>
        <input type="hidden" name="dtlRgnSeCd"/>
        <input type="hidden" name="pageIndex" value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}">
        <input type="hidden" name="pageUnit" value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>
        <div class="search-form-rows flex">
            <div class="row flex w20 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">기기상태</label>
                </div>
                <div class="flex jc-start">
                    <select class="put-basic put-select size-100" id="selectedDvcActvtnYn">
                        <option>전체</option>
                        <option value="Y">활성화</option>
                        <option value="N">비활성화</option>
                        <option value="U">미사용</option>
                    </select>
                </div>
            </div>
            <div class="row flex w20 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="selectedService">읍면동</label>
                </div>
                <div class="flex jc-start">
                    <select class="put-basic put-select size-100" id="selectedDtlRgnSeCd">
                        <option value="">전체</option>
                        <c:forEach var="item" items="${dtlRgnSeCdList}">
                            <option value="<c:out value="${item.comCdNm}"/>">${item.comCdNm}</option>
                        </c:forEach>
                    </select>
                </div>
            </div>
            <div class="row flex w20 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="selectedService">서비스</label>
                </div>
                <div class="flex jc-start">
                    <select class="put-basic put-select size-100" id="selectedService">
                    </select>
                </div>
            </div>

            <div class="row flex w20 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="selectedDvcGroup">그룹</label>
                </div>
                <div class="flex jc-start">
                    <select class="put-basic put-select size-100" id="selectedDvcGroup">
                        <option value="">전체</option>
                    </select>
                </div>
            </div>

            <div class="row w60 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">조회기간</label>
                </div>
                <div class="flex jc-start date-wrap gap5">
                    <input type="date" id="searchBeginRegDt" name="searchBeginRegDt" class="put-basic size-130 put-date"/>
                    <span class="put-between">~</span>
                    <input type="date" id="searchEndRegDt" name="searchEndRegDt" class="put-basic size-130 put-date"/>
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
                    <label class="flex" for="">기기검색</label>
                </div>
                <div class="flex jc-start gap15">
                    <div class="flex gap5">
                        <select class="put-basic put-select size-220" name="searchCondition" id="searchCondition">
                            <option value="">전체</option>
                            <option value="1">기기명</option>
                            <option value="2">기기 ID</option>
                        </select>
                        <input type="text" class="put-basic put-txt" id="dvcSearch" name="searchKeyword" placeholder="검색어를 입력해주세요."/>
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
                <button type="button" class="btn btn-line-icon delete" onclick="fnDeleteList();">삭제</button>
                <button type="button" class="btn btn-line with-icon download" onclick="fnExcelDownload();">다운로드</button>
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
                        <span class="legend normal">활성화</span>
                        <span class="legend abnormal">비활성화</span>
                        <span class="legend not">미사용</span>
                    </div>
                </div>
            </div>
        </div>
        <!-- /result-top -->

        <div class="grid-wrap">
            <table class="grid-list-a" id="grid">
            </table>
        </div>
        <!-- /grid-wrap -->

        <div class="btn-wrap right mt10">
            <button type="button" onclick="location.href='<c:out value="${contextPath}/dm/dm/processDeviceView.do"/>'" class="btn btn-page navy">기기 등록</button>
        </div>
    </div>
    <!-- /result-wrap -->
</div>
<!-- .cont-wrap -->

<script type="text/javascript">
    var dataTable;
    const date = new Date();
    const today = convertDateFormat(date);

    const serviceSelectBox = $("#selectedService");
    const dvcGroupSelectBox = $("#selectedDvcGroup")
    const dvcSearchBox = $("#searchCondition");

    $(document).ready(function(){
        fnInit();

        // 사용자에게 부여된 서비스 목록을 조회 및 셀렉트박스에 삽입한다.
        cm.ajax({
            url: "<c:url value="/sm/sm/selectAssignedServiceListAjax.do"/>",
            beforeSend: function(xhr) {
                // xhr.setRequestHeader(csrfHeader, csrfToken);
                // XHR Header를 포함해서 HTTP Request를 하기전에 호출됩니다.
                cm.fnLoading(true);	// 로딩 시작
            },
            success: function(data) {
                if(data && data.status === 'FAIL_AUTH'){
                    cm.alert({title : '로그인이 필요한 서비스 입니다. 로그인페이지로 이동합니다.', icon: 'warning'}, function(){
                        location.href = '/ua/ul/loginForm.do';
                    });
                    return;
                }
            },
        }, function (result) {
            const serviceList = result.serviceList;

            serviceSelectBox.empty();

            serviceSelectBox.append(`<option value="">전체</option>`);

            serviceList.forEach(service => {
                serviceSelectBox.append(`<option value="\${service.ri}">\${service.srvcNm}</option>`)
            })
        });

        serviceSelectBox.on('change', function () {
            document.frm.srvcRi.value = serviceSelectBox.val()
            const srvcNm = $("#selectedService option:selected").text();
            cm.ajax({
                url: "<c:url value="/dm/gm/selectDeviceGroupListAjax.do"/>",
                data: {
                    searchCondition: "1",
                    searchKeyword: srvcNm,
                    pageUnit: 50
                },
                beforeSend: function(xhr) {
                    // xhr.setRequestHeader(csrfHeader, csrfToken);
                    // XHR Header를 포함해서 HTTP Request를 하기전에 호출됩니다.
                    cm.fnLoading(true);	// 로딩 시작
                },
                success: function(data) {
                    if(data && data.status === 'FAIL_AUTH'){
                        cm.alert({title : '로그인이 필요한 서비스 입니다. 로그인페이지로 이동합니다.', icon: 'warning'}, function(){
                            location.href = '/ua/ul/loginForm.do';
                        });
                        return;
                    }
                }
            }, function (result) {
                const groupList = result.resultList;

                dvcGroupSelectBox.empty();
                dvcGroupSelectBox.append(`<option value="">전체</option>`);

                groupList.forEach(dvcGroup => {
                    dvcGroupSelectBox.append(`<option value="\${dvcGroup.dvcGroupId}">\${dvcGroup.dvcGroupNm}</option>`);
                })
            })
        });

        //엔터 검색
        $(".search-form input").on("keyup", function(event) {
            if(event.keyCode === 13) {
                fnSearch();
            }
        });

        $('.search-form').on('submit', function(event) {
            event.preventDefault();
        });
    });

    // dataTable 초기 세팅
    function fnInit(){
        //데이터 테이블 설정
        dataTable = new DataTable('#grid', {
            searching:true,
            lengthChange:false,
            dom: 'lrtp',
            paging: true,
            order: [1, 'desc'],
            ordering:true,
            pageLength: '<c:out value="${searchVO.pageUnit}"/>' ?? '10',
            deferRender: true,  // 렌더링 최적화
            language: {
                info: '',
                infoEmpty: '',
                infoFiltered: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`,
                zeroRecords: '검색된 기기가 존재하지 않습니다.'
            },
            columns: [
                {
                    data: null,
                    title: `<div class="check-wrap">
                                <span>
                                    <input type="checkbox" id="selectAll" class="put-check" onclick="fnSelectAll(this);"/>
                                    <label for="selectAll" class="check-label"></label>
                                </span>
                            </div>`,
                    render: function (data, type, row) {
                        return `<div class="check-wrap">
                                    <span>
                                        <input type="checkbox" name="" id="\${row.ri}" onclick="fnSelectValid();" class="put-check"/>
                                        <label for="\${row.ri}" class="check-label"></label>
                                    </span>
                                </div>`;
                    },
                },
                {data:'rnum', title:'번호'},
                {data:'srvcNm', title: '서비스'},
                {data:'dvcGroupNm', title: '기기그룹'},
                {data:'dtlRgnSeCdNm', title: '읍면동'},
                {data:'dvcNm', title: '기기'},
                {
                    data:'dvcId',
                    title:'AE ID',
                    render: function (data, type, row) {
                        if (data === null) {
                            return `<input type="hidden" id="dvcId_\${row.ri}"/>`;
                        }

                        return `<input type="hidden" id="dvcId_\${row.ri}" value="\${data}"/>
                                \${data}`;
                    }
                },
                {
                    data:'dvcActvtnYn',
                    title:'상태',
                    render: {
                        display: function (data) {
                            if (data === 'Y') {
                                return `<div class="flex"><span class="legend normal icon-only">Y</span></div>`;
                            } else if (data === 'N') {
                                return `<div class="flex"><span class="legend abnormal icon-only">N</span></div>`;
                            } else {
                                return `<div class="flex"><span class="legend gray icon-only">U</span></div>`;
                            }
                        },
                        filter: function (data) {
                            if (data === 'Y') return 'Y';
                            if (data === 'N') return 'N';
                            return 'U';
                        }
                    }
                },
                {
                    data:'cyclRptStts',
                    title:'주기보고',
                    render: {
                        display: function (data) {
                            if (data === 'Y') {
                                return `<div class="flex"><span class="legend normal"></span></div>`;
                            }

                            return `<div class="flex"><span class="legend abnormal"></span></div>`;
                        }
                    }
                },
                {data:'prtcl', title:'프로토콜'},
                {data:'dvcIpAddr', title:'IP'},
                {data:'lastUpdtDt', title:'최종수집일시'},
                {data:'regDt', title:'등록일시'},
                {data:'dvcExpryYmd', title:'사용만료일'}
            ],
            columnDefs: [
                {targets:0, width: '5%', className:'dt-head-center dt-body-center no-sort', orderable: false},
                {targets:1, className:'dt-head-center dt-body-center'},
                {targets:2, width: '8%', className:'dt-head-center dt-body-center'},
                {targets:3, className:'dt-head-center dt-body-center'},
                {targets:4, className:'dt-head-center dt-body-center'},
                {targets:5, className:'dt-head-center dt-body-center'},
                {targets:6, className:'dt-head-center dt-body-center'},
                {targets:7, className:'dt-head-center dt-body-center'},
                {targets:8, className:'dt-head-center dt-body-center'},
                {targets:9, className:'dt-head-center dt-body-center'},
                {targets:10, className:'dt-head-center dt-body-center'},
                {targets:11, className:'dt-head-center dt-body-center'},
                {targets:12, className:'dt-head-center dt-body-center'},
                {targets:13, className:'dt-head-center dt-body-center'}
            ],
            createdRow: function (row, data) {
                if (!data.dvcId) {
                    $(row).find("td").each(function (index) {
                        if (index !== 2 && index !== 5 && index !== 13) {
                            $(this).text("");
                        }
                    })
                    $('td:eq(0)', row).attr('colspan', 2);
                    $('td:eq(1)', row).remove();

                    $('td:eq(0)', row).html(`
                        <button type="button" class="btn btn-put navy">관제 시스템 등록</button>
                    `);

                    $('td:eq(6)', row).html(`
                        <div class="flex">
                            <span class="legend not">미사용</span>
                        </div>
                    `)
                }
            }
        });

        $("#dvcSearch").on('keyup', function () {
            let subject = dvcSearchBox.find("option:selected").text();
            if (subject === '전체') {
                subject = '';
            }

            const keyword = this.value;
            if (subject === '기기명') {
                dataTable.columns(4).search(keyword).draw();
            } else if (subject === '기기 ID') {
                dataTable.columns(5).search(keyword).draw();
            } else {
                dataTable.search(keyword).draw();
            }
        });

        $("#selectedDvcActvtnYn").on('change', function () {
            let keyword = $(this).find("option:selected").val();
            if (keyword === '전체') {
                keyword = '';
            }

            document.frm.dvcActvtnYn.value = $(this).find("option:selected").val();

            if (keyword !== '') {
                dataTable.column(7).search(keyword.trim()).draw();
            } else {
                dataTable.column(7).search('').draw();
            }
        });

        $("#selectedDtlRgnSeCd").on('change', function () {
            let keyword = $(this).find("option:selected").val();
            if (keyword === '전체') {
                keyword = '';
            }

            document.frm.dtlRgnSeCd.value = $(this).find("option:selected").val();

            if (keyword !== '') {
                dataTable.column(6).search(keyword.trim()).draw();
            } else {
                dataTable.column(6).search('').draw();
            }
        });

        $("#selectedService").on('change', function () {
            let keyword = $(this).find("option:selected").text();
            if (keyword === '전체') {
                keyword = '';
            }

            document.frm.srvcRi.value = $(this).find("option:selected").val();

            if (keyword !== '') {
                dataTable.column(2).search('^' + keyword.trim() + '$', true, false).draw();
            } else {
                dataTable.column(2).search('').draw();
            }
        })

        $("#selectedDvcGroup").on('change', function () {
            let keyword = $(this).find("option:selected").text();
            if (keyword === '전체') {
                keyword = '';
            }

            document.frm.dvcGroupId.value = $(this).find("option:selected").val();

            if (keyword !== '') {
                dataTable.column(3).search('^' + keyword.trim() + '$', true, false).draw();
            } else {
                dataTable.column(3).search('').draw();
            }
        })

        //데이터 테이블 Row 클릭 이벤트
        dataTable.on('click', 'tbody tr', (e) => {
            if (!(e.target.tagName == 'LABEL' || (e.target.tagName == 'INPUT' && e.target.type == 'checkbox'))) {
                var data = dataTable.row(e.currentTarget).data();

                if ($(e.target).hasClass('btn-put')) {
                    fnLinkedPlfToMng(data);
                    return;
                }

                if (data.dvcId) {
                    fnDetail(data.ri, data.dvcId);
                }
            }
        });

        fnSelectList();	// selectList call
    }

    function fnLinkedPlfToMng(data) {
        document.frm.ri.value = data.ri;
        document.frm.action = "<c:url value='/dm/dm/processDeviceView.do'/>";
        document.frm.submit();
    }

    // 공통 콜백 함수
    function handleDeviceListResponse(result) {
        var resultCnt = result.resultCnt ? result.resultCnt : 0;
        $(".pagination").html(result.pagination);

        $.each(result.resultList, function(i, row){
            row.rnum = cm.nullEscape(resultCnt - row.rnum + 1);
        });

        dataTable.clear();
        dataTable.rows.add(result.resultList);
        dataTable.draw();
    }

    function fnSelectList(){
        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());
        dataTable.page.len($('#pageUnit option:selected').val()).draw();
        document.querySelector('input[id="selectAll"]').checked = false;

        let searchBeginRegDt = $("#searchBeginRegDt").val();
        let searchEndRegDt = $("#searchEndRegDt").val();
        if (searchBeginRegDt !== '' && searchEndRegDt !== '') {
            if (searchBeginRegDt > today || searchEndRegDt > today) {
                alert("현재 날짜보다 미래의 기간은 조회할 수 없습니다.");
                $("#searchBeginRegDt").val('');
                $("#searchEndRegDt").val('');
                return;
            }

            if (searchBeginRegDt > searchEndRegDt) {
                alert("시작일은 종료일을 초과할 수 없습니다.");
                $("#searchBeginRegDt").val('');
                return;
            }
        } else if (searchBeginRegDt !== '' && searchEndRegDt === '') {
            $("#searchEndRegDt").val(today);
        }

        var url = (serviceSelectBox.val() === '' || serviceSelectBox.val() === null)
            ? "<c:url value="/dm/dm/selectAllDeviceListAjax.do"/>"
            : "<c:url value="/dm/dm/selectDeviceListAjax.do"/>";

        cm.ajax({
            url: url,
            data: $(document.frm).serialize()
        }, handleDeviceListResponse);
    }

    function fnPaging(pageNo) {
        document.frm.pageIndex.value = pageNo;

        fnSelectList();
    }

    function fnSearch() {
        document.frm.pageIndex.value = 1;

        fnSelectList();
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

    function fnDetail(ri, dvcId){
        document.frm.ri.value = ri;
        document.frm.dvcId.value = dvcId;
        document.frm.action = "<c:url value='/dm/dm/selectDeviceView.do'/>";
        document.frm.submit();
    }

    // 전체 선택/해제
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

    function fnDeleteList() {
        let tableEl = document.getElementById('grid');
        let inputEls = tableEl.querySelectorAll('#grid tbody input[type="checkbox"]:checked');

        if (inputEls.length === 0) {
            alert('<spring:message code="delete.noData.selected"/>');
            return;
        }

        if (confirm("<spring:message code="delete.confirm"/>")) {
            let deleteArr = [];
            inputEls.forEach(inputEl => {
                const dvcInputId = "dvcId_" + inputEl.id;
                const target = "#" + CSS.escape(dvcInputId);
                let obj = {
                    'ri': inputEl.id,
                    'dvcId': $(target).val(),
                };
                deleteArr.push(obj);
            });

            $.ajax({
                url: "${contextPath}/dm/dm/deleteDeviceListAjax.do",
                method: "POST",
                data: JSON.stringify(deleteArr),
                contentType: "application/json; charset=utf-8",
                success: function (result) {
                    alert(result.message);
                    fnSelectList();
                },
                error: function (result) {
                    alert(result.responseJSON.message);
                }
            });
        }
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

    function fnExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: "<c:url value="/dm/dm/downloadDeviceListExcelAjax.do"/>",
            type: "POST",
            data: $(document.frm).serialize(),
            xhrFields: {
                responseType: 'blob'
            },
            success: function (result) {
                let downloadLink = document.createElement("a");
                let blob = result;
                let url = window.URL.createObjectURL(blob);

                let today = new Date();
                let year = today.getFullYear();
                let month = (today.getMonth() + 1).toString().padStart(2, '0'); // 1월은 0부터 시작하므로 +1
                let day = today.getDate().toString().padStart(2, '0');
                let currentDate = `\${year}\${month}\${day}`; // 날짜 포맷 (예: 20241209)

                downloadLink.href = url;
                downloadLink.download = `기기_목록\${currentDate}.xlsx`;
                document.body.appendChild(downloadLink); // 링크 DOM에 추가
                downloadLink.click();
                downloadLink.remove();

                cm.fnLoading(false);
            },
            error: function (result) {
                alert("엑셀 다운로드 중 오류가 발생했습니다.");
                cm.fnLoading(false);
            }
        })
    }
</script>
