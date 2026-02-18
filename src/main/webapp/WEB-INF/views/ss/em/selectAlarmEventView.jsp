<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<div class="cont-wrap">
    <h2 class="title-lv2"><c:out value="${result.ntcnNm}"/></h2>

    <form id="frm" name="frm" method="post">
        <input type="hidden" name="srvcNtcnId" value="<c:out value="${result.srvcNtcnId}" />"/>
        <input type="hidden" name="useYn" value="<c:out value="${result.useYn}" />"/>
        <input type="hidden" name="pageIndex" value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}">
        <input type="hidden" name="pageUnit" value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>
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
                    <tr>
                        <th>서비스 이름</th>
                        <td><c:out value="${result.srvcNm}"/></td>
                        <th>알람(이벤트) 이름</th>
                        <td><c:out value="${result.ntcnNm}"/></td>
                        <th>사용기간제한</th>
                        <c:choose>
                            <c:when test='${result.prdLmtYn eq "Y"}'>
                                <td><span class="legend normal">사용</span></td>
                            </c:when>
                            <c:otherwise>
                                <td><span class="legend not">미사용</span></td>
                            </c:otherwise>
                        </c:choose>
                    </tr>
                    <tr>
                        <th>사용기간</th>
                        <c:choose>
                            <c:when test='${result.prdLmtYn eq "Y"}'>
                                <td><c:out value="${result.bgngYmd}"/> ~ <c:out value="${result.endYmd}"/></td>
                            </c:when>
                            <c:otherwise>
                                <td>반복</td>
                            </c:otherwise>
                        </c:choose>
                        <th>알람(이벤트) 요일</th>
                        <td>
                            <c:forEach var="item" items="${result.alarmEventDowVOList}" varStatus="status">
                                <c:out value="${item.comCdNm}"/><c:if test="${!status.last}">, </c:if>
                            </c:forEach>
                        </td>
                        <th></th>
                        <td></td>
                    </tr>
                    <tr>
                        <th>생성 날짜</th>
                        <td><c:out value="${result.regDt}"/></td>
                        <th>수정 날짜</th>
                        <td><c:out value="${result.mdfcnDt}"/></td>
                        <th></th>
                        <td></td>
                    </tr>
                    </tbody>
                </table>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">알람(이벤트) 설정</h3>

                <table class="grid-list-b">
                    <colgroup>
                        <col width="8%"/>
                        <col/>
                    </colgroup>
                    <tbody>
                    <tr>
                        <th>대상</th>
                        <td>
                            <c:choose>
                                <c:when test='${fn:length(result.alarmEventTargetUserManageVOList) == 1}'>
                                    <c:out value="${result.alarmEventTargetUserManageVOList[0].userNm}"/>
                                    (<c:out value='${result.alarmEventTargetUserManageVOList[0].userId}'/>)
                                </c:when>
                                <c:otherwise>
                                    <div class="flex flex-wrap jc-start align-items-center">
                                        <c:out value="${result.alarmEventTargetUserManageVOList[0].userNm}"/>
                                        (<c:out value="${result.alarmEventTargetUserManageVOList[0].userId}"/>)
                                        외 ${fn:length(result.alarmEventTargetUserManageVOList) - 1} 명
                                        <button type="button" class="btn btn-put ml10" onclick="selectPop(this, '.layerpop2')">
                                            전체
                                        </button>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <th></th>
                        <td></td>
                    </tr>
                    <tr>
                        <th>메시지 설정</th>
                        <td><c:out value="${result.msgStng}"/></td>
                        <th></th>
                        <td></td>
                    </tr>
                    <tr>
                        <th>메시지 수신 유형</th>
                        <td>
                            <c:if test='${result.sysNtcnRcptnYn eq "Y"}'>
                                <span class="legend normal">시스템 알림</span>
                            </c:if>
                            <c:if test='${result.emlRcptnYn eq "Y"}'>
                                <span class="legend normal">E-MAIL</span>
                            </c:if>
                            <c:if test='${result.smsRcptnYn eq "Y"}'>
                                <span class="legend normal">SMS</span>
                            </c:if>
                            <c:if test='${result.urlRcptnYn eq "Y"}'>
                                <span class="legend normal">URL</span>
                            </c:if>
                        </td>
                        <c:choose>
                            <c:when test='${result.urlRcptnYn eq "Y"}'>
                                <th>수신 URL 목록</th>
                                <td>
                                    <c:forEach var="item" items="${result.alarmEventUrlVOList}" varStatus="status">
                                        <c:out value="${item.url}"/><c:if test="${!status.last}">, </c:if>
                                    </c:forEach>
                                </td>
                            </c:when>
                            <c:otherwise>
                                <th></th>
                                <td></td>
                            </c:otherwise>
                        </c:choose>
                    </tr>
                    <tr>
                        <th>수신 제한 설정</th>
                        <c:choose>
                            <c:when test='${result.rcptnLmtYn eq "Y"}'>
                                <td><span class="legend normal">사용</span></td>
                            </c:when>
                            <c:otherwise>
                                <td><span class="legend not">미사용</span></td>
                            </c:otherwise>
                        </c:choose>
                        <c:if test='${result.rcptnLmtYn eq "Y"}'>
                            <th>수신 제한 시간</th>
                            <td>
                                <c:out value="${result.rcptnLmtBgngHm}"/> ~ <c:out value="${result.rcptnLmtEndHm}"/>
                            </td>
                        </c:if>
                    </tr>
                    </tbody>
                </table>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">알람(이벤트) 조건</h3>
                <table class="grid-list-b">
                    <colgroup>
                        <col width="5%">
                    </colgroup>
                    <tbody>
                        <tr>
                            <th>대상</th>
                            <td>
                                <c:choose>
                                    <c:when test='${fn:length(result.alarmEventTargetDeviceManageVOList) == 1}'>
                                        <c:out value="${result.alarmEventTargetDeviceManageVOList[0].dvcNm}"/>
                                        (<c:out value='${result.alarmEventTargetDeviceManageVOList[0].dvcId}'/>)
                                    </c:when>
                                    <c:otherwise>
                                        <div class="flex flex-wrap jc-start align-items-center">
                                            <c:out value="${result.alarmEventTargetDeviceManageVOList[0].dvcNm}"/>
                                            (<c:out value="${result.alarmEventTargetDeviceManageVOList[0].dvcId}"/>)
                                            외 ${fn:length(result.alarmEventTargetDeviceManageVOList) - 1} 개
                                            <button type="button" class="btn btn-put ml10" onclick="selectPop(this, '.layerpop1')">
                                                전체
                                            </button>
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                        </tr>
                        <tr>
                            <th>설정 조건</th>
                            <td>
                                <c:forEach var="item" items="${result.alarmEventConditionManageVOList}" varStatus="status">
                                    <c:choose>
                                        <c:when test="${status.first}">
                                            <c:choose>
                                                <c:when test='${item.scpCd eq "EQL"}'>
                                                    <span class="color-blue">데이터 필드 <c:out value='${item.dataMdlFld}'/>의 값</span>
                                                    <c:out value='${item.endCondOpNm}'/>
                                                    <c:out value='${item.endCrtrVl}'/>
                                                </c:when>
                                                <c:when test='${item.scpCd eq "IN"}'>
                                                    <c:out value='${item.bgngCrtrVl}'/>
                                                    <c:out value='${item.startCondOpNm}'/>
                                                    <span class="color-blue">데이터 필드 : <c:out
                                                            value='${item.dataMdlFld}'/></span>
                                                    <c:out value='${item.endCondOpNm}'/>
                                                    <c:out value='${item.endCrtrVl}'/>
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="color-blue">데이터 필드 <c:out value='${item.dataMdlFld}'/>의 값</span>
                                                    <c:out value='${item.startCondOpNm}'/>
                                                    <c:out value='${item.bgngCrtrVl}'/>
                                                    <span class="color-blue">또는 데이터 필드 <c:out value='${item.dataMdlFld}'/>의 값</span>
                                                    <c:out value='${item.endCondOpNm}'/>
                                                    <c:out value='${item.endCrtrVl}'/>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="color-orange"><c:out value='${item.lgcOptiCd}'/></span>
                                            <c:choose>
                                                <c:when test='${item.scpCd eq "EQL"}'>
                                                    <span class="color-blue">데이터 필드 <c:out value='${item.dataMdlFld}'/>의 값</span>
                                                    <c:out value='${item.endCondOpNm}'/>
                                                    <c:out value='${item.endCrtrVl}'/>
                                                </c:when>
                                                <c:when test='${item.scpCd eq "IN"}'>
                                                    <c:out value='${item.bgngCrtrVl}'/>
                                                    <c:out value='${item.startCondOpNm}'/>
                                                    <span class="color-blue">데이터 필드 : <c:out value='${item.dataMdlFld}'/></span>
                                                    <c:out value='${item.endCondOpNm}'/>
                                                    <c:out value='${item.endCrtrVl}'/>
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="color-blue">데이터 필드 <c:out value='${item.dataMdlFld}'/>의 값</span>
                                                    <c:out value='${item.startCondOpNm}'/>
                                                    <c:out value='${item.bgngCrtrVl}'/>
                                                    <span class="color-blue">또는 데이터 필드 <c:out value='${item.dataMdlFld}'/>의 값</span>
                                                    <c:out value='${item.endCondOpNm}'/>
                                                    <c:out value='${item.endCrtrVl}'/>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:otherwise>
                                    </c:choose>
                                </c:forEach>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <!-- /cont -->

            <!-- /cont -->
            <div class="result-wrap">
                <div class="result-top">
                    <h3 class="title-lv3">알람(이벤트) 이력</h3>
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

                <div class="grid-wrap">
                    <table class="grid-list-b td-center" id="grid3">
                    </table>
                </div>
            </div>
            <!-- /cont -->
        </div>
    </form>
    <form id="moveFrm" name="moveFrm" method="post">
        <input type="hidden" name="srvcNtcnId" value="<c:out value="${result.srvcNtcnId}"/>"/>
        <input type="hidden" name="pageIndex" value="<c:out value="${result.pageIndex }"/>"/>
        <input type="hidden" name="pageUnit" value="<c:out value="${result.pageUnit }"/>"/>
        <input type="hidden" name="searchCondition" value="<c:out value="${result.searchCondition }"/>"/>
        <input type="hidden" name="searchKeyword" value="<c:out value="${result.searchKeyword }"/>"/>
    </form>
