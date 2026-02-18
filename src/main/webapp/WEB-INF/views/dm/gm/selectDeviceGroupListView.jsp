<%--
    파일명    : selectDeviceGroupListView.jsp
    프로그램명 : 기기 그룹 관리 목록 조회
    설 명     : 기기 그룹 목록을 조회하는 화면
    작성자    : 송백호
    작성일    : 2025.03.19
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<style>
    /* Don't show Table Header Checkbox Area Ordering */
    .no-sort > .dt-column-order {
        display: none;
    }
    .gray-box {
      display: block;
      height: auto;
    }
</style>

<div class="cont-wrap half-wrap">
    <div class="cont">
        <form class="search-form" id="searchGroupFrm" name="searchGroupFrm" method="post">
            <input type="hidden" name="pageIndex" id="grpPageIndex" value="<c:out value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}"/>"/>
            <input type="hidden" name="pageUnit" id="grpPageUnit" value="<c:out value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>"/>
            <div class="search-form-rows flex">
                <div class="row flex align-items-center">
                    <div class="flex jc-start put-label">
                        <label class="flex" for="">검색</label>
                    </div>
                    <div class="flex jc-start gap5">
                        <div class="flex gap5">
                            <select class="put-basic put-select size-100" name="searchCondition" id="searchCondition">
                                <option value="">전체</option>
                                <option value="1">서비스이름</option>
                                <option value="2">기기그룹이름</option>
                            </select>
                            <input type="text" class="put-basic put-txt" name="searchKeyword" id="searchKeyword" placeholder="검색어를 입력하세요" value="<c:out value="${searchVO.searchKeyword}"/>"/>
                            <button type="button" class="btn btn-basic blue btn-search" onclick="fnGrpSearch();">검색</button>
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
                        <select class="put-basic put-select min-w110" name="pageUnitSel" id="grpPageUnitSel" onchange="fnGrpSearch();">
                            <option value="10"<c:out value="${(empty searchVO.pageUnit or searchVO.pageUnit eq 10) ? ' selected' : ''}"/>>10개씩</option>
                            <option value="25"<c:out value="${searchVO.pageUnit eq 25 ? ' selected' : ''}"/>>25개씩</option>
                            <option value="50"<c:out value="${searchVO.pageUnit eq 50 ? ' selected' : ''}"/>>50개씩</option>
                        </select>
                    </div>
                </div>
            </div>
            <!-- /result-top -->

            <div class="grid-wrap">
                <table class="grid-list-a" id="groupGrid"></table>
                <%--<table class="grid-list-a">
                    <colgroup>
                        <col/>
                        <col/>
                        <col/>
                        <col/>
                    </colgroup>
                    <thead>
                    <tr class="lg-pad">
                        <th>
                            <div class="check-wrap">
                            <span>
                              <input type="checkbox" name="" id="chk-all" class="put-check"/>
                              <label for="chk-all" class="check-label"></label>
                            </span>
                            </div>
                        </th>
                        <th>서비스</th>
                        <th>기기그룹</th>
                        <th>기기 수</th>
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
                        <td>조리실 센서시설</td>
                        <td>흡기 모터 그룹</td>
                        <td>80</td>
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
                        <td>조리실 센서시설</td>
                        <td>배기 모터 그룹</td>
                        <td>100</td>
                    </tr>
                    <tr>
                        <td>
                            <div class="check-wrap">
                            <span>
                              <input type="checkbox" name="" id="chk-3" class="put-check"/>
                              <label for="chk-3" class="check-label"></label>
                            </span>
                            </div>
                        </td>
                        <td>조리실 센서시설</td>
                        <td>CO2 그룹</td>
                        <td>20</td>
                    </tr>
                    </tbody>
                </table>--%>
            </div>
            <!-- /grid-wrap -->

            <!-- pagination START -->
            <div class="pagination" id="grpPagination"></div>
            <!-- /pagination END -->

            <div class="btn-wrap right gap10 mt10">
                <button type="button" id="updateDeviceGroupBtn" class="btn btn-section edit off" onclick="fnDvcGroupPop(this);">수정</button>
                <!-- 레이어팝업 오픈 버튼 -->
                <button type="button" id="createDeviceGroupBtn" class="btn btn-section off" onclick="fnDvcGroupPop(this);">등록</button>
            </div>
        </div>
        <!-- /result-wrap -->
    </div>
    <!-- /cont -->

    <div class="cont">
        <form id="searchGroupDeviceFrm" name="searchGroupDeviceFrm" method="post">
            <input type="hidden" name="srvcId" value=""/>
            <input type="hidden" name="dvcGroupId" value=""/>
            <input type="hidden" name="pageIndex" id="dvcPageIndex" value="<c:out value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}"/>"/>
            <input type="hidden" name="pageUnit" id="dvcPageUnit" value="<c:out value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>"/>
            <input type="hidden" id="bscGroupYn" value="N"/>
        </form>
        <div class="gray-box">
            <h3 class="title-lv3" id="dvcGroupTitleEl">기기 목록</h3>
            <div class="result-wrap">
                <div class="result-top jc-end">
                    <div class="table-info">
                        <div class="flex info-wrap" style="display: none;">
                            <h5 class="tit">보기</h5>
                            <select class="put-basic put-select min-w110" name="pageUnitSel" id="dvcPageUnitSel" onchange="fnDvcSearch();">
                                <option value="10"<c:out value="${(empty searchVO.pageUnit or searchVO.pageUnit eq 10) ? ' selected' : ''}"/>>10개씩</option>
                                <option value="25"<c:out value="${searchVO.pageUnit eq 25 ? ' selected' : ''}"/>>25개씩</option>
                                <option value="50"<c:out value="${searchVO.pageUnit eq 50 ? ' selected' : ''}"/>>50개씩</option>
                            </select>
                        </div>
                    </div>
                </div>
                <!-- /result-top -->

                <div class="grid-wrap">
                    <div class="input-form">
                        <table class="grid-list-b type3 td-center" id="dvcGrid"></table>
                        <%--<table class="grid-list-b type3 td-center">
                            <colgroup>
                                <col/>
                                <col width="40%"/>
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
                                <th>기기 ID</th>
                                <th>기기 이름</th>
                            </tr>
                            </thead>
                            <tbody>
                            <tr>
                                <td>
                                    <div class="check-wrap">
                                <span>
                                  <input type="checkbox" name="" id="chk-21" class="put-check"/>
                                  <label for="chk-21" class="check-label"></label>
                                </span>
                                    </div>
                                </td>
                                <td>DOP-PSLMS23-355287110168956</td>
                                <td>기기명</td>
                            </tr>
                            <tr>
                                <td>
                                    <div class="check-wrap">
                                <span>
                                  <input type="checkbox" name="" id="chk-22" class="put-check"/>
                                  <label for="chk-22" class="check-label"></label>
                                </span>
                                    </div>
                                </td>
                                <td>DOP-PSLMS23-355287110168956</td>
                                <td>기기명</td>
                            </tr>
                            <tr>
                                <td>
                                    <div class="check-wrap">
                                <span>
                                  <input type="checkbox" name="" id="chk-23" class="put-check"/>
                                  <label for="chk-23" class="check-label"></label>
                                </span>
                                    </div>
                                </td>
                                <td>DOP-PSLMS23-355287110168956</td>
                                <td>기기명</td>
                            </tr>
                            <tr>
                                <td>
                                    <div class="check-wrap">
                                <span>
                                  <input type="checkbox" name="" id="chk-24" class="put-check"/>
                                  <label for="chk-24" class="check-label"></label>
                                </span>
                                    </div>
                                </td>
                                <td>DOP-PSLMS23-355287110168956</td>
                                <td>기기명</td>
                            </tr>
                            </tbody>
                        </table>--%>
                    </div>
                </div>
                <!-- /grid-wrap -->

                <!-- pagination START -->
                <div class="pagination" id="dvcPagination"></div>
                <!-- /pagination END -->

                <%-- TODO: 등록 버튼 활용되는거에 따라 로직 구현해야함 --%>
                <%--<div class="btn-wrap right gap10 mt10">
                    <button type="button" class="btn btn-section">등록</button>
                </div>--%>
            </div>
            <!-- /result-wrap -->
        </div>
    </div>
    <!-- /cont -->
