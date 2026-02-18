<%--
    파일명    : selectDataCollectionListView.jsp
    프로그램명 : 데이터 관리 목록 조회
    설 명     : 데이터 목록을 조회하는 화면
    작성자    : 송백호
    작성일    : 2025.03.25
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<div class="cont-wrap">
    <form class="search-form" id="frm" name="frm" method="post">
        <input type="hidden" name="pageIndex" value="<c:out value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}"/>"/>
        <input type="hidden" name="pageUnit" value="<c:out value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>"/>
        <input type="hidden" name="ri"/>
        <div class="search-form-rows flex">
            <div class="row flex w20 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">기기상태</label>
                </div>
                <div class="flex jc-start">
                    <select class="put-basic put-select size-100" name="searchStts" id="selSearchStts">
                        <option value="">전체</option>
                        <option value="normal"<c:out value='${searchVO.searchStts eq "normal" ? " selected" : ""}'/>>정상</option>
                        <option value="abnormal"<c:out value='${searchVO.searchStts eq "abnormal" ? " selected" : ""}'/>>비정상</option>
                        <option value="not"<c:out value='${searchVO.searchStts eq "not" ? " selected" : ""}'/>>미수신</option>
                    </select>
                </div>
            </div>

<%--            <div class="row flex w20 align-items-center">--%>
<%--                <div class="flex jc-start put-label">--%>
<%--                    <label class="flex" for="">장애구분</label>--%>
<%--                </div>--%>
<%--                <div class="flex jc-start">--%>
<%--                    <select class="put-basic put-select size-100" id="">--%>
<%--                        <option>전체</option>--%>
<%--                        <option>-</option>--%>
<%--                        <option>-</option>--%>
<%--                    </select>--%>
<%--                </div>--%>
<%--            </div>--%>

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
                        <select class="put-basic put-select size-220" name="srvcRi" id="selSrvcRi">
                            <option value="">서비스 전체</option>
                            <c:forEach items="${serviceList}" var="item">
                                <option value="<c:out value="${item.ri}"/>"<c:out value="${!empty searchVO.srvcRi and searchVO.srvcRi eq item.ri ? ' selected' : ''}"/>><c:out value="${item.srvcNm}"/></option>
                            </c:forEach>
                        </select>
                        <input type="text" class="put-basic put-txt" name="searchKeyword" id="searchKeyword" placeholder="기기 이름을 입력해주세요."/>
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
                        <span class="legend not">미수신</span>
                    </div>
                </div>
            </div>
        </div>
        <!-- /result-top -->

        <div class="grid-wrap">
            <table class="grid-list-a" id="grid">
                <%--<colgroup>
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
                            <span>기기그룹</span>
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
                            <span>기기</span>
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
                            <span>상태</span>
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
                            <span>주기보고</span>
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
                            <span>프로토콜</span>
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
                            <span>IP</span>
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
                            <span>최종 수집일시</span>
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
                            <span>등록일시</span>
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
                            <span>AE ID</span>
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
                            <span>사용만료일</span>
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
                            <input type="checkbox" name="" id="chk-1" class="put-check"/>
                            <label for="chk-1" class="check-label"></label>
                          </span>
                        </div>
                    </td>
                    <td><span class="txt-overflow">김천시청 센서시설</span></td>
                    <td>아이오티기기그룹</td>
                    <td>DOP-PSLM23-35528711016188958</td>
                    <td>
                        <div class="flex">
                            <span class="legend normal icon-only">정상</span>
                        </div>
                    </td>
                    <td>
                        <div class="flex">
                            <span class="legend normal icon-only">정상</span>
                        </div>
                    </td>
                    <td>MQTT</td>
                    <td>-</td>
                    <td>2024-05-25 12:22:59</td>
                    <td>2024-05-25 12:22:59</td>
                    <td><span class="txt-overflow">be017ce72c1ad0be017c0</span></td>
                    <td>2024-05-25 12:22:59</td>
                </tr>
                <tr>
                    <td>
                        <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-12" class="put-check"/>
                            <label for="chk-12" class="check-label"></label>
                          </span>
                        </div>
                    </td>
                    <td><span class="txt-overflow">김천시청 센서시설</span></td>
                    <td>아이오티기기그룹</td>
                    <td>DOP-PSLM23-35528711016188958</td>
                    <td>
                        <div class="flex">
                            <span class="legend abnormal icon-only">비정상</span>
                        </div>
                    </td>
                    <td>
                        <div class="flex">
                            <span class="legend abnormal icon-only">비정상</span>
                        </div>
                    </td>
                    <td>MQTT</td>
                    <td>-</td>
                    <td>2024-05-25 12:22:59</td>
                    <td>2024-05-25 12:22:59</td>
                    <td><span class="txt-overflow">be017ce72c1ad0be017c0</span></td>
                    <td>2024-05-25 12:22:59</td>
                </tr>
                <tr>
                    <td>
                        <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-13" class="put-check"/>
                            <label for="chk-13" class="check-label"></label>
                          </span>
                        </div>
                    </td>
                    <td><span class="txt-overflow">김천시청 센서시설</span></td>
                    <td>아이오티기기그룹</td>
                    <td>DOP-PSLM23-35528711016188958</td>
                    <td>
                        <div class="flex">
                            <span class="legend not icon-only">미수신</span>
                        </div>
                    </td>
                    <td>
                        <div class="flex">
                            <span class="legend not icon-only">미수신</span>
                        </div>
                    </td>
                    <td>MQTT</td>
                    <td>-</td>
                    <td>2024-05-25 12:22:59</td>
                    <td>2024-05-25 12:22:59</td>
                    <td><span class="txt-overflow">be017ce72c1ad0be017c0</span></td>
                    <td>2024-05-25 12:22:59</td>
                </tr>
                </tbody>--%>
            </table>
        </div>
        <!-- /grid-wrap -->

        <!-- pagination START -->
        <div class="pagination"></div>
        <!-- /pagination END -->

        <div class="btn-wrap right mt10">
            <button type="button" class="btn btn-page navy" onclick="fnCreateDataPop(this)">데이터 등록</button>
        </div>
    </div>
    <!-- /result-wrap -->