</div>
<!-- .cont-wrap -->

<div class="page-btn-wrap">
    <button type="button" class="btn btn-page red" onclick="fnDelete();">삭제</button>
    <button type="button" class="btn btn-page blue" onclick="fnMove('form');">수정</button>
    <button type="button" class="btn btn-page gray" onclick="fnMove('list');">목록</button>
</div>

<!-- 모달(레이어) 팝업 : 대상 선택 기본크기 -->
<article class="modal-wrap layerpop1">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>
        <form class="modal-body">
            <div class="cont">
                <div class="row flex mb5">
                    <div class="align-self-end">
                        <input type="text" class="put-basic put-txt" id="deviceSearch"
                               placeholder="기기 ID, 이름을 입력해 주세요."/>
                    </div>
                </div>
                <table class="grid-list-a" id="grid">
                    <thead>
                    <tr>
                        <th class="dt-head-center">기기 이름</th>
                        <th class="dt-head-center">기기 아이디</th>
                    </tr>
                    </thead>
                    <tbody id="popSelectDeviceBody">
                    <c:forEach var="item" items="${result.alarmEventTargetDeviceManageVOList}">
                        <tr>
                            <td class="dt-body-center"><c:out value='${item.dvcNm}'/></td>
                            <td class="dt-body-center"><c:out value='${item.dvcId}'/></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </form>
        <footer class="modal-footer btn-wrap center gap10">
            <button type="button" class="btn btn-page gray btn-close">닫기</button>
        </footer>
    </div>
