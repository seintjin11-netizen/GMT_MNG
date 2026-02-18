<%--
    파일명    : selectLinkedDetailView.jsp
    프로그램명 : 연계시스템 관리 상세 조회
    설 명     : 연계시스템 상세 조회하는 화면
    작성자    : 김영남
    작성일    : 2025.04.24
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

<script>
    var dataTable;

    $(document).ready(function () {
       fnInit();
    });

    // dataTable 초기 세팅
    function fnInit(){

        let targetTitle = '대상 ' + $('#targetTitle').val();

        //데이터 테이블 설정
        dataTable = new DataTable('#grid', {
            searching:false,
            lengthChange:false,
            dom: 'lifrtp',
            paging: false,
            ordering:false,
            language: {
                info: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`
            },
            columns: [
                {data:'apiExcnDt', title:'테스트 일시',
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
                {data:'apiTrgtId', title: targetTitle},
                {
                    data:'apiRspnsCd',
                    title:'결과',
                    render: function (apiRspnsCd, type, row) {

                        // 링크 버튼
                        let link = `
                            <button class="ml10" type="button" onclick="fnHistoryDetailView('\${row.linkApiHstryId}')">
                                <svg width="16" height="16" viewBox="0 0 16 16" fill="none" xmlns="http://www.w3.org/2000/svg">
                                    <path d="M14.2222 14.2222H1.77778V1.77778H8V0H1.77778C0.791111 0 0 0.8 0 1.77778V14.2222C0 15.2 0.791111 16 1.77778 16H14.2222C15.2 16 16 15.2 16 14.2222V8H14.2222V14.2222ZM9.77778 0V1.77778H12.9689L4.23111 10.5156L5.48444 11.7689L14.2222 3.03111V6.22222H16V0H9.77778Z" fill="#C4C3D9"/>
                                </svg>
                            </button>`;

                        if(apiRspnsCd) {
                            // 2xx응답
                            if (apiRspnsCd.startsWith('2')) {
                                return `<div class="flex align-items-center">
                                            <span class="legend normal icon-only" style="min-width: 3rem;"></span>
                                            <span class="ml5">성공(\${apiRspnsCd})</span>
                                            \${link}
                                        </div>`;
                            // 에러발생시
                            } else if (apiRspnsCd.startsWith('4') || apiRspnsCd.startsWith('5')) {
                                return `<div class="flex align-items-center">
                                            <span class="legend abnormal icon-only" style="min-width: 3rem;"></span>
                                            <span class="ml5">실패(\${apiRspnsCd})</span>
                                            \${link}
                                        </div>`;
                            // 그 외
                            } else {
                                return `<div class="flex align-items-center">
                                            <span class="legend not icon-only" style="min-width: 3rem;"></span>
                                            <span class="ml5">결측(\${apiRspnsCd})</span>
                                            \${link}
                                        </div>`;
                            }
                        }

                        // 응답코드 없으면
                        return `<div class="flex align-items-center">
                                    <span class="legend not icon-only" style="min-width: 3rem;"></span>
                                    <span class="ml5">결측</span>
                                    \${link}
                                </div>`;
                    }
                }
            ],
            columnDefs: [
                {targets:0, className:'dt-head-center dt-body-center no-sort', orderable: false},
                {targets:1, className:'dt-head-center dt-body-center'},
                {targets:2, width:'60%', className:'dt-head-center dt-body-center'}
            ],
            createdRow: function (row, data) {

            }
        });

        fnSelectList();	// selectList call
    }

    function fnPaging(pageNo) {
        document.frm.pageIndex.value = pageNo;

        fnSelectList();
    }

    function fnSearch() {
        document.frm.pageIndex.value = 1;

        fnSelectList();
    }

    function fnSelectList(){
        sessionStorage.setItem('targetDomain', '');	// 초기화
        $('#frm').find('#input[name="pageUnit"]').val($('#pageUnit option:selected').val());
        dataTable.page.len($('#pageUnit option:selected').val()).draw();

        cm.ajax(
            {
                url : "/lm/lm/selectLinkedHistoryListAjax.do",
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

    // 날짜 버튼 누르면 갱신
    function selectDate(day) {
        var today = new Date();
        var pastDate = new Date();
        pastDate.setDate(today.getDate() - day);

        var yyyy1 = pastDate.getFullYear();
        var mm1 = pastDate.getMonth() + 1;
        var dd1 = pastDate.getDate();

        var yyyy2 = today.getFullYear();
        var mm2 = today.getMonth() + 1;
        var dd2 = today.getDate();

        dd1 = dd1 < 10 ? '0' + dd1 : dd1;
        dd2 = dd2 < 10 ? '0' + dd2 : dd2;
        mm1 = mm1 < 10 ? '0' + mm1 : mm1;
        mm2 = mm2 < 10 ? '0' + mm2 : mm2;

        var date1 = yyyy1 + '-' + mm1 + '-' + dd1;
        var date2 = yyyy2 + '-' + mm2 + '-' + dd2;

        $('input[name="searchBgnDt"]').val(date1);
        $('input[name="searchEndDt"]').val(date2);
    }

    // 테스트 이력 엑셀 다운로드
    function fnHistoryExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: '/lm/lm/downloadLinkedHistoryListExcelAjax.do',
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
                downloadLink.download = `연계시스템_테스트이력_\${currentDate}.xlsx`;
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

    // 삭제 버튼 클릭시
    function fnDelete() {
        if (confirm("<spring:message code="delete.confirm"/>")) {
            let deleteDataArr = [{linkApiId : document.frm.linkApiId.value}];

            $.ajax({
                url: "${contextPath}/lm/lm/deleteLinkedSystemListAjax.do",
                method: "POST",
                data: JSON.stringify(deleteDataArr),
                contentType: "application/json; charset=utf-8",
                success: function (result) {
                    if(result.status == 'SUCCESS'){
                        alert('<spring:message code="delete.confirm.success"/>');
                        fnMoveToList();
                    } else {
                        alert(result.message);
                    }
                }, error: function (result) {
                    alert(result.responseJSON.message);
                }
            });
        }
    }

    // 목록으로 이동
    function fnMoveToList() {
        document.listFrm.action = "<c:url value='/lm/lm/selectLinkedSystemView.do'/>";
        document.listFrm.submit();
    }

    // 수정으로 이동
    function fnMoveToProcess() {
        document.listFrm.action = "<c:url value='/lm/lm/processLinkedView.do'/>";
        document.listFrm.submit();
    }

    // 제어결과 미리보기 모달 열기
    function fnPreViewPop() {

        // 미리보기 가져와서 출력
        $('#preData').html(fnGetApiInfo());

        $('body').addClass('scrollLock');
        $('.layerpop1').attr('tabindex', 0).fadeIn().focus();

        // 닫기 이벤트 주기
        $('.layerpop1 .btn-close').each((_, popcloseBtn) => {
            $(popcloseBtn).on('click', function () {
                $('.layerpop1').fadeOut().addClass('off');
                //popBtn.removeClass('on').addClass('off');
                $('body').removeClass('scrollLock');
                //btnPositon.focus();
            });
        });
    }

    // 결과보기 모달 열기
    function fnResViewPop() {

        // URL, 파라미터 가져와서 조합
        let url = $('#linkApiUrl').val();
        let params = $('#hdrTbody').find('tr');
        $.each(params, function(i, param){
            if(i === 0) {
                url += '?';
            } else {
                url += '&';
            }
            let key = $(param).find('td').eq(0).text();
            let value = $(param).find('td').eq(3).find('input').val();
            url += `\${key}=\${value}`;
        });

        // 새창에서 띄우기
        window.open(url, '_blank');

        // ajax로 호출 후 결과 db로 담기 (백엔드 프록시 사용)
        let mthd = $('#linkApiMthdSeNm').val();
        $.ajax({
            url: "${contextPath}/lm/lm/callExternalApiProxyAjax.do",
            type: 'GET',
            data: {
                targetUrl: url,
                method: mthd
            },
            success: function(result, textStatus, xhr) {
                console.log(url, "로 API 호출 성공:", result);

                if(result.status === 'FAIL') {
                    alert("API 호출 실패: " + result.message);
                    return;
                }

                let data = result.responseBody;
                let responseCode = result.responseCode;

                // 대상 ID 추출 (URL 마지막 부분)
                let targetIndex = $('#linkApiUrl').val().split('/').length - 1;
                let target = $('#linkApiUrl').val().split('/')[targetIndex];

                // 호출 내역 생성
                let apiDmndCn = fnGetApiInfo();
                if(!apiDmndCn) return; // 필수값 체크 실패시 중단

                // 응답 헤더 포맷팅
                let headersText = "";
                if(result.responseHeaders) {
                    for(let key in result.responseHeaders) {
                        headersText += key + ": " + result.responseHeaders[key] + "\n";
                    }
                }

                // 결과 텍스트 생성 (성공)
                let resText = "<pre>" +
                                  "status: " + responseCode + "\n" +
                                  headersText + "\n" +
                                  data +
                               "</pre>";

                // DB에 테스트 이력 저장
                let hstryData = {
                    linkApiId: document.frm.linkApiId.value,
                    apiTrgtId: target,
                    apiDmndCn: apiDmndCn,
                    apiRspnsCd: responseCode,
                    apiRslt: resText
                };

                $.ajax({
                    url: "${contextPath}/lm/lm/processLinkedSystemHstryAjax.do",
                    method: "POST",
                    data: JSON.stringify(hstryData),
                    contentType: "application/json; charset=utf-8",
                    success: function(result) {
                        console.log("테스트 이력 저장 완료");
                        fnSearch();
                    },
                    error: function(result) {
                        console.log("테스트 이력 저장 실패:", result.responseJSON.message);
                        alert("테스트 이력 저장에 실패했습니다.");
                    }
                });
            },
            error: function(xhr) {
                console.log(url, "로 프록시 호출 자체 실패:", xhr);
            }
        });
    }

    // 연계시스템 API 성공적으로 호출시
    function fnRenderAjaxResult(xhr, data, textStatus){

        // 모달 열기
        $('body').addClass('scrollLock');
        $('.layerpop2').attr('tabindex', 0).fadeIn().focus();

        // 닫기 이벤트 주기
        $('.layerpop2 .btn-close').each((_, popcloseBtn) => {
            $(popcloseBtn).on('click', function () {
                $('.layerpop2').fadeOut().addClass('off');
                //popBtn.removeClass('on').addClass('off');
                $('body').removeClass('scrollLock');
                //btnPositon.focus();
            });
        });

        let trData = $('#resTable').find('tr');

        // 테스트 일시 갱신
        let currentTime = new Date();
        let testDt = currentTime.getFullYear() + '-' + (currentTime.getMonth() + 1).toString().padStart(2, '0') + '-' + currentTime.getDate().toString().padStart(2, '0') + ' ' + currentTime.getHours().toString().padStart(2, '0') + ':' + currentTime.getMinutes().toString().padStart(2, '0') + ':' + currentTime.getSeconds().toString().padStart(2, '0');
        $(trData).eq(0).find('td').eq(0).text(testDt);

        // 대상 서비스(기기) 갱신
        let targetIndex = $('#linkApiUrl').val().split('/').length - 1;
        let target = $('#linkApiUrl').val().split('/')[targetIndex];

        if($('#targetTitle').val() == 'SVS'){
            $(trData).eq(1).find('th').eq(0).text("대상 서비스");
        } else {
            $(trData).eq(1).find('th').eq(0).text("대상 기기");
        }
        $(trData).eq(1).find('td').eq(0).text(target);

        // 호출내역 가져오기
        $('#resData').html(fnGetApiInfo());

        // 성공시
        let resText = "";
        if(xhr.status.toString().startsWith('2')){
            // 단순결과
            resText = "<span class='legend normal icon-only' style='min-width: 3rem;'></span> 성공(" + xhr.status + ")";
            $(trData).eq(2).find('td').eq(0).html(resText);

            // 텍스트 결과
            resText =
                "<pre>" +
                    "status: " + xhr.status + "\n" +
                    xhr.getAllResponseHeaders() + "\n" +
                    JSON.stringify(data) +
                "</pre>";
            $('#resTest').html(resText);

        // 실패시
        } else {
            // 단순결과
            resText = "<span class='legend abnormal icon-only' style='min-width: 3rem;'></span> 실패(" + xhr.status + ")";
            $(trData).eq(2).find('td').eq(0).html(resText);

            // 텍스트 결과
            // data 있는지 확인
            data = data != undefined ? JSON.stringify(data) : "";
            resText =
              "<pre>" +
                  "status: " + xhr.status + "\n" +
                  xhr.getAllResponseHeaders() + "\n" +
                  data +
              "</pre>";
            $('#resTest').html(resText);
        }

        // 서버에 보낼 테스트 이력 정보
        let hstryData = {
            linkApiId: document.frm.linkApiId.value,
            apiExcnDt: testDt,
            apiTrgtId: target,
            apiDmndCn: fnGetApiInfo(),
            apiRspnsCd: xhr.status,
            apiRslt: resText
        };

        // 서버에 저장(테스트 이력)
        $.ajax({
            url: "${contextPath}/lm/lm/processLinkedSystemHstryAjax.do",
            method: "POST",
            data: JSON.stringify(hstryData),
            contentType: "application/json; charset=utf-8",
            success: function (result) {
                // 테스트 이력 갱신
                fnSearch();
            }, error: function (result) {
                console.log(result.responseJSON.message);
            }
        });
    }

    // 호출 내역(실행 코드 미리보기) 가져오기
    function fnGetApiInfo(){
        let linkApiMthdSeNm = $('#linkApiMthdSeNm').val().trim();
        let linkApiUrl = $('#linkApiUrl').val().trim();
        let linkApiBodyVl = $('#linkApiBodyVl').val();

        // 파라미터 데이터 가져오기
        let paramData = "";
        let isValid = true;
        $('#hdrTbody').find('tr').each((_, trData) => {
            // 필수입력값 입력됐는지 체크
            let tdData = $(trData).find('td');

            if($(tdData).eq(4).text().trim() == 'Y' && $(tdData).eq(3).find('input').val() == ''){
                alert($(tdData).eq(0).text() + "의 Value값은 필수 입력값입니다.");
                isValid = false;
                return false;
            }

            paramData += $(tdData).eq(0).text() + ": " + $(tdData).eq(3).find('input').val() + "</br>";
        });
        if(!isValid) return;

        let preData =
            '<pre>' +
                linkApiMthdSeNm + ' ' + linkApiUrl + '\n' +
                'HOST: ' +  '대상URL' + '\n' +
                paramData + "\n" +
                linkApiBodyVl +
            '</pre>';

        return preData;
    }

    // 테스트 이력 상세 조회
    function fnHistoryDetailView(linkApiHstryId){

        let hstryData = {
            linkApiHstryId: linkApiHstryId
        }

        $.ajax({
            url: "${contextPath}/lm/lm/selectLinkedHistoryDetailAjax.do",
            method: "POST",
            data: JSON.stringify(hstryData),
            contentType: "application/json; charset=utf-8",
            success: function (result) {

                let hstryVO = result.result;

                // 상세 조회 모달 열기
                $('body').addClass('scrollLock');
                $('.layerpop2').attr('tabindex', 0).fadeIn().focus();

                // 닫기 이벤트 주기
                $('.layerpop2 .btn-close').each((_, popcloseBtn) => {
                    $(popcloseBtn).on('click', function () {
                        $('.layerpop2').fadeOut().addClass('off');
                        popBtn.removeClass('on').addClass('off');
                        $('body').removeClass('scrollLock');
                        btnPositon.focus();
                    });
                });

                let trData = $('#resTable').find('tr');

                // 테스트 일시 갱신
                $(trData).eq(0).find('td').eq(0).text(hstryVO.apiExcnDt);

                // 대상 서비스(기기) 갱신
                if($('#targetTitle').val() == 'SVS'){
                    $(trData).eq(1).find('th').eq(0).text("대상 서비스");
                } else {
                    $(trData).eq(1).find('th').eq(0).text("대상 기기");
                }
                $(trData).eq(1).find('td').eq(0).text(hstryVO.apiTrgtId);

                // 호출내역 가져오기
                $('#resData').html(hstryVO.apiDmndCn);

                // 결과 성공시
                if(hstryVO.apiRspnsCd.toString().startsWith('2')){
                    // 단순결과
                    resText = "<span class='legend normal icon-only' style='min-width: 3rem;'></span> 성공(" + hstryVO.apiRspnsCd + ")";
                    $(trData).eq(2).find('td').eq(0).html(resText);

                    // 텍스트 결과
                    resText =
                      "<pre>" +
                          hstryVO.apiRslt +
                      "</pre>";
                    $('#resTest').html(resText);

                } else {
                    // 단순결과
                    resText = "<span class='legend abnormal icon-only' style='min-width: 3rem;'></span> 실패(" + hstryVO.apiRspnsCd + ")";
                    $(trData).eq(2).find('td').eq(0).html(resText);

                    // 텍스트 결과
                    resText =
                      "<pre>" +
                        hstryVO.apiRslt +
                      "</pre>";
                    $('#resTest').html(resText);
                }

            }, error: function (result) {
                alert(result.responseJSON.message);
            }
        });
    }
</script>

<form name="listFrm" id="listFrm" method="post">
    <input type="hidden" name="linkApiId"       value="${result.linkApiId}" />
    <input type="hidden" name="linkApiTypeSeCd" value="${searchVO.linkApiTypeSeCd}" />
    <input type="hidden" name="searchCondition" value="${searchVO.searchCondition}" />
    <input type="hidden" name="searchKeyword"   value="${searchVO.searchKeyword}" />
    <input type="hidden" name="pageIndex"       value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}" />
    <input type="hidden" name="pageUnit"        value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}" />
    <input type="hidden" name="linkApiMthdSeCd" value="${searchVO.linkApiMthdSeCd}" />
</form>

<div class="cont-wrap">
    <h2 class="title-lv2">${result.linkApiNm}</h2>
    <div class="detail-cont">
        <div class="cont">
            <h3 class="title-lv3">API 상세정보</h3>
            <form class="input-form">
                <table class="grid-list-b">
                    <colgroup>
                        <col width="6%" />
                        <col width="27%" />
                        <col width="5%" />
                        <col width="20%" />
                        <col width="5%" />
                        <col width="" />
                    </colgroup>
                    <tbody>
                        <tr>
                            <th>API명</th>
                            <td>${result.linkApiNm}</td>
                            <th>유형</th>
                            <td>${result.linkApiTypeSeNm}</td>
                            <th>메소드</th>
                            <td>${result.linkApiMthdSeNm}</td>
                        </tr>
                        <tr>
                            <th>설명</th>
                            <td colspan="6">${result.linkApiExpln}</td>
                        </tr>
                        <tr class="small-pad">
                            <th class="va-m">URL</th>
                            <td class="va-m" colspan="6">
                                <input type="text" id="linkApiUrl" class="put-basic put-txt" value="${result.linkApiUrl}" />
                            </td>
                        </tr>
                        <tr class="small-pad">
                            <th class="va-m">제어결과</th>
                            <td colspan="3">
                                <div class="flex jc-start align-items-center gap5">
<%--                                    <select class="put-basic put-select size-230" id="selectService">--%>
<%--                                        <option>대상 서비스</option>--%>
<%--                                        <option>-</option>--%>
<%--                                        <option>-</option>--%>
<%--                                    </select>--%>
                                    <button type="button" class="btn btn-put" onclick="fnPreViewPop();">미리보기</button>
                                    <button type="button" class="btn btn-put" onclick="fnResViewPop();">결과보기</button>
                                </div>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </form>
        </div>
        <!-- /cont -->

        <div class="cont">
            <h3 class="title-lv3">파라미터</h3>

            <form class="input-form">
                <table class="grid-list-b type3 td-center">
                    <colgroup>
                        <col width="16%" />
                        <col width="16%" />
                        <col width="16%" />
                        <col />
                    </colgroup>
                    <thead>
                    <tr>
                        <th>Key</th>
                        <th>Destination</th>
                        <th>Type</th>
                        <th>Value</th>
                    </tr>
                    </thead>
                    <tbody id="hdrTbody">
                        <c:forEach var="item" items="${result.linkApiHdrList}">
                            <tr>
                                <td>${item.hdrKey}</td>
                                <td>${item.hdrExpln}</td>
                                <td>Header</td>
                                <td>
                                    <div class="flex jc-start">
                                        <input type="text" class="put-basic put-txt" placeholder="" value="${item.bscVl}" />
                                    </div>
                                </td>
                                <td class="d-none">
                                    ${result.linkApiBodyYn}
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </form>
        </div>
        <!-- /cont -->

        <div class="cont">
            <h3 class="title-lv3">테스트 입력 예시</h3>

            <form class="input-form">
                <table class="grid-list-b">
                    <colgroup>
                        <col width="7%" />
                        <col />
                    </colgroup>
                    <tbody>
                    <th><label for="" class="">테스트 입력</label></th>
                    <td>
                        <textarea id="linkApiBodyVl" class="put-basic put-textarea" placeholder="" <c:if test="${result.linkApiBodyYn eq 'N'}">disabled</c:if>>${result.linkApiBodyVl}</textarea>
                    </td>
                    </tbody>
                </table>
            </form>
        </div>
        <!-- /cont -->

        <div class="cont">
            <h3 class="title-lv3">테스트 이력</h3>

            <form id="frm" name="frm" class="search-form" method="post">
                <input type="hidden" name="linkApiId" value="${result.linkApiId}" />
                <input type="hidden" name="pageIndex" value="1">
                <input type="hidden" name="pageUnit" value="10"/>
                <input type="hidden" id="targetTitle" name="targetTitle" value="${result.linkApiTypeSeCd == 'SVS' || result.linkApiTypeSeCd == 'CTR' ? 'SVS' : 'DVC' }" />
                <input type="hidden" id="linkApiMthdSeNm" name="linkApiMthdSeNm" value="${result.linkApiMthdSeNm}" />
                <input type="hidden" id="linkApiBodyYn" name="linkApiBodyYn" value="${result.linkApiBodyYn}" />

                <div class="search-form-rows flex">
                    <div class="row flex w30 align-items-center">
                        <div class="flex jc-start put-label">
                            <label class="flex" for="">구분</label>
                        </div>
                        <div class="flex jc-start align-items-center gap5">
                            <c:choose>
                                <%-- 서비스, 제어인 경우 --%>
                                <c:when test="${result.linkApiTypeSeCd eq 'SVS' or result.linkApiTypeSeCd eq 'CTR' }">
<%--                                    <select name="searchKeyword" class="put-basic put-select size-100">--%>
<%--                                        <option value="">서비스전체(조회필요?)</option>--%>
<%--                                        <option value="test1">test1</option>--%>
<%--                                        <option value="test2">test2</option>--%>
<%--                                        <option value="test3">test3</option>--%>
<%--                                    </select>--%>
                                </c:when>
                                <%-- 그외(디바이스, 게이트웨이, 기타) 인경우 --%>
                                <c:otherwise>
                                    <input type="text" class="put-basic put-txt" name="searchKeyword" id="searchKeyword" placeholder="디바이스 이름을 입력해주세요.">
                                </c:otherwise>
                            </c:choose>
                            <select class="put-basic put-select size-140" name="searchCondition" id="searchCondition">
                                <option value="">결과 전체</option>
                                <option value="1">성공</option>
                                <option value="2">실패</option>
                                <option value="3">결측</option>
                            </select>
                        </div>
                    </div>

                    <div class="row w70 align-items-center">
                        <div class="flex jc-start put-label">
                            <label class="flex" for="">조회기간</label>
                        </div>
                        <div class="flex jc-start date-wrap gap5">
                            <input type="date" name="searchBgnDt" class="put-basic size-130 put-date" />
                            <span class="put-between">~</span>
                            <input type="date" name="searchEndDt" class="put-basic size-130 put-date" />
                            <button type="button" class="btn btn-date" onclick="selectDate(0);">오늘</button>
                            <button type="button" class="btn btn-date" onclick="selectDate(7);">1주일</button>
                            <button type="button" class="btn btn-date" onclick="selectDate(30);">1개월</button>
                            <div class="btn-wrap search-btn-wrap gap5 ml10">
                                <button type="button" class="btn btn-basic blue btn-search" onclick="fnSearch();">검색</button>
                            </div>
                        </div>
                    </div>
                </div>
                <!-- /search-form-rows -->
            </form>
            <!-- ./search-form -->

            <div class="result-top">
                <div class="btn-wrap gap10">
                    <button type="button" class="btn btn-line with-icon download" onclick="fnHistoryExcelDownload();">다운로드</button>
                </div>

                <div class="table-info">
                    <div class="flex info-wrap">
                        <h5 class="tit">보기</h5>
                        <select class="put-basic put-select min-w110" id="pageUnit" onchange="fnSearch();">
                            <option value="10" selected>10개씩</option>
                            <option value="25">25개씩</option>
                            <option value="50">50개씩</option>
                        </select>
                    </div>
                </div>
            </div>
            <!-- /result-top -->

            <table id="grid" class="grid-list-b td-center"></table>
            <div class="pagination"></div>

<%--            <div class="btn-wrap right gap10 mt10">--%>
<%--                <button type="button" class="btn btn-section btn-popopen1">등록</button>--%>
<%--            </div>--%>
        </div>
        <!-- /cont -->
    </div>
</div>
<!-- .cont-wrap -->

<div class="page-btn-wrap">
    <c:if test="${loginVO.authorCode eq 'admin'}">
        <button type="button" class="btn btn-page red" onclick="fnDelete();">삭제</button>
        <button type="button" class="btn btn-page blue" onclick="fnMoveToProcess();">수정</button>
    </c:if>
    <button type="button" class="btn btn-page gray" onclick="fnMoveToList();">목록</button>
</div>

<!-- 모달(레이어) 팝업 : 기본크기 -->
<%--<article class="modal-wrap layerpop1">--%>
<%--    <div class="layerpop-container">--%>
<%--        <!-- 모달 팝업 -->--%>
<%--        <header class="modal-header">--%>
<%--            <img class="logo" src="./img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼" />--%>
<%--            <button type="button" class="btn btn-close">닫기</button>--%>
<%--        </header>--%>

<%--        <form class="modal-body">--%>
<%--            <div class="modal-cont">--%>
<%--                <h3 class="title-lv3">테스트 기기 선택</h3>--%>

<%--                <div class="search-form">--%>
<%--                    <div class="search-form-rows flex">--%>
<%--                        <div class="row flex align-items-center">--%>
<%--                            <div class="flex jc-start put-label">--%>
<%--                                <label class="flex" for="">검색</label>--%>
<%--                            </div>--%>
<%--                            <div class="flex jc-start gap5">--%>
<%--                                <select class="put-basic put-select size-100" id="">--%>
<%--                                    <option>전체</option>--%>
<%--                                    <option>-</option>--%>
<%--                                    <option>-</option>--%>
<%--                                </select>--%>
<%--                                <select class="put-basic put-select size-120" id="">--%>
<%--                                    <option>기기ID</option>--%>
<%--                                    <option>-</option>--%>
<%--                                    <option>-</option>--%>
<%--                                </select>--%>
<%--                                <input type="text" class="put-basic put-txt" id="" placeholder="검색어를 입력해주세요." />--%>
<%--                                <button type="submit" class="btn btn-basic blue btn-search">검색</button>--%>
<%--                            </div>--%>
<%--                        </div>--%>
<%--                    </div>--%>
<%--                    <!-- /search-form-rows -->--%>
<%--                </div>--%>
<%--                <!-- /search-form -->--%>

<%--                <div class="result-wrap">--%>
<%--                    <div class="result-top">--%>
<%--                        <div class="btn-wrap gap10">--%>
<%--                            <button type="button" class="btn btn-line-icon delete">삭제</button>--%>
<%--                            <button type="button" class="btn btn-line with-icon download">다운로드</button>--%>
<%--                        </div>--%>
<%--                    </div>--%>
<%--                    <!-- /result-top -->--%>

<%--                    <table class="grid-list-b type2 td-center">--%>
<%--                        <colgroup>--%>
<%--                            <col />--%>
<%--                            <col />--%>
<%--                            <col />--%>
<%--                            <col />--%>
<%--                        </colgroup>--%>
<%--                        <thead>--%>
<%--                        <tr>--%>
<%--                            <th>--%>
<%--                                <div class="check-wrap">--%>
<%--                              <span>--%>
<%--                                <input type="checkbox" name="" id="chk-all" class="put-check" />--%>
<%--                                <label for="chk-all" class="check-label"></label>--%>
<%--                              </span>--%>
<%--                                </div>--%>
<%--                            </th>--%>
<%--                            <th>서비스</th>--%>
<%--                            <th>기기 ID</th>--%>
<%--                            <th>기기 이름</th>--%>
<%--                        </tr>--%>
<%--                        </thead>--%>
<%--                        <tbody>--%>
<%--                        <tr>--%>
<%--                            <td>--%>
<%--                                <div class="check-wrap">--%>
<%--                              <span>--%>
<%--                                <input type="checkbox" name="" id="chk-1" class="put-check" />--%>
<%--                                <label for="chk-1" class="check-label"></label>--%>
<%--                              </span>--%>
<%--                                </div>--%>
<%--                            </td>--%>
<%--                            <td>김천시청 센서시설</td>--%>
<%--                            <td>DOP-PSLMS23</td>--%>
<%--                            <td>[AE] accessControlPolicy</td>--%>
<%--                        </tr>--%>
<%--                        <tr>--%>
<%--                            <td>--%>
<%--                                <div class="check-wrap">--%>
<%--                              <span>--%>
<%--                                <input type="checkbox" name="" id="chk-12" class="put-check" />--%>
<%--                                <label for="chk-12" class="check-label"></label>--%>
<%--                              </span>--%>
<%--                                </div>--%>
<%--                            </td>--%>
<%--                            <td>김천시청 센서시설</td>--%>
<%--                            <td>DOP-PSLMS23</td>--%>
<%--                            <td>[AE] accessControlPolicy</td>--%>
<%--                        </tr>--%>
<%--                        <tr>--%>
<%--                            <td>--%>
<%--                                <div class="check-wrap">--%>
<%--                              <span>--%>
<%--                                <input type="checkbox" name="" id="chk-13" class="put-check" />--%>
<%--                                <label for="chk-13" class="check-label"></label>--%>
<%--                              </span>--%>
<%--                                </div>--%>
<%--                            </td>--%>
<%--                            <td>김천시청 센서시설</td>--%>
<%--                            <td>DOP-PSLMS23</td>--%>
<%--                            <td>[AE] accessControlPolicy</td>--%>
<%--                        </tr>--%>
<%--                        <tr>--%>
<%--                            <td>--%>
<%--                                <div class="check-wrap">--%>
<%--                              <span>--%>
<%--                                <input type="checkbox" name="" id="chk-14" class="put-check" />--%>
<%--                                <label for="chk-14" class="check-label"></label>--%>
<%--                              </span>--%>
<%--                                </div>--%>
<%--                            </td>--%>
<%--                            <td>김천시청 센서시설</td>--%>
<%--                            <td>DOP-PSLMS23</td>--%>
<%--                            <td>[AE] accessControlPolicy</td>--%>
<%--                        </tr>--%>
<%--                        </tbody>--%>
<%--                    </table>--%>
<%--                </div>--%>
<%--                <!-- /result-wrap -->--%>
<%--            </div>--%>
<%--            <!-- /modal-cont -->--%>
<%--        </form>--%>

<%--        <footer class="modal-footer btn-wrap center gap10">--%>
<%--            <button type="button" class="btn btn-page gray">취소</button>--%>
<%--            <button type="button" class="btn btn-page navy">완료</button>--%>
<%--        </footer>--%>
<%--    </div>--%>
<%--</article>--%>

<!-- 모달(레이어) 팝업 : 기본크기 -->
<!-- 제어결과 미리보기 팝업 -->
<article class="modal-wrap layerpop1 off">
    <div class="layerpop-container" style="max-width: 60rem;">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body">
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 id="modalTitleEl" class="title-lv3">실행 코드 미리보기</h3>
                </div>
                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width=""/>
                        </colgroup>
                        <tbody>
                            <tr>
                                <td id="preData" style="height: 38rem"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /modal-cont -->
        </form>

        <footer class="modal-footer btn-wrap center gap10">
            <button type="button" class="btn btn-page gray btn-close">확인</button>
        </footer>
    </div>
</article>


<!-- 제어결과 결과보기 팝업 -->
<article class="modal-wrap layerpop2 off">
    <div class="layerpop-container" style="max-width: 60rem; height: 82rem;">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body">
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 id="modalTitleEl" class="title-lv3">테스트 실행 결과</h3>
                </div>
                <div class="border-1 input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width=""/>
                        </colgroup>
                        <tbody id="resTable">
                            <tr class="small-pad">
                                <th>
                                    테스트 일시
                                </th>
                                <td></td>
                            </tr>
                            <tr class="small-pad">
                                <th>
                                    대상 서비스
                                </th>
                                <td></td>
                            </tr>
                            <tr class="small-pad">
                                <th>
                                    결과
                                </th>
                                <td>
                                    실패ㅜ
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
                <div class="mt30">호출 내역</div>
                <div id="resData" class="h200 border-1 mt10 overflow-x">
                </div>
                <div class="mt30">테스트 결과</div>
                <div id="resTest" class="h200 border-1 mt10 overflow-x">
                </div>
            </div>
            <!-- /modal-cont -->
        </form>

        <footer class="modal-footer btn-wrap center gap10">
            <button type="button" class="btn btn-page gray btn-close">확인</button>
        </footer>
    </div>
</article>