</div>
<!-- .cont-wrap -->
<!-- 모달(레이어) 팝업 : 기본크기 -->
<article class="modal-wrap layerpop1">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="<c:out value="${contextPath}/static/img/modal-logo.png"/>" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body" id="processGrpFrm" name="processGrpFrm">
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3" id="modalTitleEl">기기 그룹 등록</h3>
                    <p class="required-ment">필수입력</p>
                </div>
                <input type="hidden" name="bscGroupYn" value="N"/>
                <input type="hidden" name="dvcGroupId" value=""/>
                <input type="hidden" name="saveSe" value=""/>
                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="16%"/>
                            <col width=""/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th class="va-m"><label for="" class="">서비스</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <select class="put-basic put-select size-230" name="srvcId" id="selSrvcId">
                                        <option value="">선택</option>
                                        <c:forEach items="${serviceList}" var="item">
                                            <option value="<c:out value="${item.srvcId}"/>"><c:out value="${item.srvcNm}"/></option>
                                        </c:forEach>
                                    </select>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th class="va-m"><label for="" class="flex required">기기 그룹 이름</label></th>
                            <td>
                                <div class="flex jc-start gap5">
                                    <input type="text" name="dvcGroupNm" class="put-basic put-txt size-230" placeholder="" value="" onchange="fnChangeDuplicate()"/>
                                    <input type="hidden" name="chkDuplicateNm" value="N"/>
                                    <button type="button" class="btn btn-put" onclick="fnCheckDuplicate();">중복확인</button>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /modal-cont -->
        </form>

        <footer class="modal-footer btn-wrap center gap10">
            <button type="button" class="btn btn-page gray btn-close">취소</button>
            <button type="button" id="modalPrcsBtn" class="btn btn-page navy" onclick="fnProcess();">등록</button>
        </footer>
    </div>
