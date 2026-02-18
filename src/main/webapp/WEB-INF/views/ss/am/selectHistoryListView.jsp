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
    #chart {
        width: 100%;
        height: 100%;
    }
</style>

<div class="cont-wrap">
    <form class="search-form" id="frm" name="frm" method="post">
        <input type="hidden" id="pageIndex" name="pageIndex" value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}">
        <input type="hidden" name="pageUnit" value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>
        <div class="search-form-rows flex">
            <div class="row flex w20 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">분류</label>
                </div>
                <div class="flex jc-start">
                    <select class="put-basic put-select size-100" id="selectedHistory" onchange="fnChangeHistory(this);">
                        <option value="/selectVisitHistoryListAjax.do">방문로그</option>
                        <option value="/selectErrorHistoryListAjax.do">에러로그</option>
                        <option value="/selectSystemHistoryListAjax.do">시스템로그</option>
                    </select>
                </div>
            </div>

            <div class="row w80 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">조회기간</label>
                </div>
                <div class="flex jc-start date-wrap gap5">
                    <input type="date" id="searchBeginRegDt" name="searchBeginRegDt" class="put-basic size-130 put-date"/>
                    <span class="put-between">~</span>
                    <input type="date" id="searchEndRegDt" name="searchEndRegDt" class="put-basic size-130 put-date"/>
                    <button type="button" class="btn btn-date" onclick="selectDate('today')" >오늘</button>
                    <button type="button" class="btn btn-date" onclick="selectDate('week')" >1주일</button>
                    <button type="button" class="btn btn-date" onclick="selectDate('month')" >1개월</button>
                    <div class="btn-wrap search-btn-wrap gap5 ml10">
                        <button type="button" class="btn btn-basic blue btn-search" onclick="fnDateReset()">기간 초기화</button>
                        <button type="button" class="btn btn-basic blue btn-search" onclick="fnSearch()">검색</button>
                    </div>
                </div>
            </div>
        </div>
        <!-- /search-form-rows -->
    </form>
    <!-- ./search-form -->

    <div class="result-wrap">
        <div class="chart-wrap">
            <h3 class="title-lv3">접속통계</h3>

            <div class="chart-area max-h600">
                <canvas id="chart"></canvas>
                <div id="noDataChart" style="display:none; font-size: 16px; text-align: center;">
                    조회된 데이터가 없습니다.
                </div>
            </div>
        </div>

        <div class="result-top">
            <div class="btn-wrap gap10">
                <button type="button" class="btn btn-line with-icon download" onclick="fnExcelDownload();">다운로드</button>
            </div>

            <div class="table-info">
                <div class="flex info-wrap">
                    <h5 class="tit">보기</h5>
                    <select class="put-basic put-select min-w110" id="pageUnit" onchange="fnSearch();">
                        <option value="10" <c:out value="${(empty searchVO.pageUnit or searchVO.pageUnit eq 10) ? ' selected' : ''}"/> >10개씩</option>
                        <option value="25" <c:out value="${searchVO.pageUnit eq 25 ? ' selected' : ''}"/> >25개씩</option>
                        <option value="50" <c:out value="${searchVO.pageUnit eq 50 ? ' selected' : ''}"/> >50개씩</option>
                    </select>
                </div>
            </div>
        </div>
        <!-- /result-top -->

        <div class="grid-wrap">
            <table id="grid" class="grid-list-a">
            </table>
        </div>
        <!-- /grid-wrap -->

        <!-- pagination START -->
        <div class="pagination">
        </div>
        <!-- /pagination END -->
    </div>
    <!-- /result-wrap -->
</div>
<!-- .cont-wrap -->

