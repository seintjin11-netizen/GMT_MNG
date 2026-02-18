<%--
    파일명    : selectDataCollectionView.jsp
    프로그램명 : 데이터 관리 상세 조회
    설 명     : 데이터를 상세 조회하는 화면
    작성자    : 송백호
    작성일    : 2025.03.27
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<style>
    .origin-word-break {
        word-break: break-all;
    }
</style>

<div class="cont-wrap">
    <h2 class="title-lv2"><c:out value="${result.srvcNm}"/></h2>

    <div class="detail-cont">
        <div class="cont">
            <h3 class="title-lv3">기본정보</h3>

            <table class="grid-list-b">
                <colgroup>
                    <col width="8%"/>
                    <col width="25%"/>
                    <col width="8%"/>
                    <col width="25%"/>
                    <col width="8%"/>
                    <col width="25%"/>
                </colgroup>
                <tbody>
                <tr class="small-pad">
                    <th>서비스</th>
                    <td><c:out value="${result.srvcNm}" /></td>
                    <th>기기 그룹</th>
                    <td><c:out value="${result.dvcGroupNm}"/></td>
                    <th>기기 상태</th>
                    <td>
                        <div class="flex jc-start align-items-center gap10">
                            <!-- TODO: 기기 상태 관련 구체화 이후 수정 -->
                            <c:choose>
                                <c:when test='${result.dvcActvtnYn eq "Y"}'>
                                    <span class="legend normal">활성화</span>
                                    <!-- 최종 수정일시를 출력한다. -->
                                    <span class="date-time"><c:out value="(${result.mdfcnDt})"/></span>
                                    <button type="button" class="btn btn-put">비활성화</button>
                                </c:when>
                                <c:otherwise>
                                    <span class="legend abnormal">비활성화</span>
                                    <!-- 최종 수정일시를 출력한다. -->
                                    <span class="date-time"><c:out value="(${result.mdfcnDt})"/></span>
                                    <button type="button" class="btn btn-put">활성화</button>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </td>
                </tr>
                <tr>
                    <th>데이터 수집 주기</th>
                    <td>
                        <c:choose>
                            <c:when test='${result.dataClctCyclYn eq "Y"}'>
                                <c:out value="${result.dataClctCycl}"/>
                            </c:when>
                            <c:otherwise>
                                -
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <th>기기 ID</th>
                    <td><c:out value="${result.dvcId}"/></td>
                    <th>기기 이름</th>
                    <td><c:out value="${result.dvcNm}"/></td>
                </tr>
                <tr>
                    <th>제조사</th>
                    <td><c:out value="${result.mkr}"/></td>
                    <th>기기 제조일</th>
                    <td><c:out value="${result.dvcMnftrYmd}"/></td>
                    <th>기기 만료일</th>
                    <td><c:out value="${result.dvcExpryYmd}"/></td>
                </tr>
                <tr>
                    <th>Serial No.</th>
                    <td><c:out value="${result.sn}"/></td>
                    <th>기기 유형</th>
                    <td><c:out value="${result.dvcType}"/></td>
                    <!-- TODO: 이후 추가 -->
                    <th>딜리버리 타입</th>
                    <td>IPv4</td>
                </tr>
                </tbody>
            </table>
        </div>
        <!-- /cont -->

        <div class="cont cont-2">
            <h3 class="title-lv3">리소스</h3>

            <div class="cont-box v-wrap">
                <div>
                    <h4 class="title-lv4">Container</h4>
                    <table class="grid-list-b td-center">
                        <colgroup>
                            <col width="38%"/>
                            <col width="38%"/>
                            <col/>
                        </colgroup>
                        <thead>
                        <tr>
                            <th>Data Model 이름</th>
                            <th>Container 이름</th>
                            <th>데이터</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="item" items="${result.dataModelManageVOList}">
                            <tr class="small-pad">
                                <td><c:out value="${item.dataMdlNm}"/></td>
                                <td><c:out value="${item.cntanrNm}"/></td>
                                <!-- TODO: platform 작업 이후 데이터 조회 기능 추가 -->
                                <td>
                                    <div class="btn-wrap center gap10">
                                        <button type="button" class="btn btn-line-icon data1" data-dvcDataMdlId="<c:out value="${item.dvcDataMdlId}"/>" data-ri="<c:out value="${item.ri}"/>" data-cntanrNm="<c:out value="${item.cntanrNm}"/>" onclick="fnOriginDataCollectionPop(this)"></button>
                                        <button type="button" class="btn btn-line-icon data2" data-dvcDataMdlId="<c:out value="${item.dvcDataMdlId}"/>" data-ri="<c:out value="${item.ri}"/>" data-cntanrNm="<c:out value="${item.cntanrNm}"/>" onclick="fnFilterDataCollectionPop(this)"></button>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                        <%--<tr class="small-pad">
                            <td>cnt-report</td>
                            <td>cnt-report</td>
                            <td>
                                <div class="btn-wrap center gap10">
                                    <button type="button" class="btn btn-line-icon data1"></button>
                                    <button type="button" class="btn btn-line-icon data2"></button>
                                </div>
                            </td>
                        </tr>
                        <tr class="small-pad">
                            <td>cnt-image</td>
                            <td>cnt-images</td>
                            <td>
                                <div class="btn-wrap center gap10">
                                    <button type="button" class="btn btn-line-icon data1"></button>
                                    <button type="button" class="btn btn-line-icon data2"></button>
                                </div>
                            </td>
                        </tr>--%>
                        </tbody>
                    </table>
                </div>
                <!-- TODO: 이후 추가 -->
                <div>
                    <h4 class="title-lv4">제어</h4>
                    <table class="grid-list-b td-center">
                        <colgroup>
                            <col width="38%"/>
                            <col width="38%"/>
                            <col/>
                        </colgroup>
                        <thead>
                        <tr>
                            <th>제어 이름</th>
                            <th>Resource 이름</th>
                            <th>제어 실행</th>
                        </tr>
                        </thead>

                        <tbody>
                        <tr class="small-pad">
                            <td>mgc-DOP-PSLMS23-355287110168980-control</td>
                            <td>mgc-DOP-PSLMS23-355287110168980-control</td>
                            <td>
                                <div class="btn-wrap center gap10">
                                    <button type="button" class="btn btn-line-icon play"></button>
                                    <button type="button" class="btn btn-line-icon data2"></button>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>

            <div class="cont-box">
                <h4 class="title-lv4">Subscription 상세</h4>
                <table class="grid-list-b td-center">
                    <colgroup>
                        <col width="38%"/>
                        <col width="38%"/>
                        <col/>
                    </colgroup>
                    <thead>
                        <tr>
                            <th>Data Model 이름</th>
                            <th>Subscription 이름</th>
                            <th></th>
                        </tr>
                    </thead>

                    <tbody>
                    <c:forEach var="item" items="${result.dataModelManageVOList}">
                        <tr>
                            <td rowspan="${fn:length(item.subDVOList)}"><c:out value="${item.dataMdlNm}"/></td>
                            <c:if test="${not empty item.subDVOList}">
                                <td><c:out value="${item.subDVOList[0].rn}"/></td>
                                <%--                                    <td rowspan="${fn:length(item.subDVOList)}">--%>
                                <%--                                        <div class="btn-wrap center">--%>
                                <%--                                            <button type="button" class="btn btn-line-icon data2"></button>--%>
                                <%--                                        </div>--%>
                                <%--                                    </td>--%>
                            </c:if>
                        </tr>
                        <c:if test="${fn:length(item.subDVOList) > 1}">
                            <c:forEach var="sub" items="${item.subDVOList}" varStatus="status">
                                <c:if test="${status.index != 0}">
                                    <tr>
                                        <td><c:out value="${sub.rn}"/></td>
                                    </tr>
                                </c:if>
                            </c:forEach>
                        </c:if>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
        <!-- /cont -->
    </div>
    <form id="moveFrm" name="moveFrm" method="post">
        <input type="hidden" name="ri" value="<c:out value="${result.ri}"/>"/>
        <input type="hidden" name="pageIndex" value="<c:out value="${searchVO.pageIndex }"/>"/>
        <input type="hidden" name="pageUnit" value="<c:out value="${searchVO.pageUnit }"/>"/>
        <input type="hidden" name="srvcRi" value="<c:out value="${searchVO.srvcRi }"/>"/>
        <input type="hidden" name="searchKeyword" value="<c:out value="${searchVO.searchKeyword }"/>"/>
        <input type="hidden" name="searchStts" value="<c:out value="${searchVO.searchStts}"/>"/>
        <input type="hidden" name="searchBeginRegDt" value="<c:out value="${searchVO.searchBeginRegDt}"/>"/>
        <input type="hidden" name="searchEndRegDt" value="<c:out value="${searchVO.searchEndRegDt}"/>"/>
    </form>
