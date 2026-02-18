<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<div class="title-status">
    <div class="left">
        <div class="row align-items-center">
            <div class="flex jc-start put-label"><label for="">서비스선택</label></div>
            <div class="flex jc-start">
                <select class="put-basic put-select" id="selectedService">
                </select>
            </div>
        </div>
        <div class="row align-items-center total-device">
            <div class="flex jc-start put-label"><label for="">전체 등록 기기</label></div>
            <div class="flex jc-start">
                <strong id="allDvcCount"></strong>
            </div>
        </div>
    </div>
    <div class="right">
        <div class="num-box">
            <div class="tit">
                <span>최근 30일</span>
                <h4>등록기기</h4>
            </div>
            <strong class="total" id="regLast30DaysDvcCount"></strong>
        </div>
        <!-- /num-box -->

        <div class="num-box">
            <div class="tit">
                <span>최근 30일</span>
                <h4>활성화 기기</h4>
            </div>
            <strong class="total" id="activatedLast30DaysDvcCount"></strong>
        </div>
        <!-- /num-box -->

        <div class="num-box">
            <div class="tit">
                <span>최근 30일</span>
                <h4>삭제 기기</h4>
            </div>
            <strong class="total" id="delLast30DaysDvcCount"></strong>
        </div>
        <!-- /num-box -->

        <div class="num-box">
            <div class="tit">
                <span>기기</span>
                <h4>사용만료</h4>
            </div>
            <strong class="total" id="expiredDvcCount"></strong>
        </div>
        <!-- /num-box -->

        <div class="num-box">
            <div class="tit">
                <span>사용만료</span>
                <h4>30일 미만</h4>
            </div>
            <strong class="total" id="expryWithin30DaysDvcCount"></strong>
        </div>
        <!-- /num-box -->
    </div>
</div>
<!-- /title-status -->