</div>
<!-- .cont-wrap -->
<!-- 모달(레이어) 팝업 : 기본크기 -->
<article class="modal-wrap layerpop1">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="<c:out value="${contextPath}"/>/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼" />
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body">
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3">데이터 등록</h3>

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
                            <th><label for="" class="required">엑셀 파일 등록</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="file" class="put-basic put-file size-230" id="bulkDataCollection" readonly/>
                                    <label for="bulkDataCollection" class="btn btn-put">파일 선택</label>
                                    <%--<button type="button" class="btn btn-put">샘플 다운로드</button>--%>
                                </div>
                                <ul class="unorder-list" id="excelInvalid"></ul>
                            </td>
                        </tr>
                        <%--<tr>
                            <th class="va-m"><label for="" class="">등록유형</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="radio2" id="radio-21" class="put-radio" checked />
                                <label for="radio-21" class="radio-label">신규</label>
                              </span>
                                    <span>
                                <input type="radio" name="radio2" id="radio-22" class="put-radio" />
                                <label for="radio-22" class="radio-label">버전 업데이트</label>
                              </span>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="" class="required">데이터 이름</label></th>
                            <td>
                                <div class="flex jc-start gap5">
                                    <input type="text" id="" class="put-basic put-txt size-230" placeholder="" />
                                    <button type="button" class="btn btn-put">중복확인</button>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="" class="">내용</label></th>
                            <td>
                                <textarea class="put-basic put-txtarea" placeholder="내용을 입력해주세요"></textarea>
                            </td>
                        </tr>--%>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /modal-cont -->
        </form>

        <footer class="modal-footer btn-wrap center gap10">
            <button type="button" class="btn btn-page gray btn-close">취소</button>
            <button type="button" class="btn btn-page navy" onclick="fnValidBulkDataCollection()">등록</button>
        </footer>
    </div>