</div>
<!-- .cont-wrap -->

<div class="page-btn-wrap">
    <%--<button type="button" class="btn btn-page red">삭제</button>
    <button type="button" class="btn btn-page blue">수정</button>--%>
    <button type="button" class="btn btn-page gray" onclick="fnMove('list')">목록</button>
</div>

<!-- 모달(레이어) 팝업 : 기본크기 -->
<article class="modal-wrap layerpop1">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body" id="filterDataPopFrm" name="filterDataPopFrm">
            <input type="hidden" name="dvcDataMdlId"/>
            <input type="hidden" name="ri"/>
            <input type="hidden" name="pageIndex"/>
            <input type="hidden" name="pageUnit" value="10"/>
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3" id="filterDataTitleEl">[cnt-report] 데이터 조회</h3>
                </div>

                <div class="search-form">
                    <div class="search-form-rows flex">
                        <div class="row align-items-center gap15">
                            <div class="flex jc-start put-label">
                                <label class="flex" for="">조회기간</label>
                            </div>
                            <div class="flex jc-start date-wrap gap5">
                                <input type="date" name="bgngDt" class="put-basic size-130 put-date"/>
                                <span class="put-between">~</span>
                                <input type="date" name="endDt" class="put-basic size-130 put-date"/>
                                <button type="button" class="btn btn-date" onclick="selectDate(this, 'today')">오늘</button>
                                <button type="button" class="btn btn-date" onclick="selectDate(this, 'week')">1주일</button>
                                <button type="button" class="btn btn-date" onclick="selectDate(this, 'month')">1개월</button>
                            </div>
                            <div class="btn-wrap search-btn-wrap">
                                <button type="button" class="btn btn-basic blue btn-search" onclick="fnFilterDataSearch();">검색</button>
                            </div>
                        </div>
                    </div>
                    <!-- /search-form-rows -->
                </div>
                <!-- /search-form -->

                <div class="result-wrap">
                    <div class="result-top">
                        <div class="btn-wrap gap10">
                            <%--<button type="button" class="btn btn-line-icon delete">삭제</button>--%>
                            <button type="button" class="btn btn-line with-icon download" onclick="fnFilterDataExcelDownload();">다운로드</button>
                        </div>
                    </div>
                    <!-- /result-top -->

                    <div class="grid-wrap overflow-x">
                        <table class="grid-list-b td-center" id="filterDataGrid">
                            <%--<colgroup>
                                <col/>
                                <col/>
                                <col/>
                                <col/>
                                <col/>
                            </colgroup>
                            <thead>
                            <tr>
                                <th>수집일시</th>
                                <th>FIRES</th>
                                <th>BATT</th>
                                <th>SENS</th>
                                <th>-</th>
                            </tr>
                            </thead>
                            <tbody>
                            <tr>
                                <td>2024-10-12 16:02:02</td>
                                <td>-</td>
                                <td>FULL</td>
                                <td>-</td>
                                <td>-</td>
                            </tr>
                            </tbody>--%>
                        </table>
                    </div>
                    <%--<div class="pagination" id="filterDataPagination"></div>--%>
                    <!-- /grid-wrap -->

                    <%--<div class="btn-wrap right mt10">
                        <button type="button" class="btn btn-section">등록</button>
                    </div>--%>
                </div>
                <!-- /result-wrap -->
            </div>
            <!-- /modal-cont -->
        </form>

        <footer class="modal-footer btn-wrap center gap10">
            <button type="button" class="btn btn-page gray btn-close">닫기</button>
            <%--<button type="button" class="btn btn-page navy">완료</button>--%>
        </footer>
    </div>