<div class="cont-wrap">
    <div class="cont disk-usage">
        <div class="tit-wrap">
            <h3 class="title-lv3">전체 디스크 사용량</h3>
            <a href="<c:url value="/sm/sm/selectServiceListView.do"/>" class="btn btn-icon round btn-more">더보기</a>
        </div>

        <!-- 반원그래프 -->
        <div class="graph-wrap">
            <div class="half-circle-graph">
                <%-- <img src="${contextPath}/static/img/half-circle-graph.png" alt="반원그래프 샘플" /> --%>
                <canvas id="halfCircleGraph" style="width: 365px; height: 156px;"></canvas>

                <%-- <div class="usage-wrap">
                    <strong class="current-usage" id="currentUsage"></strong>
                    <span class="total-usage">
                      전체
                      <b id="totalUsage"></b>
                    </span>
                </div> --%>
            </div>
        </div>
        <!-- /반원그래프 END -->

        <div class="graph-info">
            <table class="graph-table">
                <colgroup>
                    <col />
                    <col />
                    <col />
                    <col />
                    <col />
                    <col />
                </colgroup>
                <thead>
                <tr>
                    <th>순위</th>
                    <th>서비스명</th>
                    <th>디스크 사용량</th>
                    <th>기기수</th>
                    <th>데이터 수집</th>
                    <th>제어실행</th>
                </tr>
                </thead>
                <tbody id="serviceList">
                <%-- <tr>
                    <td>1</td>
                    <td>
                        <div class="service-name">
                            <i class="index bar1"></i>
                            모니터링 관제 시스템
                        </div>
                    </td>
                    <td>64,704 MB</td>
                    <td>90</td>
                    <td>1,660,099</td>
                    <td>2,254</td>
                </tr>
                <tr>
                    <td>2</td>
                    <td>
                        <div class="service-name">
                            <i class="index bar2"></i>
                            시설물 및 센서 관제 시스템
                        </div>
                    </td>
                    <td>50,178 MB</td>
                    <td>69</td>
                    <td>1,287,257</td>
                    <td>1,744</td>
                </tr>
                <tr>
                    <td>3</td>
                    <td>
                        <div class="service-name">
                            <i class="index bar3"></i>
                            화재안전관리 서비스
                        </div>
                    </td>
                    <td>9,243 MB</td>
                    <td>14</td>
                    <td>221,038</td>
                    <td>267</td>
                </tr>
                <tr>
                    <td>4</td>
                    <td>
                        <div class="service-name">
                            <i class="index bar4"></i>
                            디스크 연계관리 시스템
                        </div>
                    </td>
                    <td>5,282 MB</td>
                    <td>7</td>
                    <td>123,120</td>
                    <td>184</td>
                </tr>
                <tr>
                    <td>5</td>
                    <td>
                        <div class="service-name">
                            <i class="index bar5"></i>
                            ABC 관리 서비스
                        </div>
                    </td>
                    <td>2,641 MB</td>
                    <td>4</td>
                    <td>56,696</td>
                    <td>85</td>
                </tr>
                <tr>
                    <td>6</td>
                    <td>
                        <div class="service-name">
                            <i class="index bar6"></i>
                            모니터링 관제 시스템
                        </div>
                    </td>
                    <td>402 MB</td>
                    <td>2</td>
                    <td>18,211</td>
                    <td>23</td>
                </tr>
                <tr>
                    <td>7</td>
                    <td>
                        <div class="service-name">
                            <i class="index bar7"></i>
                            모니터링 관제 시스템
                        </div>
                    </td>
                    <td>131 MB</td>
                    <td>2</td>
                    <td>2,230</td>
                    <td>4</td>
                </tr> --%>
                </tbody>
            </table>
        </div>
    </div>
    <!-- /cont -->

    <div class="cont right">
        <div class="history-board">
            <!-- 이벤트 발생 이력 START -->
            <div class="event-history">
                <div class="tit-wrap">
                    <h3 class="title-lv3">이벤트 발생 이력</h3>
                    <a href="javascript:void(0)" onclick="fnMoveAlarmEventHistory()" class="btn btn-icon round btn-more">더보기</a>
                </div>

                <div class="box-wrap event-ntcn-wrap">
                </div>
            </div>

            <!-- 알림 발생 이력 START -->
            <div class="event-history">
                <div class="tit-wrap">
                    <h3 class="title-lv3">공지사항</h3>
                    <a href="/ss/nm/selectNtcnList.do" class="btn btn-icon round btn-more">더보기</a>
                </div>

                <div class="box-wrap event-history">
                    <%--<div class="box">
                        <span class="name">모니터링 관제 시스템</span>
                        <p class="message">(필수적용) 펌웨어 업데이트 예약 알림 안내</p>
                        <span class="date">2024-11-30</span>
                    </div>
                    <div class="box">
                        <span class="name">모니터링 관제 시스템</span>
                        <p class="message">(필수적용) 펌웨어 업데이트 예약 알림 안내</p>
                        <span class="date">2024-11-30</span>
                    </div>--%>
                </div>
            </div>
        </div>
        <!-- /history-board -->

        <div class="state-board">
            <!-- 제어실행 및 데이터 수집현황 -->
            <%-- <div class="data-state">
                <h3 class="title-lv3 dark">제어실행 및 데이터 수집 현황</h3>

                <article class="maintab-wrap subtab-wrap mt15">
                    <ul class="maintab subtab compact-tab">
                        <li class="active"><a href="#">제어실행</a></li>
                        <li><a href="#">데이터 수집</a></li>
                    </ul>

                    <div class="tabcontents">
                        <div class="tabcon active">
                            <div class="chart-area">
                                <div class="top">
                                    <ul class="maintab subtab2 compact-tab">
                                        <li class="active"><a href="#">오늘</a></li>
                                        <li><a href="#">1주일</a></li>
                                        <li><a href="#">1개월</a></li>
                                    </ul>
                                    <div class="legend-wrap">
                                        <img src="${contextPath}/static/img/legend.png" alt="" />
                                    </div>
                                </div>
                                <div class="chart">
                                    <img src="${contextPath}/static/img/chart.png" alt="" />
                                </div>
                            </div>
                        </div>
                        <div class="tabcon">
                            <div class="chart-area">
                                <div class="top">
                                    <ul class="maintab subtab2 compact-tab">
                                        <li><a href="#">오늘</a></li>
                                        <li><a href="#">1주일</a></li>
                                        <li class="active"><a href="#">1개월</a></li>
                                    </ul>
                                    <div class="legend-wrap">
                                        <img src="${contextPath}/static/img/legend.png" alt="" />
                                    </div>
                                </div>
                                <div class="chart">
                                    <img src="${contextPath}/static/img/chart.png" alt="" />
                                </div>
                            </div>
                        </div>
                    </div>
                </article>
            </div> --%>

            <div class="data-state">
                <h3 class="title-lv3 dark">제어실행 및 데이터 수집 현황</h3>

                <article class="maintab-wrap subtab-wrap mt15">
                    <ul class="maintab subtab compact-tab">
                        <li class="active"><a href="javascript:void(0)" onclick="fnChangeTab('control');">제어실행</a></li>
                        <li><a href="javascript:void(0)" onclick="fnChangeTab('data');">데이터 수집</a></li>
                    </ul>

                    <div class="tabcontents">
                        <div class="tabcon active" id="controlTab">
                            <div class="chart-area">
                                <div class="top">
                                    <ul class="maintab subtab2 compact-tab">
                                        <li class="active"><a href="javascript:void(0)" onclick="fnChangePeriod('control', 'day', this);">오늘</a></li>
                                        <li><a href="javascript:void(0)" onclick="fnChangePeriod('control', 'week', this);">1주일</a></li>
                                        <li><a href="javascript:void(0)" onclick="fnChangePeriod('control', 'month', this);">1개월</a></li>
                                    </ul>
                                </div>
                                <div class="chart" style="width: 400px; height: 400px;">
                                    <canvas id="controlChart"></canvas>
                                </div>
                            </div>
                        </div>
                        <div class="tabcon" id="dataTab">
                            <div class="chart-area">
                                <div class="top">
                                    <ul class="maintab subtab2 compact-tab">
                                        <li class="active"><a href="javascript:void(0)" onclick="fnChangePeriod('data', 'day', this);">오늘</a></li>
                                        <li><a href="javascript:void(0)" onclick="fnChangePeriod('data', 'week', this);">1주일</a></li>
                                        <li><a href="javascript:void(0)" onclick="fnChangePeriod('data', 'month', this);">1개월</a></li>
                                    </ul>
                                </div>
                                <div class="chart" style="width: 400px; height: 400px;">
                                    <canvas id="dataChart"></canvas>
                                </div>
                            </div>
                        </div>
                    </div>
                </article>
            </div>

            <div class="right">
                <!-- 기기 상태 및 주기보고 상태 현황황 -->
                <div class="dev-state">
                    <h3 class="title-lv3 dark">기기 상태 및 주기보고 상태 현황</h3>

                    <div class="cont bar-graph-wrap">
                        <div class="tit-wrap">
                            <h5 class="title-lv5">기기상태</h5>
                            <span class="state-total">
                          전체
                          <b id="dvcStatusTotal"></b>
                        </span>
                        </div>
                        <div class="bar-graph flex">
                            <div class="value value1 activatedVal" style="min-width: 12%">
                          <span>
                            활성화
                            <b id="activated"></b>
                          </span>
                            </div>
                            <div class="value value2 deactivatedVal" style="min-width: 12%">
                          <span>
                            비활성화
                            <b id="deactivated"></b>
                          </span>
                            </div>
                            <div class="value value3 notUsedVal" style="min-width: 12%">
                          <span>
                            미사용
                            <b id="notUsed"></b>
                          </span>
                            </div>
                        </div>
                    </div>
                    <!-- /bar-graph-wrap -->

                    <div class="cont bar-graph-wrap mt5">
                        <div class="tit-wrap">
                            <h5 class="title-lv5">주기보고 상태</h5>
                            <span class="state-total">
                                전체
                                <b id="dvcPrdRptTotal"></b>
                            </span>
                        </div>
                        <div class="bar-graph flex">
                            <div class="value value1 prdRptNormalVal" style="min-width: 12%">
                                <span>
                                    정상
                                    <b id="prdRptNormal"></b>
                                </span>
                            </div>
                            <div class="value value2 prdRptAbnormalVal" style="min-width: 12%">
                                <span>
                                    비정상
                                    <b id="prdRptAbnormal"></b>
                                </span>
                            </div>
                            <div class="value value3 prdRptNotUsedVal" style="min-width: 12%">
                                <span>
                                    미사용
                                    <b id="prdRptNotUsed"></b>
                                </span>
                            </div>
                        </div>
                    </div>
                    <!-- /bar-graph-wrap -->
                </div>

                <!-- 펌웨어 작업이력 -->
                <div class="firmware-history">
                    <div class="tit-wrap">
                        <h3 class="title-lv3 dark">펌웨어 작업 이력</h3>
                        <a href="/dm/fm/selectFirmwereListView.do" class="btn btn-icon round btn-more">더보기</a>
                    </div>

                    <div class="grid-wrap mt5" >
                        <table class="grid-list-b" id="frmwJobListTb">
                            <colgroup>
                                <col />
                                <col />
                                <col />
                            </colgroup>
                            <thead>
                            <tr>
                                <th>버전</th>
                                <th>서비스</th>
                                <th>작업일시</th>
                            </tr>
                            </thead>
                            <tbody>
                            <%--<tr>
                                <td>1.1.2</td>
                                <td class="tl"><span class="txt-overflow">화재안전관리</span></td>
                                <td>2024-08-19</td>
                            </tr>
                            <tr>
                                <td>1.1.1</td>
                                <td class="tl"><span class="txt-overflow">화재안전관리 모니터시설관제</span></td>
                                <td>2024-08-19</td>
                            </tr>
                            <tr>
                                <td>1.1.2</td>
                                <td class="tl"><span class="txt-overflow">ABC관리 서비스</span></td>
                                <td>2024-08-19</td>
                            </tr>
                            <tr>
                                <td>1.1.0</td>
                                <td class="tl"><span class="txt-overflow">화재안전관리 모니터시설관제</span></td>
                                <td>2024-08-19</td>
                            </tr>
                            <tr>
                                <td>0.9</td>
                                <td class="tl"><span class="txt-overflow">Firmware 0.9 ABC관리 서비스</span></td>
                                <td>2024-08-19</td>
                            </tr>--%>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
        <!-- /state-board -->
    </div>
