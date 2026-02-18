<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<style>
    .page-btn-wrap {
        z-index: 10;
    }

    .origin-word-break {
        word-break: break-all;
    }

    .toast {
        visibility: hidden;
        width: auto;
        background-color: #186bc1;
        color: #fff;
        text-align: center;
        border-radius: 5px;
        padding: 8px 12px;
        font-size: 14px;
        opacity: 0;
        transition: opacity 0.3s, visibility 0.3s;
        z-index: 10;
        position: relative;
    }

    .toast.show {
        visibility: visible;
        opacity: 1;
    }
</style>

<div class="cont-wrap">
    <h2 class="title-lv2"><c:out value="${result.srvcNm}" /></h2>

    <form id="frm" name="frm" method="post">
        <input type="hidden" name="ri" value="<c:out value="${result.ri}" />"/>
        <input type="hidden" name="dvcId" value="<c:out value="${result.dvcId}" />"/>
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
                                <span class="legend <c:out value="${result.dvcActvtnYn eq 'Y' ? 'normal' : 'abnormal'}"/>"
                                      id="dvcActvtnYn"><c:out value="${result.dvcActvtnYn eq 'Y' ? '활성화' : '비활성화'}"/></span>
                                <span class="date-time"><c:out value="(${result.dvcActvtnChgDt})"/></span>
                                <button type="button" class="btn btn-put" id="dvcActvtnYnChgBtn" onclick="changeDvcActvtnYn()">
                                    <c:out value="${result.dvcActvtnYn eq 'Y' ? '비활성화' : '활성화'}"/>
                                </button>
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
                        <td>
                            <div class="flex jc-start align-items-center gap10">
                                <c:out value="${result.dvcId}"/>
                                <button type="button" class="btn btn-put" onclick="copyDvcId()">복사</button>
                                <div id="toastMessage" class="toast">복사완료</div>
                            </div>
                        </td>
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
                        <th>읍면동</th>
                        <td><c:out value="${result.dtlRgnSeCdNm}"/></td>
                    </tr>
                    </tbody>
                </table>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">제어 정보</h3>

                <table class="grid-list-b">
                    <colgroup>
                        <col width="5%"/>
                        <col width="45%"/>
                        <col width="5%"/>
                        <col width="45%"/>
                    </colgroup>
                    <tbody>
                    <tr>
                        <th>MQTT ID</th>
                        <td><c:out value="${result.mqttId}"/></td>
                        <th>IP</th>
                        <td><c:out value="${result.dvcIpAddr}"/></td>
                    </tr>
                    </tbody>
                </table>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">연결 상태</h3>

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
                        <th>AE ID</th>
                        <td><c:out value="${result.ri}"/></td>
                        <th>프로토콜</th>
                        <td>MQTT</td>
                        <th>주기보고 상태</th>
                        <td>
                            <c:choose>
                                <c:when test="${result.cyclRptStts eq 'Y'}">
                                    <span class="legend normal">정상</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="legend abnormal">비정상</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                    <tr>
                        <th>IP</th>
                        <td><c:out value="${result.dvcIpAddr}"/></td>
                        <th>최종 수집 일시</th>
                        <td colspan="4"><c:out value="${result.lastUpdtDt}"/></td>
                    </tr>
                    </tbody>
                </table>
            </div>
            <!-- /cont -->

            <div class="cont cont-2">
                <h3 class="title-lv3">위치정보</h3>

                <div class="cont-box">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="10%"/>
                            <col width=""/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th>설치 유형</th>
                            <td><c:out value="${result.dvcInstlType}"/></td>
                        </tr>
                        <tr>
                            <th>설치 위치</th>
                            <td>
                                <span class="td-tit">주소</span>
                                <c:out value="${result.dvcAddr}"/>
                                <c:if test="${result.dvcDaddr}">
                                    <c:out value=" ${result.dvcDaddr}"/>
                                </c:if>
                            </td>
                        </tr>
                        <tr>
                            <th></th>
                            <td>
                                <span class="td-tit">위도</span>
                                <c:out value="${result.dvcLat}"/>
                            </td>
                        </tr>
                        <tr>
                            <th></th>
                            <td>
                                <span class="td-tit">경도</span>
                                <c:out value="${result.dvcLot}"/>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>

                <div class="cont-box">
                    <div id="map" class="map-wrap">
                    </div>
                </div>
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
                                <th>Data Model</th>
                                <th>Container</th>
                                <th>데이터</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach var="item" items="${result.dataModelManageVOList}">
                                <tr class="small-pad">
                                    <td><c:out value="${item.dataMdlNm}"/></td>
                                    <td><c:out value="${item.cntanrNm}"/></td>
                                    <td>
                                        <div class="btn-wrap center gap10">
                                            <button type="button" class="btn btn-line-icon data1" data-dvcDataMdlId="<c:out value="${item.dvcDataMdlId}"/>" data-ri="<c:out value="${item.ri}"/>" data-cntanrNm="<c:out value="${item.cntanrNm}"/>" onclick="fnOriginDataCollectionPop(this)"></button>
                                            <button type="button" class="btn btn-line-icon data2" data-dvcDataMdlId="<c:out value="${item.dvcDataMdlId}"/>" data-ri="<c:out value="${item.ri}"/>" data-cntanrNm="<c:out value="${item.cntanrNm}"/>" onclick="fnFilterDataCollectionPop(this)"></button>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                    </div>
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
                                <td>방송 제어</td>
                                <td>mgc-DOP-PSLMS23-355287110168980-control</td>
                                <td>
                                    <div class="btn-wrap center gap10">
                                        <button type="button" class="btn btn-line-icon play" onclick="sendAlertPop(this)"></button>
                                        <button type="button" class="btn btn-line-icon data2" onclick="fnClmtyBrdcHstryDataPop(this)"></button>
                                    </div>
                                </td>
                            </tr>
                            <tr class="small-pad">
                                <%-- 임시 (추후에 펌웨어 관리쪽에서 진행할 예정) --%>
                                <td>펌웨어 업데이트</td>
                                <td>mgc-DOP-PSLMS23-355287110168980-update</td>
                                <td>
                                    <div class="btn-wrap center gap10">
                                        <button type="button" class="btn btn-line-icon play" onclick="sendFirmwareUpdate()"></button>
                                        <%--<button type="button" class="btn btn-line-icon data2" onclick="fnClmtyBrdcHstryDataPop(this)"></button>--%>
                                    </div>
                                </td>
                            </tr>
                            <tr class="small-pad">
                                <td>TTS 설정</td>
                                <td>mgc-DOP-PSLMS23-355287110168980-TTS</td>
                                <td>
                                    <div class="btn-wrap center gap10">
                                        <button type="button" class="btn btn-line-icon play" onclick="sendTTSSettingPop(this)"></button>
                                        <%--<button type="button" class="btn btn-line-icon data2" onclick="fnClmtyBrdcHstryDataPop(this)"></button>--%>
                                    </div>
                                </td>
                            </tr>
                            <tr class="small-pad">
                                <td>번호설정</td>
                                <td>mgc-DOP-PSLMS23-355287110168980-Number</td>
                                <td>
                                    <div class="btn-wrap center gap10">
                                        <button type="button" class="btn btn-line-icon play" onclick="sendNumberSettingPop(this)"></button>
                                        <%--<button type="button" class="btn btn-line-icon data2" onclick="fnClmtyBrdcHstryDataPop(this)"></button>--%>
                                    </div>
                                </td>
                            </tr>
                            <tr class="small-pad">
                                <td>REBOOT</td>
                                <td>mgc-DOP-PSLMS23-355287110168980-REBOOT</td>
                                <td>
                                    <div class="btn-wrap center gap10">
                                        <button type="button" class="btn btn-line-icon play" onclick="sendDeviceReboot()"></button>
                                        <%--<button type="button" class="btn btn-line-icon data2" onclick="fnClmtyBrdcHstryDataPop(this)"></button>--%>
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

            <div class="cont cont-2">
                <h3 class="title-lv3">부가 정보</h3>

                <div class="cont-box">
                    <table class="grid-list-b">
                        <colgroup>