</article>

<!-- 모달(레이어) 팝업 : 기본크기 -->
<article class="modal-wrap layerpop2">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body" id="originDataPopFrm" name="originDataPopFrm">
            <input type="hidden" name="dvcDataMdlId"/>
            <input type="hidden" name="ri"/>
            <input type="hidden" name="pageIndex"/>
            <input type="hidden" name="pageUnit" value="10"/>
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3" id="originDataTitleEl">[cnt-report] 데이터 조회</h3>
                </div>

                <div class="search-form">
                    <div class="search-form-rows flex">
                        <div class="row align-items-center gap15">
                            <div class="flex jc-start put-label">
                                <label class="flex" for="">조회기간</label>
                            </div>
                            <div class="flex jc-start date-wrap gap5">
                                <input type="date" name="bgngDt" class="put-basic size-130 put-date"/>
                                <span class="put-between">~</span>
                                <input type="date" name="endDt" class="put-basic size-130 put-date"/>
                                <button type="button" class="btn btn-date" onclick="selectDate(this, 'today')">오늘</button>
                                <button type="button" class="btn btn-date" onclick="selectDate(this, 'week')">1주일</button>
                                <button type="button" class="btn btn-date" onclick="selectDate(this, 'month')">1개월</button>
                            </div>
                            <div class="btn-wrap search-btn-wrap">
                                <button type="button" class="btn btn-basic blue btn-search" onclick="fnOriginDataSearch();">검색</button>
                            </div>
                        </div>
                    </div>
                    <!-- /search-form-rows -->
                </div>
                <!-- /search-form -->

                <div class="result-wrap">
                    <div class="result-top">
                        <div class="btn-wrap gap10">
                            <%--<button type="button" class="btn btn-line-icon delete">삭제</button>--%>
                            <button type="button" class="btn btn-line with-icon download" onclick="fnOriginDataExcelDownload()">다운로드</button>
                        </div>
                    </div>
                    <!-- /result-top -->

                    <div class="grid-wrap overflow-x">
                        <table class="grid-list-b td-center" id="originDataGrid">
                            <%--<colgroup>
                                <col/>
                                <col/>
                                <col/>
                                <col/>
                                <col/>
                            </colgroup>
                            <thead>
                            <tr>
                                <th>수집일시</th>
                                <th>FIRES</th>
                                <th>BATT</th>
                                <th>SENS</th>
                                <th>-</th>
                            </tr>
                            </thead>
                            <tbody>
                            <tr>
                                <td>2024-10-12 16:02:02</td>
                                <td>-</td>
                                <td>FULL</td>
                                <td>-</td>
                                <td>-</td>
                            </tr>
                            </tbody>--%>
                        </table>
                    </div>
                    <%--<div class="pagination" id="originDataPagination"></div>--%>
                    <!-- /grid-wrap -->

                    <%--<div class="btn-wrap right mt10">
                        <button type="button" class="btn btn-section">등록</button>
                    </div>--%>
                </div>
                <!-- /result-wrap -->
            </div>
            <!-- /modal-cont -->
        </form>

        <footer class="modal-footer btn-wrap center gap10">
            <button type="button" class="btn btn-page gray btn-close">닫기</button>
            <%--<button type="button" class="btn btn-page navy">완료</button>--%>
        </footer>
    </div>
