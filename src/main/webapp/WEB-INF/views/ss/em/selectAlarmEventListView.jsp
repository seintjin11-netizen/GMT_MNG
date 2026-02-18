<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<div class="cont-wrap">
    <form class="search-form" id="frm" name="frm" method="post">
        <input type="hidden" name="srvcNtcnId" />
        <input type="hidden" name="srvcId" />
        <input type="hidden" name="pageIndex" value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}">
        <input type="hidden" name="pageUnit" value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>
        <div class="search-form-rows flex">
<%--            <div class="row flex w20 align-items-center">--%>
<%--                <div class="flex jc-start put-label">--%>
<%--                    &lt;%&ndash; TODO: 분류 추가 &ndash;%&gt;--%>
<%--                    <label class="flex" for="">분류</label>--%>
<%--                </div>--%>
<%--                <div class="flex jc-start">--%>
<%--                    <select class="put-basic put-select size-100" id="">--%>
<%--                        <option>전체</option>--%>
<%--                        <option>-</option>--%>
<%--                        <option>-</option>--%>
<%--                    </select>--%>
<%--                </div>--%>
<%--            </div>--%>

            <div class="row align-items-center">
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
                    <label class="flex" for="">검색</label>
                </div>
                <div class="flex jc-start gap15">
                    <div class="flex gap5">
                        <select class="put-basic put-select size-220" id="selectedService" onchange="fnChangeService();">
                        </select>
                        <input type="text" class="put-basic put-txt" id="alarmEventSearch" name="ntcnNm" placeholder="알람(이벤트) 이름을 입력해주세요."/>
                    </div>
                    <div class="btn-wrap search-btn-wrap gap5 mr90">
                        <button type="button" class="btn btn-basic gray" onclick="fnSearchInit();">초기화</button>
<%--                        <button type="submit" class="btn btn-basic blue btn-search" onclick="fnSearch();">검색</button>--%>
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
                <button type="button" class="btn btn-line with-icon download" onclick="fnExcelDownload()">다운로드</button>
            </div>

            <div class="table-info">
                <div class="flex info-wrap">
                    <h5 class="tit">보기</h5>
                    <select class="put-basic put-select min-w110" id="pageUnit">
                        <option value="10">10개씩</option>
                        <option value="25">25개씩</option>
                        <option value="50">50개씩</option>
                    </select>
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
            <button type="button" class="btn btn-page navy mw120" onclick="location.href='<c:url value="/ss/em/processAlarmEventView.do"/>'">알람 등록</button>
        </div>
    </div>
    <!-- /result-wrap -->

    <div class="calendar-wrap">
        <div class="calendar" id="calendar">
        </div>
        <!-- /calendar -->

        <div class="alarm-history">
            <div class="tit-wrap">
                <h3 class="title-lv3">알람(이벤트) 발생 이력</h3>
            </div>

            <div class="history-list" id="alarmHistoryList">
            </div>
        </div>
        <!-- /alarm-history -->
    </div>
    <!-- /calendar-wrap -->
</div>