<%--                            <col width="15%"/>--%>
<%--                            <col width="10%"/>--%>
                            <col width="10%"/>
                            <col width="15%"/>
                            <col width="10%"/>
                            <col width="15%"/>
                            <col width="10%"/>
                            <col width="15%"/>
                        </colgroup>
                        <tbody>
<%--                            <th>Mac Address</th>--%>
<%--                            <td>-</td>--%>
                        <c:choose>
                            <c:when test="${not empty frmwInfoList and frmwInfoList ne ''}">
                                <tr>
                                    <th>펌웨어</th>
                                    <td><c:out value="${frmwInfoList[0].frmwNm}"/></td>
                                    <th>현재 버전</th>
                                    <c:set var="hasCurrentVer" value="false"/>
                                    <c:forEach var="item" items="${frmwInfoList}">
                                        <c:if test="${!hasCurrentVer and item.jobRslt eq 'SUCCESS'}">
                                            <c:set var="hasCurrentVer" value="true"/>
                                            <td><c:out value="${item.frmwVer}"/></td>
                                        </c:if>
                                    </c:forEach>
                                    <c:if test="${hasCurrentVer eq 'false'}">
                                        <td>-</td>
                                    </c:if>
                                    <th>최신 버전</th>
                                    <td><c:out value="${frmwInfoList[0].latestVer}"/></td>
                                </tr>
                                <c:forEach var="item" items="${frmwInfoList}">
                                    <tr class="blank small-pad">
                                        <td colspan="6">
                                            <div class="flex">
                                                <div class="state-wrap">
                                                    <p><c:out value="${item.frmwNm}"/></p>
                                                    <strong>${item.frmwVer}</strong>
                                                    <c:choose>
                                                        <c:when test="${item.jobRslt eq 'SUCCESS'}">
                                                            <span class="legend success">성공</span>
                                                        </c:when>
                                                        <c:when test="${item.jobRslt eq 'FAIL'}">
                                                            <span class="legend abnormal">실패</span>
                                                        </c:when>
                                                        <c:when test="${item.jobRslt eq 'EXCN'}">
                                                            <span class="legend ing">실행중</span>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <span class="legend not">대기중</span>
                                                        </c:otherwise>
                                                    </c:choose>
                                                    <p><c:out value="${item.mdfcnDt}"/></p>
                                                </div>
