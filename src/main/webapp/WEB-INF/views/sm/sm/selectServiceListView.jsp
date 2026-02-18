<%--
    파일명    : selectServiceListView.jsp
    프로그램명 : 서비스 관리 목록 조회
    설 명     : 서비스 목록을 조회하는 화면
    작성자    : 송백호
    작성일    : 2025.02.11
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
        <input type="hidden" name="ri" />
        <input type="hidden" name="pageIndex" value="<c:out value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}"/>"/>
        <input type="hidden" name="pageUnit" value="<c:out value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>"/>
        <div class="search-form-rows flex">
            <div class="row flex align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">서비스검색</label>
                </div>
                <div class="flex jc-start gap15">
                    <div class="flex gap5">
                        <select class="put-basic put-select size-220" name="searchCondition" id="searchCondition">
                            <option value="">전체</option>
                            <option value="1">서비스명</option>
                            <option value="2">RI</option>
                        </select>
                        <input type="text" class="put-basic put-txt" name="searchKeyword" id="searchKeyword" placeholder="검색어를 입력해주세요." value="<c:out value="${searchVO.searchKeyword}"/>"/>
                    </div>
                    <div class="btn-wrap search-btn-wrap gap5 mr90">
                        <button type="button" class="btn btn-basic gray" onclick="fnSearchInit();">초기화</button>
                        <button type="button" class="btn btn-basic blue btn-search" onclick="fnSearch();">검색</button>
                    </div>
                </div>
            </div>

            <%--<div class="row w80 align-items-center">
                <div class="flex jc-start put-label">
                    <label class="flex" for="">조회기간</label>
                </div>
                <div class="flex jc-start date-wrap gap5">
                    <input type="date" id="" class="put-basic size-130 put-date"/>
                    <span class="put-between">~</span>
                    <input type="date" id="" class="put-basic size-130 put-date"/>
                    <button type="button" class="btn btn-date">오늘</button>
                    <button type="button" class="btn btn-date">1주일</button>
                    <button type="button" class="btn btn-date">1개월</button>

                    <div class="btn-wrap search-btn-wrap ml10">
                        <button type="button" class="btn btn-basic blue btn-search" onclick="fnSearch();">검색</button>
                    </div>
                </div>
            </div>--%>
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
                <thead>
                    <tr>
                        <th rowspan="2">
                            <div class="check-wrap">
                                <span>
                                    <input type="checkbox" id="selectAll" class="put-check" onclick="fnSelectAll(this);"/>
                                    <label for="selectAll" class="check-label"></label>
                                </span>
                            </div>
                        </th>
                        <th rowspan="2">번호</th>
                        <th rowspan="2">RI</th>
                        <th rowspan="2">서비스</th>
                        <th rowspan="2">상태</th>
                        <th rowspan="2">기기등록정책</th>
                        <th class="no-sort" colspan="2" style="text-align: center; vertical-align: middle; border-bottom: none;">디스크</th>
                        <th rowspan="2">데이터수집건수</th>
                        <th rowspan="2">제어실행건수</th>
                        <th rowspan="2">서비스최초등록일</th>
                        <th rowspan="2">서비스최종수정일</th>
                    </tr>
                    <tr>
                        <th>누적사용량</th>
                        <th>사용률</th>
                    </tr>
                </thead>
            </table>
            <%--<table class="grid-list-a" id="grid">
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
                    <col/>
                    <col/>
                    <col/>
                </colgroup>
                <thead>
                <tr>
                    <th rowspan="2">
                        <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-all" class="put-check"/>
                            <label for="chk-all" class="check-label"></label>
                          </span>
                        </div>
                    </th>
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
                    <th rowspan="2">
                        <div class="sort-wrap">
                            <span>CSE ID</span>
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
                    <th rowspan="2">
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
                    <th rowspan="2">
                        <div class="sort-wrap">
                            <span>기기 수</span>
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
                    <th rowspan="2">
                        <div class="sort-wrap">
                            <span>기기 등록 정책</span>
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
                    <th rowspan="2">
                        <div class="sort-wrap">
                            <span>서비스 최초 등록일</span>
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
                    <th rowspan="2">
                        <div class="sort-wrap">
                            <span>데이터 수집 건수</span>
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
                    <th rowspan="2">
                        <div class="sort-wrap">
                            <span>제어 실행 건수</span>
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
                    <th rowspan="2">
                        <div class="sort-wrap">
                            <span>응용 서비스</span>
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
                    <th rowspan="2">
                        <div class="sort-wrap">
                            <span>서비스 최종 수정일</span>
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
                    <td><span class="txt-overflow">김천시청 조리실 센서시설</span></td>
                    <td>CB00004</td>
                    <td>
                        <div class="flex">
                            <span class="legend normal icon-only">정상</span>
                        </div>
                    </td>
                    <td>101</td>
                    <td>Public</td>
                    <td>2023-11-04 01:53:48</td>
                    <td>26,771MB</td>
                    <td>2.83%</td>
                    <td>3,706,399</td>
                    <td>7,517</td>
                    <td>-</td>
                    <td>2099-12-31 23:59:59</td>
                </tr>
                <tr>
                    <td>
                        <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="" id="chk-2" class="put-check"/>
                            <label for="chk-2" class="check-label"></label>
                          </span>
                        </div>
                    </td>
                    <td><span class="txt-overflow">김천시청 조리실 센서시설</span></td>
                    <td>CB00004</td>
                    <td>
                        <div class="flex">
                            <span class="legend abnormal icon-only">정상</span>
                        </div>
                    </td>
                    <td>101</td>
                    <td>Public</td>
                    <td>2023-11-04 01:53:48</td>
                    <td>26,771MB</td>
                    <td>2.83%</td>
                    <td>3,706,399</td>
                    <td>7,517</td>
                    <td>-</td>
                    <td>2099-12-31 23:59:59</td>
                </tr>
                </tbody>
            </table>--%>
        </div>
        <!-- /grid-wrap -->

        <!-- pagination START -->
        <%--<div class="pagination"></div>--%>
        <!-- /pagination END -->

        <div class="btn-wrap right mt10">
            <button type="button" class="btn btn-page navy" onclick="fnForm()">서비스 등록</button>
        </div>
    </div>
    <!-- /result-wrap -->
