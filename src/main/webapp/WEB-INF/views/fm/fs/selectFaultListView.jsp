<%--
파일명    : selectFaultListView.jsp
프로그램명 : 장애 관리 목록 조회
설 명     : 장애 목록을 조회하는 화면
작성자    : 송백호
작성일    : 2025.04.15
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
    <form class="search-form" id="frm" name="frm" method="post">
        <input type="hidden" name="dsbltyId"/>
        <input type="hidden" name="srvcId" />
        <input type="hidden" name="pageIndex" value="<c:out value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}"/>"/>
        <input type="hidden" name="pageUnit" value="<c:out value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>"/>
        <div class="search-form-rows flex">
            <div class="row flex w20 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">장애구분</label>
                </div>
                <div class="flex jc-start">
                    <select class="put-basic put-select size-100" name="dsbltySe" id="selDsbltySe">
                        <option value="">전체</option>
                    <c:forEach items="${dsbltySeList}" var="dsbltySe">
                        <option value="<c:out value="${dsbltySe.comCd}"/>"<c:out value='${dsbltySe.comCd eq searchVO.dsbltySe ? " selected" : ""}'/>><c:out value="${dsbltySe.comCdNm}"/></option>
                    </c:forEach>
                    </select>
                </div>
            </div>

            <div class="row flex w20 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">장애코드</label>
                </div>
                <div class="flex jc-start">
                    <select class="put-basic put-select size-100" name="dsbltyCd" id="selDsbltyCd">
                        <option value="">전체</option>
                        <c:forEach items="${dsbltyCdList}" var="dsbltyCd">
                            <option value="<c:out value="${dsbltyCd.comCd}"/>"<c:out value='${dsbltyCd.comCd eq searchVO.dsbltyCd ? " selected" : ""}'/>><c:out value="${dsbltyCd.comCdNm}"/></option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <div class="row w60 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">조회기간</label>
                </div>
                <div class="flex jc-start date-wrap gap5">
                    <input type="date" name="searchBeginRegDt" id="searchBeginRegDt" class="put-basic size-130 put-date" value="<c:out value="${!empty searchVO.searchBeginRegDt ? searchVO.searchBeginRegDt : ''}"/>"/>
                    <span class="put-between">~</span>
                    <input type="date" name="searchEndRegDt" id="searchEndRegDt" class="put-basic size-130 put-date" value="<c:out value="${!empty searchVO.searchEndRegDt ? searchVO.searchEndRegDt : ''}"/>"/>
                    <button type="button" class="btn btn-date" onclick="selectDate('today');">오늘</button>
                    <button type="button" class="btn btn-date" onclick="selectDate('week');">1주일</button>
                    <button type="button" class="btn btn-date" onclick="selectDate('month');">1개월</button>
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
                        <select class="put-basic put-select size-220" name="searchSrvcId" id="selSrvcId">
                            <option value="">서비스 전체</option>
                            <c:forEach items="${serviceList}" var="service">
                                <option value="<c:out value="${service.srvcId}"/>"<c:out value='${service.srvcId eq searchVO.searchSrvcId ? " selected" : ""}'/>><c:out value="${service.srvcNm}"/></option>
                            </c:forEach>
                        </select>
                        <input type="text" class="put-basic put-txt" name="searchKeyword" id="searchKeyword" placeholder="기기 이름을 입력해주세요." value="<c:out value="${searchVO.searchKeyword}"/>"/>
                    </div>
                    <div class="btn-wrap search-btn-wrap gap5 mr90">
                        <button type="button" class="btn btn-basic gray" onclick="fnSearchInit();">초기화</button>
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
                <%--<button type="button" class="btn btn-line-icon delete">삭제</button>--%>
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
                        <span class="legend normal">정상</span>
                        <span class="legend abnormal">비정상</span>
                        <span class="legend not">결측</span>
                    </div>
                </div>
            </div>
        </div>
        <!-- /result-top -->

        <div class="grid-wrap">
            <table class="grid-list-a" id="grid"></table>
            <%--<table class="grid-list-a">
                <colgroup>
                    <col/>
                    <col/>
                    <col/>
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
                    <th>
                        <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-all" class="put-check"/>
                            <label for="chk-all" class="check-label"></label>
                          </span>
                        </div>
                    </th>
                    <th>번호</th>
                    <th>
                        <div class="sort-wrap">
                            <span>서비스명</span>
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
                            <span>기기ID</span>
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
                            <span>최종 데이터 수집일시</span>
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
                            <span>장애구분</span>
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
                            <span>장애코드</span>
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
                            <span>장애내용</span>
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
                            <span>대응구분</span>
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
                            <span>알람(이벤트) 발송 일시</span>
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
                <tr class="small-pad">
                    <td>
                        <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-1" class="put-check"/>
                            <label for="chk-1" class="check-label"></label>
                          </span>
                        </div>
                    </td>
                    <td>5</td>
                    <td><span class="txt-overflow">김천시청 센서시설</span></td>
                    <td>DOP-PSLM23</td>
                    <td>2023-11-04 01:53:48</td>
                    <td>
                        <div class="flex">
                            <span class="legend normal icon-only">정상</span>
                        </div>
                    </td>
                    <td>
                        4103
                        <br/>
                        (ACCESS_DENIED)
                    </td>
                    <td class="tl">
                        NotiURL : http://106.02.58:10002/api/notification
                        <br/>
                        Error : null
                    </td>
                    <td>
                        <div class="flex">
                            <span class="legend normal">정상</span>
                        </div>
                    </td>
                    <td>2023-11-04</td>
                </tr>
                <tr class="small-pad">
                    <td>
                        <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-2" class="put-check"/>
                            <label for="chk-2" class="check-label"></label>
                          </span>
                        </div>
                    </td>
                    <td>4</td>
                    <td><span class="txt-overflow">김천시청 센서시설</span></td>
                    <td>DOP-PSLM23</td>
                    <td>2023-11-04 01:53:48</td>
                    <td>
                        <div class="flex">
                            <span class="legend abnormal icon-only">비정상</span>
                        </div>
                    </td>
                    <td>
                        4103
                        <br/>
                        (ACCESS_DENIED)
                    </td>
                    <td class="tl">
                        NotiURL : http://106.02.58:10002/api/notification
                        <br/>
                        Error : null
                    </td>
                    <td>
                        <div class="flex">
                            <span class="legend not">조치중</span>
                        </div>
                    </td>
                    <td>-</td>
                </tr>
                <tr class="small-pad">
                    <td>
                        <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-3" class="put-check"/>
                            <label for="chk-3" class="check-label"></label>
                          </span>
                        </div>
                    </td>
                    <td>3</td>
                    <td><span class="txt-overflow">김천시청 센서시설</span></td>
                    <td>DOP-PSLM23</td>
                    <td>2023-11-04 01:53:48</td>
                    <td>
                        <div class="flex">
                            <span class="legend not icon-only">결측</span>
                        </div>
                    </td>
                    <td>
                        4103
                        <br/>
                        (ACCESS_DENIED)
                    </td>
                    <td class="tl">
                        NotiURL : http://106.02.58:10002/api/notification
                        <br/>
                        Error : null
                    </td>
                    <td>
                        <div class="flex">
                            <span class="legend not">조치중</span>
                        </div>
                    </td>
                    <td>-</td>
                </tr>
                <tr class="small-pad">
                    <td>
                        <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-4" class="put-check"/>
                            <label for="chk-4" class="check-label"></label>
                          </span>
                        </div>
                    </td>
                    <td>2</td>
                    <td><span class="txt-overflow">김천시청 센서시설</span></td>
                    <td>DOP-PSLM23</td>
                    <td>2023-11-04 01:53:48</td>
                    <td>
                        <div class="flex">
                            <span class="legend normal icon-only">정상</span>
                        </div>
                    </td>
                    <td>
                        4103
                        <br/>
                        (ACCESS_DENIED)
                    </td>
                    <td class="tl">
                        NotiURL : http://106.02.58:10002/api/notification
                        <br/>
                        Error : null
                    </td>
                    <td>
                        <div class="flex">
                            <span class="legend normal">정상</span>
                        </div>
                    </td>
                    <td>2023-11-04</td>
                </tr>
                <tr class="small-pad">
                    <td>
                        <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-5" class="put-check"/>
                            <label for="chk-5" class="check-label"></label>
                          </span>
                        </div>
                    </td>
                    <td>1</td>
                    <td><span class="txt-overflow">김천시청 센서시설</span></td>
                    <td>DOP-PSLM23</td>
                    <td>2023-11-04 01:53:48</td>
                    <td>
                        <div class="flex">
                            <span class="legend abnormal icon-only">비정상</span>
                        </div>
                    </td>
                    <td>
                        4103
                        <br/>
                        (ACCESS_DENIED)
                    </td>
                    <td class="tl">
                        NotiURL : http://106.02.58:10002/api/notification
                        <br/>
                        Error : null
                    </td>
                    <td>
                        <div class="flex">
                            <span class="legend normal">정상</span>
                        </div>
                    </td>
                    <td>2023-11-04</td>
                </tr>
                </tbody>
            </table>--%>
        </div>
        <!-- /grid-wrap -->

        <!-- pagination START -->
        <div class="pagination"></div>
        <%--<div class="pagination">
            <a href="#none" class="first">처음 페이지로 이동</a>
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
            <a href="#none" class="last">마지막 페이지로 이동</a>
        </div>--%>
        <!-- /pagination END -->
    </div>
    <!-- /result-wrap -->