<%--                                                <div class="btn-wrap right">--%>
<%--                                                    <button type="button" class="btn btn-line-icon link"></button>--%>
<%--                                                </div>--%>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <tr>
                                    <th>펌웨어</th>
                                    <td>-</td>
                                    <th>현재 버전</th>
                                    <td>-</td>
                                    <th>최신 버전</th>
                                    <td>-</td>
                                </tr>
                                <tr class="blank small-pad">
                                    <td colspan="6" class="no-data">
                                        <div class="flex">
                                            <div class="state-wrap">
                                                펌웨어 작업 이력이 없습니다.
                                            </div>
                                        </div>
                                    </td>
                                </tr>
                            </c:otherwise>
                        </c:choose>
                        </tbody>
                    </table>
                </div>

                <%--<div class="cont-box">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="15%"/>
                            <col width="10%"/>
                            <col width="10%"/>
                            <col width="15%"/>
                            <col width="10%"/>
                            <col width="15%"/>
                            <col width="10%"/>
                            <col width="15%"/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th>디바이스 아이콘</th>
                            <td>70분</td>
                            <th>앱</th>
                            <td>-</td>
                            <th>현재 버전</th>
                            <td>-</td>
                            <th>최신 버전</th>
                            <td>-</td>
                        </tr>
                        <tr class="blank">
                            <td colspan="8" class="no-data">등록된 정보가 없습니다.</td>
                        </tr>
                        </tbody>
                    </table>
                </div>--%>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">Notification</h3>

                <table class="grid-list-b">
                    <colgroup>
                        <col width="12%"/>
                        <col width=""/>
                    </colgroup>
                    <tbody>
                    <c:forEach var="item" items="${result.dataModelManageVOList}" varStatus="status">
                        <c:forEach var="sub" items="${item.subDVOList}">
                            <c:choose>
                                <c:when test="${status.first}">
                                    <tr>
                                        <th>Sensor Data Notification</th>
                                        <td><c:out value="${item.dataMdlNm} > ${sub.rn} : "/><c:out value="${sub.nu}"/></td>
                                    </tr>
                                </c:when>
                                <c:otherwise>
                                    <tr>
                                        <th></th>
                                        <td><c:out value="${item.dataMdlNm} > ${sub.rn} : "/><c:out value="${sub.nu}"/></td>
                                    </tr>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
            <!-- /cont -->
        </div>
    </form>
    <form id="moveFrm" name="moveFrm" method="post">
        <input type="hidden" name="ri" value="<c:out value="${result.ri}"/>"/>
        <input type="hidden" name="srvcRi" value="<c:out value="${result.srvcRi }"/>"/>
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