</div>

<script type="text/javascript">
    sessionStorage.setItem("contextpath", "${pageContext.request.contextPath}");
    var dataTable;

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
            paging: true,
            ordering:true,
            pageLength: '<c:out value="${searchVO.pageUnit}"/>' ?? '10',
            language: {
                info: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`
            },
            columns: [
                {
                    data:null,
                    render: function (data, type, row) {
                        return `<div class="check-wrap">
                                    <span>
                                        <input type="checkbox" name="" id="\${row.ri}" onclick="fnSelectValid();" class="put-check"/>
                                        <label for="\${row.ri}" class="check-label"></label>
                                    </span>
                                </div>`;
                    },
                },
                {data:'rnum'},
                {data:'ri'},
                {data:'srvcNm'},
                {
                    data:'useYn',
                    render: function (data, type, row) {
                        if (data == 'Y') {
                            return `<span class="legend normal">정상</span>`;
                        } else {
                            return `<span class="legend abnormal">비정상</span>`;
                        }
                    }
                },
                {data:'dvcRegPlcySe'},
                {
                    data:'dataUse',
                    render: function (data, type, row) {
                        return data + 'MB';
                    }
                },
                {data:'dataUseRt',
                    render: function (data, type, row) {
                        return data + '%';
                    }
                },
                {data:'dataCollectTotCnt'},
                {data:'controlTotCnt'},
                {data:'regDt'},
                {data:'mdfcnDt'},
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
                {targets:8, className:'dt-head-center dt-body-center'},
                {targets:9, className:'dt-head-center dt-body-center'},
                {targets:10, className:'dt-head-center dt-body-center'},
                {targets:11, className:'dt-head-center dt-body-center'},
            ],
            // Platform DB에만 존재하는 서비스인 경우 colspan 작업
            createdRow: function(row, data) {
                if (!data.srvcId) {
                    $('td:eq(0)', row).attr('colspan', 2);
                    $('td:eq(0)', row).html(``)
                    $('td:eq(1)', row).remove();
                    $('td:eq(3)', row).attr('colspan', 9);
                    $('td:eq(4)', row).css('display', 'none');
                    $('td:eq(5)', row).css('display', 'none');
                    $('td:eq(6)', row).css('display', 'none');
                    $('td:eq(7)', row).css('display', 'none');
                    $('td:eq(8)', row).css('display', 'none');
                    $('td:eq(9)', row).css('display', 'none');
                    $('td:eq(10)', row).css('display', 'none');
                    $('td:eq(11)', row).css('display', 'none');

                    this.api().cell($('td:eq(3)', row)).data('서비스를 등록해주세요.');
                }
            }
        });

        //데이터 테이블 Row 클릭 이벤트
        dataTable.on('click', 'tbody tr', (e) => {
            if (!(e.target.tagName == 'LABEL' || (e.target.tagName == 'INPUT' && e.target.type == 'checkbox'))) {
                var data = dataTable.row(e.currentTarget).data();
                if (data.srvcId) {
                    fnDetail(data.ri);
                } else {
                    document.querySelector('input[name="ri"]').value = data.ri;
                    fnForm();
                }
            }
        });

        fnSelectList();	// selectList call
    }

    function fnSelectList(){
        // 페이지 내 row 개수 세팅
        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());
        dataTable.page.len($('#pageUnit option:selected').val()).draw();

        document.querySelector('input[id="selectAll"]').checked = false;

        cm.ajax(
            {
                url : "<c:url value='/sm/sm/selectServiceListAjax.do'/>",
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

    function fnDetail(id){
        document.frm.ri.value = id;
        document.frm.action = "<c:url value='/sm/sm/selectServiceView.do'/>";
        document.frm.submit();
    }

    function fnForm(){
        document.frm.action = "<c:url value='/sm/sm/processServiceView.do'/>";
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
        if (inputEls.length > 0) {
            if (confirm("<spring:message code="delete.confirm"/>")) {
                let deleteServiceList = [];
                inputEls.forEach(inputEl => {
                    let deleteServiceVO = {
                        'ri': inputEl.id,
                    };
                    deleteServiceList.push(deleteServiceVO);
                });

                cm.ajax({
                    url: "<c:url value="/sm/sm/deleteServiceListAjax.do"/>",
                    data: JSON.stringify(deleteServiceList),
                    contentType : "application/json; charset=utf-8"
                }, fnDeleteSuccess);
            }
        } else {
            alert('<spring:message code="delete.noData.selected"/>');
            return false;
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

    function fnExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: "<c:url value="/sm/sm/downloadServiceListExcelAjax.do"/>",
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
                downloadLink.download = `서비스_목록\${currentDate}.xlsx`;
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