</div>
<!-- .cont-wrap -->

<script type="text/javascript">
    sessionStorage.setItem("contextpath", "${pageContext.request.contextPath}");
    var dataTable;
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
        // 검색조건 datepicker 설정
        // cm.datepickerFromTo(document.frm.searchBeginRegDt, document.frm.searchEndRegDt);

        //데이터 테이블 설정
        dataTable = new DataTable('#grid', {
            searching:false,
            lengthChange:false,
            dom: 'lifrtp',
            paging: false,
            ordering:true,
            language: {
                info: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`
            },
            columns: [
                {data:'rnum', title:'번호'},
                {data:'srvcNm', title:'서비스명'},
                {data:'eqpmntId', title:'기기ID'},
                {data:'lastDataClctDt', title: '최종데이터 수집일시'},
                {
                    data:'dsbltySe',
                    title: '장애구분',
                    render: function(data, type, row) {
                        if (data == 'NORMAL') {
                            return `<div class="flex">
                                        <span class="legend normal icon-only">정상</span>
                                    </div>`;
                        } else if (data == 'ABNORMAL') {
                            return `<div class="flex">
                                        <span class="legend abnormal icon-only">비정상</span>
                                    </div>`;
                        } else {
                            return `<div class="flex">
                                        <span class="legend not icon-only">결측</span>
                                    </div>`;
                        }
                    }
                },
                {data:'dsbltyCd', title:'장애코드'},
                {data:'dsbltyCn', title:'장애내용'},
                {
                    data:'crspSttsSe',
                    title: '대응구분',
                    // TODO: 수정 필요
                    render: function(data, type, row) {
                        if (data == 'NORMAL') {
                            return `<div class="flex">
                                        <span class="legend normal icon-only">정상</span>
                                    </div>`;
                        } else if (data == 'ABNORMAL') {
                            return `<div class="flex">
                                        <span class="legend not icon-only">조치중</span>
                                    </div>`;
                        } else {
                            return `<div class="flex">
                                        <span class="legend abnormal icon-only">미조치</span>
                                    </div>`;
                        }
                    }
                },
                {data:'dsbltyDt', title:'장애발생일시'},
            ],
            columnDefs: [
                {targets:0, className:'dt-head-center dt-body-center'},
                {targets:1, className:'dt-head-center dt-body-center'},
                {targets:2, className:'dt-head-center dt-body-center'},
                {targets:3, className:'dt-head-center dt-body-center'},
                {targets:4, className:'dt-head-center dt-body-center'},
                {targets:5, className:'dt-head-center dt-body-center'},
                {targets:6, className:'dt-head-center dt-body-center'},
                {targets:7, className:'dt-head-center dt-body-center'},
                {targets:8, className:'dt-head-center dt-body-center'},
            ],
        });

        //데이터 테이블 Row 클릭 이벤트
        dataTable.on('click', 'tbody tr', (e) => {
            if (!(e.target.tagName == 'LABEL' || (e.target.tagName == 'INPUT' && e.target.type == 'checkbox'))) {
                var data = dataTable.row(e.currentTarget).data();
                fnDetail(data.dsbltyId, data.srvcId);
            }
        });

        fnSelectList();	// selectList call
    }

    // 장애 목록 조회
    function fnSelectList(){
        // 페이지 내 row 개수 세팅
        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());

        cm.ajax(
            {
                url : "<c:url value='/fm/fs/selectFaultListAjax.do'/>",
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
                /*$("#grid_info").html('<article class="board-info"><p><span class="total">총 게시물: '+ resultCnt +'건</span><span class="page">페이지: '+ currentPageNo + '/' + totalPageCount + '</span></p></article>');*/

            }
        );
    }

    // 페이징 함수
    function fnPaging(pageNo) {
        document.frm.pageIndex.value = pageNo;

        fnSelectList();
    }

    // 장애 검색
    function fnSearch() {
        document.frm.pageIndex.value = 1;

        fnSelectList();
    }

    // 장애 검색 초기화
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

    // 장애 상세 화면 이동
    function fnDetail(dsbltyId, srvcId){
        console.log('fnDetail 진입\n id : ', dsbltyId);
        document.frm.dsbltyId.value = dsbltyId;
        document.frm.srvcId.value = srvcId;
        document.frm.action = "<c:url value='/fm/fs/selectFaultView.do'/>";
        document.frm.submit();
    }

    // 검색 내 날짜 세팅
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

    // 기기 목록 엑셀 다운로드
    function fnExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: '/fm/fs/downloadFaultListExcelAjax.do',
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
                downloadLink.download = `장애목록_\${currentDate}.xlsx`;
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