</article>

<script>
    //기본 모달팝업
    // let pop1 = modalpopUp($('.layerpop1'), $('.btn-popopen1'));

    sessionStorage.setItem("contextpath", "${pageContext.request.contextPath}");
    var grpDataTable;
    var dvcDataTable;

    $(document).ready(function() {
        fnInit();
        cm.fnLoading(false);

        $(".search-form input").on("keyup", function(event) {
            if (event.keyCode === 13) {
                fnGrpSearch();
            }
        });

        $('.search-form').on('submit', function(event) {
            event.preventDefault();
        });
    });

    // dataTable 초기 세팅
    function fnInit() {
        // 기기 그룹 데이터 테이블 설정
        grpDataTable = new DataTable('#groupGrid', {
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
                    data:null,
                    title: `<div class="check-wrap">
                                <span>
                                    <input type="checkbox" id="selectGrpAll" class="put-check" onclick="fnSelectAll(this);"/>
                                    <label for="selectGrpAll" class="check-label"></label>
                                </span>
                            </div>`,
                    render: function (data, type, row) {
                        let html = '';
                        if (row.bscGroupYn != 'Y') {
                            html = `<div class="check-wrap">
                                        <span>
                                            <input type="checkbox" name="" id="\${row.dvcGroupId}" onclick="fnSelectValid(this);" class="put-check"/>
                                            <label for="\${row.dvcGroupId}" class="check-label"></label>
                                        </span>
                                    </div>`;
                        }
                        return html;
                    },
                },
                {data:'srvcNm', title: '서비스'},
                {data:'dvcGroupNm', title: '기기그룹'},
                {data:'dvcCnt', title: '기기 수'},
            ],
            columnDefs: [
                {targets:0, className:'dt-head-center dt-body-center no-sort', orderable: false},
                {targets:1, className:'dt-head-center dt-body-center'},
                {targets:2, className:'dt-head-center dt-body-center'},
                {targets:3, className:'dt-head-center dt-body-center'},
            ]
        });

        // 기기 그룹
        grpDataTable.on('click', 'tbody tr', (e) => {
            if (!(e.target.tagName == 'LABEL' || (e.target.tagName == 'INPUT' && e.target.type == 'checkbox'))) {
                var grpData = grpDataTable.row(e.currentTarget).data();
                document.querySelector('input[name="srvcId"]').value = grpData.srvcId;
                document.querySelector('input[name="dvcGroupId"]').value = grpData.dvcGroupId;
                document.querySelector('#dvcGroupTitleEl').innerText = `[\${grpData.srvcNm}] [\${grpData.dvcGroupNm}] 기기 목록`;
                document.querySelector('#bscGroupYn').value = grpData.bscGroupYn;
                document.querySelector('#dvcPageIndex').value = 1;
                fnDvcSearch();
            }
        });

        fnSelectGrpList();

        // 기기 데이터 테이블 설정
        dvcDataTable = new DataTable('#dvcGrid', {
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
                    data:null,
                    title: `<div class="check-wrap">
                                <span>
                                    <input type="checkbox" id="selectDvcAll" class="put-check" onclick="fnSelectAll(this);"/>
                                    <label for="selectDvcAll" class="check-label"></label>
                                </span>
                            </div>`,
                    render: function (data, type, row) {
                        let html = '';
                        let bscGroupYn = document.querySelector('#bscGroupYn').value;
                        if (bscGroupYn == 'N') {
                            html = `<div class="check-wrap">
                                        <span>
                                            <input type="checkbox" name="" id="\${row.dvcId}" onclick="fnSelectValid(this);" class="put-check"/>
                                            <label for="\${row.dvcId}" class="check-label"></label>
                                        </span>
                                    </div>`;
                        }
                        return html;
                    },
                },
                {data:'dvcId', title: '기기ID'},
                {data:'dvcNm', title: '기기이름'},
            ],
            columnDefs: [
                {targets:0, className:'dt-head-center dt-body-center no-sort', orderable: false, width: '5%'},
                {targets:1, className:'dt-head-center dt-body-center'},
                {targets:2, className:'dt-head-center dt-body-center'},
            ]
        });
    }

    // 기기 그룹 목록 조회
    function fnSelectGrpList() {
        $('#grpPageUnit').val($('#grpPageUnitSel option:selected').val());
        document.querySelector('input[id="selectGrpAll"]').checked = false;

        cm.ajax(
            {
                url: "<c:url value='/dm/gm/selectDeviceGroupListAjax.do'/>",
                data: $(document.searchGroupFrm).serialize()
            },
            function (result) {
                // var resultCnt = result.resultCnt ? result.resultCnt : 0;
                // var currentPageNo = result.paginationInfo?.currentPageNo ? result.paginationInfo.currentPageNo : 0;
                // var totalPageCount = result.paginationInfo?.totalPageCount ? result.paginationInfo.totalPageCount : 0;

                $("#grpPagination").html(result.pagination);

                grpDataTable.clear();
                grpDataTable.rows.add(result.resultList);
                grpDataTable.draw();
            }
        );
    }

    // 기기 그룹 목록 조회 페이징 함수
    function fnGrpPaging(pageNo) {
        document.searchGroupFrm.pageIndex.value = pageNo;

        fnSelectGrpList();
    }

    // 기기 그룹 내 기기 목록 조회 페이징 함수
    function fnDvcPaging(pageNo) {
        document.searchGroupDeviceFrm.pageIndex.value = pageNo;

        fnSelectDvcList();
    }

    // 기기 그룹 목록 조회 내 검색
    function fnGrpSearch() {
        document.searchGroupFrm.pageIndex.value = 1;

        fnSelectGrpList();
    }

    // 기기 그룹 내 기기 목록 조회
    function fnDvcSearch(pageNo = 1) {
        document.searchGroupDeviceFrm.pageIndex.value = pageNo;

        fnSelectDvcList();
    }

    // 기기 그룹 내 기기 목록 조회
    function fnSelectDvcList() {
        $('#dvcPageUnit').val($('#dvcPageUnitSel option:selected').val());
        document.querySelector('input[id="selectDvcAll"]').checked = false;

        cm.ajax(
            {
                url: "<c:url value='/dm/gm/selectGroupDeviceListAjax.do'/>",
                data: $(document.searchGroupDeviceFrm).serialize()
            },
            function (result) {
                // var resultCnt = result.resultCnt ? result.resultCnt : 0;
                // var currentPageNo = result.paginationInfo?.currentPageNo ? result.paginationInfo.currentPageNo : 0;
                // var totalPageCount = result.paginationInfo?.totalPageCount ? result.paginationInfo.totalPageCount : 0;

                $("#dvcPagination").html(result.pagination);

                dvcDataTable.clear();
                dvcDataTable.rows.add(result.resultList);
                dvcDataTable.draw();
            }
        );
    }

    // 목록 내 전체 선택/해제 checkbox
    function fnSelectAll(el) {
        let tableEl = el.closest('table');
        let inputEls = tableEl.querySelectorAll('input[type="checkbox"]');

        inputEls.forEach((innerEl) => {
            innerEl.checked = el.checked;
        });
    }

    // 목록 내 checkbox 체크/해제 시 전체 선택/해제인지 확인
    function fnSelectValid(el) {
        let tableEl = el.closest('table');
        let allCheckEl = tableEl.querySelector('tr input[type="checkbox"]');
        let inputEls = tableEl.querySelectorAll('tbody input[type="checkbox"]');

        let checkValid = true;
        inputEls.forEach((el) => {
            if (!el.checked) {
                checkValid = false;
            }
        });

        allCheckEl.checked = checkValid;
    }

    // 기기 그룹 등록/수정 버튼 클릭 시
    function fnDvcGroupPop(btnEl) {
        const anypop = $('.layerpop1');
        const popBtn = $(btnEl);
        const editBool = popBtn.hasClass('edit');
        let checkEls = document.querySelectorAll('#groupGrid tbody input[type="checkbox"]:checked');

        if (editBool) {
            if (checkEls && checkEls.length == 0) {
                alert('수정할 기기 그룹을 선택해주세요.');
                return false;
            } else if (checkEls && checkEls.length > 1) {
                alert('수정할 기기 그룹을 1가지만 선택해주세요.');
                return false;
            }
        }

        const popcloseBtns = anypop.find('.btn-close');

        //btn position
        let btnPositon = popBtn;

        // 모달을 열 때 모든 인풋 값을 초기화
        $('.modal-body input[type="text"]').val('');
        $('.modal-body input[name="dvcGroupId"]').val('');
        $('.modal-body select[name="srvcId"] option').prop('disabled', '');

        if (editBool) {
            let resultVO = fnGetDeviceGroup(checkEls[0].id);
            if (!resultVO) {
                return false;
            }

            $('.modal-body input[name="dvcGroupId"]').val(resultVO.dvcGroupId);
            $('.modal-body select[name="srvcId"]').val(resultVO.srvcId).prop("selected", true);
            $('.modal-body select[name="srvcId"] option').not(':selected').prop('disabled', 'disabled');
            $('.modal-body input[name="dvcGroupNm"]').val(resultVO.dvcGroupNm);
            $('.modal-body input[name="chkDuplicateNm"]').val('Y');
            $('.modal-body input[name="saveSe"]').val('U');
            document.querySelector('#modalTitleEl').innerText = '기기 그룹 수정';
            document.querySelector('#modalPrcsBtn').innerText = '수정';
        } else {
            $('.modal-body select[name="srvcId"] option:eq(0)').prop('selected', true);
            $('.modal-body input[name="chkDuplicateNm"]').val('N');
            $('.modal-body input[name="saveSe"]').val('C');
            document.querySelector('#modalTitleEl').innerText = '기기 그룹 등록';
            document.querySelector('#modalPrcsBtn').innerText = '등록';
        }

        if (!popBtn.hasClass('on')) {
            popBtn.addClass('on').removeClass('off');
            anypop.attr('tabindex', 0).fadeIn().focus();
        }

        $('body').addClass('scrollLock');

        // popup close
        $(popcloseBtns).each((_, popcloseBtn) => {
            $(popcloseBtn).on('click', function () {
                anypop.fadeOut().addClass('off');
                popBtn.removeClass('on').addClass('off');

                // web page scroll lock off
                $('body').removeClass('scrollLock');

                btnPositon.focus();
            });
        });
    }

    // 기기 그룹 상세 조회
    function fnGetDeviceGroup(dvcGroupId) {
        let deviceGroupManageVO = {
            'dvcGroupId': dvcGroupId,
        }
        let resultVO = null;
        cm.ajax({
            url: '<c:url value="/dm/gm/selectDeviceGroupAjax.do"/>',
            data: JSON.stringify(deviceGroupManageVO),
            contentType : "application/json; charset=utf-8",
            async: false,
        }, function (result) {
            if (result.status === 'SUCCESS') {
                resultVO = result.result;
            } else {
                alert(result.message);
            }
        });

        return resultVO;
    }

    // 기기 그룹 이름이 변경될 때 중복체크 유무 값 변경
    function fnChangeDuplicate() {
        document.querySelector('input[name="chkDuplicateNm"]').value = 'N';
    }

    // 기기 그룹 이름 중복체크
    function fnCheckDuplicate() {
        let duplicateEl = document.querySelector('input[name="chkDuplicateNm"]');
        let srvcId = $('.modal-body select[name="srvcId"] option:selected').val() ?? '';
        if (!srvcId) {
            alert('서비스를 먼저 선택해주세요.');
            return false;
        }
        let dvcGroupId = $('.modal-body input[name="dvcGroupId"]').val() ?? '';
        let dvcGroupNm = $('.modal-body input[name="dvcGroupNm"]').val();

        if (dvcGroupNm.trim() === '') {
            alert('기기 그룹 이름은 필수로 입력되어야 합니다.');
            return;
        }

        let checkData = {
            'srvcId': srvcId,
            'dvcGroupId': dvcGroupId,
            'dvcGroupNm': dvcGroupNm,
        }

        cm.ajax({
            url: "<c:url value='/dm/gm/checkDuplicateAjax.do'/>",
            data: JSON.stringify(checkData),
            contentType: "application/json",
        }, function (result) {
            let msg = '';
            if (result.status === 'SUCCESS') {
                msg = '<spring:message code="cm.cm.check.duplicate.ok" arguments="기기 그룹"/>';
            } else if (result.status === 'DUPLICATE') {
                msg = '<spring:message code="cm.cm.check.duplicate.no" arguments="기기 그룹"/>';
            } else {
                msg = '<spring:message code="fail.common.msg" arguments="기기 그룹"/>';
            }
            alert(msg);
            duplicateEl.value = (result.status === 'SUCCESS' ? 'Y' : 'N');
        });
    }

    // 기기 그룹 등록/수정
    function fnProcess() {
        if (!fnValid()) {
            return false;
        }
        let prcsForm = document.processGrpFrm;

        if (confirm("<spring:message code="process.confirm"/>")) {
            cm.ajax({
                url: "<c:url value='/dm/gm/processDeviceGroupAjax.do'/>",
                data: $(prcsForm).serialize(),
            }, fnProcessSuccess);
        }
    }

    // 기기 그룹 등록/수정 성공 시 실행
    function fnProcessSuccess(result) {
        if (result.status === 'SUCCESS') {
            alert('<spring:message code="process.confirm.success"/>');

            const anypop = $('.layerpop1');
            const popBtn = (result.deviceGroupManageVO.saveSe == 'C' ? $('#createDeviceGroupBtn') : $('#updateDeviceGroupBtn'));
            anypop.fadeOut().addClass('off');
            popBtn.removeClass('on').addClass('off');

            // web page scroll lock off
            $('body').removeClass('scrollLock');

            fnGrpSearch();
        } else {
            alert(result.message);
            return false;
        }
    }

    // 기기 그룹 등록/수정 시 유효성 검사
    function fnValid() {
        let duplicateVal = document.querySelector('input[name="chkDuplicateNm"]').value;
        let srvcId = $('.modal-body select[name="srvcId"] option:selected').val();
        // let dvcGroupId = $('.modal-body input[name="dvcGroupId"]').val();
        let dvcGroupNm = $('.modal-body input[name="dvcGroupNm"]').val();
        // let bscGroupYn = $('.modal-body input[name="bscGroupYn"]').val();

        if (!dvcGroupNm.trim()) {
            alert('기기 그룹 이름은 필수 항목입니다.');
            return false;
        }

        if (duplicateVal !== 'Y') {
            alert('기기 그룹 이름은 중복체크가 필수입니다.');
            return false;
        }

        if (!srvcId) {
            alert('서비스를 선택해주세요.');
            return false;
        }

        return true;
    }

    // 기기 그룹 리스트 삭제
    function fnDeleteList() {
        let tableEl = document.getElementById('groupGrid');
        let inputEls = tableEl.querySelectorAll('tbody input[type="checkbox"]:checked');
        if (inputEls.length > 0) {
            if (confirm('<spring:message code="delete.confirm"/>')) {
                let deleteDeviceGroupList = [];
                inputEls.forEach((inputEl) => {
                    let deleteDeviceGroupVO = {
                        'dvcGroupId': inputEl.id,
                    }
                    deleteDeviceGroupList.push(deleteDeviceGroupVO);
                });

                cm.ajax({
                    url: '<c:url value="/dm/gm/deleteDeviceGroupListAjax.do"/>',
                    data: JSON.stringify(deleteDeviceGroupList),
                    contentType : "application/json; charset=utf-8"
                }, fnDeleteSuccess);
            }
        } else {
            alert('<spring:message code="delete.noData.selected"/>');
            return false;
        }
    }

    // 기기 그룹 리스트 삭제 성공 시
    function fnDeleteSuccess(result) {
        if (result.status === 'SUCCESS') {
            alert('<spring:message code="delete.confirm.success"/>');
            fnGrpSearch();
        } else {
            alert(result.message);
        }
    }
    function fnExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: '/dm/gm/downloadDeviceGroupExcelAjax.do',
            type: 'POST',
            data: $(document.searchGroupFrm).serialize(),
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
                downloadLink.download = `기기그룹목록_\${currentDate}.xlsx`;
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
