<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>기기관리-펌웨어관리 상세</title>
</head>
<style>
    .no-sort > .dt-column-order {
        display: none;
    }
</style>
<script>
    var dataTable;

    $(document).ready(function(){
        fnInit();
    });
    function fnList() {
        document.listFrm.action = "<c:url value='/dm/fm/selectFirmwereListView.do'/>";
        document.listFrm.submit();
    }

    function fnInit(){

        if ($.fn.DataTable.isDataTable('#grid')) {
            dataTable.destroy();
            $('#grid').empty();
        }

        dataTable = new DataTable('#grid', {
            searching: false,
            lengthChange: false,
            dom: 'lifrtp',
            paging: false,
            ordering: true,
            pageLength: '<c:out value="${searchVO.pageUnit}"/>' ?? '5',
            language: {
                info: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`
            },
            columns: [
                { data: 'dvcId', title: '디바이스 ID', width:'23%'},
                { data: 'dvcNm', title: '디바이스 이름', width:'23%' },
                { data: 'jobDt', title: '실행 일시', width:'10%' },
                { data: 'jobRslt', title: '결과', width:'10%',
                    render: function (data, type, row) {
                        let resultStr = "";
                        if (data == 'EXCN') {
                            resultStr = '실행중';
                        } else if (data == 'FAIL') {
                            resultStr = '실패';
                        } else if (data == 'SUCCESS') {
                            resultStr = '성공';
                        } else {
                            resultStr = '대기중';
                        }
                        return resultStr;
                    },
                },
            ],
            columnDefs: [
                {targets:0, className:'dt-head-center dt-body-center no-sort tl', orderable: false},
                {targets:1, className:'dt-head-center dt-body-center no-sort tl', orderable: false},
                {targets:2, className:'dt-head-center dt-body-center no-sort', orderable: false},
                {targets:3, className:'dt-head-center dt-body-center no-sort', orderable: false},
            ],
        });

        fnFirwrerRsltList();
    }

    function fnFirwereResultMd(rslt, id){
        document.frm.frmwJobId.value = id;
        document.frm.jobRslt.value = rslt;

        fnFirwrerRsltList();
    }
    function fnFirwrerRsltList(){
        cm.ajax({
            url: "/dm/fm/selectJobRsltList.do",
            type: 'POST',
            data: $(document.frm).serialize()
        }, function (result) {

            if (!result || !result.resultList) {
                console.error("서버에서 올바른 데이터를 받지 못했습니다.", result);
                return;
            }

            $(".pagination").html(result.pagination);

            $.each(result.resultList, function(i, row){
                row.rnum = cm.nullEscape(result.resultCnt - row.rnum + 1);
            });

            // 기존 DataTable 유지한 채 데이터만 갱신
            dataTable.clear();
            dataTable.rows.add(result.resultList);
            dataTable.draw();

        }, function (error) {
            alert("데이터 조회 중 오류 발생");
            console.log(error);
        });
    }
    function fnPaging(pageNo) {
        document.frm.pageIndex.value = pageNo;
        fnFirwereResultMd();
    }

    function fnUpdatFrmwYn (frmwverId) {
        if(confirm("펌웨어 사용중지 하시겠습니까?")) {
            cm.ajax({
                url: "/dm/fm/updateFrmwYn.do",
                type: 'POST',
                data: {frmwVerId: frmwverId}
            }, function (result) {
                if (result.status === "SUCCESS") {
                    alert("펌웨어 사용중지 되었습니다.");
                    location.reload();
                } else {
                    alert("펌웨어 사용중지 실패하였습니다.");
                }
            }, function (error) {
                alert("펌웨어 사용중지 중 오류 발생");
                console.log(error);
            });
        }
    }

    function fnUpGradView(){
        if("${result.frmwUseYn}" == 'N') {
            alert("펌웨어가 사용 불가능 입니다.");
            return;
        }
        var form = document.createElement("form");
        form.setAttribute("method", "post");
        form.setAttribute("action", "/dm/fm/upGradView.do");

        var frmwId = document.createElement("input");
        frmwId.setAttribute("type", "hidden");
        frmwId.setAttribute("name", "frmwId");
        frmwId.setAttribute("value", "${result.frmwId}");
        var frmwVerId = document.createElement("input");
        frmwVerId.setAttribute("type", "hidden");
        frmwVerId.setAttribute("name", "frmwVerId");
        frmwVerId.setAttribute("value", "${result.frmwVerId}");

        form.appendChild(frmwId);
        form.appendChild(frmwVerId);

        document.body.appendChild(form);
        form.submit();
    }

    function fnFileDownload() {
        const form = document.getElementById('fileDownloadForm');
        form.setAttribute("action", "/cc/fm/fileDownload.do");
        form.setAttribute("method", "post");
        form.setAttribute("enctype", "multipart/form-data");
        form.setAttribute("target", "_self");
        form.submit();
    }

    function fnDeleteFrmw(){
        if (confirm("펌웨어를 삭제하시겠습니까?")) {
            cm.ajax({
                url: '/dm/fm/deleteFrmw.do',
                type: 'POST',
                contentType: 'application/json',
                dataType: 'json',
                data: JSON.stringify({
                    frmwId: "${result.frmwId}",
                    frmwVerId: "${result.frmwVerId}"
                }),
            }, function (result) {
                if (result.status === 'SUCCESS') {
                    alert(result.message);
                    fnList();
                } else {
                    alert(result.message);
                }
            });
        }
    }
</script>
<body>
<div class="site-wrap">
    <form class="search-form" id="frm" name="frm"  method="post">
        <input type="hidden" name="frmwJobId">
        <input type="hidden" name="jobRslt">
        <input type="hidden" name="pageIndex" value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}">
        <input type="hidden" name="pageUnit" value="5"/>
    </form>
    <div class="cont-wrap">
        <c:out value="${searchVO.searchFrmwVer }"/>
        <h2 class="title-lv2">${result.frmwNm}</h2>
        <div class="detail-cont">
            <div class="cont">
                <h3 class="title-lv3">기본정보</h3>

                <table class="grid-list-b">
                    <colgroup>
                        <col width="8%" />
                        <col width="25%" />
                        <col width="10%" />
                        <col width="23%" />
                        <col width="8%" />
                        <col width="25%" />
                    </colgroup>
                    <tbody>
                    <tr class="small-pad">
                        <th>서비스</th>
                        <td>${result.srvcNm}</td>
                        <th>펌웨어 이름</th>
                        <td>${result.frmwNm}</td>
                        <th>펌웨어 상태</th>
                        <td>
                            <c:choose>
                                <c:when test="${result.frmwUseYn == 'Y'}">
                                    <div class="flex jc-start align-items-center gap10">
                                        <span class="legend normal">사용가능</span>
                                        <button type="button" class="btn btn-put" onclick="fnUpdatFrmwYn('${result.frmwVerId}')">사용중지</button>
                                    </div>
                                </c:when>
                                <c:otherwise>
                                    <div class="flex jc-start align-items-center gap10">
                                        <span class="legend abnormal">사용불가능</span>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                    <tr class="small-pad">
                        <th>펌웨어 버전</th>
                        <td>${result.frmwVer}</td>
                        <th>펌웨어 최종수정일</th>
                        <td>${result.mdfcnDt}</td>
                        <th>펌웨어 파일명</th>
                        <td>
                            <div class="flex jc-start align-items-center gap10">
                                <c:choose>
                                    <c:when test="${not empty result.frmwFileId}">
                                        ${result.frmwFileNm}
                                        <a href="#" class="btn btn-put" onclick="fnFileDownload()">파일 다운로드</a>
                                        <form id="fileDownloadForm" method="post"  multipart="true">
                                            <input type="hidden" name="fileId" value="${result.frmwFileId}" />
                                            <input type="hidden" name="fileSn" value="1" />
                                        </form>
                                    </c:when>
                                    <c:otherwise>
                                        첨부파일이 없습니다.
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <th>펌웨어 설명</th>
                        <td colspan="5">
                            <c:choose>
                                <c:when test="${not empty result.frmwExpln}">
                                    ${result.frmwExpln}
                                </c:when>
                                <c:otherwise>
                                    -
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                    </tbody>
                </table>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">펌웨어 버전 관리</h3>

                <table class="grid-list-a">
                    <colgroup>
                        <col />
                        <col />
                        <col />
                    </colgroup>
                    <thead>
                    <tr class="big-pad">
                        <th>펌웨어 최종수정일</th>
                        <th>펌웨어 버전</th>
                        <th>데이터</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="frmwVerList" items="${frmwVerList}">
                        <tr>
                            <td>${frmwVerList.mdfcnDt}</td>
                            <td>${frmwVerList.frmwVer}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${frmwVerList.frmwUseYn == 'Y'}">
                                        <div class="flex">
                                            <span class="legend normal">사용가능</span>
                                        </div>
                                    </c:when>
                                    <c:otherwise>
                                        <div class="flex">
                                            <span class="legend abnormal">사용불가능</span>
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>

                <h4 class="title-lv4 mt20">작업 이력</h4>
                <table class="grid-list-b td-center">
                    <colgroup>
                        <col width="25%" />
                        <col width="10%" />
                        <col width="10%" />
                        <col width="15%" />
                        <col width="10%" />
                        <col width="10%" />
                        <col width="10%" />
                        <col width="10%" />
                    </colgroup>
                    <thead>
                    <tr class="small-pad">
                        <th rowspan="2">작업일시</th>
                        <th colspan="2">작업유형</th>
                        <th rowspan="2">기기 수</th>
                        <th colspan="4">결과</th>
                    </tr>
                    <tr class="small-pad">
                        <th>작업상태</th>
                        <th>예약 수정 / 전체 취소</th>
                        <th>성공</th>
                        <th>실패</th>
                        <th>실행중</th>
                        <th>대기중</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach items="${result.firmwareJobList}" var="firmwareJobList">
                        <tr>
                            <c:set var="successCount" value="0" />
                            <c:set var="failCount" value="0" />
                            <c:set var="execCount" value="0" />
                            <c:set var="waitCnt" value="0" />
                            <c:forEach items="${firmwareJobList.firmwareDvcList}" var="firmwareDvcList">
                                <c:choose>
                                    <c:when test="${firmwareDvcList.jobRslt == 'SUCCESS'}">
                                        <c:set var="successCount" value="${successCount + 1}" />
                                    </c:when>
                                    <c:when test="${firmwareDvcList.jobRslt == 'FAIL'}">
                                        <c:set var="failCount" value="${failCount + 1}" />
                                    </c:when>
                                    <c:when test="${firmwareDvcList.jobRslt == 'EXCN'}">
                                        <c:set var="execCount" value="${execCount + 1}" />
                                    </c:when>
                                    <c:when test="${firmwareDvcList.jobRslt == 'WAIT'}">
                                        <c:set var="execCount" value="${execCount + 1}" />
                                    </c:when>
                                </c:choose>
                            </c:forEach>
                            <td>${firmwareJobList.jobDt}</td>
                            <td>${firmwareJobList.jobStts}</td>
                            <td>-</td>
                            <td>${firmwareJobList.dvcCnt}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${successCount != 0}">
                                        <a href="#" class="link btn-popopen1 off" onclick="fnFirwereResultMd('SUCCESS','${firmwareJobList.frmwJobId}')">${successCount}</a>
                                    </c:when>
                                    <c:otherwise>
                                        ${successCount}
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${failCount != 0}">
                                        <a href="#" class="link btn-popopen1 off" onclick="fnFirwereResultMd('FAIL','${firmwareJobList.frmwJobId}')">${failCount}</a>
                                    </c:when>
                                    <c:otherwise>
                                        ${failCount}
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${execCount != 0}">
                                        <a href="#" class="link link btn-popopen1 off" onclick="fnFirwereResultMd('EXCN','${firmwareJobList.frmwJobId}')">${execCount}</a>
                                    </c:when>
                                    <c:otherwise>
                                        ${execCount}
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${waitCnt != 0}">
                                        <a href="#" class="link link btn-popopen1 off" onclick="fnFirwereResultMd('WAIT','${firmwareJobList.frmwJobId}')">${waitCnt}</a>
                                    </c:when>
                                    <c:otherwise>
                                        ${waitCnt}
                                    </c:otherwise>
                                </c:choose>
                            </td>
                        </tr>
                    </c:forEach>
                    <%--<tr>
                        <td>2023-04-12 19:38:22</td>
                        <td>업그레이드 즉시 실행</td>
                        <td>-</td>
                        <td>3</td>
                        <td>0</td>
                        <td>0</td>
                        <td><a href="#" class="link btn-popopen1">3</a></td>
                        <td>0</td>
                    </tr>
                    <tr>
                        <td>2023-04-12 19:38:22</td>
                        <td>업그레이드 즉시 실행</td>
                        <td>-</td>
                        <td>3</td>
                        <td>0</td>
                        <td>0</td>
                        <td><a href="#" class="link">3</a></td>
                        <td>0</td>
                    </tr>
                    <tr>
                        <td>2023-04-12 19:38:22</td>
                        <td>업그레이드 즉시 실행</td>
                        <td>-</td>
                        <td>3</td>
                        <td>0</td>
                        <td>0</td>
                        <td><a href="#" class="link">3</a></td>
                        <td>0</td>
                    </tr>--%>
                    </tbody>
                </table>
            </div>
            <!-- /cont -->
        </div>
    </div>
    <!-- .cont-wrap -->
    <form class="search-form" id="listFrm" name="listFrm"  method="post">
        <input type="hidden" name="pageIndex" value="<c:out value="${searchVO.pageIndex }"/>"/>
        <input type="hidden" name="pageUnit" value="<c:out value="${searchVO.pageUnit }"/>"/>
        <input type="hidden" name="searchFrmwVerUseYn" value="<c:out value="${searchVO.searchFrmwVerUseYn }"/>"/>
        <input type="hidden" name="searchBeginRegDt" value="<c:out value="${searchVO.searchBeginRegDt }"/>"/>
        <input type="hidden" name="searchEndRegDt" value="<c:out value="${searchVO.searchEndRegDt }"/>"/>
        <input type="hidden" name="searchFrmwVer" value="<c:out value="${searchVO.searchFrmwVer }"/>"/>
        <input type="hidden" name="searchSrvcId" value="<c:out value="${searchVO.searchSrvcId }"/>"/>
        <input type="hidden" name="searchfrmwNm" value="<c:out value="${searchVO.searchfrmwNm }"/>"/>
    </form>
    <div class="page-btn-wrap">
        <button type="button" class="btn btn-page red" onclick="fnDeleteFrmw()">삭제</button>
        <button type="button" class="btn btn-page blue" onclick="fnUpGradView()">업그레이드</button>
        <button type="button" class="btn btn-page gray" onclick="fnList()">목록</button>
    </div>

    <!-- 모달(레이어) 팝업 : 기본크기 -->
    <article class="modal-wrap layerpop1">
        <div class="layerpop-container h67">
            <!-- 모달 팝업 -->
            <header class="modal-header">
                <img class="logo" src="/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼" />
                <button type="button" class="btn btn-close">닫기</button>
            </header>

            <form class="modal-body">
                <div class="modal-cont">
                    <h3 class="title-lv3">펌웨어 업그레이드 결과</h3>

                    <%--<div class="search-form">
                        <div class="search-form-rows flex">
                            <div class="row flex align-items-center">
                                <div class="flex jc-start put-label">
                                    <label class="flex" for="">검색</label>
                                </div>
                                <div class="flex jc-start gap5">
                                    <select class="put-basic put-select size-100" id="">
                                        <option>전체</option>
                                        <option>-</option>
                                        <option>-</option>
                                    </select>
                                    <input type="text" class="put-basic put-txt" id="" placeholder="검색어를 입력해주세요." />
                                    <button type="submit" class="btn btn-basic blue btn-search">검색</button>
                                </div>
                            </div>
                        </div>
                        <!-- /search-form-rows -->
                    </div>--%>
                    <!-- /search-form -->

                    <div class="result-wrap">
                        <div class="grid-wrap overflow-x">
                            <table class="grid-list-b td-center mw100" id="grid">
                                <%--<colgroup>
                                    <col />
                                    <col />
                                    <col />
                                    <col />
                                    <col />
                                </colgroup>
                                <thead>
                                <tr>
                                    <th>디바이스 ID</th>
                                    <th>디바이스 이름</th>
                                    <th>실행 일시</th>
                                    <th>결과</th>
                                    <th>결과 메시지</th>
                                </tr>
                                </thead>
                                <tbody>
                                <tr>
                                    <td class="tl" id="dvcId">DOP-PSLMS23-355287110178872</td>
                                    <td class="tl" id="dvcNm">DOP-PSLMS23-355287110178872</td>
                                    <td id="jobDt">2024-08-19 09:17:59</td>
                                    <td id="jobRslt">진행중</td>
                                    <td>-</td>
                                </tr>
                                </tbody>--%>
                            </table>
                        </div>

                        <!-- pagination START -->
                        <div class="pagination">

                        </div>
                        <!-- /pagination END -->
                    </div>
                    <!-- /result-wrap -->
                </div>
                <!-- /modal-cont -->
            </form>

            <footer class="modal-footer btn-wrap center gap10">
                <button type="button" class="btn btn-page gray btn-close">취소</button>
                <button type="button" class="btn btn-page navy btn-close">확인</button>
            </footer>
        </div>
    </article>
</div>


    <!-- /container END -->

</body>

<!-- FontAwesom Icon Free Ver 6.4.0 -->

<script>
    let pop1 = modalpopUp($('.layerpop1'), $('.btn-popopen1'));
</script>
</html>