<!-- 모달(레이어) 팝업 : 기본크기 -->
<article class="modal-wrap layerpop1">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="<c:out value="${contextPath}/static/img/modal-logo.png"/>" alt="EyesBox V2.0 IoT플랫폼"/>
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

<article class="modal-wrap layerpop3 off">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="<c:out value="${contextPath}/static/img/modal-logo.png"/>" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body">
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3">방송 문안 입력</h3>
                    <p class="required-ment">필수입력</p>
                </div>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="20%"/>
                            <col width=""/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th><label for="" class="required">문안 내용</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <textarea class="put-basic put-txtarea" name="textMsg" id="textMsg" placeholder="문안을 입력해주세요.">무더위 장기화로 온열질환자가 급증하고 있습니다. 논밭,야외작업 등 무리한 작업은 자제하고, 가까운 무더위 심터에서 휴식하며 건강에 유의하시기 바랍니다.</textarea>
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
            <button type="button" class="btn btn-page navy" onclick="sendAlert()">방송요청</button>
        </footer>
    </div>
</article>

<article class="modal-wrap layerpop4">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body" id="clmtyBrdcHstryPopFrm" name="clmtyBrdcHstryPopFrm">
            <input type="hidden" name="dvcId" value="<c:out value="${result.dvcId}"/>"/>
            <input type="hidden" name="pageIndex"/>
            <input type="hidden" name="pageUnit" value="10"/>
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3">방송 이력 조회</h3>
                </div>
                <!-- /search-form -->

                <div class="result-wrap">

                    <div class="grid-wrap overflow-x">
                        <table class="grid-list-b td-center" id="clmtyBrdcHstryDataGrid">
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

<article class="modal-wrap layerpop5 off">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="<c:out value="${contextPath}/static/img/modal-logo.png"/>" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body">
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3">방송 장비 TTS 설정</h3>
                </div>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="20%"/>
                            <col width=""/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th><label for="" class="required">TTS 볼륨</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <select class="put-basic put-select size-230" name="TTSVol" id="TTSVol">
                                        <option value="1">1</option>
                                        <option value="2">2</option>
                                        <option value="3">3</option>
                                        <option value="4">4</option>
                                        <option value="5" selected>5</option>
                                        <option value="6">6</option>
                                        <option value="7">7</option>
                                        <option value="8">8</option>
                                        <option value="9">9</option>
                                        <option value="10">10</option>
                                    </select>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="" class="required">TTS 속도</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <select class="put-basic put-select size-230" name="TTSSpeed" id="TTSSpeed">
                                        <option value="1">1</option>
                                        <option value="2">2</option>
                                        <option value="3">3</option>
                                        <option value="4">4</option>
                                        <option value="5" selected>5</option>
                                        <option value="6">6</option>
                                        <option value="7">7</option>
                                        <option value="8">8</option>
                                        <option value="9">9</option>
                                        <option value="10">10</option>
                                    </select>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="" class="required">TTS 높낮이</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <select class="put-basic put-select size-230" name="TTSPitch" id="TTSPitch">
                                        <option value="1">1</option>
                                        <option value="2">2</option>
                                        <option value="3">3</option>
                                        <option value="4">4</option>
                                        <option value="5" selected>5</option>
                                        <option value="6">6</option>
                                        <option value="7">7</option>
                                        <option value="8">8</option>
                                        <option value="9">9</option>
                                        <option value="10">10</option>
                                    </select>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="" class="required">방송 반복 횟수</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <select class="put-basic put-select size-230" name="Repeat" id="Repeat">
                                        <option value="1" selected>1</option>
                                        <option value="2">2</option>
                                        <option value="3">3</option>
                                        <option value="4">4</option>
                                        <option value="5">5</option>
                                    </select>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="" class="required">방송 지연시간 (초)</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <select class="put-basic put-select size-230" name="OutputDelay" id="OutputDelay">
                                        <option value="0">0</option>
                                        <option value="1">1</option>
                                        <option value="2">2</option>
                                        <option value="3">3</option>
                                        <option value="4">4</option>
                                        <option value="5">5</option>
                                        <option value="6">6</option>
                                        <option value="7">7</option>
                                        <option value="8">8</option>
                                        <option value="9">9</option>
                                        <option value="10">10</option>
                                        <option value="11" selected>11</option>
                                        <option value="12">12</option>
                                        <option value="13">13</option>
                                        <option value="14">14</option>
                                        <option value="15">15</option>
                                        <option value="16">16</option>
                                        <option value="17">17</option>
                                        <option value="18">18</option>
                                        <option value="19">19</option>
                                        <option value="20">20</option>
                                        <option value="21">21</option>
                                        <option value="22">22</option>
                                        <option value="23">23</option>
                                        <option value="24">24</option>
                                        <option value="25">25</option>
                                        <option value="26">26</option>
                                        <option value="27">27</option>
                                        <option value="28">28</option>
                                        <option value="29">29</option>
                                        <option value="30">30</option>
                                    </select>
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
            <button type="button" class="btn btn-page navy" onclick="sendTTSSetting()">TTS 설정 요청</button>
        </footer>
    </div>
