<%--
    파일명    : selectLinkedSystemManagementListView.jsp
    프로그램명 : 연계시스템 관리 목록 조회
    설 명     : 연계시스템 목록을 조회하는 화면
    작성자    : 김영남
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

<script type="text/javascript">
    var dataTable;
    const date = new Date();
    const today = convertDateFormat(date);

    const serviceSelectBox = $("#selectedLinkedSystem");

    $(document).ready(function(){
        fnInit();
        cm.fnLoading(false);

        // 엔터 검색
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
                                        <input type="checkbox" name="" id="\${row.linkApiId}" onclick="fnSelectValid();" class="put-check"/>
                                        <label for="\${row.linkApiId}" class="check-label"></label>
                                    </span>
                                </div>`;
                    },
                },
                {data:'rnum', title:'번호'},
                {data:'linkApiNm', title: 'API명'},
                {data:'linkApiUrl', title: 'Url'},
                {data:'linkApiTypeSeNm', title: '유형'},
                {data:'linkApiMthdSeNm', title: '메소드'},
                {
                    data:'linkApiHstryList',
                    title:'상태',
                    render: function (data) {
                        let apiRspnsCd = data[0].apiRspnsCd;

                        if(apiRspnsCd) {
                            // 2xx응답
                            if (apiRspnsCd.startsWith('2')) {
                                return `<div class="flex">
                                            <span class="legend normal icon-only"></span>
                                        </div>`;
                            // 에러발생시
                            } else if (apiRspnsCd.startsWith('4') || apiRspnsCd.startsWith('5')) {
                                return `<div class="flex">
                                            <span class="legend abnormal icon-only"></span>
                                        </div>`;

                            }
                        }

                        // 그외
                        return `<div class="flex">
                                    <span class="legend not icon-only"></span>
                                </div>`;
                    }
                },
                {data:'regDt', title:'등록일시',
                    render: function (data) {
                        // Timestamp 를 YYYY-MM-DD HH:mm:ss 형식으로 변환
                        let date = new Date(data);
                        let year = date.getFullYear();
                        let month = String(date.getMonth() + 1).padStart(2, '0');
                        let day = String(date.getDate()).padStart(2, '0');
                        let hours = String(date.getHours()).padStart(2, '0');
                        let minutes = String(date.getMinutes()).padStart(2, '0');
                        let seconds = String(date.getSeconds()).padStart(2, '0');
                        return year + '-' + month + '-' + day + ' ' + hours + ':' + minutes + ':' + seconds;
                    }
                },
            ],
            columnDefs: [
                {targets:0, width: '5%', className:'dt-head-center dt-body-center no-sort', orderable: false},
                {targets:1, className:'dt-head-center dt-body-center'},
                {targets:2, className:'dt-head-center dt-body-center'},
                {targets:3, className:'dt-head-center dt-body-center'},
                {targets:4, className:'dt-head-center dt-body-center'},
                {targets:5, className:'dt-head-center dt-body-center'},
                {targets:6, className:'dt-head-center dt-body-center'},
                {targets:7, className:'dt-head-center dt-body-center'},
            ],
            createdRow: function (row, data) {

            }
        });

        //데이터 테이블 Row 클릭 이벤트
        dataTable.on('click', 'tbody tr', (e) => {
            if (!(e.target.tagName == 'LABEL' || (e.target.tagName == 'INPUT' && e.target.type == 'checkbox'))) {
                var data = dataTable.row(e.currentTarget).data();
                if (data.linkApiId) {
                    fnDetail(data.linkApiId);
                }
            }
        });

        fnSelectList();	// selectList call
    }

    function fnSelectList(){
        sessionStorage.setItem('targetDomain', '');	// 초기화
        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());
        dataTable.page.len($('#pageUnit option:selected').val()).draw();

        document.querySelector('input[id="selectAll"]').checked = false;

        cm.ajax(
            {
                url : "/lm/lm/selectLinkedSystemListAjax.do",
                data : $(document.frm).serialize()
            },
            function(result){

                //게시물 건수 정보 설정
                var resultCnt = result.resultCnt ? result.resultCnt : 0;
                var currentPageNo = result.paginationInfo?.currentPageNo ? result.paginationInfo.currentPageNo : 0;
                var totalPageCount = result.paginationInfo?.totalPageCount ? result.paginationInfo.totalPageCount : 0;

                //페이징 설정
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

    function fnSearchInit() {
        $(".search-form").find('input, select').each(function(i, v) {
            if ($(this).prop('tagName') === 'INPUT')
                $(this).val("");
            if ($(this).prop('tagName') === 'SELECT')
                $(this).find("option:eq(0)").prop('selected', true);
        });
        $('#pageUnit').val(10);
        fnSearch();
    }

    function fnDetail(id){
        document.frm.linkApiId.value = id;
        document.frm.action = "<c:url value='/lm/lm/selectLinkedDetailView.do'/>";
        document.frm.submit();
    }

    <%--function fnForm(){--%>
    <%--    document.frm.action = "<c:url value='/sm/sm/processServiceView.do'/>";--%>
    <%--    document.frm.submit();--%>
    <%--}--%>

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
                let linkApiInfoVO = {
                    linkApiId : inputEl.id
                }
                deleteArr.push(linkApiInfoVO);
            });

            $.ajax({
                url: "${contextPath}/lm/lm/deleteLinkedSystemListAjax.do",
                method: "POST",
                data: JSON.stringify(deleteArr),
                contentType: "application/json; charset=utf-8",
                success: function (result) {
                    alert('<spring:message code="delete.confirm.success"/>');
                    fnSelectList();
                }, error: function (result) {
                    alert(result.responseJSON.message);
                }
            });
        }
    }

    function fnDeleteSuccess(result) {
        if(result.status === 'SUCCESS'){
            alert('<spring:message code="delete.confirm.success"/>');
            fnSelectList();
        }else{
            alert(result.message);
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
            url: '/lm/lm/downloadLinkedListExcelAjax.do',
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
                downloadLink.download = `연계시스템_\${currentDate}.xlsx`;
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

    // 연계시스템 등록 페이지 이동
    function fnMoveToRegister() {
        document.frm.action = "<c:url value='/lm/lm/processLinkedView.do'/>";
        document.frm.submit();
    }
</script>

<div class="cont-wrap">
    <form class="search-form" id="frm" name="frm" method="post">
        <input type="hidden" name="linkApiId" />
        <input type="hidden" name="pageIndex" value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}">
        <input type="hidden" name="pageUnit" value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>
        <div class="search-form-rows <%--flex--%>">
<%--            <div class="row flex w20 align-items-center">--%>
<%--                <div class="flex jc-start put-label">--%>
<%--                    <label class="flex" for="">연계시스템</label>--%>
<%--                </div>--%>
<%--                <div class="flex jc-start">--%>
<%--                    <select class="put-basic put-select size-100">--%>
<%--                        <option value="">전체</option>--%>

<%--                    </select>--%>
<%--                </div>--%>
<%--            </div>--%>

<%--            <div class="row flex w20 align-items-center">--%>
<%--                <div class="flex jc-start put-label">--%>
<%--                    <label class="flex" for="">API명</label>--%>
<%--                </div>--%>
<%--                <div class="flex jc-start">--%>
<%--                    <select class="put-basic put-select size-100" id="">--%>
<%--                        <option>전체</option>--%>
<%--                        <option>-</option>--%>
<%--                        <option>-</option>--%>
<%--                    </select>--%>
<%--                </div>--%>
<%--            </div>--%>

            <div class="row w80 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">메소드</label>
                </div>
                <div class="flex jc-start">
                    <select class="put-basic put-select size-100" name="linkApiMthdSeCd" id="linkApiMthdSeCd">
                        <option value="">전체</option>
                        <option value="GET" <c:if test="${searchVO.linkApiMthdSeCd == 'GET'}">selected</c:if> >GET</option>
                        <option value="PUT" <c:if test="${searchVO.linkApiMthdSeCd == 'PUT'}">selected</c:if>>PUT</option>
                        <option value="DEL" <c:if test="${searchVO.linkApiMthdSeCd == 'DEL'}">selected</c:if>>DELETE</option>
                        <option value="PST" <c:if test="${searchVO.linkApiMthdSeCd == 'PST'}">selected</c:if>>POST</option>
                    </select>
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
                        <select class="put-basic put-select size-220" name="searchCondition" id="searchCondition">
                            <option value="">전체</option>
                            <option value="1" <c:if test="${searchVO.searchCondition == '1'}">selected</c:if>>API명</option>
                            <option value="2" <c:if test="${searchVO.searchCondition == '2'}">selected</c:if>>Url</option>
                        </select>
                        <input type="text" class="put-basic put-txt" name="searchKeyword" id="searchKeyword" placeholder="검색어를 입력해주세요." value="${not empty searchVO.searchKeyword ? searchVO.searchKeyword : ''}" />
                    </div>
                    <div class="btn-wrap search-btn-wrap gap5 mr90">
                        <button type="button" onclick="fnSearchInit();" class="btn btn-basic gray">초기화</button>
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
                <c:if test="${loginVO.authorCode eq 'admin'}">
                    <button type="button" class="btn btn-line-icon delete" onclick="fnDeleteList();">삭제</button>
                </c:if>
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
            <table id="grid" class="grid-list-a"></table>
            <div class="pagination"></div>
        </div>
        <!-- /grid-wrap -->

        <c:if test="${loginVO.authorCode eq 'admin'}">
            <div class="btn-wrap right mt10">
                <button type="button" class="btn btn-page navy" onclick="fnMoveToRegister();">연계시스템 등록</button>
            </div>
        </c:if>
    </div>
    <!-- /result-wrap -->
</div>
<!-- .cont-wrap -->