</div>
<!-- .cont-wrap -->

<script type="text/javascript">
    let dataPeriod = 'day';
    let controlPeriod = 'day';
    var dataChart;
    var controlChart;

    const serviceSelectBox = $("#selectedService");

    $(document).ready(function () {
        // 사용자에게 부여된 서비스 목록을 조회 및 셀렉트박스에 삽입한다.
        cm.ajax({
            url: "<c:url value="/sm/sm/selectAssignedServiceListAjax.do"/>",
        }, function (result) {
            const serviceList = result.serviceList;

            serviceSelectBox.empty();
            serviceSelectBox.append(`<option value="">서비스 전체</option>`);

            serviceList.forEach(service => {
                serviceSelectBox.append(`<option value="\${service.ri}">\${service.srvcNm}</option>`)
            })
        });

        fetchDataAndInitCharts();
        fnFrmwJobList();
        fnSelectDeviceStatusAjax();
        fnSelectRecentEventNtcn();
        fnSelectServiceListAjax();
        fnNoticeList();

        cm.fnLoading(false);

        // 1분마다 차트 데이터 갱신 (임시)
        setInterval(function() {
            fetchDataAndInitCharts();
            fnFrmwJobList();
            fnSelectDeviceStatusAjax();
            fnSelectRecentEventNtcn();
            fnNoticeList();
        }, 60000);

        // 서비스 선택 변경 이벤트 추가
        serviceSelectBox.on('change', function() {
            // 로딩 표시
            cm.fnLoading(true);
            fnSelectDeviceStatusAjax();
            fnSelectRecentEventNtcn();
            // 차트 데이터 재조회
            fetchDataAndInitCharts();
            fnFrmwJobList();
            fnNoticeList();
            cm.fnLoading(false);
        });
    })

    /**
     * 탭 변경 함수
     * @param {string} tab - 'control' 또는 'data'
     */
    function fnChangeTab(tab) {
        if (tab === 'control') {
            $('#controlTab').addClass('active');
            $('#dataTab').removeClass('active');
        } else {
            $('#controlTab').removeClass('active');
            $('#dataTab').addClass('active');
        }
    }

    /**
     * 기간 변경 함수
     * @param {string} tab - 'control' 또는 'data'
     * @param {string} period - 'day', 'week', 또는 'month'
     * @param {HTMLElement} element - 클릭된 요소
     */
    function fnChangePeriod(tab, period, element) {
        if (tab === 'control') {
            controlPeriod = period;
            $('#controlTab').find('li').removeClass('active');
            $(element).closest('li').addClass('active');
        } else {
            dataPeriod = period;
            $('#dataTab').find('li').removeClass('active');
            $(element).closest('li').addClass('active');
        }
        fetchDataAndInitCharts();
    }

    /**
     * 차트 라벨 생성 함수
     * @param {string} period - 'day' 또는 기타
     * @param {string} startDate - 시작 날짜
     * @param {string} endDate - 종료 날짜
     * @returns {Array} 라벨 배열
     */
    function getLabels(period, startDate, endDate) {
        const labels = [];
        const end = new Date(endDate);
        let currentDate;

        if (period === 'day') {
            currentDate = new Date(end);
            currentDate.setHours(currentDate.getHours() - 23, 0, 0, 0);

            while (currentDate <= end) {
                let year = currentDate.getFullYear();
                let month = String(currentDate.getMonth() + 1).padStart(2, '0');
                let day = String(currentDate.getDate()).padStart(2, '0');
                let hour = String(currentDate.getHours()).padStart(2, '0');
                let dateStr = `\${year}-\${month}-\${day} \${hour}:00:00`;
                labels.push(dateStr);
                currentDate.setHours(currentDate.getHours() + 1);
            }
        } else {
            currentDate = new Date(startDate);
            while (currentDate <= end) {
                let year = currentDate.getFullYear();
                let month = String(currentDate.getMonth() + 1).padStart(2, '0');
                let day = String(currentDate.getDate()).padStart(2, '0');
                let dateStr = `\${year}-\${month}-\${day}`;
                labels.push(dateStr);
                currentDate.setDate(currentDate.getDate() + 1);
            }
        }

        return labels;
    }

    /**
     * 데이터 차트 초기화 함수
     * @param {Object} data - 차트 데이터
     */
    function initDataChart(data) {
        const labels = getLabels(dataPeriod, data.searchMap.searchBeginDt, data.searchMap.searchEndDt);
        // 데이터 맞춤형으로 가공
        let totalData = new Array(labels.length).fill(0);
        let successData = new Array(labels.length).fill(0);
        let failData = new Array(labels.length).fill(0);

        data.resultList.forEach(item => {
            const itemDate = item.statDate;
            const idx = labels.findIndex(label => label === itemDate);
            if (idx !== -1) {
                totalData[idx] = Number(item.totalCount) || 0;
                successData[idx] = Number(item.successCount) || 0;
                failData[idx] = Number(item.failCount) || 0;
            }
        });

        // 기존 차트 파괴
        if (dataChart) {
            dataChart.destroy();
        }

        dataChart = new Chart(document.getElementById('dataChart'), {
            type: "bar",
            data: {
                labels: labels,
                datasets: [
                    {
                        type: 'line',
                        label: '전체',
                        data: totalData,
                        borderColor: '#1f3d7a',
                        pointBackgroundColor: 'white',
                        borderWidth: 1.5,
                        pointRadius: 4,
                        fill: false,
                        order: 0
                    },
                    {
                        label: '성공',
                        data: successData,
                        backgroundColor: 'rgba(54, 162, 235, 0.8)',
                        borderRadius: 50,
                        barThickness: 6,
                        borderSkipped: false
                    },
                    {
                        label: '실패',
                        data: failData,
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
                plugins: {
                    legend: {
                        position: 'top',
                        align: 'end',
                        labels: {
                            boxWidth: 15,
                            usePointStyle: true,
                            padding: 15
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
        });
    }

    /**
     * 제어 차트 초기화 함수
     * @param {Object} data - 차트 데이터
     */
    function initControlChart(data) {
        const labels = getLabels(controlPeriod, data.searchMap.searchBeginDt, data.searchMap.searchEndDt);

        // 기존 차트 파괴
        if (controlChart) {
            controlChart.destroy();
        }

        let totalData = new Array(labels.length).fill(0);
        let successData = new Array(labels.length).fill(0);
        let executingData = new Array(labels.length).fill(0);
        let failData = new Array(labels.length).fill(0);

        data.resultList.forEach(item => {
            const itemDate = item.statDate;
            const idx = labels.findIndex(label => label === itemDate);
            if (idx !== -1) {
                totalData[idx] = Number(item.totalCount) || 0;
                successData[idx] = Number(item.successCount) || 0;
                executingData[idx] = Number(item.excnCount) || 0;
                failData[idx] = Number(item.failCount) || 0;
            }
        });

        controlChart = new Chart(document.getElementById('controlChart'), {
            type: "bar",
            data: {
                labels: labels,
                datasets: [
                    {
                        type: 'line',
                        label: '전체',
                        data: totalData,
                        borderColor: '#1f3d7a',
                        pointBackgroundColor: 'white',
                        borderWidth: 1.5,
                        pointRadius: 4,
                        fill: false,
                        order: 0
                    },
                    {
                        label: '성공',
                        data: successData,
                        backgroundColor: 'rgba(54, 162, 235, 0.8)',
                        borderRadius: 50,
                        barThickness: 6,
                        borderSkipped: false
                    },
                    {
                        label: '실행',
                        data: executingData,
                        backgroundColor: 'rgba(255, 179, 71, 0.8)',
                        borderRadius: 50,
                        barThickness: 6,
                        borderSkipped: false
                    },
                    {
                        label: '실패',
                        data: failData,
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
                plugins: {
                    legend: {
                        position: 'top',
                        align: 'end',
                        labels: {
                            boxWidth: 15,
                            usePointStyle: true,
                            padding: 15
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
        });
    }

    /**
     * 데이터 가져오기 및 차트 초기화 함수
     */
    function fetchDataAndInitCharts() {
        // 데이터 차트 데이터 가져오기
        const srvcRi = serviceSelectBox.val();

        $.ajax({
            url: '/ic/dc/selectDataStatisticsAjax.do',
            method: 'POST',
            data: { searchType: dataPeriod, srvcRi: srvcRi },
            success: function(response) {
                initDataChart(response);
            },
            error: function(error) {
                console.error('데이터 차트 데이터 가져오기 실패:', error);
            }
        });

        // 제어 차트 데이터 가져오기
        $.ajax({
            url: '/ic/dc/selectControlStatisticsAjax.do',
            method: 'POST',
            data: { searchType: controlPeriod, srvcRi: srvcRi },
            success: function(response) {
                initControlChart(response);
            },
            error: function(error) {
                console.error('제어 차트 데이터 가져오기 실패:', error);
            }
        });
    }


    function fnFrmwJobList() {
        let value = serviceSelectBox.val();
        cm.ajax({

            url: "<c:url value='/ic/fm/selectFrameworDashboardList.do'/>",
            type: "POST",
            data : {
                searchSrvcId: serviceSelectBox.val()
            },
            dataType: "json"
        }, function (result) {
            let list = result.resultList;
            let tb = $("#frmwJobListTb");
            tb.find("tbody").empty();
            if (list.length > 0) {
                list.forEach(item => {
                    if (item.firmwareJobList && item.firmwareJobList.length > 0) {
                        item.firmwareJobList.forEach(job => {
                            let tr = $("<tr></tr>");
                            tr.append(`<td>\${item.frmwVer}</td>`);
                            tr.append(`<td class="tl"><span class="txt-overflow">\${item.srvcNm}</span></td>`);
                            tr.append(`<td>\${job.jobDt}</td>`);
                            tb.find("tbody").append(tr);
                        })
                    }
                })
            } else {
                let tr = $("<tr></tr>");
                tr.append("<td colspan='3'>등록된 데이터가 없습니다.</td>");
                tb.find("tbody").append(tr);
            }
        });
    }
    function fnNoticeList() {
        let value = serviceSelectBox.val();
        const eventNtcnWrap = $(".box-wrap.event-history");
        eventNtcnWrap.empty();
        let EventNtcn = '';
        cm.ajax({
            url: "<c:url value='/ic/nm/selectNoticeDashboardList.do'/>",
            data: {
                searchBbsSrvcId: serviceSelectBox.val()
            },
            dataType: "json"
        }, function (result) {
            if (result.resultList.length > 0) {
                let count = 0;
                result.resultList.forEach(item => {
                    if (count >= 2) {
                        return; // 2개 출력 후 반복 종료
                    }
                    EventNtcn += `
                <div class="box">
                    <span class="name">\${item.bbsSrvcNm == null ? '전체' : item.bbsSrvcNm}</span>
                    <p class="message">\${item.bbsTtl}</p>
                    <span class="date">\${item.regDt}</span>
                </div>
                `;
                    count++;
                });
            } else {
                EventNtcn += `
                <div class="box">
                    <span class="date"></span>
                    <p class="message align-self-center">공지사항이 존재하지 않습니다.</p>
                    <span class="date"></span>
                </div>
            `;
            }
            eventNtcnWrap.append(EventNtcn); // 반복이 끝난 후 한 번만 호출
        });
    }
    function fnSelectDeviceStatusAjax() {
        const srvcRi = serviceSelectBox.val();

        $.ajax({
            url: "<c:url value="/ic/ps/selectDeviceStatusAjax.do"/>",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify({srvcRi: srvcRi}),
            success: function (result) {
                const deviceStatus = result.result;

                $("#allDvcCount").text(deviceStatus.dvcCount);
                $("#regLast30DaysDvcCount").text(deviceStatus.regLast30Days);
                $("#activatedLast30DaysDvcCount").text(deviceStatus.activatedLast30Days);
                $("#delLast30DaysDvcCount").text(deviceStatus.delLast30Days);
                $("#expiredDvcCount").text(deviceStatus.expired);
                $("#expryWithin30DaysDvcCount").text(deviceStatus.expryWithin30Days);
                drawDvcStatusBarGraph(deviceStatus);
            }
        })
    }



    function drawDvcStatusBarGraph(jsonResult) {
        // 기기 상태
        const activated = parseInt(jsonResult.activated);
        const deactivated = parseInt(jsonResult.deactivated);
        const notUsed = parseInt(jsonResult.notUsed);
        const total = activated + deactivated + notUsed;

        let activatedPercent;
        let deactivatedPercent;
        let notUsedPercent;

        if (total === 0) {
            activatedPercent = 100 / 3;
            deactivatedPercent = 100 / 3;
            notUsedPercent = 100 / 3;
        } else {
            activatedPercent = (activated / total) * 100;
            deactivatedPercent = (deactivated / total) * 100;
            notUsedPercent = (notUsed / total) * 100;
        }

        $("#activated").text(activated);
        $("#deactivated").text(deactivated);
        $("#notUsed").text(notUsed);
        $("#dvcStatusTotal").text(total);

        $(".activatedVal").css("width", activatedPercent + "%");
        $(".deactivatedVal").css("width", deactivatedPercent + "%");
        $(".notUsedVal").css("width", notUsedPercent + "%");

        // 주기보고
        const prdRptNormal = parseInt(jsonResult.prdRptNormal);
        const prdRptAbnormal = parseInt(jsonResult.prdRptAbnormal);
        // 주기보고 미사용은 미사용 기기 개수와 같다.
        const prdRptNotUsed = notUsed;
        const prdRptTotal = prdRptNormal + prdRptAbnormal + prdRptNotUsed;

        let prdRptNormalPercent;
        let prdRptAbnormalPercent;
        let prdRptNotUsedPercent;

        if (prdRptTotal === 0) {
            prdRptNormalPercent = 100 / 3;
            prdRptAbnormalPercent = 100 / 3;
            prdRptNotUsedPercent = 100 / 3;
        } else {
            prdRptNormalPercent = (prdRptNormal / prdRptTotal) * 100;
            prdRptAbnormalPercent = (prdRptAbnormal / prdRptTotal) * 100;
            prdRptNotUsedPercent = (prdRptNotUsed / prdRptTotal) * 100;
        }

        $("#prdRptNormal").text(prdRptNormal);
        $("#prdRptAbnormal").text(prdRptAbnormal);
        $("#prdRptNotUsed").text(prdRptNotUsed);
        $("#dvcPrdRptTotal").text(prdRptTotal);

        $(".prdRptNormalVal").css("width", prdRptNormalPercent + "%");
        $(".prdRptAbnormalVal").css("width", prdRptAbnormalPercent + "%");
        $(".prdRptNotUsedVal").css("width", prdRptNotUsedPercent + "%");
    }

    function fnSelectRecentEventNtcn() {
        const srvcRi = serviceSelectBox.val();
        let srvcId;

        if (srvcRi !== null && srvcRi !== '') {
            srvcId = srvcRi.substring(srvcRi.lastIndexOf("/") + 1);
        }

        const eventNtcnWrap = $(".event-ntcn-wrap");
        eventNtcnWrap.empty();

        let recentEventNtcn = ``;
        $.ajax({
            url: "<c:url value="/ic/eh/selectAlarmEventListAjax.do"/>",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify({
                srvcId: srvcId,
                searchKeyword: "ALARM_SYS_NTCN"
            }),
            success: function (result) {
                const eventNtcnList = result.resultList;

                if (eventNtcnList.length === 0) {
                    recentEventNtcn += `
                    <div class="box">
                        <span class="date"></span>
                        <p class="message align-self-center">이벤트 발생 이력이 존재하지 않습니다.</p>
                        <span class="date"></span>
                    </div>
                    `;

                    eventNtcnWrap.append(recentEventNtcn);
                    return;
                }

                for (let i = 0; i < eventNtcnList.length; i++) {
                    const ntcn = eventNtcnList[i];
                    const sj = ntcn.ntcnCn.substring(0, ntcn.ntcnCn.indexOf(")") + 1);
                    const cn = ntcn.ntcnTtl;
                    const regDt = ntcn.regDt.substring(0, 10);

                    recentEventNtcn += `
                    <div class="box">
                        <span class="name">\${sj}</span>
                        <p class="message with-icon mark1">\${cn}</p>
                        <span class="date">\${regDt}</span>
                    </div>
                    `;

                    if (i === 1) {
                        break;
                    }
                }

                eventNtcnWrap.append(recentEventNtcn);
            },
            error: function (result) {

            }
        })
    }

    // 알람(이벤트) 관리 페이지로 이동한다.
    function fnMoveAlarmEventHistory() {
        const srvcRi = serviceSelectBox.val();

        // 특정 서비스에 대해 조회한 대시보드의 경우 srvcRi를 세션에 저장하여 이동한다.
        sessionStorage.setItem("srvcRi", srvcRi);

        location.href = "<c:url value="/ss/em/selectAlarmEventListView.do"/>";
    }

    /**
     * 서비스 리스트 조회
     */
    function fnSelectServiceListAjax() {
        $.ajax({
            url: "<c:url value="/ic/sl/selectServiceListAjax.do"/>",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify({
                srvcRi: serviceSelectBox.val()
            }),
            success: function (result) {

                let serviceList = $("#serviceList");
                serviceList.empty();

                result.resultList.forEach((item, index) => {
                    let tr = $("<tr></tr>");
                    tr.append(`<td>\${index + 1}</td>`);
                    tr.append(`<td>
                                    <div class="service-name">
                                        <i class="index bar\${index + 1}"></i>
                                        \${item.srvcNm}
                                    </div>
                                </td>`);
                    tr.append(`<td>\${item.dataUse} MB</td>`);
                    tr.append(`<td>\${item.dvcCnt}</td>`);
                    tr.append(`<td>\${item.dataCollectTotCnt}</td>`);
                    tr.append(`<td>\${item.controlTotCnt}</td>`);
                    serviceList.append(tr);
                });

                fnDrawHalfCircleGraph(result);
            },
            error: function (result) {
                console.log(result);
            }
        });
    }

    /**
     * 용량 단위를 MB로 변환
     * @param {number} size 용량 크기
     * @param {string} unit 용량 단위 (MB, GB, TB)
     * @return {number} MB 단위로 변환된 용량
     */
    function convertToMB(size, unit) {
        switch (unit) {
            case "TB":
                return size * 1024 * 1024 * 1024;
            case "GB":
                return size * 1024;
            case "MB":
                return size;
            default:
                return 0;
        }
    }

    /**
     * 반원 그래프 그리기
     * @param {Object} result 서비스 리스트 데이터
     */
    function fnDrawHalfCircleGraph(result) {
        let halfCircleGraphEl = $("#halfCircleGraph");

        let currentUsageArr = result.resultList.map(item => Number(item.dataUse));
        let currentUsage = currentUsageArr.reduce((acc, curr) => acc + curr, 0);
        let totalUsage = convertToMB(result.datasourceMaxSize, result.datasourceMaxSizeUnit);
        currentUsageArr.push(totalUsage - currentUsage);

        const centerTextPlugin = {
            id: 'centerText',
            afterDraw: function(chart) {
                let width = chart.width,
                    height = chart.height,
                    ctx = chart.ctx;

                ctx.restore();
                let fontSize = (height / 114).toFixed(2);
                ctx.font = fontSize + "em sans-serif";
                ctx.textBaseline = "middle";

                let text = currentUsage + " MB",
                    textX = Math.round((width - ctx.measureText(text).width) / 2),
                    textY = height / 2 + 30;

                ctx.fillStyle = "#ffffff";
                ctx.fillText(text, textX, textY);

                let totalUsageText = "전체 " + totalUsage + " MB";
                let percentX = Math.round((width - ctx.measureText(totalUsageText).width) / 2);
                let percentY = textY + 30;

                ctx.fillText(totalUsageText, percentX, percentY);

                ctx.save();
            }
        };

        let data = {
            datasets: [{
                data: currentUsageArr,
                backgroundColor: [
                    '#c1e39c', // bar1 색상
                    '#ffffff'  // 남은 용량 색상 (흰색)
                ],
                borderWidth: 0,
            }],
            labels: (result.resultList.map(item => item.srvcNm).concat("남은 용량")),
        };

        let halfCircleGraph = new Chart(halfCircleGraphEl, {
            type: "doughnut",
            data: data,
            options: {
                responsive: true,
                maintainAspectRatio: false,
                cutout: '60%',
                rotation: -90,
                circumference: 180,
                plugins: {
                    legend: {display: false},
                }
            },
            plugins: [centerTextPlugin]
        });

        // 색상 업데이트 함수
        function updateChartColors(chart) {
            const colors = ['#c1e39c', '#fdee7f', '#dc8983', '#5465b9', '#78cde9', '#7c768d', '#bfd1c6'];
            const dataLength = chart.data.datasets[0].data.length;
            
            chart.data.datasets[0].backgroundColor = colors.slice(0, dataLength - 1).concat('#ffffff');
            chart.update();
        }

        // 초기 색상 설정
        updateChartColors(halfCircleGraph);
    }
</script>