</article>

<article class="modal-wrap layerpop6 off">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="<c:out value="${contextPath}/static/img/modal-logo.png"/>" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body">
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3">마을이장 번호 설정</h3>
                </div>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="20%"/>
                            <col width=""/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th><label for="">마을이장 1 핸드폰 번호</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" class="put-basic put-input size-230" name="TELNo1" id="TELNo1" placeholder="번호를 입력해주세요." value="<c:out value="${result.telNo1}"/>">
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="">마을이장 2 핸드폰 번호</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" class="put-basic put-input size-230" name="TELNo2" id="TELNo2" placeholder="번호를 입력해주세요." value="<c:out value="${result.telNo2}"/>">
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="">마을이장 3 핸드폰 번호</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" class="put-basic put-input size-230" name="TELNo3" id="TELNo3" placeholder="번호를 입력해주세요." value="<c:out value="${result.telNo3}"/>">
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="">마을이장 4 핸드폰 번호</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" class="put-basic put-input size-230" name="TELNo4" id="TELNo4" placeholder="번호를 입력해주세요." value="<c:out value="${result.telNo4}"/>">
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="">마을이장 5 핸드폰 번호</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" class="put-basic put-input size-230" name="TELNo5" id="TELNo5" placeholder="번호를 입력해주세요." value="<c:out value="${result.telNo5}"/>">
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="">마을이장 6 핸드폰 번호</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" class="put-basic put-input size-230" name="TELNo6" id="TELNo6" placeholder="번호를 입력해주세요." value="<c:out value="${result.telNo6}"/>">
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="">마을이장 7 핸드폰 번호</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" class="put-basic put-input size-230" name="TELNo7" id="TELNo7" placeholder="번호를 입력해주세요." value="<c:out value="${result.telNo7}"/>">
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="">마을이장 8 핸드폰 번호</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" class="put-basic put-input size-230" name="TELNo8" id="TELNo8" placeholder="번호를 입력해주세요." value="<c:out value="${result.telNo8}"/>">
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="">마을이장 9 핸드폰 번호</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" class="put-basic put-input size-230" name="TELNo9" id="TELNo9" placeholder="번호를 입력해주세요." value="<c:out value="${result.telNo9}"/>">
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="">마을이장 10 핸드폰 번호</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" class="put-basic put-input size-230" name="TELNo10" id="TELNo10" placeholder="번호를 입력해주세요." value="<c:out value="${result.telNo10}"/>">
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
            <button type="button" class="btn btn-page navy" onclick="sendNumberSetting()">번호설정 요청</button>
        </footer>
    </div>