</article>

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
                {data:'srvcNm', title:'서비스'},
                {data:'dvcGroupNm', title:'기기그룹'},
                {data:'dvcNm', title: '기기',},
                {
                    data:'dvcActvtnYn',
                    title: '상태',
                    render: function(data, type, row) {
                        if (row.dvcActvtnYn == 'Y' && row.snsrLsdmStts != 'Y') {
                            return `<div class="flex">
                                        <span class="legend normal icon-only">정상</span>
                                    </div>`;
                        } else if (row.dvcActvtnYn == 'Y' && row.snsrLsdmStts == 'Y') {
                            return `<div class="flex">
                                        <span class="legend abnormal icon-only">비정상</span>
                                    </div>`;
                        } else {
                            return `<div class="flex">
                                        <span class="legend not icon-only">미수신</span>
                                    </div>`;
                        }
                    }
                },
                {
                    data:'dataClctCyclYn',
                    title: '주기보고',
                    render: function(data, type, row) {
                        if (row.dvcActvtnYn != 'Y') {
                            return `<div class="flex">
                                        <span class="legend not icon-only">미수신</span>
                                    </div>`;
                        } else if (data == 'Y') {
                            return `<div class="flex">
                                        <span class="legend normal icon-only">정상</span>
                                    </div>`;
                        } else {
                            return `<div class="flex">
                                        <span class="legend abnormal icon-only">비정상</span>
                                    </div>`;
                        }
                    }
                },
                {data:'prtcl', title:'프로토콜'},
                {data:'dvcIpAddr', title:'IP'},
                {data:'lastUpdtDt', title:'최종수집일시'},
                {data:'regDt', title:'등록일시'},
                {data:'dvcId', title:'AE ID'},
                {data:'dvcExpryYmd', title:'사용만료일'},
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
                {targets:9, className:'dt-head-center dt-body-center'},
                {targets:10, className:'dt-head-center dt-body-center'},
            ],
        });

        //데이터 테이블 Row 클릭 이벤트
        dataTable.on('click', 'tbody tr', (e) => {
            if (!(e.target.tagName == 'LABEL' || (e.target.tagName == 'INPUT' && e.target.type == 'checkbox'))) {
                var data = dataTable.row(e.currentTarget).data();
                fnDetail(data.ri);
            }
        });

        fnSelectList();	// selectList call
    }

    // 기기 목록 조회
    function fnSelectList(){
        // 페이지 내 row 개수 세팅
        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());

        cm.ajax(
            {
                url : "<c:url value='/dm/cm/selectDeviceListAjax.do'/>",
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

    // 기기 검색
    function fnSearch() {
        document.frm.pageIndex.value = 1;

        fnSelectList();
    }

    // 기기 검색 초기화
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

    // 기기 상세 화면 이동
    function fnDetail(id){
        console.log('fnDetail 진입\n id : ', id);
        document.frm.ri.value = id;
        document.frm.action = "<c:url value='/dm/cm/selectDataCollectionView.do'/>";
        document.frm.submit();
    }

    // 기기 검색 내 날짜 세팅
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

    // 데이터 등록 버튼 클릭 시 모달 표출
    function fnCreateDataPop(btnEl) {
        const anypop = $('.layerpop1');
        const popBtn = $(btnEl);
        const popcloseBtns = anypop.find('.btn-close');

        let btnPositon = popBtn;

        if (!popBtn.hasClass('on')) {
            popBtn.addClass('on').removeClass('off');
            anypop.attr('tabindex', 0).fadeIn().focus();
        }
        // web page scroll lock on
        $('body').addClass('scrollLock');

        // popup close
        $(popcloseBtns).each((_, popcloseBtn) => {
            $(popcloseBtn).on('click', function () {

                anypop.fadeOut().addClass('off');
                popBtn.removeClass('on').addClass('off');

                // web page scroll lock off
                $('body').removeClass('scrollLock');

                // 모달 내 입력항목 초기화
                $("#excelInvalid").empty();
                $("#bulkDataCollection")[0].value = '';

                btnPositon.focus();
            });
        });
    }

    // 데이터 엑셀 검증
    function fnValidBulkDataCollection() {
        if (fnHasInvalidField()) {
            return false;
        }

        let formData = new FormData();
        formData.append("file", $("#bulkDataCollection")[0].files[0]);

        if (confirm("데이터 목록을 등록하시겠습니까?")) {
            $("#excelInvalid").empty();
            cm.ajax({
                url : "<c:out value="${contextPath}"/>/dm/cm/validBulkDataCollectionAjax.do",
                data : formData,
                contentType: false,
                processData: false,
            }, fnValidBulkDataCollectionSuccess);
        }
    }

    // 데이터 엑셀 검증이 성공했을 때
    function fnValidBulkDataCollectionSuccess (result) {
        if (result.status === 'SUCCESS') {
            console.log('성공 진입');

            let formData = new FormData();
            formData.append("file", $("#bulkDataCollection")[0].files[0]);

            cm.ajax({
                url : "<c:out value="${contextPath}"/>/dm/cm/createBulkDataCollectionAjax.do",
                data: formData,
                contentType: false,
                processData: false,
            }, fnCreateBulkDataCollectionSuccess);
        } else if (result.status === 'FAIL') {
            const positions = result.result.positions;
            let value = "";
            positions.forEach((data) => {
                value += `\${data}, `;
            });

            value = value.trimEnd().slice(0, -1);
            $('#excelInvalid').append(`<li class="color-orange">\${value} 셀의 값이 올바르지 않습니다.</li>`);

            alert('셀의 입력 값을 확인해주세요.');

            return false;
        } else {
            alert(result.message);
            return false;
        }
    }

    // 데이터 등록이 성공했을 때
    function fnCreateBulkDataCollectionSuccess(result) {
        alert(result.message);
        if (result.status === 'SUCCESS') {
            $('.layerpop1').find('.btn-close')[0].click();
            fnSearch();

            return false;
        }
    }

    // 유효성 검증
    function fnHasInvalidField() {
        if ($("#bulkDataCollection")[0].files.length === 0) {
            alert("데이터 목록 엑셀 파일을 등록해주세요.");
            return true;
        }

        return false;
    }

    // 기기 목록 엑셀 다운로드
    function fnExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: '/dm/cm/downloadDeviceListExcelAjax.do',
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
                downloadLink.download = `기기목록_\${currentDate}.xlsx`;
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
