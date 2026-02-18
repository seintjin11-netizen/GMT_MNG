<%--
파일명    : selectServiceDataStatisticsView.jsp
프로그램명 : 서비스 데이터 수집 통계 조회
설 명     : 서비스 데이터 수집 통계를 조회하는 화면
작성자    : 송백호
작성일    : 2025.04.21
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<style>
    /* Don't show Table Header Checkbox Area Ordering */
    .no-sort > .dt-column-order {
        display: none;
    }
</style>

<div class="cont-wrap">
    <form class="search-form" name="frm" id="frm" method="post">
        <input type="hidden" name="pageIndex" value="<c:out value="${empty searchMap.pageIndex ? 1 : searchMap.pageIndex}"/>"/>
        <input type="hidden" name="pageUnit" value="<c:out value="${empty searchMap.pageUnit ? 5 : searchMap.pageUnit}"/>"/>
        <div class="search-form-rows flex">
            <div class="row flex w20 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">서비스</label>
                </div>
                <div class="flex jc-start">
                    <select class="put-basic put-select size-220" id="selSrvcId" name="srvcId">
                        <option value="">전체</option>
                        <c:forEach items="${serviceList}" var="service">
                            <option value="<c:out value="${service.srvcId}"/>"<c:out value="${service.srvcId eq searchMap.srvcId ? ' selected' : ''}"/>><c:out value="${service.srvcNm}"/></option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <div class="row w80 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">조회기간</label>
                </div>
                <div class="flex jc-start date-wrap gap5">
                    <input type="date" name="searchBeginDt" id="searchBeginDt" class="put-basic size-130 put-date" value="<c:out value='${!empty searchMap.searchBeginDt ? searchMap.searchBeginDt : ""}'/>"/>
                    <span class="put-between">~</span>
                    <input type="date" name="searchEndDt" id="searchEndDt" class="put-basic size-130 put-date" value="<c:out value='${!empty searchMap.searchEndDt ? searchMap.searchEndDt : ""}'/>"/>
                    <%--<button type="button" class="btn btn-date" onclick="selectDate('today');">오늘</button>--%>
                    <button type="button" class="btn btn-date" onclick="selectDate('week');">1주일</button>
                    <button type="button" class="btn btn-date" onclick="selectDate('month');">1개월</button>

                    <div class="btn-wrap search-btn-wrap ml10">
                        <button type="button" class="btn btn-basic blue btn-search" onclick="fnSearch();">검색</button>
                    </div>
                </div>
            </div>
        </div>
        <!-- /search-form-rows -->
    </form>
    <!-- ./search-form -->

    <div class="result-wrap">
        <div class="chart-wrap">
            <div class="chart-top">
                <h3 class="title-lv3" id="titleEl">[서비스 전체] 데이터 수집 통계</h3>

                <div class="btn-wrap gap10">
                    <button type="button" class="btn btn-line blue active" onclick="fnMove('data');">데이터 수집 통계</button>
                    <button type="button" class="btn btn-line blue" onclick="fnMove('control');">제어 실행 통계</button>
                    <button type="button" class="btn btn-line blue" onclick="fnMove('alarm');">알람 발송 통계</button>
                </div>
            </div>

            <div class="chart-area" style="max-height: 400px; height: 400px;">
                <%--<img src="/static/img/chart-1.png" alt="서비스전체 - 데이터 수집 통계"/>--%>
                <canvas id="chart"></canvas>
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
                        <option value="5"<c:out value="${(empty searchMap.pageUnit or searchMap.pageUnit eq 5) ? ' selected' : ''}"/>>5개씩</option>
                        <option value="10"<c:out value="${searchMap.pageUnit eq 10 ? ' selected' : ''}"/>>10개씩</option>
                        <option value="25"<c:out value="${searchMap.pageUnit eq 25 ? ' selected' : ''}"/>>25개씩</option>
                    </select>
                </div>
            </div>
        </div>
        <!-- /result-top -->

        <div class="grid-wrap">
            <table class="grid-list-a" id="grid">
                <thead>
                <tr>
                    <th rowspan="2">서비스</th>
                    <th class="no-sort" colspan="2" style="text-align: center; vertical-align: middle; border-bottom: none;">디스크</th>
                    <th class="no-sort" colspan="3" style="text-align: center; vertical-align: middle; border-bottom: none;">데이터 수집 건 수</th>
                    <th rowspan="2">기준일</th>
                </tr>
                <tr>
                    <th>누적 사용량</th>
                    <th>사용률</th>
                    <th>전체</th>
                    <th>성공</th>
                    <th>실패</th>
                </tr>
                </thead>
                <%--<colgroup>
                    <col/>
                    <col/>
                    <col/>
                    <col/>
                    <col/>
                    <col/>
                    <col/>
                </colgroup>
                <thead>
                <tr>
                    <th rowspan="2">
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

                    <th colspan="2" class="col-th">디스크</th>
                    <th colspan="3" class="col-th">데이터 수집 건 수</th>

                    <th rowspan="2">
                        <div class="sort-wrap">
                            <span>기준일</span>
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
                <tr>
                    <th>
                        <div class="sort-wrap">
                            <span>누적 사용량</span>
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
                            <span>시용율</span>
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
                            <span>전체</span>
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
                            <span>성공</span>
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
                            <span>실패</span>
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
                    <td>김천시청 센서시설</td>
                    <td>26,771MB</td>
                    <td>2.83%</td>
                    <td>7,613</td>
                    <td>7,517</td>
                    <td>96</td>
                    <td>2024-10-01</td>
                </tr>
                <tr>
                    <td>김천시청 센서시설</td>
                    <td>26,771MB</td>
                    <td>2.83%</td>
                    <td>7,613</td>
                    <td>7,517</td>
                    <td>96</td>
                    <td>2024-10-01</td>
                </tr>
                <tr>
                    <td>김천시청 센서시설</td>
                    <td>26,771MB</td>
                    <td>2.83%</td>
                    <td>7,613</td>
                    <td>7,517</td>
                    <td>96</td>
                    <td>2024-10-01</td>
                </tr>
                <tr>
                    <td>김천시청 센서시설</td>
                    <td>26,771MB</td>
                    <td>2.83%</td>
                    <td>7,613</td>
                    <td>7,517</td>
                    <td>96</td>
                    <td>2024-10-01</td>
                </tr>
                <tr>
                    <td>김천시청 센서시설</td>
                    <td>26,771MB</td>
                    <td>2.83%</td>
                    <td>7,613</td>
                    <td>7,517</td>
                    <td>96</td>
                    <td>2024-10-01</td>
                </tr>
                </tbody>--%>
            </table>
        </div>
        <!-- /grid-wrap -->

        <!-- pagination START -->
        <div class="pagination">
            <%--<a href="#none" class="first">처음 페이지로 이동</a>
            <a href="#none" class="prev">이전 페이지로 이동</a>
            <a href="#none">1</a>
            <a href="#none">2</a>
            <a href="#none">3</a>
            <a href="#none">4</a>
            <a href="#none" class="on">5</a>
            <a href="#none">6</a>
            <a href="#none">7</a>
            <a href="#none">8</a>
            <a href="#none">9</a>
            <a href="#none">10</a>
            <a href="#none" class="next">다음 페이지로 이동</a>
            <a href="#none" class="last">마지막 페이지로 이동</a>--%>
        </div>
        <!-- /pagination END -->
    </div>
    <!-- /result-wrap -->