</article>

<script>
    var filterDataGrid = '';
    var filterDataColumns = '';
    var filterDataColumnDefs = '';
    var originDataGrid = '';
    var date = new Date();
    var today = convertDateFormat(date);
    let filterDataList = '';
    let filterDataColumnList = '';
    let originDataList = '';

    $(document).ready(function() {
        fnOriginDataInit();
    });

    // 화면 이동
    function fnMove(page) {
        if (page === 'list') {
            document.moveFrm.action = "<c:url value='/dm/cm/selectDataCollectionListView.do'/>";
        } else {
            return false;
        }
        document.moveFrm.submit();
    }

    // 필터된 데이터 목록 팝업 출력
    function fnFilterDataCollectionPop(btnEl) {
        document.querySelector('#filterDataPopFrm input[name="dvcDataMdlId"]').value = btnEl.dataset.dvcdatamdlid;
        document.querySelector('#filterDataPopFrm input[name="ri"]').value = btnEl.dataset.ri;
        document.querySelector('#filterDataPopFrm input[name="pageIndex"]').value = 1;
        document.querySelector('#filterDataPopFrm #filterDataTitleEl').innerText = `[\${btnEl.dataset.cntanrNm}] 데이터 조회`;
        document.querySelector('#filterDataPopFrm input[name="bgngDt"]').value = today;
        document.querySelector('#filterDataPopFrm input[name="endDt"]').value = today;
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

        fnSelectFilterDataList();

        // popup close
        $(popcloseBtns).each((_, popcloseBtn) => {
            $(popcloseBtn).on('click', function () {
                filterDataColumns = '';
                filterDataColumnDefs = '';

                filterDataList = '';
                filterDataColumnList = '';

                anypop.fadeOut().addClass('off');
                popBtn.removeClass('on').addClass('off');

                // web page scroll lock off
                $('body').removeClass('scrollLock');

                btnPositon.focus();
            });
        });
    }

    // 필터된 데이터 목록 테이블 초기화 (client Paging)
    function fnFilterDataInit(columnList) {
        if (filterDataGrid) {
            filterDataGrid.clear().destroy();
            $('#filterDataGrid').empty();
        }
        filterDataColumns = [];
        filterDataColumnDefs = [];
        columnList.forEach((item, _idx) => {
            let tempColumn = {
                data: item,
                title: item,
                render: function(data, type, row) {
                    if (item == '수집일시') {
                        return convertDateTimeFormat(data);
                    } else {
                        return data ? data : '-';
                    }
                }
            };
            filterDataColumns.push(tempColumn);

            let tempColumDef = {
                targets: _idx,
                className: 'dt-head-center dt-body-center'
            }
            filterDataColumnDefs.push(tempColumDef);
        });

        filterDataGrid = new DataTable('#filterDataGrid', {
            searching:false,
            lengthChange:false,
            dom: 'lifrtp',
            paging: true,
            ordering:true,
            pageLength: '10',
            destroy: true,
            language: {
                info: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`
            },
            columns: filterDataColumns,
            columnDefs: filterDataColumnDefs,
        });
    }

    // 필터된 데이터 목록 조회
    function fnSelectFilterDataList() {
        cm.ajax(
            {
                url : "<c:url value='/dm/cm/selectFilterDataCollectionListAjax.do'/>",
                data : $(document.filterDataPopFrm).serialize()
            },
            function(result){
                // 엑셀 다운로드를 위한 데이터 및 컬럼 세팅
                let tempResultList = [];
                if (result && result.resultList && result.resultList.length != 0) {
                    result.resultList.forEach((item) => {
                        let tempResult = {...item};
                        if (tempResult['수집일시']) {
                            tempResult['수집일시'] = convertDateTimeFormat(tempResult['수집일시']);
                        }
                        tempResultList.push(tempResult);
                    });
                }
                filterDataList = tempResultList;
                filterDataColumnList = result.columnList;

                fnFilterDataInit(result.columnList);
                filterDataGrid.page.len(10).draw();

                //게시물 건수 정보 설정
                var resultCnt = result.resultCnt ? result.resultCnt : 0;

                //데이터테이블 ROW 데이터 설정
                $.each(result.resultList, function(i,row){
                    row.rnum = cm.nullEscape(resultCnt - row.rnum + 1);
                });

                filterDataGrid.clear();
                filterDataGrid.rows.add(result.resultList);
                filterDataGrid.draw();

            }
        );
    }

    // 필터된 데이터 목록 검색
    function fnFilterDataSearch() {
        document.filterDataPopFrm.pageIndex.value = 1;

        fnSelectFilterDataList();
    }

    // 날짜 설정
    function selectDate(el, param) {
        let targetFormId = el.closest('form').id;
        if (param === "today") {
            const today = convertDateFormat(date);

            $('#' + targetFormId + ' input[name="bgngDt"]').val(today);
            $('#' + targetFormId + ' input[name="endDt"]').val(today);
            return;
        }

        if (param === "week") {
            let week = new Date();
            week.setDate(date.getDate() - 7);
            week = convertDateFormat(week);

            $('#' + targetFormId + ' input[name="bgngDt"]').val(week);
            $('#' + targetFormId + ' input[name="endDt"]').val(today);
            return;
        }

        if (param === "month") {
            let month = new Date();
            month.setMonth(date.getMonth() - 1);
            month = convertDateFormat(month);

            $('#' + targetFormId + ' input[name="bgngDt"]').val(month);
            $('#' + targetFormId + ' input[name="endDt"]').val(today);
        }
    }

    // 원문 데이터 목록 팝업 출력
    function fnOriginDataCollectionPop(btnEl) {
        document.querySelector('#originDataPopFrm input[name="dvcDataMdlId"]').value = btnEl.dataset.dvcdatamdlid;
        document.querySelector('#originDataPopFrm input[name="ri"]').value = btnEl.dataset.ri;
        document.querySelector('#originDataPopFrm input[name="pageIndex"]').value = 1;
        document.querySelector('#originDataPopFrm #originDataTitleEl').innerText = `[\${btnEl.dataset.cntanrNm}] 데이터 원문 조회`;
        document.querySelector('#originDataPopFrm input[name="bgngDt"]').value = today;
        document.querySelector('#originDataPopFrm input[name="endDt"]').value = today;
        const anypop = $('.layerpop2');
        const popBtn = $(btnEl);
        const popcloseBtns = anypop.find('.btn-close');

        let btnPositon = popBtn;

        if (!popBtn.hasClass('on')) {
            popBtn.addClass('on').removeClass('off');
            anypop.attr('tabindex', 0).fadeIn().focus();
        }
        // web page scroll lock on
        $('body').addClass('scrollLock');

        fnSelectOriginDataList();

        // popup close
        $(popcloseBtns).each((_, popcloseBtn) => {
            $(popcloseBtn).on('click', function () {
                originDataList = '';
                anypop.fadeOut().addClass('off');
                popBtn.removeClass('on').addClass('off');

                // web page scroll lock off
                $('body').removeClass('scrollLock');

                btnPositon.focus();
            });
        });
    }

    // 원문 데이터 목록 테이블 초기화
    function fnOriginDataInit() {
        originDataGrid = new DataTable('#originDataGrid', {
            searching:false,
            lengthChange:false,
            dom: 'lifrtp',
            paging: true,
            ordering:true,
            pageLength: '10',
            autoWidth: false,
            language: {
                info: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`
            },
            columns: [
                {
                    data: 'ct',
                    title: '수집일시',
                    width: '100px',
                    render: function(data, type, row) {
                        return convertDateTimeFormat(data);
                    }
                },
                {
                    data: null,
                    title: '원문',
                    render: function(data, type, row) {
                        return JSON.stringify(row);
                    }
                },
            ],
            columnDefs: [
                {targets:0, className:'dt-head-center dt-body-center', width: '100px'},
                {targets:1, className:'dt-head-center dt-body-center, origin-word-break'},
            ],
        });
    }

    // 원문 데이터 목록 조회
    function fnSelectOriginDataList() {
        originDataGrid.page.len(10).draw();

        cm.ajax(
            {
                url : "<c:url value='/dm/cm/selectOriginDataCollectionListAjax.do'/>",
                data : $(document.originDataPopFrm).serialize()
            },
            function(result){

                let tempResultList = [];
                if (result.resultList && result.resultList.length != 0) {
                    result.resultList.forEach((item) => {
                        let tempResult = {}
                        tempResult.ct = convertDateTimeFormat(item.ct);
                        tempResult.originData = JSON.stringify(item);
                        tempResultList.push(tempResult);
                    });
                }
                // 엑셀 다운로드를 위한 데이터 세팅
                originDataList = tempResultList;
                //게시물 건수 정보 설정
                var resultCnt = result.resultCnt ? result.resultCnt : 0;

                //데이터테이블 ROW 데이터 설정
                $.each(result.resultList, function(i,row){
                    row.rnum = cm.nullEscape(resultCnt - row.rnum + 1);
                });

                originDataGrid.clear();
                originDataGrid.rows.add(result.resultList);
                originDataGrid.draw();

            }
        );
    }

    // 원문 데이터 목록 검색
    function fnOriginDataSearch() {
        document.originDataPopFrm.pageIndex.value = 1;

        fnSelectOriginDataList();
    }

    // Platform DateTime 형식을 일시 형식으로 변경
    function convertDateTimeFormat(dateTime) {
        let year = dateTime.substring(0, 4);
        let month = dateTime.substring(4, 6);
        let day = dateTime.substring(6, 8);
        let hour = dateTime.substring(9, 11);
        let min = dateTime.substring(11, 13);
        let sec = dateTime.substring(13, 15);

        return `\${year}-\${month}-\${day} \${hour}:\${min}:\${sec}`;
    }

    // 원문 데이터 목록 엑셀 다운로드
    function fnOriginDataExcelDownload() {
        if (!originDataList || originDataList.length == 0) {
            alert("엑셀 다운로드 할 데이터가 없습니다.");
            return false;
        }
        cm.fnLoading(true);

        let data = {
            'dvcId': '<c:out value="${result.dvcId}"/>',
            'dvcNm': '<c:out value="${result.dvcNm}"/>',
            'srvcId': '<c:out value="${result.srvcId}"/>',
            'ri': '<c:out value="${result.ri}"/>',
            'originDataList': originDataList,
        }

        $.ajax({
            url: '/dm/cm/downloadOriginDataCollectionListExcelAjax.do',
            type: 'POST',
            data: JSON.stringify(data),
            contentType : "application/json",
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
                downloadLink.download = `<c:out value="${result.dvcNm}"/>_원문데이터목록_\${currentDate}.xlsx`;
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

    // 필터된 데이터 목록 엑셀 다운로드
    function fnFilterDataExcelDownload() {
        if (!filterDataList || filterDataList.length == 0) {
            alert("엑셀 다운로드 할 데이터가 없습니다.");
            return false;
        }
        cm.fnLoading(true);

        let data = {
            'dvcId': '<c:out value="${result.dvcId}"/>',
            'dvcNm': '<c:out value="${result.dvcNm}"/>',
            'srvcId': '<c:out value="${result.srvcId}"/>',
            'ri': '<c:out value="${result.ri}"/>',
            'filterDataList': filterDataList,
            'filterDataColumnList': filterDataColumnList
        }

        $.ajax({
            url: '/dm/cm/downloadFilterDataCollectionListExcelAjax.do',
            type: 'POST',
            data: JSON.stringify(data),
            contentType : "application/json",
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
                downloadLink.download = `<c:out value="${result.dvcNm}"/>_필터데이터목록_\${currentDate}.xlsx`;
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