</article>

<!-- TODO: API 키 회사 계정으로 변경 -->
<script type="text/javascript" src="//dapi.kakao.com/v2/maps/sdk.js?appkey=aa8017c60d44bebeb751b2d0fe01abbe"></script>

<script type="text/javascript">

    const ri = "${result.ri}";
    const dvcId = "${result.dvcId}";
    const lat = ${result.dvcLat};
    const lot = ${result.dvcLot};

    var filterDataGrid = '';
    var filterDataColumns = '';
    var filterDataColumnDefs = '';
    var originDataGrid = '';
    var clmtyBrdcHstryDataGrid = '';
    var date = new Date();
    var today = convertDateFormat(date);
    let filterDataList = '';
    let filterDataColumnList = '';
    let originDataList = '';

    $(document).ready(function () {
        // markerDevice();
        fnOriginDataInit();
        fnClmtyBrdcHstryInit();
    });

    // 마커를 생성한다.
    function markerDevice() {
        const mapContainer = document.getElementById('map'),
            mapOption = {
                center: new kakao.maps.LatLng(lat, lot),
                level: 2
            };

        const map = new kakao.maps.Map(mapContainer, mapOption);

        const markerPosition = new kakao.maps.LatLng(lat, lot);

        const marker = new kakao.maps.Marker({
            position: markerPosition
        });

        marker.setMap(map);

        // ref: https://apis.map.kakao.com/web/sample/basicMarker/
    }

    function fnMove(page) {
        if (page === 'list') {
            document.moveFrm.action = "<c:url value='/dm/dm/selectDeviceListView.do'/>";
        } else if (page === 'form') {
            document.moveFrm.action = "<c:url value='/dm/dm/processDeviceView.do'/>";
        }
        document.moveFrm.submit();
    }

    function fnDelete() {
        if (confirm("<spring:message code="delete.confirm"/>")) {
            $.ajax({
                url: "${contextPath}/dm/dm/deleteDeviceAjax.do",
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

    function changeDvcActvtnYn() {
        const dvcActvtnText = $("#dvcActvtnYn").text();
        let changeDvcActvntnYn;

        if (dvcActvtnText === '활성화') {
            changeDvcActvntnYn = 'N';
        } else {
            changeDvcActvntnYn = 'Y';
        }

        $.ajax({
            url: "<c:url value="/dm/dm/updateDeviceSttsAjax.do"/>",
            method: "POST",
            data: JSON.stringify({
                ri: ri,
                dvcActvtnYn: changeDvcActvntnYn
            }),
            contentType: "application/json; charset=utf-8",
            success: function (result) {
                document.location.reload();
            },
            error: function (result) {
                alert("요청 처리에 실패하였습니다.");
            }
        })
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
        console.log('진입 fnOriginDataInit');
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

    function copyDvcId() {
        navigator.clipboard.writeText(dvcId).then(() => {
            const toast = document.getElementById("toastMessage");
            toast.classList.add("show");

            setTimeout(() => {
                toast.classList.remove("show");
            }, 1000);
        })
    }

    function sendAlertPop(btnEl) {
        const anypop = $('.layerpop3');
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
                originDataList = '';
                anypop.fadeOut().addClass('off');
                popBtn.removeClass('on').addClass('off');

                // web page scroll lock off
                $('body').removeClass('scrollLock');

                btnPositon.focus();
            });
        });
    }

    // 경보 요청
    function sendAlert() {
        $.ajax({
            url: "<c:url value="/dm/dm/sendAlertAjax.do"/>",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify({
                dvcId: dvcId,
                textMsg: $("#textMsg").val()
            }),
            success: function (result) {
                console.log('result', result);
                alert('방송 요청 완료');
                const anypop = $('.layerpop3');
                const popcloseBtns = anypop.find('.btn-close');

                $(popcloseBtns)[0].click();
            },
            error: function (result) {
                console.log(result);
                alert('방송 요청 실패');
            }
        });
    }

    // 방송이력 목록 팝업 출력
    function fnClmtyBrdcHstryDataPop(btnEl) {
        document.querySelector('#clmtyBrdcHstryPopFrm input[name="pageIndex"]').value = 1;

        const anypop = $('.layerpop4');
        const popBtn = $(btnEl);
        const popcloseBtns = anypop.find('.btn-close');

        let btnPositon = popBtn;

        if (!popBtn.hasClass('on')) {
            popBtn.addClass('on').removeClass('off');
            anypop.attr('tabindex', 0).fadeIn().focus();
        }
        // web page scroll lock on
        $('body').addClass('scrollLock');

        fnSelectClmtyBrdcHstryList();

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

    function fnClmtyBrdcHstryInit() {
        clmtyBrdcHstryDataGrid = new DataTable('#clmtyBrdcHstryDataGrid', {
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
                    data: 'brdcRgrdsNm',
                    title: '방송제목',
                    width: '200px',
                },
                {
                    data: 'brdcRslt',
                    title: '결과',
                    width: '80px',
                },
                {
                    data: 'regDt',
                    title: '방송요청일시',
                    width: '150px',
                    // render: function(data, type, row) {
                    //     return convertDateTimeFormat(data);
                    // }
                },
                {
                    data: 'rspnsRcptnDt',
                    title: '단말응답일시',
                    width: '150px',
                    // render: function(data, type, row) {
                    //     return convertDateTimeFormat(data);
                    // }
                },
                // {
                //     data: 'brdcRgrdsCn',
                //     title: '전문',
                //     render: function(data, type, row) {
                //         return ConvertSystemSourcetoHtml(data);
                //     }
                // },
            ],
            columnDefs: [
                {targets:0, className:'dt-head-center dt-body-center', width: '100px'},
                {targets:1, className:'dt-head-center dt-body-center', width: '30px'},
                {targets:2, className:'dt-head-center dt-body-center', width: '50px'},
                {targets:3, className:'dt-head-center dt-body-center', width: '50px'},
                // {targets:4, className:'dt-head-center dt-body-left, origin-word-break'},
            ],
        });
    }

    function fnSelectClmtyBrdcHstryList() {
        clmtyBrdcHstryDataGrid.page.len(10).draw();

        cm.ajax(
            {
                url : "<c:url value='/dm/dm/selectClmtyBrdcHstryListAjax.do'/>",
                data : $(document.clmtyBrdcHstryPopFrm).serialize()
            },
            function(result){
                //게시물 건수 정보 설정
                var resultCnt = result.resultCnt ? result.resultCnt : 0;

                //데이터테이블 ROW 데이터 설정
                $.each(result.resultList, function(i,row){
                    row.rnum = cm.nullEscape(resultCnt - row.rnum + 1);
                });

                clmtyBrdcHstryDataGrid.clear();
                clmtyBrdcHstryDataGrid.rows.add(result.resultList);
                clmtyBrdcHstryDataGrid.draw();

            }
        );
    }

    function ConvertSystemSourcetoHtml(str){
        str = str.replace(/</g,"&lt;");
        str = str.replace(/>/g,"&gt;");
        str = str.replace(/\"/g,"&quot;");
        str = str.replace(/\'/g,"&#39;");
        str = str.replace(/\n/g,"<br />");
        return str;
    }

    function sendFirmwareUpdate() {
        if (confirm("정말로 펌웨어를 업데이트 하시겠습니까?")) {
            $.ajax({
                url: "<c:url value="/dm/dm/sendFirmwareUpdateAjax.do"/>",
                type: "POST",
                contentType: "application/json",
                data: JSON.stringify({
                    dvcId: dvcId
                }),
                success: function (result) {
                    console.log('result', result);
                    alert('펌웨어 업데이트 요청 완료');
                    location.reload();
                },
                error: function (result) {
                    console.log('result', result);
                    alert('펌웨어 업데이트 요청 실패');
                }
            });
        }
    }

    function sendTTSSettingPop(btnEl) {
        const anypop = $('.layerpop5');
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
                originDataList = '';
                anypop.fadeOut().addClass('off');
                popBtn.removeClass('on').addClass('off');

                // web page scroll lock off
                $('body').removeClass('scrollLock');

                btnPositon.focus();
            });
        });
    }

    function sendTTSSetting() {
        if (confirm("정말로 TTS 설정을 요청하시겠습니까?")) {
            $.ajax({
                url: "<c:url value="/dm/dm/sendTTSSettingUpdateAjax.do"/>",
                type: "POST",
                contentType: "application/json",
                data: JSON.stringify({
                    dvcId: dvcId,
                    property: [
                        {
                            name: "TTSVol",
                            value: $("#TTSVol").val()
                        },
                        {
                            name: "TTSSpeed",
                            value: $("#TTSSpeed").val()
                        },
                        {
                            name: "TTSPitch",
                            value: $("#TTSPitch").val()
                        },
                        {
                            name: "Repeat",
                            value: $("#Repeat").val()
                        },
                        {
                            name: "OutputDelay",
                            value: $("#OutputDelay").val()
                        }
                    ]
                }),
                success: function (result) {
                    console.log('result', result);
                    alert('TTS 설정 요청 완료');
                    location.reload();
                },
                error: function (result) {
                    console.log('result', result);
                    alert('TTS 설정 요청 실패');
                }
            });
        }
    }

    function sendNumberSettingPop(btnEl) {
        const anypop = $('.layerpop6');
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
                originDataList = '';
                anypop.fadeOut().addClass('off');
                popBtn.removeClass('on').addClass('off');

                // web page scroll lock off
                $('body').removeClass('scrollLock');

                btnPositon.focus();
            });
        });
    }

    function sendNumberSetting() {
        if (confirm("정말로 번호설정을 요청하시겠습니까?")) {
            $.ajax({
                url: "<c:url value="/dm/dm/sendNumberSettingUpdateAjax.do"/>",
                type: "POST",
                contentType: "application/json",
                data: JSON.stringify({
                    dvcId: dvcId,
                    property: [
                        {
                            name: "TELNo1",
                            value: ($("#TELNo1").val() ? $("#TELNo1").val() : "Unknown")
                        },
                        {
                            name: "TELNo2",
                            value: ($("#TELNo2").val() ? $("#TELNo2").val() : "Unknown")
                        },
                        {
                            name: "TELNo3",
                            value: ($("#TELNo3").val() ? $("#TELNo3").val() : "Unknown")
                        },
                        {
                            name: "TELNo4",
                            value: ($("#TELNo4").val() ? $("#TELNo4").val() : "Unknown")
                        },
                        {
                            name: "TELNo5",
                            value: ($("#TELNo5").val() ? $("#TELNo5").val() : "Unknown")
                        },
                        {
                            name: "TELNo6",
                            value: ($("#TELNo6").val() ? $("#TELNo6").val() : "Unknown")
                        },
                        {
                            name: "TELNo7",
                            value: ($("#TELNo7").val() ? $("#TELNo7").val() : "Unknown")
                        },
                        {
                            name: "TELNo8",
                            value: ($("#TELNo8").val() ? $("#TELNo8").val() : "Unknown")
                        },
                        {
                            name: "TELNo9",
                            value: ($("#TELNo9").val() ? $("#TELNo9").val() : "Unknown")
                        },
                        {
                            name: "TELNo10",
                            value: ($("#TELNo10").val() ? $("#TELNo10").val() : "Unknown")
                        }
                    ]
                }),
                success: function (result) {
                    console.log('result', result);
                    alert('번호설정 요청 완료');
                    location.reload();
                },
                error: function (result) {
                    console.log('result', result);
                    alert('번호설정 요청 실패');
                }
            });
        }
    }

    function sendDeviceReboot() {
        if (confirm("정말로 기기 재시작 요청을 하시겠습니까?")) {
            $.ajax({
                url: "<c:url value="/dm/dm/sendDeviceRebootAjax.do"/>",
                type: "POST",
                contentType: "application/json",
                data: JSON.stringify({
                    dvcId: dvcId
                }),
                success: function (result) {
                    console.log('result', result);
                    if (result.returnBool && result.returnBool == 'true') {
                        alert('기기 재시작 요청 완료');
                        location.reload();
                    } else {
                        alert('기기 재시작 요청 실패');
                    }
                },
                error: function (result) {
                    console.log('result', result);
                    alert('기기 재시작 요청 실패');
                }
            });
        }
    }

</script>