</div>
<!-- .cont-wrap -->

<script type="text/javascript">
    sessionStorage.setItem("contextpath", "${pageContext.request.contextPath}");
    var dataTable;
    var chart;
    const date = new Date();
    const today = convertDateFormat(date);

    $(document).ready(function(){
        fnInit();
        cm.fnLoading(false);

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
            searching:false,
            lengthChange:false,
            dom: 'lifrtp',
            paging: false,
            ordering:true,
            aaSorting: [],
            language: {
                info: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`
            },
            columns: [
                {data:'srvcNm'},
                {
                    data:'dataUse',
                    render: function(data) {
                        return data + 'MB';
                    }
                },
                {
                    data:'dataUseRt',
                    render: function(data) {
                        return data + '%';
                    }
                },
                {data:'totalCount'},
                {data:'successCount'},
                {data:'failCount'},
                {data:'statDate'},
            ],
            columnDefs: [
                {targets:0, className:'dt-head-center dt-body-center'},
                {targets:1, className:'dt-head-center dt-body-center'},
                {targets:2, className:'dt-head-center dt-body-center'},
                {targets:3, className:'dt-head-center dt-body-center'},
                {targets:4, className:'dt-head-center dt-body-center'},
                {targets:5, className:'dt-head-center dt-body-center'},
                {targets:6, className:'dt-head-center dt-body-center'},
            ],
        });

        fnSelectList();	// selectList call
        fnSelectChartList();
    }

    // 서비스 통계 데이터 수집건수 목록 조회 (차트용)
    function fnSelectChartList() {
        // 페이지 내 row 개수 세팅
        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());
        if (!$('#searchBeginDt').val() || !$('#searchEndDt').val()) {
            selectDate('week');
        }

        cm.ajax(
            {
                url : "<c:url value='/sm/ss/selectServiceDataStatisticsChartListAjax.do'/>",
                data : $(document.frm).serialize()
            },
            function(result){
                if (chart) {
                    chart.destroy();
                }

                const ct = $("#chart");
                const chartList = result.resultList;
                const labels = fnGetDataLabels();

                const totalDatasets = [];
                const successDatasets = [];
                const failDatasets = [];

                labels.forEach(date => {
                    const item = chartList.find(c => c.statDate == date);

                    if (item) {
                        totalDatasets.push(item.totalCount);
                        successDatasets.push(item.successCount);
                        failDatasets.push(item.failCount);
                    } else {
                        totalDatasets.push(0);
                        successDatasets.push(0);
                        failDatasets.push(0);
                    }
                });

                chart = new Chart(ct, {
                    type: "bar",
                    data: {
                        labels: labels,
                        datasets: [
                            {
                                type: 'line',
                                label: '전체',
                                data: totalDatasets,
                                borderColor: '#1f3d7a',
                                pointBackgroundColor: 'white',
                                borderWidth: 1.5,
                                pointRadius: 4,
                                fill: false,
                                order: 0
                            },
                            {
                                label: '성공',
                                data: successDatasets,
                                backgroundColor: 'rgba(54, 162, 235, 0.8)',
                                borderRadius: 50,
                                barThickness: 6,
                                borderSkipped: false
                            },
                            {
                                label: '실패',
                                data: failDatasets,
                                backgroundColor: 'rgba(255, 99, 132, 0.8)',
                                borderRadius: 50,
                                barThickness: 6,
                                borderSkipped: false
                            }
                        ]
                    },
                    options: {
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
                                position: 'top',
                                align: 'end',
                                labels: {
                                    boxWidth: 12,
                                    padding: 10,
                                    usePointStyle: true,
                                    pointStyle: 'circle',
                                }
                            },
                            tooltip: {
                                mode: 'index',
                                intersect: false
                            }
                        },
                        scales: {
                            x: {
                                title: {
                                    display: true,
                                    text: '날짜'
                                },
                                ticks: {
                                    maxRotation: 0,
                                    autoSkip: true,
                                    autoSkipPadding: 20,
                                },
                                grid: {
                                    display: false,
                                }
                            },
                            y: {
                                beginAtZero: true,
                                ticks: {
                                    autoSkip: true,
                                },
                                title: {
                                    display: true,
                                    text: '건수'
                                },
                                grid: {
                                    color: '#e5e5e5',
                                }
                            },
                        },
                    },
                }); // chart end
            }
        );
    }

    // 서비스 통계 데이터 수집건수 목록 조회
    function fnSelectList(){
        // 페이지 내 row 개수 세팅
        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());
        if (!$('#searchBeginDt').val() || !$('#searchEndDt').val()) {
            selectDate('week');
        }

        cm.ajax(
            {
                url : "<c:url value='/sm/ss/selectServiceDataStatisticsAjax.do'/>",
                data : $(document.frm).serialize()
            },
            function(result){
                let titleEl = document.getElementById('titleEl');
                titleEl.innerText = `[\${result.srvcNm}] 데이터 수집 통계`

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
                /*$("#grid_info").html('<article class="board-info"><p><span class="total">총 게시물: '+ resultCnt +'건</span><span class="page">페이지: '+ currentPageNo + '/' + totalPageCount + '</span></p></article>');*/

            }
        );
    }

    // 페이징 함수
    function fnPaging(pageNo) {
        document.frm.pageIndex.value = pageNo;

        fnSelectChartList();
        fnSelectList();
    }

    // 서비스 데이터 수집 통계 검색
    function fnSearch() {
        document.frm.pageIndex.value = 1;

        fnSelectChartList();
        fnSelectList();
    }

    // 데이터 수집 통계 / 제어 실행 통계 / 알람 발송 통계 탭 이동
    function fnMove(tabNm){
        if (tabNm == 'data') {
            document.frm.action = "<c:url value='/sm/ss/selectServiceDataStatisticsView.do'/>";
        } else if (tabNm == 'control') {
            document.frm.action = "<c:url value='/sm/ss/selectServiceControlStatisticsView.do'/>";
        } else {
            document.frm.action = "<c:url value='/sm/ss/selectServiceAlarmStatisticsView.do'/>";
        }
        document.frm.submit();
    }

    // 검색 내 날짜 세팅
    function selectDate(param) {
        if (param === "today") {
            const today = convertDateFormat(date);

            $("#searchBeginDt").val(today);
            $("#searchEndDt").val(today);
            return;
        }

        if (param === "week") {
            let week = new Date();
            week.setDate(date.getDate() - 7);
            week = convertDateFormat(week);

            $("#searchBeginDt").val(week);
            $("#searchEndDt").val(today);
            return;
        }

        if (param === "month") {
            let month = new Date();
            month.setMonth(date.getMonth() - 1);
            month = convertDateFormat(month);

            $("#searchBeginDt").val(month);
            $("#searchEndDt").val(today);
        }
    }

    // 서비스 데이터 수집 통계 목록 엑셀 다운로드
    function fnExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: '/sm/ss/downloadServiceDataStatisticsExcelAjax.do',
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
                downloadLink.download = `서비스_데이터_수집_통계_\${currentDate}.xlsx`;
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

    // chart 라벨 생성
    function fnGetDataLabels() {
        let startDt = new Date($("#searchBeginDt").val());
        let endDt = new Date($("#searchEndDt").val());
        const labels = [];

        while (startDt <= endDt) {
            const year = startDt.getFullYear();
            const month = String(startDt.getMonth() + 1).padStart(2, '0');
            const day = String(startDt.getDate()).padStart(2, '0');
            labels.push(`\${year}-\${month}-\${day}`);

            startDt.setDate(startDt.getDate() + 1);
        }

        return labels;
    }
</script>
