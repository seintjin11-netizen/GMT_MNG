<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>시스템관리-FAQ관리 목록</title>

</head>
<style>
    /* Don't show Table Header Checkbox Area Ordering */
    .no-sort > .dt-column-order {
        display: none;
    }
</style>
<script>
    sessionStorage.setItem("contextpath", "${pageContext.request.contextPath}");
    var domain = '';
    var dataTable;
    const date = new Date();
    const today = convertDateFormat(date);
    var userAuthor = "${userAuthor}";
    $(document).ready(function(){
        fnInit();

        $('.search-form').on('submit', function(event) {
            event.preventDefault();
        });
        selectDate();
    })
    function fnInit(){
        let columns = [];
        let columnDefs = [];
        if (userAuthor === 'admin') {
            columns.push({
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
                                <input type="checkbox" name="" id="\${row.bbsInnb}" onclick="fnSelectValid();" onclick="fnSelectValid();" class="put-check"/>
                                <label for="\${row.bbsInnb}" class="check-label"></label>
                            </span>
                        </div>`;
                },
            });

            columnDefs.push({ targets: 0, className: 'dt-head-center dt-body-center no-sort', orderable: false});
        }

        columns.push(
            { data: 'rnum', title: '번호' },
            { data: 'bbsDtlSeNm', title: '분류' },
            { data: 'bbsTtl', title: '제목' },
            { data: 'regId', title: '작성자' },
            { data: 'regDt', title: '등록일시' },
        );

        for (let i = userAuthor === 'admin' ? 1 : 0; i < columns.length; i++) {
            columnDefs.push({ targets: i, className: 'dt-head-center dt-body-center' });
        }

        dataTable = new DataTable('#grid', {
            searching:true,
            lengthChange:false,
            dom: 'lrtp',
            paging: true,
            ordering:true,
            pageLength: '<c:out value="${searchVO.pageUnit}"/>' ?? '10',
            language: {
                info: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`
            },
            columns: columns,
            columnDefs: columnDefs
        });

        dataTable.on('click', 'tbody tr', (e) => {
            if (!(e.target.tagName == 'LABEL' || (e.target.tagName == 'INPUT' && e.target.type == 'checkbox'))) {
                var data = dataTable.row(e.currentTarget).data();
                fnDetail(data.bbsInnb);
            }
        });
        fnSelectList();
    }

    function fnSelectList(){
        sessionStorage.setItem('targetDomain', '');	// 초기화
        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());
        dataTable.page.len($('#pageUnit option:selected').val()).draw();
        if(userAuthor === "admin"){
            document.querySelector('input[id="selectAll"]').checked = false;
        }
        cm.ajax(
            {
                url : ctx + "/ss/fm/selectCntFAQListAjax.do",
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
        document.frm.bbsInnb.value = id;
        document.frm.action = "<c:url value='/ss/fm/selectFAQDetail.do'/>";
        document.frm.submit();
    }

    function fnProcess() {
        var form = document.createElement("form");
        form.setAttribute("method", "post");
        form.setAttribute("action", "/ss/fm/processBbsView.do");
        document.body.appendChild(form);
        form.submit();

        document.body.removeChild(form);
    }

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
                let userId = '<c:out value="${sessionScope.loginVO.userId}"/>';
                let deletebbsInnbArr = [];
                inputEls.forEach(inputEl => {
                    let deleteObj = {
                        'bbsInnb': inputEl.id,
                        'mdfcnId': userId,
                    };
                    deletebbsInnbArr.push(deleteObj);
                });

                cm.ajax({
                    url: "<c:url value="/ss/fm/deleteBbsInnbListAjax.do"/>",
                    data: JSON.stringify(deletebbsInnbArr),
                    contentType : "application/json; charset=utf-8"
                }, fnDeleteSuccess);
            }
        } else {
            alert('<spring:message code="delete.noData.selected"/>');
            return false;
        }
    }
    function fnDeleteSuccess(){
        alert('<spring:message code="delete.confirm.success"/>');
        fnSelectList();
    }

    function fnExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: '/ss/fm/downloadFAQExcelAjax.do',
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
                downloadLink.download = `FAQ목록_\${currentDate}.xlsx`;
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
<body>
<div class="site-wrap">
<!-- container START -->
        <div class="cont-wrap">
            <form class="search-form" id="frm" name="frm"  method="post">
                <input type="hidden" name="bbsInnb" />
                <input type="hidden" name="pageIndex" value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}">
                <input type="hidden" name="pageUnit" value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>
                <div class="search-form-rows flex">
                    <div class="row flex w20 align-items-center">
                        <div class="flex jc-start put-label">
                            <label class="flex" for="">분류</label>
                        </div>
                        <div class="flex jc-start">
                            <select class="put-basic put-select size-100" id="searchBbsDtlSe" name="searchBbsDtlSe">
                                <option value="">전체</option>
                                <c:forEach var="bbsDtlSe" items="${bbsDtlSeList}">
                                    <option value="${bbsDtlSe.cd}">${bbsDtlSe.cdNm}</option>
                                </c:forEach>
                            </select>
                        </div>
                    </div>

                    <div class="row w80 align-items-center">
                        <div class="flex jc-start put-label">
                            <label class="flex" for="">조회기간</label>
                        </div>
                        <div class="flex jc-start date-wrap gap5">
                            <input type="date" id="searchBeginRegDt" name="searchBeginRegDt" class="put-basic size-130 put-date" />
                            <span class="put-between">~</span>
                            <input type="date" id="searchEndRegDt" name="searchEndRegDt" class="put-basic size-130 put-date" />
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
                                <select class="put-basic put-select size-220" name="searchCondition" id="searchCondition">
                                    <option value="1">전체</option>
                                    <option value="2">제목</option>
                                    <option value="3">내용</option>
                                    <option value="4">등록자</option>
                                </select>
                                <input type="text" class="put-basic put-txt" name="searchKeyword" id="searchKeyword" placeholder="검색어를 입력해주세요." />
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
                        <c:if test="${userAuthor =='admin'}">
                            <button type="button" class="btn btn-line-icon delete" onclick="fnDeleteList();">삭제</button>
                        </c:if>
                        <button type="button" class="btn btn-line with-icon download" onclick="fnExcelDownload()">다운로드</button>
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
                    </div>
                </div>
                <!-- /result-top -->

                <div class="grid-wrap">
                    <table class="grid-list-a" id="grid">
                        <%--<colgroup>
                            <col width="3%" />
                            <col width="3%" />
                            <col width="10%" />
                            <col width="45%" />
                            <col />
                            <col />
                            <col />
                        </colgroup>
                        <thead>
                        <tr>
                            <th>
                                <div class="check-wrap">
                      <span>
                        <input type="checkbox" name="" id="chk-all" class="put-check" />
                        <label for="chk-all" class="check-label"></label>
                      </span>
                                </div>
                            </th>
                            <th>번호</th>
                            <th>
                                <div class="sort-wrap">
                                    <span>분류</span>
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
                                    <span>제목</span>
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
                                    <span>작성자</span>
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
                                    <span>조회수</span>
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
                        <input type="checkbox" name="" id="chk-1" class="put-check" />
                        <label for="chk-1" class="check-label"></label>
                      </span>
                                </div>
                            </td>
                            <td>5</td>
                            <td>기기관리</td>
                            <td class="tl"><span class="txt-overflow">질문을 입력합니다. 질문을 입력합니다.</span></td>
                            <td>홍길동</td>
                            <td>2023-11-04 01:53:48</td>
                            <td>0</td>
                        </tr>
                        <tr>
                            <td>
                                <div class="check-wrap">
                      <span>
                        <input type="checkbox" name="" id="chk-12" class="put-check" />
                        <label for="chk-12" class="check-label"></label>
                      </span>
                                </div>
                            </td>
                            <td>4</td>
                            <td>자원관리</td>
                            <td class="tl"><span class="txt-overflow">질문을 입력합니다. 질문을 입력합니다.</span></td>
                            <td>홍길동</td>
                            <td>2023-11-04 01:53:48</td>
                            <td>0</td>
                        </tr>
                        <tr>
                            <td>
                                <div class="check-wrap">
                      <span>
                        <input type="checkbox" name="" id="chk-13" class="put-check" />
                        <label for="chk-13" class="check-label"></label>
                      </span>
                                </div>
                            </td>
                            <td>3</td>
                            <td>장애관리</td>
                            <td class="tl"><span class="txt-overflow">질문을 입력합니다. 질문을 입력합니다.</span></td>
                            <td>홍길동</td>
                            <td>2023-11-04 01:53:48</td>
                            <td>0</td>
                        </tr>
                        <tr>
                            <td>
                                <div class="check-wrap">
                      <span>
                        <input type="checkbox" name="" id="chk-134" class="put-check" />
                        <label for="chk-134" class="check-label"></label>
                      </span>
                                </div>
                            </td>
                            <td>2</td>
                            <td>서비스관리</td>
                            <td class="tl"><span class="txt-overflow">질문을 입력합니다. 질문을 입력합니다.</span></td>
                            <td>홍길동</td>
                            <td>2023-11-04 01:53:48</td>
                            <td>0</td>
                        </tr>
                        <tr>
                            <td>
                                <div class="check-wrap">
                      <span>
                        <input type="checkbox" name="" id="chk-1345" class="put-check" />
                        <label for="chk-1345" class="check-label"></label>
                      </span>
                                </div>
                            </td>
                            <td>1</td>
                            <td>시스템관리</td>
                            <td class="tl"><span class="txt-overflow">질문을 입력합니다. 질문을 입력합니다.</span></td>
                            <td>홍길동</td>
                            <td>2023-11-04 01:53:48</td>
                            <td>8</td>
                        </tr>
                        </tbody>--%>
                    </table>
                </div>
                <!-- /grid-wrap -->

                <!-- pagination START -->
                <div class="pagination"></div>
                <!-- /pagination END -->

                <div class="btn-wrap right mt10">
                    <c:if test="${userAuthor =='admin'}">
                        <button type="button" class="btn btn-page navy" onclick="fnProcess()">FAQ 등록</button>
                    </c:if>
                </div>
            </div>
            <!-- /result-wrap -->
        </div>
        <!-- .cont-wrap -->
    </div>
    <!-- /container END -->
</body>
</html>