</article>
<!-- 모달(레이어) 팝업 : 대상 선택 기본크기 -->
<article class="modal-wrap layerpop2">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>
        <form class="modal-body">
            <div class="cont">
                <div class="row flex mb5">
                    <div class="align-self-end">
                        <input type="text" class="put-basic put-txt" id="userSearch"
                               placeholder="사용자 ID, 이름을 입력해 주세요."/>
                    </div>
                </div>
                <table class="grid-list-a" id="grid2">
                    <thead>
                    <tr>
                        <th class="dt-head-center">사용자 이름</th>
                        <th class="dt-head-center">사용자 아이디</th>
                    </tr>
                    </thead>
                    <tbody id="popSelectUserBody">
                    <c:forEach var="item" items="${result.alarmEventTargetUserManageVOList}">
                        <tr>
                            <td class="dt-body-center"><c:out value='${item.userNm}'/></td>
                            <td class="dt-body-center"><c:out value='${item.userId}'/></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </form>
        <footer class="modal-footer btn-wrap center gap10">
            <button type="button" class="btn btn-page gray btn-close">닫기</button>
        </footer>
    </div>
</article>


<script type="text/javascript">

    let dataTable;
    let userDataTable;
    let alarmEventHistoryTable;

    $(document).ready(function () {
        fnInit();
        cm.fnLoading(false);
    });

    function fnInit() {
        dataTable = new DataTable('#grid', {
            searching: true,
            lengthChange: false,
            dom: 'lrt',
            paging: false,
            ordering: true,
            language: {
                info: '',
                infoEmpty: '',
                infoFiltered: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`,
                zeroRecords: '검색된 기기가 존재하지 않습니다.',
            }
        });

        $("#deviceSearch").on('keyup', function () {
            const keyword = this.value;
            dataTable.search(keyword).draw();
        });

        userDataTable = new DataTable('#grid2', {
            searching: true,
            lengthChange: false,
            dom: 'lrt',
            paging: false,
            ordering: true,
            language: {
                info: '',
                infoEmpty: '',
                infoFiltered: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`,
                zeroRecords: '검색된 사용자가 존재하지 않습니다.',
            }
        });

        $("#userSearch").on('keyup', function () {
            const keyword = this.value;
            userDataTable.search(keyword).draw();
        });

        // 페이지 유닛을 선택하여 검색한다.
        $("#pageUnit").on('change', function () {
            const length = parseInt($(this).val(), 10);
            alarmEventHistoryTable.page.len(length).draw();
        })

        alarmEventHistoryTable = new DataTable('#grid3', {
            searching: true,
            lengthChange:false,
            dom: 'lrtp',
            paging: true,
            order: [0, 'desc'],
            ordering:true,
            pageLength: 10,
            language: {
                info: '',
                infoEmpty: '',
                infoFiltered: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`,
                zeroRecords: '검색된 알람(이벤트) 이력이 존재하지 않습니다.'
            },
            columns: [
                {data: 'rnum', title: '번호'},
                {data: 'ntcnId', title: '알림아이디'},
                {data: 'ntcnTtl', title: '제목'},
                {
                    data: 'ntcnCn',
                    title: '내용',
                    render: function (data) {
                        const plainText = data.replace(/<[^>]*>?/gm, '');

                        if (plainText.length > 50) {
                            const short = plainText.substring(0, 40) + "...";
                            return `
                                <span class="ntcn-cn-text" onclick="toggleNtcnText(this)" data-full="\${plainText}"
                                data-short="\${short}">\${short}</span>
                            `;
                        }

                        return plainText;
                    }
                },
                {data: 'sndngMthdNm', title: '발송방법'},
                {data: 'regDt', title: '등록일시'}
            ],
            columnDefs: [
                {targets: 0, width: '5%', className: 'dt-head-center dt-body-center'},
                {targets: 1, width: '10%', className: 'dt-head-center dt-body-center'},
                {targets: 2, className: 'dt-head-center dt-body-center'},
                {targets: 3, className: 'dt-head-center dt-body-center'},
                {targets: 4, width: '10%', className: 'dt-head-center dt-body-center'},
                {targets: 5, width: '15%', className: 'dt-head-center dt-body-center'}
            ]
        })

        fnSelectList();
    }

    function fnMove(page) {
        if (page === 'list') {
            document.moveFrm.action = "<c:url value='/ss/em/selectAlarmEventListView.do'/>";
            // history.back();
        } else {
            document.moveFrm.action = "<c:url value='/ss/em/processAlarmEventView.do'/>";
        }
        document.moveFrm.submit();
    }

    // 삭제
    function fnDelete() {
        if (confirm("<spring:message code="delete.confirm"/>")) {
            $.ajax({
                url: "<c:url value='/ss/em/deleteAlarmEventAjax.do'/>",
                method: "POST",
                data: $(document.frm).serialize(),
                success: function (result) {
                    alert(result.message);
                    fnMove('list');
                }, error: function (result) {
                    alert(result.responseJSON.message);
                }
            });
        }
    }

    function selectPop(btnElem, popName) {
        const pop = $(popName);
        const popBtn = $(btnElem);

        const popCloseBtns = pop.find('.btn-close');

        let btnPosition = popBtn;

        // 모달을 열 때 인풋 값을 초기화
        $("#deviceSearch").val('');
        $("#userSearch").val('');

        if (!popBtn.hasClass('on')) {
            popBtn.addClass('on').removeClass('off');
            pop.attr('tabindex', 0).fadeIn().focus();
        }
        // web page scroll lock on
        $('body').addClass('scrollLock');

        // popup close
        $(popCloseBtns).each((_, popCloseBtns) => {
            $(popCloseBtns).on('click', function () {
                pop.fadeOut().addClass('off');
                popBtn.removeClass('on').addClass('off');

                // web page scroll lock off
                $('body').removeClass('scrollLock');

                btnPosition.focus();
            });
        });
    }

    function fnSelectList() {
        sessionStorage.setItem('targetDomain', '');	// 초기화
        <%--<security:authorize access="hasAnyRole('ROLE_ADMIN','ROLE_DOFCE')">
        sessionStorage.setItem('targetDomain', domain);	// 상세 페이지 이동용 타겟 도메인 저장
        </security:authorize>--%>
        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());
        dataTable.page.len($('#pageUnit option:selected').val()).draw();

        cm.ajax({
            url: "<c:url value="/ss/em/selectAlarmEventHistoryListAjax.do"/>",
            data: $(document.frm).serialize(),
        }, function (result) {
            alarmEventHistoryList = result.resultList;
            //게시물 건수 정보 설정
            var resultCnt = result.resultCnt ? result.resultCnt : 0;
            var currentPageNo = result.paginationInfo?.currentPageNo ? result.paginationInfo.currentPageNo : 0;
            var totalPageCount = result.paginationInfo?.totalPageCount ? result.paginationInfo.totalPageCount : 0;

            //페이징 설정
            // $(".pagination-wrap .pagination").html(result.pagination);
            $(".pagination").html(result.pagination);

            //데이터테이블 ROW 데이터 설정
            $.each(result.resultList, function (i, row) {
                row.rnum = cm.nullEscape(resultCnt - row.rnum + 1);
            });

            alarmEventHistoryTable.clear();
            alarmEventHistoryTable.rows.add(result.resultList);
            alarmEventHistoryTable.draw();
        });
    }

    function toggleNtcnText(elem) {
        const full = elem.getAttribute("data-full");
        const short = elem.getAttribute("data-short");

        if (elem.innerText === short) {
            elem.innerText = full;
        } else {
            elem.innerText = short;
        }
    }
</script>