<script type="text/javascript">
    let historyType = 'visit';
    let dataTable;
    let chart;
    const date = new Date();
    const today = convertDateFormat(date);

    $(document).ready(function () {
        fnInit();
    });

    function fnInit() {
        const now = new Date();
        const beginDate = new Date();
        beginDate.setDate(now.getDate() - 7);

        const defaultBeginDate = convertDateFormat(beginDate);

        $("#searchBeginRegDt").val(defaultBeginDate);
        $("#searchEndRegDt").val(today);
        $("#pageIndex").val(1);

        fnSelectList();
    }

    function fnSelectList() {
        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());

        const url = $("#selectedHistory option:selected").val();

        const pageIndex = $("#pageIndex").val();
        const pageUnit = $("#pageUnit option:selected").val();
        let searchBeginRegDt = $("#searchBeginRegDt").val();
        let searchEndRegDt = $("#searchEndRegDt").val();
        if (searchBeginRegDt !== '' && searchEndRegDt !== '') {
            if (searchBeginRegDt > today || searchEndRegDt > today) {
                alert("현재 날짜보다 미래의 기간은 조회할 수 없습니다.");
                searchBeginRegDt.val('');
                searchEndRegDt.val('');
                return;
            }

            if (searchBeginRegDt > searchEndRegDt) {
                alert("시작일은 종료일을 초과할 수 없습니다.");
                searchBeginRegDt.val('');
                return;
            }

            if (searchEndRegDt < searchBeginRegDt) {
                alert("종료일은 시작일보다 이전일 수 없습니다.");
                searchEndRegDt.val('');
                return;
            }
        } else if (searchBeginRegDt !== '' && searchEndRegDt === '') {
            $("#searchEndRegDt").val(today);
            searchEndRegDt = today;
        }
        cm.fnLoading(true);
        $.ajax({
            url: "${contextPath}/ss/am" + url,
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify({
                pageIndex: pageIndex,
                pageUnit: pageUnit,
                searchBeginRegDt: searchBeginRegDt,
                searchEndRegDt: searchEndRegDt,
            }),
            success: function (response) {
                const columnsData = response.columns;

                const columnsList = Object.keys(columnsData).map(key => ({
                    data: key,
                    title: columnsData[key],
                    className: 'dt-head-center dt-body-center',
                    render: function (data) {
                        // 에러 로그는 상세 내용 조회가 가능하다.
                        if (key === "errCn" && typeof data === "string") {
                            if (data.length > 50) {
                                const short = data.substring(0, 40) + "...";
                                return `
                                <span class="err-cn-text" onclick="toggleErrorText(this)" data-full="\${data}"
                                data-short="\${short}">\${short}</span>
                                `;
                            }

                            return data;
                        }
                        return data;
                    }
                }));

                if ($.fn.DataTable.isDataTable("#grid")) {
                    $("#grid").DataTable().destroy();
                    $("#grid").empty();
                }

                dataTable = new DataTable('#grid', {
                    autoWidth: true,
                    searching: false,
                    lengthChange: false,
                    dom: 'lifrtp',
                    paging: false,
                    order: [0, 'desc'],
                    ordering: true,
                    language: {
                        info: '',
                        emptyTable: `<spring:message code="cm.cm.noData"/>`
                    },
                    columns: [
                        {data: 'rnum', title: '번호'},
                        ...columnsList
                    ],
                    columnDefs: [
                        {targets: 0, width: '5%', className: 'dt-head-center dt-body-center'},
                    ],
                });

                const resultCnt = response.resultCnt ? response.resultCnt : 0;

                $(".pagination").html(response.pagination);

                $.each(response.resultList, function (i, row) {
                    row.rnum = cm.nullEscape(resultCnt - row.rnum + 1);
                });

                dataTable.clear();
                dataTable.rows.add(response.resultList);
                dataTable.draw();

                // Draw Chart
                if (chart) {
                    chart.destroy();
                }

                const ct = $("#chart");
                const graphList = response.graphList;
                const labels = response.labels;
                const datasets = graphList.map(item => item.cnt);
                const backgroundColors = graphList.map(() => generateRandomColor());

                let legend;
                if (searchBeginRegDt === '' && searchEndRegDt === '') {
                    legend = "전체 기간의 횟수";
                } else {
                    legend = `\${searchBeginRegDt} - \${searchEndRegDt} 까지의 횟수`;
                }

                // 데이터가 존재하지 않는다면 조회된 데이터가 없다는 내용을 출력하고 차트를 숨긴다.
                if (graphList.length === 0 || labels.length === 0) {
                    $("#chart").hide();
                    $("#noDataChart").show();

                    return;
                }

                // 데이터가 존재한다면 차트를 보이게 하고 내용을 숨긴다.
                $("#chart").show();
                $("#noDataChart").hide();
                chart = new Chart(ct, {
                    type: "bar",
                    data: {
                        labels: labels,
                        datasets: [{
                            label: legend,
                            data: datasets,
                            backgroundColor: backgroundColors,
                            borderWidth: 1
                        }]
                    },
                    options: {
                        indexAxis: "y",
                        responsive: true,
                        maintainAspectRatio: false,
                        layout: {
                            padding: {
                                left: 0,
                                right: 20
                            }
                        },
                        plugins: {
                            legend: {
                                labels: {
                                    usePointStyle: false,
                                    boxWidth: 0,
                                    color: "black",
                                    font: {
                                        size: 16
                                    },
                                    onClick: (e) => e.stopPropagation()
                                }
                            },
                            tooltip: {
                                callbacks: {
                                    label: function (tooltipItem) {
                                        return `횟수: \${tooltipItem.raw}`;
                                    }
                                }
                            }
                        },
                        scales: {
                            x: {
                                beginAtZero: true
                            },
                        }
                    },
                }); // chart end
            },complete: function(xhr, status) {
                cm.fnLoading(false);
            }
        });
    }

    // 그래프용 랜덤 색상을 생성한다.
    function generateRandomColor() {
        const r = Math.floor(Math.random() * 256);
        const g = Math.floor(Math.random() * 256);
        const b = Math.floor(Math.random() * 256);

        return `rgba(\${r}, \${g}, \${b}, 0.8)`;
    }

    // 로그 분류를 변경한다.
    function fnChangeHistory(el) {
        let historyName = $(el).find("option:selected").text();
        if (historyName === '방문로그') {
            historyType = 'visit';
        } else if (historyName === '시스템로그') {
            historyType = 'system';
        } else {
            historyType = 'error';
        }

        const now = new Date();
        const beginDate = new Date();
        beginDate.setDate(now.getDate() - 7);

        const defaultBeginDate = convertDateFormat(beginDate);

        $("#searchBeginRegDt").val(defaultBeginDate);
        $("#searchEndRegDt").val(today);
        $("#pageIndex").val(1);
        fnSelectList();
    }

    function fnPaging(pageNo) {
        $("#pageIndex").val(pageNo);
        fnSelectList();
    }

    function fnDateReset() {
        $("#searchBeginRegDt").val('');
        $("#searchEndRegDt").val('');
        fnSearch();
    }

    function fnSearch() {
        $("#pageIndex").val(1);
        fnSelectList();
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

    // 에러 내용을 표시한다.
    function toggleErrorText(elem) {
        const full = elem.getAttribute("data-full");
        const short = elem.getAttribute("data-short");

        if (elem.innerText === short) {
            elem.innerText = full;
        } else {
            elem.innerText = short;
        }
    }

    function fnExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: `<c:url value="/ss/am/downloadHistoryListExcelAjax.do"/>?type=\${historyType}`,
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

                const historyName = $("#selectedHistory").find('option:selected').text();

                downloadLink.href = url;
                downloadLink.download = `\${historyName}_목록\${currentDate}.xlsx`;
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