<script type="text/javascript">
    let dataTable;
    const date = new Date();
    const today = convertDateFormat(date);

    let calendarEl = document.getElementById('calendar');
    let calendar;

    let eventList = [];

    let alarmEventList;

    const serviceSelectBox = $("#selectedService");

    $(document).ready(function(){
        fnInit();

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

            const srvcRi = sessionStorage.getItem("srvcRi");
            if (srvcRi !== '' && srvcRi !== null) {
                serviceSelectBox.val(srvcRi);
                sessionStorage.removeItem("srvcRi");
            }
        });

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
    })

    // dataTable 초기 세팅
    function fnInit(){
        // 검색조건 datepicker 설정
        // cm.datepickerFromTo(document.frm.searchBeginRegDt, document.frm.searchEndRegDt);

        //데이터 테이블 설정
        dataTable = new DataTable('#grid', {
            searching: true,
            lengthChange:false,
            dom: 'lrtp',
            paging: true,
            order: [1, 'desc'],
            ordering:true,
            pageLength: 10,
            language: {
                info: '',
                infoEmpty: '',
                infoFiltered: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`,
                zeroRecords: '검색된 알람(이벤트)이 존재하지 않습니다.'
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
                                        <input type="checkbox" name="" id="\${row.srvcNtcnId}" onclick="fnSelectValid();" class="put-check"/>
                                        <label for="\${row.srvcNtcnId}" class="check-label"></label>
                                    </span>
                                </div>`;
                    },
                },
                {data:'rnum', title:'번호'},
                {data:'srvcNm', title: '서비스'},
                {data:'ntcnNm', title: '알람(이벤트)'},
                {
                    data:'alarmEventDowVOList',
                    title: '요일',
                    render: function (data) {
                        return data.map(day => day.comCdNm.substring(0, 1))
                            .join(', ');
                    }
                },
                {
                    data:'prdLmtYn',
                    title:'기간',
                    render: function (data, type, row) {
                        if (data === 'N') {
                            return '반복';
                        }

                        return `\${row.bgngYmd} ~ \${row.endYmd}`;
                    }
                },
                {data:'regId', title:'등록자'},
                {data:'regDt', title:'등록일시'},
                {data:'mdfcnDt', title:'수정일시'}
            ],
            columnDefs: [
                {targets:0, width: '3%', className:'dt-head-center dt-body-center no-sort', orderable: false},
                {targets:1, width: '5%', className:'dt-head-center dt-body-center'},
                {targets:2, className:'dt-head-center dt-body-center'},
                {targets:3, className:'dt-head-center dt-body-center'},
                {targets:4, className:'dt-head-center dt-body-center'},
                {targets:5, width: '20%', className:'dt-head-center dt-body-center'},
                {targets:6, className:'dt-head-center dt-body-center'},
                {targets:7, className:'dt-head-center dt-body-center'},
                {targets:8, className:'dt-head-center dt-body-center'}
            ]
        });

        // 페이지 유닛을 선택하여 검색한다.
        $("#pageUnit").on('change', function () {
            const length = parseInt($(this).val(), 10);
            dataTable.page.len(length).draw();
        })

        // 알람(이벤트) 이름으로 검색한다.
        $("#alarmEventSearch").on('keyup', function () {
            const keyword = this.value;
            dataTable.columns(3).search(keyword).draw();

            const filteredEvents = keyword
                ? eventList.filter(event => event.title.toLowerCase().includes(keyword.toLowerCase()))
                : eventList;
            calendar.removeAllEvents();
            calendar.addEventSource(filteredEvents);
            calendar.refetchEvents();
        });

        // 조회기간으로 검색한다.
        $("#searchEndRegDt, #searchBeginRegDt").on('change', function () {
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

            fnSearch();
        });

        //데이터 테이블 Row 클릭 이벤트
        dataTable.on('click', 'tbody tr', (e) => {
            if (!(e.target.tagName == 'LABEL' || (e.target.tagName == 'INPUT' && e.target.type == 'checkbox'))) {
                var data = dataTable.row(e.currentTarget).data();

                if (data.srvcNtcnId) {
                    fnDetail(data.srvcNtcnId);
                }
            }
        });

        fnSelectList();	// selectList call
        selectTop5AlarmEventHistoryList();
    }

    // 서비스를 선택한다.
    function fnChangeService() {
        let keyword = serviceSelectBox.find("option:selected").text();
        if (serviceSelectBox.val() === '') {
            keyword = '';
        }
        dataTable.columns(2).search(keyword).draw();

        const srvcRi = $("#selectedService").val();

        let srvcId = '';
        if (srvcRi !== null && srvcRi !== '') {
            srvcId = srvcRi.substring(srvcRi.lastIndexOf("/") + 1);
        }
        if (srvcId !== '') {
            calendar.removeAllEvents();
            calendar.addEventSource(eventList.filter(event => srvcId === event.extendedProps.srvcId));
            calendar.refetchEvents();
        }

        $("input[name='srvcId']").val(srvcId);
        selectTop5AlarmEventHistoryList();
    }

    function fnSelectList() {
        sessionStorage.setItem('targetDomain', '');	// 초기화
        <%--<security:authorize access="hasAnyRole('ROLE_ADMIN','ROLE_DOFCE')">
        sessionStorage.setItem('targetDomain', domain);	// 상세 페이지 이동용 타겟 도메인 저장
        </security:authorize>--%>
        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());
        dataTable.page.len($('#pageUnit option:selected').val()).draw();

        document.querySelector('input[id="selectAll"]').checked = false;

        cm.ajax({
            url: "<c:url value="/ss/em/selectAlarmEventListAjax.do"/>",
            data: $(document.frm).serialize(),
        }, function (result) {
            alarmEventList = result.resultList;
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

            // 하단의 일정에 이벤트를 표시한다.
            eventList = [];
            alarmEventList.forEach(function (ev) {
                const dayList = getDateByAlarmEvent(ev);
                const bgColor = generateRandomColor();

                dayList.forEach(function (day) {
                    const data = {
                        title: ev.ntcnNm,
                        start: day,
                        backgroundColor: bgColor,
                        borderColor: 'transparent',
                        textColor: 'black',
                        extendedProps: {
                            fullTitle: ev.ntcnNm,
                            srvcId: ev.srvcId
                        }
                    };

                    eventList.push(data);
                })
            });

            calendar = new FullCalendar.Calendar(calendarEl, {
                timeZone: 'local',
                initialView: 'dayGridMonth',
                events: eventList,
                eventDidMount: function (info) {
                    const fullTitle = info.event.extendedProps.fullTitle;
                    info.el.setAttribute('title', fullTitle);
                }
            });

            calendar.render();
            calendar.updateSize();

            fnChangeService();
        })
    }

    // 알람(이벤트)에서 설정한 요일, 기간에 따라 날짜를 계산한다.
    function getDateByAlarmEvent(alarmEvent) {
        const result = [];

        const weekdayMap = {
            'SUN': 0, 'MON': 1, 'TUE': 2, 'WED': 3, 'THU': 4, 'FRI': 5, 'SAT': 6
        };

        const weekdays = alarmEvent.alarmEventDowVOList.sort((a, b) => a.sortSn - b.sortSn)
            .map(day => day.dowCd)

        const targetWeekDays = weekdays.map(w => {
            return weekdayMap[w];
        });

        let bgngYmd = new Date(alarmEvent.regDt);
        bgngYmd.setHours(0, 0, 0, 0);
        let endDate = new Date(alarmEvent.regDt.substring(0, 4), 11, 31);
        endDate.setHours(0, 0, 0, 0);
        if (alarmEvent.prdLmtYn === 'Y') {
            bgngYmd = new Date(alarmEvent.bgngYmd);
            endDate = new Date(alarmEvent.endYmd);
        }

        for (let i = new Date(bgngYmd); i <= endDate; i.setDate(i.getDate() + 1)) {
            if (targetWeekDays.includes(i.getDay())) {
                const date = i.toLocaleDateString('ko-KR', {
                    year: 'numeric',
                    month: '2-digit',
                    day: '2-digit'
                }).replace(/\. /g, '-').replace('.', '');
                result.push(date);
            }
        }

        return result;
    }

    // 랜덤 색상을 생성한다.
    function generateRandomColor() {
        const r = Math.floor((Math.random() * 127) + 127);
        const g = Math.floor((Math.random() * 127) + 127);
        const b = Math.floor((Math.random() * 127) + 127);

        return `rgba(\${r}, \${g}, \${b}, 0.8)`;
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

    function fnDetail(id){
        document.frm.srvcNtcnId.value = id;
        document.frm.action = "<c:url value='/ss/em/selectAlarmEventView.do'/>";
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

    // 알람(이벤트) 목록을 삭제한다.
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
                let obj = {
                    'srvcNtcnId': inputEl.id
                };
                deleteArr.push(obj);
            });

            $.ajax({
                url: "<c:url value='/ss/em/deleteAlarmEventListAjax.do'/>",
                method: "POST",
                data: JSON.stringify(deleteArr),
                contentType: "application/json; charset=utf-8",
                success: function (result) {
                    alert(result.message);
                    fnSelectList();
                }, error: function (result) {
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
        } else if (param === "week") {
            let week = new Date();
            week.setDate(date.getDate() - 7);
            week = convertDateFormat(week);

            $("#searchBeginRegDt").val(week);
            $("#searchEndRegDt").val(today);
        } else {
            let month = new Date();
            month.setMonth(date.getMonth() - 1);
            month = convertDateFormat(month);

            $("#searchBeginRegDt").val(month);
            $("#searchEndRegDt").val(today);
        }

        fnSearch();
    }

    function selectTop5AlarmEventHistoryList() {
        // 알람 이력을 불러온다.
        cm.ajax({
            url: "<c:url value="/ss/em/selectTop5AlarmEventHistoryListAjax.do"/>",
            data: $(document.frm).serialize(),
        }, function (result) {
            alarmEventHistoryList = result.resultList;
            $('#alarmHistoryList').empty();

            let alarmHistoryListDiv = ``;
            if (alarmEventHistoryList.length === 0) {
                alarmHistoryListDiv += `
                <div class="history">
                    <p>알람(이벤트) 발생 이력이 존재하지 않습니다.</p>
                </div>
                `
                $('#alarmHistoryList').append(alarmHistoryListDiv);
                return;
            }

            alarmEventHistoryList.forEach(history => {
                const mth = history.sndngMthd;
                let icon = '';

                if (mth === 'ALARM_URL') {
                    icon = 'date url-link';
                } else if (mth === 'ALARM_EMAIL') {
                    icon = 'date mail';
                } else if (mth === 'ALARM_SMS') {
                    icon = 'date message-circle';
                } else {
                    icon = 'date notice';
                }

                let regDate = history.regDt.substring(0, 10);
                let regDt;

                if (today === regDate) {
                    regDt = "  " + history.regDt.substring(11, 16) + "   ";
                } else {
                    regDt = regDate.replaceAll('-', '.');
                }

                alarmHistoryListDiv += `
                <div class="history">
                    <div class="\${icon}">
                        <span>\${regDt}</span>
                    </div>
                    <button type="button" class="link-more" onclick="fnDetail('\${history.srvcNtcnId}')">
                        <p>\${history.ntcnTtl}</p>
                    </button>
                </div>
                `;
            })

            $('#alarmHistoryList').append(alarmHistoryListDiv);
        });
    }

    function fnExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: "<c:url value="/ss/em/downloadAlarmEventExcelAjax.do"/>",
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
                downloadLink.download = `알람(이벤트)_목록\${currentDate}.xlsx`;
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
