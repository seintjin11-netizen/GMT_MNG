<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<div class="cont-wrap p0">
    <form>
        <c:choose>
            <c:when test="${!empty result.srvcNtcnId}">
                <%-- 수정 --%>
                <input type="hidden" name="saveSe" value="u"/>
            </c:when>
            <c:otherwise>
                <%-- 등록 --%>
                <input type="hidden" name="saveSe" value="c"/>
            </c:otherwise>
        </c:choose>
        <input type="hidden" id="srvcNtcnId" name="srvcNtcnId" value="${result.srvcNtcnId}">
        <div class="detail-cont">
            <div class="cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3">기본정보</h3>
                    <p class="required-ment">필수입력</p>
                </div>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="10%"/>
                            <col width="40%"/>
                            <col width="10%"/>
                            <col width="40%"/>
                        </colgroup>
                        <tbody>
                        <tr class="small-pad">
                            <th><label for="" class="required">서비스</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <select class="put-basic put-select size-230" id="selectedService"
                                            onchange="selectService();">
                                        <option>선택</option>
                                        <c:choose>
                                            <c:when test="${result ne null and result.srvcId ne ''}">
                                                <c:forEach var="item" items="${serviceList}">
                                                    <c:if test="${item.srvcId eq result.srvcId}">
                                                        <option value="${item.ri}" data-srvcid="${item.srvcId}"
                                                                selected>${item.srvcNm}</option>
                                                    </c:if>
                                                </c:forEach>
                                                <c:forEach var="item" items="${serviceList}">
                                                    <c:if test="${item.srvcId ne result.srvcId}">
                                                        <option value="${item.ri}"
                                                                data-srvcid="${item.srvcId}">${item.srvcNm}</option>
                                                    </c:if>
                                                </c:forEach>
                                            </c:when>
                                            <c:otherwise>
                                                <c:forEach var="item" items="${serviceList}">
                                                    <option value="<c:out value="${item.ri}"/>"
                                                            data-srvcid="<c:out value="${item.srvcId}"/>">
                                                        <c:out value="${item.srvcNm}"/>
                                                    </option>
                                                </c:forEach>
                                            </c:otherwise>
                                        </c:choose>
                                    </select>
                                </div>
                            </td>
                            <th><label for="" class="required">알람(이벤트) 이름</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <input type="text" id="ntcnNm" name="ntcnNm" class="put-basic put-txt w80"
                                           placeholder=""
                                           value="<c:if test="${!empty result.ntcnNm}"><c:out value="${result.ntcnNm}"/></c:if>"/>
                                    <ul class="unorder-list">
                                        <li class="color-orange">알람(이벤트) 이름은 최대 50자 까지 입력 가능합니다.</li>
                                    </ul>
                                </div>
                            </td>
                        </tr>
                        <tr class="small-pad">
                            <th><label for="" class="required">요일 설정</label></th>
                            <td colspan="3">
                                <div class="flex jc-start check-wrap" id="dowCheckWrap">
                                        <span>
                                            <input type="checkbox" id="dowAllCheck" class="put-check"
                                                   onclick="fnSelectAll(this, 'dowCheckWrap')"
                                                   <c:if test="${result ne null and fn:length(result.alarmEventDowVOList) == 7}">checked</c:if>/>
                                            <label for="dowAllCheck" class="check-label">매일</label>
                                        </span>
                                    <c:forEach var="item" items="${dowList}">
                                        <c:set var="isChecked" value="false"/>
                                        <c:forEach var="dowVO" items="${result.alarmEventDowVOList}">
                                            <c:if test="${item.comCd eq dowVO.dowCd}">
                                                <c:set var="isChecked" value="true"/>
                                            </c:if>
                                        </c:forEach>
                                        <span>
                                            <input type="checkbox" name="dow"
                                                   id="<c:out value="${item.comCd}"/>"
                                                   class="put-check" value="<c:out value="${item.comCd}"/>"
                                                   onclick="fnSelectValid(this, 'dowAllCheck')"
                                                   <c:if test="${isChecked}">checked</c:if>/>
                                            <label for="<c:out value="${item.comCd}"/>"
                                                   class="check-label"><c:out value="${item.comCdNm}"/></label>
                                        </span>
                                    </c:forEach>
                                </div>
                                <ul class="unorder-list">
                                    <li class="color-orange">요일은 한 개 이상 선택해야 합니다.</li>
                                </ul>
                            </td>
                        </tr>
                        <tr class="small-pad">
                            <th class="va-m"><label for="" class="required">사용 기간 제한</label>
                            </th>
                            <td colspan="3">
                                <div class="flex jc-start radio-wrap">
                                    <span>
                                        <input type="radio" name="prdLmtYnRadio" id="radio-41" class="put-radio"
                                               value="N"
                                               <c:if test="${result eq null or result.prdLmtYn eq 'N'}">checked</c:if>/>
                                        <label for="radio-41" class="radio-label">미사용</label>
                                    </span>
                                    <span>
                                        <input type="radio" name="prdLmtYnRadio" id="radio-42" class="put-radio"
                                               value="Y"
                                               <c:if test="${result ne null and result.prdLmtYn eq 'Y'}">checked</c:if>/>
                                        <label for="radio-42" class="radio-label">사용</label>
                                    </span>
                                    <div class="flex jc-start date-wrap gap5" id="prdLmtDiv"
                                            <c:if test="${result eq null or result.prdLmtYn eq 'N'}">
                                                style="display: none;"
                                            </c:if>>
                                        <input type="date" id="bgngYmd" name="bgngYmd"
                                               class="put-basic put-txt size-130"
                                                <c:if test="${result ne null and result.prdLmtYn eq 'Y'}">
                                                    value="<c:out value="${result.bgngYmd}"/>"
                                                </c:if>/>
                                        <span class="put-between">~</span>
                                        <input type="date" id="endYmd" name="endYmd"
                                               class="put-basic put-txt size-130"
                                                <c:if test="${result ne null and result.prdLmtYn eq 'Y'}">
                                                    value="<c:out value="${result.endYmd}"/>"
                                                </c:if>/>
                                        <button type="button" class="btn btn-date" onclick="selectDate('week')">1주일
                                        </button>
                                        <button type="button" class="btn btn-date" onclick="selectDate('month')">1개월
                                        </button>
                                        <button type="button" class="btn btn-date" onclick="selectDate('year')">1년
                                        </button>
                                    </div>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">알람(이벤트) 조건</h3>

                <div class="input-form">
                    <table class="grid-list-b" id="alarmEventConditionTable">
                        <colgroup>
                            <col width="10%"/>
                            <col width=""/>
                        </colgroup>
                        <tbody>
                        <tr class="small-pad">
                            <th><label for="" class="required">대상</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <div class="check-wrap">
                                    <span>
                                      <input type="checkbox" name="dvcAllChk" id="dvcAllChk" class="put-check"
                                             onclick="fnDvcAllCheck()"/>
                                      <label for="dvcAllChk" class="check-label">전체</label>
                                    </span>
                                    </div>
                                    <div class="flex flex-basis-100 jc-start gap5">
                                        <input type="text" id="selectedDvc" class="put-basic put-txt"
                                               placeholder="[디바이스 이름(디바이스 ID)]"
                                               readonly/>
                                        <button type="button" class="btn btn-put"
                                                onclick="selectPop(this, '.layerpop1')">선택
                                        </button>
                                    </div>
                                    <ul class="unorder-list changeDvcOnAlarmEventUpdateWarning" style="display: none;">
                                        <li class="color-red">대상 기기를 다시 선택하면 기존 조건이 지워집니다.</li>
                                    </ul>
                                    <div class="flex jc-start align-items-center gap5">
                                        <span class="td-tit mr1 dataModelSpan">데이터 모델</span>
                                        <select class="put-basic put-select size-220 mr10" name="selectedDataModel"
                                                onchange="fnSelectDataModel(this)">
                                            <option selected>선택</option>
                                        </select>
                                    </div>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>

                <div class="btn-wrap center mt10">
                    <button type="button" class="btn btn-line with-icon addOrCondition" onclick="fnAddOrCondition()">
                        <i class="fa-solid fa-plus"></i>
                        OR
                    </button>
                    <button type="button" class="btn btn-line ml5 deleteOrCondition" style="display: none;"
                            onclick="fnDeleteOrCondition()">
                        <i class="fa-solid fa-trash"></i>
                        삭제
                    </button>
                </div>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">알람(이벤트) 설정</h3>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="10%"/>
                            <col width="40%"/>
                        </colgroup>
                        <tbody>
                        <tr class="small-pad">
                            <th><label for="" class="required">메시지 설정</label></th>
                            <td colspan="3">
                                <div class="flex flex-wrap jc-start gap5">
                                    <input type="text" id="msgStng" name="msgStng" class="put-basic put-txt"
                                           placeholder=""
                                           value="[EVENT_NAME][DEVICE_NAME]:[CONTENT]"/>
                                    <ul class="unorder-list">
                                        <li class="color-orange">대괄호 안의 내용 수정 시, 정확한 메시지 수신이 불가능합니다.</li>
                                    </ul>
                                </div>
                            </td>
                        </tr>
                        <tr class="small-pad">
                            <th><label for="" class="required">메시지 수신 대상</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <div class="check-wrap">
                                    <span>
                                      <input type="checkbox" name="userAllChk" id="userAllChk" class="put-check"
                                             onclick="fnUserAllCheck()"/>
                                      <label for="userAllChk" class="check-label">전체</label>
                                    </span>
                                    </div>
                                    <div class="flex flex-basis-100 jc-start gap5">
                                        <input type="text" id="selectedUser" class="put-basic put-txt"
                                               placeholder="[사용자 이름(사용자 ID)]"
                                               readonly/>
                                        <button type="button" class="btn btn-put"
                                                onclick="selectPop(this, '.layerpop2')">선택
                                        </button>
                                    </div>
                                </div>
                            </td>
                        </tr>
                        <tr class="small-pad">
                            <th><label for="" class="required">메시지 수신 유형</label></th>
                            <td colspan="3">
                                <div class="flex jc-start check-wrap" id="rcptnCheckWrap">
                                    <%--<span>
                                        <input type="checkbox" id="rcptnAllCheck" class="put-check"
                                               onclick="fnSelectAll(this, 'rcptnCheckWrap')"
                                               <c:if test="${result ne null and result.sysNtcnRcptnYn eq 'Y'}">checked</c:if> />
                                        <label for="rcptnAllCheck" class="check-label">전체</label>
                                    </span>--%>
                                    <c:forEach var="item" items="${rcptnList}" varStatus="status">
                                        <c:choose>
                                            <c:when test="${status.first}">
                                                <span>
                                                    <input type="checkbox" name="rcptn"
                                                           id="<c:out value="${item.comCd}"/>"
                                                           class="put-check" value="<c:out value="${item.comCd}"/>"
                                                           <%--onclick="fnSelectValid(this, 'rcptnAllCheck')"--%>
                                                            <c:choose>
                                                                <c:when test="${result eq null}">
                                                                    checked
                                                                </c:when>
                                                                <c:when test="${result.sysNtcnRcptnYn eq 'Y'}">
                                                                    checked
                                                                </c:when>
                                                            </c:choose>
                                                    />
                                                    <label for="<c:out value="${item.comCd}"/>"
                                                           class="check-label"><c:out value="${item.comCdNm}"/></label>
                                                </span>
                                            </c:when>
                                            <c:otherwise>
                                                <span>
                                                    <input type="checkbox" name="rcptn"
                                                           id="<c:out value="${item.comCd}"/>"
                                                           class="put-check" value="<c:out value="${item.comCd}"/>"
                                                           onclick="fnSelectValid(this, 'rcptnAllCheck')"
                                                           <c:if test="${item.comCdNm eq 'E-MAIL' and result.emlRcptnYn eq 'Y'}">checked</c:if>
                                                           <c:if test="${item.comCdNm eq 'SMS' and result.smsRcptnYn eq 'Y'}">checked</c:if>
                                                           <c:if test="${item.comCdNm eq 'URL' and result.urlRcptnYn eq 'Y'}">checked</c:if>
                                                    />
                                                    <label for="<c:out value="${item.comCd}"/>"
                                                           class="check-label"><c:out value="${item.comCdNm}"/></label>
                                                </span>
                                            </c:otherwise>
                                        </c:choose>
                                    </c:forEach>
                                    <%--<div class="jc-start gap5" id="urlInputDiv"
                                         <c:if test="${result.urlRcptnYn eq 'N'}">style="display: none"</c:if>>
                                        <c:choose>
                                            <c:when test="${result.urlRcptnYn eq 'Y'}">
                                                <c:forEach var="item" items="${result.alarmEventUrlVOList}"
                                                           varStatus="status">
                                                    <c:choose>
                                                        <c:when test="${status.first}">
                                                            <div class="flex jc-start gap5">
                                                                <input type="text" name="url" class="put-basic put-txt"
                                                                       placeholder="URL"
                                                                       value="<c:out value="${item.url}"/>"/>
                                                                <button type="button" class="btn btn-line-icon"
                                                                        onclick="fnAddUrlInput(this)">
                                                                    <i class="fa-solid fa-plus"></i>
                                                                </button>
                                                            </div>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <div class="flex jc-start gap5">
                                                                <input type="text" name="url" class="put-basic put-txt"
                                                                       placeholder="URL"
                                                                       value="<c:out value="${item.url}"/>"/>
                                                                <button type="button" class="btn btn-line-icon"
                                                                        onclick="fnDeleteUrlInput(this)">
                                                                    <i class="fa-solid fa-minus"></i>
                                                                </button>
                                                            </div>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </c:forEach>
                                            </c:when>
                                            <c:otherwise>
                                                <div class="flex jc-start gap5">
                                                    <input type="text" name="url" class="put-basic put-txt"
                                                           placeholder="URL"/>
                                                    <button type="button" class="btn btn-line-icon"
                                                            onclick="fnAddUrlInput(this)">
                                                        <i class="fa-solid fa-plus"></i>
                                                    </button>
                                                </div>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>--%>
                                </div>
                                <%--<ul class="unorder-list">
                                    <li class="color-orange">E-MAIL, SMS를 선택한 경우, 사용자 정보에 등록된 이메일과 휴대폰 번호로 메시지가 전송됩니다.
                                    </li>
                                </ul>--%>
                            </td>
                        </tr>
                        <tr class="small-pad">
                            <!--
                            <th><label for="" class="required">수신 반복 설정</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="radio5" id="radio-51" class="put-radio" checked/>
                                <label for="radio-51" class="radio-label">미사용</label>
                              </span>

                                    <span>
                                <input type="radio" name="radio5" id="radio-52" class="put-radio"/>
                                <label for="radio-52" class="radio-label">반복 주기</label>
                              </span>

                                    <div class="flex jc-start align-items-center gap10">
                                        <input type="number" id="" class="put-basic put-number size-50" placeholder=""
                                               disabled/>
                                        <span class="put-between">시간</span>
                                        <input type="number" id="" class="put-basic put-number size-50" placeholder=""
                                               disabled/>
                                        <span class="put-between">분</span>
                                    </div>
                                </div>
                            </td>
                            -->
                            <th><label for="" class="required">수신 제한 설정</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                                    <span>
                                        <input type="radio" name="rcptnLmtYnRadio" value="N" id="radio-51"
                                               class="put-radio"
                                                <c:if test="${result eq null or result.rcptnLmtYn eq 'N'}">
                                                    checked
                                                </c:if>/>
                                        <label for="radio-51" class="radio-label">미사용</label>
                                    </span>
                                    <span>
                                        <input type="radio" name="rcptnLmtYnRadio" value="Y" id="radio-52"
                                               class="put-radio"
                                                <c:if test="${result ne null and result.rcptnLmtYn eq 'Y'}">
                                                    checked
                                                </c:if>/>
                                        <label for="radio-52" class="radio-label">사용</label>
                                    </span>
                                    <div class="flex jc-start align-items-center gap5" id="rcptnLmtDiv"
                                            <c:if test="${result eq null or result.rcptnLmtYn eq 'N'}">
                                                style="display: none"
                                            </c:if>>
                                        <input type="time" id="rcptnLmtBgngHm" name="rcptnLmtBgngHm"
                                               class="put-basic put-time size-100"
                                               placeholder=""
                                                <c:if test="${result ne null and result.rcptnLmtYn eq 'Y'}">
                                                    value="<c:out value="${result.rcptnLmtBgngHm}"/>"
                                                </c:if>/>
                                        <span class="put-between">~</span>
                                        <input type="time" id="rcptnLmtEndHm" name="rcptnLmtEndHm"
                                               class="put-basic put-time size-100"
                                               placeholder=""
                                                <c:if test="${result ne null and result.rcptnLmtYn eq 'Y'}">
                                                    value="<c:out value="${result.rcptnLmtEndHm}"/>"
                                                </c:if>/>
                                    </div>
                                    <ul class="unorder-list">
                                        <li class="color-orange">수신 제한 시간이 설정된 경우, 수신 제한 시간 이후 메시지가 전송됩니다.</li>
                                    </ul>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /cont -->
        </div>
    </form>
    <form id="moveFrm" name="moveFrm" method="post">
        <input type="hidden" name="pageIndex" value="<c:out value="${searchVO.pageIndex }"/>"/>
        <input type="hidden" name="pageUnit" value="<c:out value="${searchVO.pageUnit }"/>"/>
        <input type="hidden" name="searchCondition" value="<c:out value="${searchVO.searchCondition }"/>"/>
        <input type="hidden" name="searchKeyword" value="<c:out value="${searchVO.searchKeyword }"/>"/>
    </form>
</div>

<div class="page-btn-wrap">
    <button type="button" class="btn btn-page gray" onclick="fnMove('list')">목록</button>
    <button type="button" class="btn btn-page navy" onclick="fnSave()">저장</button>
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
                    <tbody id="popSelectDeviceBody">
                    </tbody>
                </table>
            </div>
        </form>
        <footer class="modal-footer btn-wrap center gap10">
            <button type="button" class="btn btn-page gray btn-close">취소</button>
            <button type="button" class="btn btn-page navy" onclick="fnAddDevice()">확인</button>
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
                    <tbody id="popSelectUserBody">
                    </tbody>
                </table>
            </div>
        </form>
        <footer class="modal-footer btn-wrap center gap10">
            <button type="button" class="btn btn-page gray btn-close">취소</button>
            <button type="button" class="btn btn-page navy" onclick="fnAddUser()">확인</button>
        </footer>
    </div>
</article>

<script type="text/javascript">
    let dataTable;
    let userDataTable;

    const date = new Date();
    const today = convertDateFormat(date);

    let srvcRi = $("#selectedService option:selected").val();
    let srvcId = $("#selectedService option:selected").data('srvcid');
    let ntcnNm;
    let prdLmtYn = $("input[name='prdLmtYnRadio']:checked").val();
    let rcptnLmtYn = $("input[name='rcptnLmtYnRadio']:checked").val();
    let dvcArr = [];
    let srvcDataMdlId;
    let dataMdlIdx;
    let dataModelArr = [];
    let dataModelFldArr = [];
    let targetDvcArr = [];
    let userArr = [];
    let targetUserArr = [];
    // 단일 기기를 선택했을 시 ri 값을 지정한다.
    let dvcRi;
    let orConditionExist = false;

    $(document).ready(function () {
        fnInit();

        // 알람(이벤트) 수정의 경우 대상 기기, 사용자 값을 표출한다.
        if ($("input[name=saveSe]").val() === 'u') {
            srvcDataMdlId = "<c:out value="${result.srvcDataMdlId}"/>";
            // 기기 목록을 조회한다.
            cm.ajax({
                url: "<c:url value="/dm/dm/selectManageDeviceListAjax.do"/>",
                data: {srvcRi: srvcRi},
            }, function (result) {
                dvcArr = result.resultList;

                // 알람(이벤트) 정보를 조회한다.
                cm.ajax({
                    url: ctx + '<c:url value="/ss/em/selectAlarmEventAjax.do"/>',
                    data: {srvcNtcnId: $("#srvcNtcnId").val()}
                }, function (result) {
                    targetDvcArr = result.result.alarmEventTargetDeviceManageVOList;
                    targetUserArr = result.result.alarmEventTargetUserManageVOList;

                    if (dvcArr.length === targetDvcArr.length) {
                        $("#dvcAllChk").prop("checked", true);
                    }

                    const firstDvc = targetDvcArr[0];
                    let text;
                    if (targetDvcArr.length > 1) {
                        text = `[\${firstDvc.dvcNm} (\${firstDvc.dvcId})] 외 \${targetDvcArr.length - 1}개`;
                    } else {
                        dvcRi = dvcArr.find(dvc => dvc.dvcId === firstDvc.dvcId).ri;
                        text = `[\${firstDvc.dvcNm} (\${firstDvc.dvcId})]`;
                    }
                    $("#selectedDvc").val(text);
                    $(".changeDvcOnAlarmEventUpdateWarning").show();

                    // 서비스 사용자 목록을 조회한다.
                    cm.ajax({
                        url: ctx + '<c:url value="/sm/sm/selectServiceUserListAjax.do"/>',
                        data: {
                            srvcId: srvcId
                        },
                    }, function (result) {
                        userArr = result.resultList;

                        if (userArr.length === targetUserArr.length) {
                            $("#userAllChk").prop("checked", true);
                        }

                        const firstUser = targetUserArr[0];
                        let text;
                        if (targetUserArr.length > 1) {
                            text = `[\${firstUser.userNm} (\${firstUser.userId})] 외 \${targetUserArr.length - 1}명`
                        } else {
                            text = `[\${firstUser.userNm} (\${firstUser.userId})]`
                        }
                        $("#selectedUser").val(text);

                        userDataTable.clear();
                        userDataTable.rows.add(userArr);
                        userDataTable.draw();
                    })

                    let conditionHtml;
                    let dataMdlFldArr;
                    let dataMdlFld;
                    let scpCd;

                    fnAddDataModel();

                    <c:forEach var="item" items="${result.alarmEventConditionManageVOList}" varStatus="status">
                        dataMdlFld = '';
                        scpCd = '';
                        <c:choose>
                            <c:when test="${empty item.lgcOptiCd or item.lgcOptiCd eq ''}">
                                conditionHtml += `
                                                        <tr class="small-pad">
                                                            <th><label for="" class="required">데이터</label></th>
                                                `;
                            </c:when>
                            <c:when test="${item.lgcOptiCd eq 'AND'}">
                                conditionHtml += `
                                                        <tr class="bg-blue small-pad">
                                                            <th><span class="td-tit">AND</span></th>
                                                `;
                            </c:when>
                            <c:otherwise>
                                conditionHtml += `
                                                        <tr class="bg-gray">
                                                            <th colSpan="2"><span class="td-tit">OR</span></th>
                                                        </tr>
                                                        <tr class="small-pad">
                                                            <th><label for="" class="required">데이터</label></th>
                                                `;
                                orConditionExist = true;
                            </c:otherwise>
                        </c:choose>
                        conditionHtml += `
                                        <td>
                                            <div class="flex flex-wrap jc-start gap5">
                                                <div class="flex jc-start align-items-center gap5">
                                        `;
                        <c:choose>
                            <c:when test="${empty result.srvcDataMdlId or result.srvcDataMdlId eq ''}">
                                // 데이터모델이 없어 필드만 입력한 경우
                                dataMdlFld = "<c:out value="${item.dataMdlFld}"/>";
                                conditionHtml += `
                                                    <span class="td-tit mr1">데이터 모델 필드</span>
                                                    <select class="put-basic put-select size-220" name="selectedDataModelFld" style="display: none;">
                                                        <option>선택</option>
                                                    </select>
                                                    <input type="text" class="put-basic put-txt size-220" name="dataModelFldInput"
                                                        placeholder="데이터 모델 필드" value="\${dataMdlFld}">
                                                </div>
                                                <ul class="unorder-list dataModelFldInputDescription">
                                                    <li class="color-orange">선택 가능한 데이터 모델 필드가 없습니다. 데이터 모델 필드를 직접 입력해 주세요.</li>
                                                </ul>
                                                        `;
                            </c:when>
                            <c:otherwise>
                                 if (dataModelArr[dataMdlIdx].modelFieldVOList.length === 0) {
                                    // 데이터모델은 있지만 필드가 직접 입력된 경우
                                    dataMdlFld = "<c:out value="${item.dataMdlFld}"/>";
                                    conditionHtml += `
                                                                <span class="td-tit mr1">데이터 모델 필드</span>
                                                                <select class="put-basic put-select size-220" name="selectedDataModelFld" style="display: none;">
                                                                    <option>선택</option>
                                                                </select>
                                                                <input type="text" class="put-basic put-txt size-220" name="dataModelFldInput"
                                                                    placeholder="데이터 모델 필드" value="\${dataMdlFld}">
                                                            </div>
                                                            <ul class="unorder-list dataModelFldInputDescription">
                                                                <li class="color-orange">선택 가능한 데이터 모델 필드가 없습니다. 데이터 모델 필드를 직접 입력해 주세요.</li>
                                                            </ul>
                                                            `;
                                } else {
                                    // 데이터모델, 필드가 셀렉트 박스로 선택된 경우
                                    conditionHtml += `
                                                                <span class="td-tit mr1">데이터 모델 필드</span>
                                                                <select class="put-basic put-select size-220" name="selectedDataModelFld">
                                                                    <option selected>선택</option>
                                                            `
                                    dataMdlFldArr = dataModelArr[dataMdlIdx].modelFieldVOList;
                                    dataMdlFldArr.forEach(fld => {
                                        const dataFld = fld.dataFld;
                                        const dataFldNm = fld.dataFldNm;
                                        const selected = (dataFld === '<c:out value="${item.dataMdlFld}"/>') ? 'selected' : '';
                                        conditionHtml += `<option value="\${dataFld}" \${selected}>\${dataFldNm}(\${dataFld})</option>`
                                    });
                                    conditionHtml += `
                                                                    </select>
                                                                    <input type="text" class="put-basic put-txt size-220" name="dataModelFldInput"
                                                                        placeholder="데이터 모델 필드" style="display: none;"/>
                                                                </div>
                                                                <ul class="unorder-list dataModelFldInputDescription" style="display: none;">
                                                                    <li class="color-orange">선택 가능한 데이터 모델 필드가 없습니다. 데이터 모델 필드를 직접 입력해 주세요.</li>
                                                                </ul>
                                                            `;
                                }
                            </c:otherwise>
                        </c:choose>
                        conditionHtml += `
                                            <div class="flex flex-basis-100 jc-start gap20">
                                                <select class="put-basic put-select size-100" name="selectedRangeScope" onchange="fnSelectRange(this)">
                                        `;

                        scpCd = "<c:out value="${item.scpCd}"/>";
                        <c:forEach var="rangeScope" items="${rangeScopeList}">
                            var value = "<c:out value="${rangeScope.comCd}"/>";
                            var name = "<c:out value="${rangeScope.comCdNm}"/>";
                            var selected = (scpCd === value) ? 'selected' : '';

                            conditionHtml += `<option value="\${value}" \${selected}>\${name}</option>`;
                        </c:forEach>
                        conditionHtml += `</select>`;

                        <c:choose>
                            <c:when test="${item.scpCd eq 'IN'}">
                            conditionHtml += `
                                                    <div class="flex jc-start align-items-center gap5">
                                                        <input type="text" class="put-basic put-txt size-100 cond-extra" name="bgngCrtrVl"
                                                            placeholder="123.1234567" value="${item.bgngCrtrVl}"/>
                                                        <select class="put-basic put-select size-60 cond-extra" name="selectedStartCondOp">
                                                            <option value="<c:out value="${condOpList[2].comCd}"/>"
                                                                <c:if test="${condOpList[2].comCd eq item.bgngOptiCndCd}">selected</c:if>>
                                                                <c:out value="${condOpList[2].comCdNm}"/>
                                                            </option>
                                                            <option value="<c:out value="${condOpList[3].comCd}"/>"
                                                                <c:if test="${condOpList[3].comCd eq item.bgngOptiCndCd}">selected</c:if>>
                                                                <c:out value="${condOpList[3].comCdNm}"/>
                                                            </option>
                                                        </select>
                                                        <span class="td-tit ml10">데이터 값</span>
                                                        <select class="put-basic put-select size-60" name="selectedEndCondOp">
                                                            <option value="<c:out value="${condOpList[2].comCd}"/>"
                                                                <c:if test="${condOpList[2].comCd eq item.endOptiCndCd}">selected</c:if>>
                                                                <c:out value="${condOpList[2].comCdNm}"/>
                                                            </option>
                                                            <option value="<c:out value="${condOpList[3].comCd}"/>"
                                                                <c:if test="${condOpList[3].comCd eq item.endOptiCndCd}">selected</c:if>>
                                                                <c:out value="${condOpList[3].comCdNm}"/>
                                                            </option>
                                                        </select>
                                                        <input type="text" class="put-basic put-txt size-100" name="endCrtrVl"
                                                            placeholder="123.1234567" value="${item.endCrtrVl}"/>
                                                    </div>
                                                </div>
                                            `;
                            </c:when>
                            <c:when test="${item.scpCd eq 'OUT'}">
                                conditionHtml += `
                                                    <div class="flex jc-start align-items-center gap5">
                                                        <span class="td-tit">데이터 값</span>
                                                        <select class="put-basic put-select size-60 cond-extra" name="selectedStartCondOp">
                                                            <option value="<c:out value="${condOpList[4].comCd}"/>"
                                                                <c:if test="${condOpList[4].comCd eq item.bgngOptiCndCd}">selected</c:if>>
                                                                <c:out value="${condOpList[4].comCdNm}"/>
                                                            </option>
                                                            <option value="<c:out value="${condOpList[5].comCd}"/>"
                                                                <c:if test="${condOpList[5].comCd eq item.bgngOptiCndCd}">selected</c:if>>
                                                                <c:out value="${condOpList[5].comCdNm}"/>
                                                            </option>
                                                        </select>
                                                        <input type="text" class="put-basic put-txt size-100 cond-extra" name="bgngCrtrVl"
                                                            placeholder="123.1234567" value="${item.bgngCrtrVl}"/>
                                                        <span class="td-tit ml10">또는 데이터 값</span>
                                                        <select class="put-basic put-select size-60" name="selectedEndCondOp">
                                                            <option value="<c:out value="${condOpList[2].comCd}"/>"
                                                                <c:if test="${condOpList[2].comCd eq item.endOptiCndCd}">selected</c:if>>
                                                                <c:out value="${condOpList[2].comCdNm}"/>
                                                            </option>
                                                            <option value="<c:out value="${condOpList[3].comCd}"/>"
                                                                <c:if test="${condOpList[3].comCd eq item.endOptiCndCd}">selected</c:if>>
                                                                <c:out value="${condOpList[3].comCdNm}"/>
                                                            </option>
                                                        </select>
                                                        <input type="text" class="put-basic put-txt size-100" name="endCrtrVl"
                                                            placeholder="123.1234567" value="${item.endCrtrVl}"/>
                                                    </div>
                                                </div>
                                            `;
                            </c:when>
                            <c:otherwise>
                                conditionHtml += `
                                                    <div class="flex jc-start align-items-center gap5">
                                                        <span class="td-tit ml10">데이터 값</span>
                                                        <select class="put-basic put-select size-60" name="selectedEndCondOp">
                                                            <c:forEach var="condOp" items="${condOpList}">
                                                                <option value="<c:out value="${condOp.comCd}"/>" <c:if test="${condOp.comCd eq item.endOptiCndCd}">selected</c:if>>
                                                                    <c:out value="${condOp.comCdNm}"/>
                                                                </option>
                                                            </c:forEach>
                                                        </select>
                                                        <input type="text" class="put-basic put-txt size-100" name="endCrtrVl"
                                                            placeholder="123.1234567" value="${item.endCrtrVl}"/>
                                                    </div>
                                                </div>
                                            `;
                            </c:otherwise>
                        </c:choose>
                        <c:choose>
                            <c:when test="${empty item.lgcOptiCd or item.lgcOptiCd eq '' or item.lgcOptiCd eq 'OR'}">
                                <c:if test="${result.alarmEventConditionManageVOList[status.index + 1] eq null or result.alarmEventConditionManageVOList[status.index + 1] eq ''}">
                                    conditionHtml += `
                                                    <button type="button" class="btn btn-line with-icon addAndCondition" onclick="fnAddAndCondition(this)">
                                                        <svg class="svg-inline--fa fa-plus" aria-hidden="true" focusable="false" data-prefix="fas" data-icon="plus" role="img" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512" data-fa-i2svg=""><path fill="currentColor" d="M256 80c0-17.7-14.3-32-32-32s-32 14.3-32 32V224H48c-17.7 0-32 14.3-32 32s14.3 32 32 32H192V432c0 17.7 14.3 32 32 32s32-14.3 32-32V288H400c17.7 0 32-14.3 32-32s-14.3-32-32-32H256V80z"></path></svg><!-- <i class="fa-solid fa-plus"></i> Font Awesome fontawesome.com -->
                                                        AND
                                                    </button>
                                                `;
                                </c:if>
                                conditionHtml += `
                                                    <ul class="unorder-list">
                                                        <li class="color-orange">AND 조건은 데이터 당 최대 2개까지 추가할 수 있습니다.</li>
                                                    </ul>
                                                </div>
                                            `;
                            </c:when>
                            <c:otherwise>
                                <c:if test="${result.alarmEventConditionManageVOList[status.index + 1] eq null or result.alarmEventConditionManageVOList[status.index + 1] eq ''
                                    or result.alarmEventConditionManageVOList[status.index + 1].lgcOptiCd eq 'OR'}">
                                    conditionHtml += `
                                                    <div class="btn-wrap center mt10">
                                                        <button type="button" class="btn btn-line with-icon addAndCondition" onclick="fnAddAndCondition(this)">
                                                            <svg class="svg-inline--fa fa-plus" aria-hidden="true" focusable="false" data-prefix="fas" data-icon="plus" role="img" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 448 512" data-fa-i2svg=""><path fill="currentColor" d="M256 80c0-17.7-14.3-32-32-32s-32 14.3-32 32V224H48c-17.7 0-32 14.3-32 32s14.3 32 32 32H192V432c0 17.7 14.3 32 32 32s32-14.3 32-32V288H400c17.7 0 32-14.3 32-32s-14.3-32-32-32H256V80z"></path></svg><!-- <i class="fa-solid fa-plus"></i> Font Awesome fontawesome.com -->
                                                            AND
                                                        </button>
                                                `;
                                </c:if>
                                conditionHtml += `
                                                        <button type="button" class="btn btn-line ml5 deleteAndCondition" onclick="fnDeleteAndCondition(this)">
                                                            <i class="fa-solid fa-trash"></i>
                                                            삭제
                                                        </button>
                                                    </div>
                                        `;
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                    $("#alarmEventConditionTable tbody").append(conditionHtml);

                    if (orConditionExist) {
                        $(".deleteOrCondition").show();
                    }
                })

                dataTable.clear();
                dataTable.rows.add(dvcArr);
                dataTable.draw();
            });
        } else {
            let conditionHtml = `
                        <tr class="small-pad">
                            <th><label for="" class="required">데이터</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <div class="flex jc-start align-items-center gap5">

                                        <span class="td-tit mr1">데이터 모델 필드</span>
                                        <select class="put-basic put-select size-220" name="selectedDataModelFld">
                                            <option selected>선택</option>
                                        </select>

                                        <input type="text" class="put-basic put-txt size-220" name="dataModelFldInput"
                                               placeholder="데이터 모델 필드" style="display: none;"/>
                                    </div>
                                    <ul class="unorder-list dataModelFldInputDescription" style="display: none;">
                                        <li class="color-orange">선택 가능한 데이터 모델 필드가 없습니다. 데이터 모델 필드를 직접 입력해 주세요.</li>
                                    </ul>
                                    <div class="flex flex-basis-100 jc-start gap20">
                                        <select class="put-basic put-select size-100" name="selectedRangeScope" onchange="fnSelectRange(this)">
                                            <c:forEach var="item" items="${rangeScopeList}">
                                                <option value="<c:out value="${item.comCd}"/>">
                                                    <c:out value="${item.comCdNm}"/>
                                                </option>
                                            </c:forEach>
                                        </select>
                                        <div class="flex jc-start align-items-center gap5">
                                            <span class="td-tit ml10">데이터 값</span>
                                            <select class="put-basic put-select size-60" name="selectedEndCondOp">
                                                <c:forEach var="item" items="${condOpList}">
                                                    <option value="<c:out value="${item.comCd}"/>">
                                                        <c:out value="${item.comCdNm}"/>
                                                    </option>
                                                </c:forEach>
                                            </select>
                                            <input type="text" class="put-basic put-txt size-100" name="endCrtrVl"
                                                   placeholder="123.1234567"/>
                                        </div>
                                    </div>
                                    <button type="button" class="btn btn-line with-icon addAndCondition"
                                            onclick="fnAddAndCondition(this)">
                                        <i class="fa-solid fa-plus"></i>
                                        AND
                                    </button>
                                    <ul class="unorder-list">
                                        <li class="color-orange">AND 조건은 데이터 당 최대 2개까지 추가할 수 있습니다.</li>
                                    </ul>
                                </div>
                            </td>
                        </tr>
                `;
            $("#alarmEventConditionTable tbody").append(conditionHtml);
        }

        $("input[name='prdLmtYnRadio']").change(function () {
            prdLmtYn = $("input[name='prdLmtYnRadio']:checked").val();
            $("#bgngYmd").val('');
            $("#endYmd").val('');
            if (prdLmtYn === "Y") {
                $("#prdLmtDiv").show();
            } else {
                $("#prdLmtDiv").hide();
            }
        })

        $("#ALARM_URL").change(function () {
            $("#urlInputDiv .flex.jc-start.gap5").each(function () {
                const hasMinus = $(this).find(".fa-minus").length > 0;
                if (hasMinus) {
                    $(this).remove();
                }
            })

            $("input[name='url']").val('');
            if ($(this).is(":checked")) {
                $("#urlInputDiv").show();
            } else {
                $("#urlInputDiv").hide();
            }
        })

        $("input[name='rcptnLmtYnRadio']").change(function () {
            rcptnLmtYn = $("input[name='rcptnLmtYnRadio']:checked").val();
            if (rcptnLmtYn === "Y") {
                $("#rcptnLmtDiv").show();
            } else {
                $("#rcptnLmtDiv").hide();
            }
        })
    })

    function fnSave() {
        srvcId = $("#selectedService option:selected").data('srvcid');
        ntcnNm = $("#ntcnNm").val();
        let sysNtcnRcptnYn = 'N';
        let emlRcptnYn = 'N';
        let urlRcptnYn = 'N';
        let smsRcptnYn = 'N';

        if (!srvcId) {
            alert("서비스는 필수로 선택되어야 합니다.");
            return;
        }

        if (ntcnNm === '') {
            alert("알림명은 필수로 입력되어야 합니다.");
            $("#ntcnNm").focus();
            return;
        }

        if (ntcnNm.length > 50) {
            alert("알림명은 최대 50자 까지 입력 가능합니다.");
            $("#ntcnNm").focus();
            return;
        }

        if (targetDvcArr.length === 0) {
            alert("기기는 최소 한 개 이상 선택되어야 합니다.");
            return;
        }

        if (targetUserArr.length === 0) {
            alert("사용자는 최소 한 명 이상 선택되어야 합니다.");
            return;
        }

        let dows = [];
        const dowEls = document.querySelectorAll('input[name="dow"]:checked');
        dowEls.forEach(dow => {
            dows.push({dowCd: dow.value});
        })

        if (dows.length === 0) {
            alert("요일은 최소 한 개 이상 선택되어야 합니다.");
            return;
        }

        const rcptnEls = document.querySelectorAll('input[name="rcptn"]:checked');

        if (rcptnEls.length === 0) {
            alert("메시지 수신 유형은 최소 한 개 이상 선택되어야 합니다.");
            return;
        }

        rcptnEls.forEach(rcptn => {
            const value = rcptn.value;
            if (value === 'ALARM_SYS_NTCN') {
                sysNtcnRcptnYn = 'Y';
            } else if (value === 'ALARM_EMAIL') {
                emlRcptnYn = 'Y';
            } else if (value === 'ALARM_URL') {
                urlRcptnYn = 'Y';
            } else {
                smsRcptnYn = 'Y';
            }
        })

        let srvcDataModelId = $('select[name="selectedDataModel"]').val();

        let isValidCond = true;
        let optiSeq = 1;
        let ntcnCnds = [];
        $("#alarmEventConditionTable tbody tr:gt(0)").each(function () {
            const row = $(this);
            if (row.hasClass('bg-gray')) {
                return;
            }

            let dataModelFld;
            let lgcOptiCd;
            let range;
            let startCondOp;
            let bgngCrtrVl;
            let endCondOp;
            let endCrtrVl;
            if (row.hasClass('small-pad')) {
                // 데이터모델 필드가 존재하지 않아 수동으로 입력한 경우
                if (row.find('input[name="dataModelFldInput"]').is(':visible')) {
                    dataModelFld = row.find('input[name="dataModelFldInput"]').val();
                } else {
                    dataModelFld = row.find('select[name="selectedDataModelFld"]').val();
                }

                range = range = row.find('select[name="selectedRangeScope"]').val();
                if (range !== '범위') {
                    startCondOp = row.find('select[name="selectedStartCondOp"]').val();
                    bgngCrtrVl = row.find('input[name="bgngCrtrVl"]').val();
                }

                endCondOp = row.find('select[name="selectedEndCondOp"]').val();
                endCrtrVl = row.find('input[name="endCrtrVl"]').val();
            }

            if (row.hasClass('bg-blue')) {
                lgcOptiCd = 'AND';
            } else if (row.prev().hasClass('bg-gray')) {
                lgcOptiCd = 'OR';
            }

            const ntcnCndData = {
                dataMdlFld: dataModelFld,
                lgcOptiCd: lgcOptiCd,
                optiSeq: optiSeq,
                scpCd: range,
                bgngOptiCndCd: startCondOp,
                bgngCrtrVl: bgngCrtrVl,
                endOptiCndCd: endCondOp,
                endCrtrVl: endCrtrVl,
                useYn: 'Y'
            };

            if (!isValidCndData(row, ntcnCndData)) {
                isValidCond = false;
            }

            ntcnCnds.push(ntcnCndData);
            optiSeq++;
        });

        if (!isValidCond) {
            return false;
        }

        let urlInputs;
        let urlList = [];
        if (urlRcptnYn === 'Y') {
            urlInputs = document.querySelectorAll('input[name="url"]');
            const urlSet = new Set();
            for (let i = 0; i < urlInputs.length; i++) {
                const input = urlInputs[i];
                const value = input.value.trim();
                if (value === '') {
                    alert("URL 입력을 확인해 주세요.");
                    input.focus();
                    return;
                }

                if (urlSet.has(value)) {
                    alert("동일한 URL은 입력할 수 없습니다.");
                    input.focus();
                    return;
                }

                urlSet.add(value);
                urlList.push({url: value});
            }
        }

        let rcptnLmtBgngHm;
        let rcptnLmtEndHm;
        if (rcptnLmtYn === 'Y') {
            rcptnLmtBgngHm = $("#rcptnLmtBgngHm").val();
            rcptnLmtEndHm = $("#rcptnLmtEndHm").val()

            if (rcptnLmtBgngHm === '' || rcptnLmtEndHm === '') {
                alert("수신 제한 시간을 설정해 주세요.");
                return;
            }
        }

        const data = {
            saveSe: $("input[name=saveSe]").val(),
            srvcNtcnId: $("#srvcNtcnId").val(),
            srvcId: srvcId,
            ntcnNm: ntcnNm,
            prdLmtYn: prdLmtYn,
            alarmEventDowVOList: dows,
            bgngYmd: $("#bgngYmd").val(),
            endYmd: $("#endYmd").val(),
            srvcDataMdlId: srvcDataModelId,
            alarmEventTargetDeviceManageVOList: targetDvcArr,
            alarmEventTargetUserManageVOList: targetUserArr,
            alarmEventConditionManageVOList: ntcnCnds,
            msgStng: $('input[name="msgStng"]').val(),
            sysNtcnRcptnYn: sysNtcnRcptnYn,
            emlRcptnYn: emlRcptnYn,
            urlRcptnYn: urlRcptnYn,
            smsRcptnYn: smsRcptnYn,
            alarmEventUrlVOList: urlList,
            rcptnLmtYn: rcptnLmtYn,
            rcptnLmtBgngHm: rcptnLmtBgngHm,
            rcptnLmtEndHm: rcptnLmtEndHm
        }

        if ($("input[name=saveSe]").val() === 'c') {
            $.ajax({
                url: ctx + "<c:url value='/ss/em/createAlarmEventAjax.do'/>",
                type: "POST",
                contentType: "application/json",
                data: JSON.stringify(data),
                success(result) {
                    if (result.status === "SUCCESS") {
                        alert(result.message);
                        fnMove('list');
                    }
                },
                error(result) {
                    // 서버측 valid 에서 여러 필드가 실패했을 경우 가장 앞의 메시지만 alert 한다.
                    const response = result.responseJSON;
                    if (response.code === 400) {
                        const errorMessage = parseErrorMessage(response.message);
                        alert(errorMessage.description);
                    } else {
                        alert("알 수 없는 오류가 발생했습니다.");
                    }
                }
            });
        } else {
            $.ajax({
                url: ctx + "<c:url value='/ss/em/updateAlarmEventAjax.do'/>",
                type: "POST",
                contentType: "application/json",
                data: JSON.stringify(data),
                success(result) {
                    if (result.status === "SUCCESS") {
                        alert(result.message);
                        fnMove('list');
                    }
                },
                error(result) {
                    // 서버측 valid 에서 여러 필드가 실패했을 경우 가장 앞의 메시지만 alert 한다.
                    const response = result.responseJSON;
                    if (response.code === 400) {
                        const errorMessage = parseErrorMessage(response.message);
                        alert(errorMessage.description);
                    } else {
                        alert("알 수 없는 오류가 발생했습니다.");
                    }
                }
            })
        }
    }

    // 알람 조건 데이터를 검증한다.
    function isValidCndData(row, cndData) {
        // 데이터 모델 검증
        if (!$('.dataModelSpan').is(':hidden') && cndData.srvcDataMdlId === '선택') {
            alert("데이터 모델은 필수로 선택되어야 합니다.");
            return false;
        }

        // 데이터 모델 필드 검증
        if (cndData.srvcDataMdlId !== '선택' && cndData.dataMdlFld === '선택') {
            alert("데이터 모델 필드는 필수로 선택되어야 합니다.");
            return false;
        } else if (cndData.dataMdlFld === '') {
            alert("데이터 모델 필드는 필수로 입력되어야 합니다.");
            row.find('input[name="dataModelFldInput"]').focus();
            return false;
        }

        // 데이터 범위에 따른 데이터 값 검증
        if (cndData.scpCd === 'IN' || cndData.scpCd === 'OUT') {
            if (!isValidBaseVal(cndData.bgngCrtrVl)) {
                alert("올바르지 않은 데이터 값 입력입니다.");
                row.find('input[name="bgngCrtrVl"]').focus();
                return false;
            }
        }

        if (!isValidBaseVal(cndData.endCrtrVl)) {
            alert("올바르지 않은 데이터 값 입력입니다.");
            row.find('input[name="endCrtrVl"]').focus();

            return false;
        }

        return true;
    }

    // 데이터 값을 decimal(10, 7)에 맞는지 검증한다.
    function isValidBaseVal(val) {
        const regex = /^-?\d{1,3}(\.\d{1,7})?$/;

        if (!regex.test(val)) {
            return false;
        }

        const num = parseFloat(val);
        return Math.abs(num) < 1000;
    }

    function parseErrorMessage(message) {
        const errors = message.split(",");

        const match = errors[0].match(/^(\S+)\s+(.+)$/);
        const id = match[1];
        const description = match[2];

        return {id, description};
    }

    function fnAddUrlInput() {
        const urlInput = `
            <div class="flex jc-start gap5">
                <input type="text" name="url" class="put-basic put-txt" placeholder="URL"/>
                <button type="button" class="btn btn-line-icon" onclick="fnDeleteUrlInput(this)">
                    <i class="fa-solid fa-minus"></i>
                </button>
            </div>
        `;
        $("#urlInputDiv").append(urlInput);
    }

    function fnDeleteUrlInput(elem) {
        $(elem).closest('.flex').remove();
    }

    function fnMove(page) {
        if (page === 'list') {
            document.moveFrm.action = "<c:url value="/ss/em/selectAlarmEventListView.do"/>"
        }
        document.moveFrm.submit();
    }

    function fnInit() {
        dataTable = new DataTable('#grid', {
            searching: true,
            lengthChange: false,
            dom: 'lrt',
            paging: false,
            order: [2, 'desc'],
            ordering: true,
            language: {
                info: '',
                infoEmpty: '',
                infoFiltered: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`,
                zeroRecords: '검색된 기기가 존재하지 않습니다.',
            },
            columns: [
                {
                    data: null,
                    title: `<div class="check-wrap">
                                <span>
                                    <input type="checkbox" id="selectAll" class="put-check" onclick="fnSelectAll(this, 'popSelectDeviceBody');"/>
                                    <label for="selectAll" class="check-label"></label>
                                </span>
                            </div>
                            `,
                    render: function (data, type, row) {
                        return `<div class="check-wrap">
                                    <span>
                                        <input type="checkbox" name="dvcId" id="\${row.dvcId}" value="\${row.dvcId}" onclick="fnSelectValid(this, 'selectAll');" class="put-check"/>
                                        <label for="\${row.dvcId}" class="check-label"></label>
                                    </span>
                                </div>
                                `;
                    }
                },
                {data: 'dvcNm', title: '기기 이름'},
                {data: 'dvcId', title: '기기 아이디'}
            ],
            columnDefs: [
                {targets: 0, width: '5%', className: 'dt-head-center dt-body-center no-sort', orderable: false},
                {targets: 1, className: 'dt-head-center dt-body-center'},
                {targets: 2, className: 'dt-head-center dt-body-center'}
            ]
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
            },
            columns: [
                {
                    data: null,
                    title: `<div class="check-wrap">
                                <span>
                                    <input type="checkbox" id="selectAllUser" class="put-check" onclick="fnSelectAll(this, 'popSelectUserBody');"/>
                                    <label for="selectAllUser" class="check-label"></label>
                                </span>
                            </div>
                            `,
                    render: function (data, type, row) {
                        return `<div class="check-wrap">
                                    <span>
                                        <input type="checkbox" name="userId" id="\${row.userId}" value="\${row.userId}" onclick="fnSelectValid(this, 'selectAllUser');" class="put-check"/>
                                        <label for="\${row.userId}" class="check-label"></label>
                                    </span>
                                </div>
                                `;
                    }
                },
                {data: 'userNm', title: '사용자 이름'},
                {data: 'userId', title: '사용자 아이디'}
            ],
            columnDefs: [
                {targets: 0, width: '5%', className: 'dt-head-center dt-body-center no-sort', orderable: false},
                {targets: 1, className: 'dt-head-center dt-body-center'},
                {targets: 2, className: 'dt-head-center dt-body-center'}
            ]
        });

        $("#userSearch").on('keyup', function () {
            const keyword = this.value;
            userDataTable.search(keyword).draw();
        });

    }

    function selectService() {
        srvcId = $("#selectedService option:selected").data('srvcid');
        srvcRi = $("#selectedService option:selected").val();

        if (srvcRi === '선택') {
            dvcArr = [];
            dataModelArr = [];
            targetDvcArr = [];
            return;
        }

        // 기기 목록을 가져온다.
        cm.ajax({
                url: "<c:url value="/dm/dm/selectManageDeviceListAjax.do"/>",
                data: {
                    srvcRi: srvcRi
                },
            },
            function (result) {
                dvcArr = result.resultList;

                if (dvcArr.length === 0) {
                    alert("선택한 서비스에 등록된 기기가 없습니다.");
                    srvcRi = '선택';
                    dvcRi = '';
                    $("#selectedService").val("선택").prop("selected", true);
                    dataTable.clear();
                    dataTable.draw();
                    $("#dvcAllChk").prop("checked", false)
                    $("#selectedDvc").val('');
                    fnDeleteOrCondition();
                    return false;
                }

                dataTable.clear();
                dataTable.rows.add(dvcArr);
                dataTable.draw();
            });

        // 서비스 사용자 목록을 가져온다.
        cm.ajax({
            url: ctx + '<c:url value="/sm/sm/selectServiceUserListAjax.do"/>',
            data: {
                srvcId: srvcId
            },
        }, function (result) {
            userArr = result.resultList;

            userDataTable.clear();
            userDataTable.rows.add(userArr);
            userDataTable.draw();
        })
    }

    function selectPop(btnElem, popName) {
        if (srvcRi === '선택') {
            alert("서비스를 선택해 주세요.");
            return;
        }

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

    function selectDate(param) {
        $("#bgngYmd").val(today);

        if (param === "week") {
            let week = new Date();
            week.setDate(date.getDate() + 7);
            week = convertDateFormat(week);

            $("#endYmd").val(week);
            return;
        }

        if (param === "month") {
            let month = new Date();
            month.setMonth(date.getMonth() + 1);
            month = convertDateFormat(month);

            $("#endYmd").val(month);
            return;
        }

        if (param === "year") {
            let year = new Date();
            year.setFullYear(year.getFullYear() + 1);
            year = convertDateFormat(year);

            $("#endYmd").val(year);
        }
    }

    // 전체 선택
    function fnSelectAll(e, target) {
        let chkInputs = document.querySelectorAll('#' + target + ' input[type="checkbox"]');
        chkInputs.forEach((input) => {
            input.checked = e.checked;
        });
    }

    // 선택 검증
    function fnSelectValid(chkEl, targetId) {
        let chkValid = true;
        chkEl.closest('tbody').querySelectorAll('input[type="checkbox"]').forEach((chkEl) => {
            if (!chkEl.checked) {
                chkValid = false;
                return false;
            }
        });

        let targetEl = document.querySelector('#' + targetId);
        targetEl.checked = chkValid;
    }

    function fnDvcAllCheck() {
        const checkbox = $("#dvcAllChk");
        const selectedDvc = $("#selectedDvc");
        dvcRi = '';

        if ($("#selectedService option:selected").val() === '선택') {
            alert("서비스를 선택해 주세요.");
            checkbox.prop("checked", false);
            return;
        }

        if (checkbox.prop("checked")) {
            const firstDvc = dvcArr[0];

            // 서비스의 기기가 1개일 경우
            if (dvcArr.length === 1) {
                dvcRi = firstDvc.ri;
            }

            targetDvcArr = [];
            dvcArr.forEach((item) => {
                targetDvcArr.push(item);
            })

            const text = `[\${firstDvc.dvcNm} (\${firstDvc.dvcId})] 외 \${dvcArr.length - 1}개`;
            selectedDvc.val(text);
            $('#alarmEventConditionTable tbody tr:not(:first)').remove();
            let conditionHtml = `
                        <tr class="small-pad">
                            <th><label for="" class="required">데이터</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <div class="flex jc-start align-items-center gap5">

                                        <span class="td-tit mr1">데이터 모델 필드</span>
                                        <select class="put-basic put-select size-220" name="selectedDataModelFld">
                                            <option selected>선택</option>
                                        </select>

                                        <input type="text" class="put-basic put-txt size-220" name="dataModelFldInput"
                                               placeholder="데이터 모델 필드" style="display: none;"/>
                                    </div>
                                    <ul class="unorder-list dataModelFldInputDescription" style="display: none;">
                                        <li class="color-orange">선택 가능한 데이터 모델 필드가 없습니다. 데이터 모델 필드를 직접 입력해 주세요.</li>
                                    </ul>
                                    <div class="flex flex-basis-100 jc-start gap20">
                                        <select class="put-basic put-select size-100" name="selectedRangeScope" onchange="fnSelectRange(this)">
                                            <c:forEach var="item" items="${rangeScopeList}">
                                                <option value="<c:out value="${item.comCd}"/>">
                                                    <c:out value="${item.comCdNm}"/>
                                                </option>
                                            </c:forEach>
                                        </select>
                                        <div class="flex jc-start align-items-center gap5">
                                            <span class="td-tit ml10">데이터 값</span>
                                            <select class="put-basic put-select size-60" name="selectedEndCondOp">
                                                <c:forEach var="item" items="${condOpList}">
                                                    <option value="<c:out value="${item.comCd}"/>">
                                                        <c:out value="${item.comCdNm}"/>
                                                    </option>
                                                </c:forEach>
                                            </select>
                                            <input type="text" class="put-basic put-txt size-100" name="endCrtrVl"
                                                   placeholder="123.1234567"/>
                                        </div>
                                    </div>
                                    <button type="button" class="btn btn-line with-icon addAndCondition"
                                            onclick="fnAddAndCondition(this)">
                                        <i class="fa-solid fa-plus"></i>
                                        AND
                                    </button>
                                    <ul class="unorder-list">
                                        <li class="color-orange">AND 조건은 데이터 당 최대 2개까지 추가할 수 있습니다.</li>
                                    </ul>
                                </div>
                            </td>
                        </tr>
                `;
            $("#alarmEventConditionTable tbody").append(conditionHtml);
            fnAddDataModel();
        } else {
            targetDvcArr = [];
            selectedDvc.val('');
            $('select[name="selectedDataModel"] option').remove();
            $('select[name="selectedDataModel"]').append('<option>선택</optin>');
            $('select[name="selectedDataModelFld"] option').remove();
            $('select[name="selectedDataModelFld"]').append('<option>선택</optin>');
        }

        if ($(".changeDvcOnAlarmEventUpdateWarning").is(":visible")) {
            $(".changeDvcOnAlarmEventUpdateWarning").hide();
        }
    }

    function fnAddDevice() {
        const selectedDvc = $("#selectedDvc");
        targetDvcArr = [];
        let firstItem = "";

        dataTable.rows().every(function () {
            const row = this.node();
            const checkbox = $(row).find('input[type="checkbox"]');

            if (checkbox.prop('checked')) {
                const data = this.data();
                targetDvcArr.push(data);

                if (firstItem === "") {
                    firstItem = data;
                }
            }
        });

        // 모달 해제
        $(".layerpop1").fadeOut().addClass('off');
        $('.btn-put').removeClass('on').addClass('off');

        $('body').removeClass('scrollLock');

        document.querySelector('#selectAll').checked = false;
        document.querySelectorAll('#popSelectDeviceBody input[type="checkbox"]').forEach((chkItem) => {
            chkItem.checked = false;
        });

        if (targetDvcArr.length === 0) {
            selectedDvc.val('');
            $('select[name="selectedDataModel"] option').remove();
            $('select[name="selectedDataModel"]').append('<option>선택</optin>');
            $('select[name="selectedDataModelFld"] option').remove();
            $('select[name="selectedDataModelFld"]').append('<option>선택</optin>');

            return;
        }

        const checkbox = $("#dvcAllChk");
        if (dvcArr.length === targetDvcArr.length) {
            checkbox.prop("checked", true);
        } else {
            checkbox.prop("checked", false);
        }

        let text;
        if (targetDvcArr.length > 1) {
            dvcRi = '';
            text = `[\${firstItem.dvcNm} (\${firstItem.dvcId})] 외 \${targetDvcArr.length - 1}개`
        } else {
            dvcRi = firstItem.ri;
            text = `[\${firstItem.dvcNm} (\${firstItem.dvcId})]`
        }
        selectedDvc.val(text);

        $('#alarmEventConditionTable tbody tr:not(:first)').remove();
        let conditionHtml = `
                        <tr class="small-pad">
                            <th><label for="" class="required">데이터</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <div class="flex jc-start align-items-center gap5">

                                        <span class="td-tit mr1">데이터 모델 필드</span>
                                        <select class="put-basic put-select size-220" name="selectedDataModelFld">
                                            <option selected>선택</option>
                                        </select>

                                        <input type="text" class="put-basic put-txt size-220" name="dataModelFldInput"
                                               placeholder="데이터 모델 필드" style="display: none;"/>
                                    </div>
                                    <ul class="unorder-list dataModelFldInputDescription" style="display: none;">
                                        <li class="color-orange">선택 가능한 데이터 모델 필드가 없습니다. 데이터 모델 필드를 직접 입력해 주세요.</li>
                                    </ul>
                                    <div class="flex flex-basis-100 jc-start gap20">
                                        <select class="put-basic put-select size-100" name="selectedRangeScope" onchange="fnSelectRange(this)">
                                            <c:forEach var="item" items="${rangeScopeList}">
                                                <option value="<c:out value="${item.comCd}"/>">
                                                    <c:out value="${item.comCdNm}"/>
                                                </option>
                                            </c:forEach>
                                        </select>
                                        <div class="flex jc-start align-items-center gap5">
                                            <span class="td-tit ml10">데이터 값</span>
                                            <select class="put-basic put-select size-60" name="selectedEndCondOp">
                                                <c:forEach var="item" items="${condOpList}">
                                                    <option value="<c:out value="${item.comCd}"/>">
                                                        <c:out value="${item.comCdNm}"/>
                                                    </option>
                                                </c:forEach>
                                            </select>
                                            <input type="text" class="put-basic put-txt size-100" name="endCrtrVl"
                                                   placeholder="123.1234567"/>
                                        </div>
                                    </div>
                                    <button type="button" class="btn btn-line with-icon addAndCondition"
                                            onclick="fnAddAndCondition(this)">
                                        <i class="fa-solid fa-plus"></i>
                                        AND
                                    </button>
                                    <ul class="unorder-list">
                                        <li class="color-orange">AND 조건은 데이터 당 최대 2개까지 추가할 수 있습니다.</li>
                                    </ul>
                                </div>
                            </td>
                        </tr>
                `;
        $("#alarmEventConditionTable tbody").append(conditionHtml);

        fnAddDataModel();
    }

    function fnAddDataModel() {
        $('select[name="selectedDataModel"] option').remove();
        $('select[name="selectedDataModel"]').append('<option>선택</optin>');
        $('select[name="selectedDataModelFld"] option').remove();
        $('select[name="selectedDataModelFld"]').append('<option>선택</optin>');

        // 단일 기기를 선택한 경우, 해당 기기의 데이터모델을 가져온다.
        if (targetDvcArr.length === 1) {
            cm.ajax({
                url: "<c:url value="/dm/dm/selectDeviceAjax.do"/>",
                async: false,
                data: {
                    ri: dvcRi
                },
            }, function (result) {
                dataModelArr = result.result.dataModelManageVOList;
            })
            // 여러 기기를 선택한 경우, 서비스 기본 데이터모델을 가져온다.
        } else {
            cm.ajax({
                url: "<c:url value="/sm/sm/selectServiceAjax.do"/>",
                async: false,
                contentType: "application/json",
                data: JSON.stringify({
                    ri: srvcRi,
                    searchUseYn: "Y",
                }),
            }, function (result) {
                console.log('result - ' , result);
                dataModelArr = result.result.dataModelManageVOList;
            })
        }

        if (dataModelArr.length === 0) {
            // $('.dataModelSpan').hide();
            // $('select[name="selectedDataModel"]').hide();
            $('select[name="selectedDataModelFld"]').hide();
            $('input[name="dataModelFldInput"]').show();
            $('.dataModelFldInputDescription').show();

            return false;
        }

        $('.dataModelSpan').show();
        $('select[name="selectedDataModel"]').show();
        $('select[name="selectedDataModelFld"]').show();
        $('input[name="dataModelFldInput"]').hide();
        $('.dataModelFldInputDescription').hide();
        dataModelArr.forEach((mdl, index) => {
            let value = mdl.srvcDataMdlId;
            let name = mdl.dataMdlNm;
            let selected = (value === srvcDataMdlId) ? 'selected' : '';
            if (selected !== '') {
                dataMdlIdx = index;
            }
            let option = `<option value=\${value} \${selected}>\${name}</option`;
            $('select[name="selectedDataModel"]').append(option);
        })
    }

    // 전체 사용자를 메시지 수신 대상으로 선택한다.
    function fnUserAllCheck() {
        const checkbox = $("#userAllChk");
        const selectedUser = $("#selectedUser");

        if ($("#selectedService option:selected").val() === '선택') {
            alert("서비스를 선택해 주세요.");
            checkbox.prop("checked", false);
            return;
        }

        if (checkbox.prop("checked")) {
            const firstUser = userArr[0];

            targetUserArr = [];
            userArr.forEach((item) => {
                targetUserArr.push(item);
            })

            const text = `[\${firstUser.userNm} (\${firstUser.userId})] 외 \${userArr.length - 1}명`;
            selectedUser.val(text);
        } else {
            targetUserArr = [];
            selectedUser.val('');
        }
    }

    function fnAddUser() {
        const selectedUser = $("#selectedUser");
        targetUserArr = [];
        let firstItem = "";

        userDataTable.rows().every(function () {
            const row = this.node();
            const checkbox = $(row).find('input[type="checkbox"]');

            if (checkbox.prop('checked')) {
                const data = this.data();
                targetUserArr.push(data);

                if (firstItem === "") {
                    firstItem = data;
                }
            }
        });

        // 모달 해제
        $(".layerpop2").fadeOut().addClass('off');
        $('.btn-put').removeClass('on').addClass('off');

        $('body').removeClass('scrollLock');

        document.querySelector('#selectAllUser').checked = false;
        document.querySelectorAll('#popSelectUserBody input[type="checkbox"]').forEach((chkItem) => {
            chkItem.checked = false;
        });

        if (targetUserArr.length === 0) {
            selectedUser.val('');

            return;
        }

        const checkbox = $("#userAllChk");
        if (userArr.length === targetUserArr.length) {
            checkbox.prop("checked", true);
        } else {
            checkbox.prop("checked", false);
        }

        let text;
        if (targetUserArr.length > 1) {
            text = `[\${firstItem.userNm} (\${firstItem.userId})] 외 \${targetUserArr.length - 1}명`
        } else {
            text = `[\${firstItem.userNm} (\${firstItem.userId})]`
        }
        selectedUser.val(text);
    }

    // AND 조건을 추가한다.
    function fnAddAndCondition(btnElem) {
        if (srvcRi === '선택') {
            alert("서비스를 선택해 주세요.");
            return;
        }

        if (targetDvcArr.length === 0) {
            alert("기기를 선택해 주세요.");
            return;
        }

        const button = $(btnElem);
        const currentTr = button.closest('tr');
        const allTrs = $("#alarmEventConditionTable tbody tr");

        const currentIndex = allTrs.index(currentTr);

        let andCount = 0;
        for (let i = currentIndex; i >= 0; i--) {
            const className = allTrs.eq(i).attr('class') || '';
            if (className.includes('bg-blue')) {
                andCount++;
            } else if (className === 'small-pad' || className === 'bg-gray') {
                break;
            }
        }

        if (andCount >= 2) {
            alert("더이상 추가할 수 없습니다.");
            return;
        }

        let dataModelFldOptions;
        dataModelFldArr.forEach(mdl => {
            const value = mdl.dataFld;
            const name = mdl.dataFldNm;
            dataModelFldOptions += `<option value="\${value}">\${name}(\${value})</option>`;
        });

        let andRow = `
            <tr class="bg-blue small-pad">
                <th><span class="td-tit">AND</span></th>
                    <td>
                        <div class="flex flex-wrap jc-start gap5">
                            <div class="flex jc-start align-items-center gap5">
            `;

        if (dataModelFldArr.length === 0) {
            andRow += `
                                <span class="td-tit mr1">데이터 모델 필드</span>
                                    <select class="put-basic put-select size-220" name="selectedDataModelFld" style="display: none;">
                                        <option>선택</option>
                                    </select>

                                    <input type="text" class="put-basic put-txt size-220" name="dataModelFldInput"
                                        placeholder="데이터 모델 필드"/>
                            </div>
                            <ul class="unorder-list dataModelFldInputDescription">
                                <li class="color-orange">선택 가능한 데이터 모델 필드가 없습니다. 데이터 모델 필드를 직접 입력해 주세요.</li>
                            </ul>
            `
        } else {
            andRow += `
                                <span class="td-tit mr1">데이터 모델 필드</span>
                                <select class="put-basic put-select size-220" name="selectedDataModelFld">
                                    <option>선택</option>
                                    \${dataModelFldOptions}
                                </select>
                                <input type="text" class="put-basic put-txt size-220" name="dataModelFldInput"
                                    placeholder="데이터 모델 필드" style="display: none;"/>
                            </div>
                            <ul class="unorder-list dataModelFldInputDescription" style="display: none;">
                                <li class="color-orange">선택 가능한 데이터 모델 필드가 없습니다. 데이터 모델 필드를 직접 입력해 주세요.</li>
                            </ul>
            `
        }
        andRow += `
                            <div class="flex flex-basis-100 jc-start gap20">
                                <select class="put-basic put-select size-100" name="selectedRangeScope" onchange="fnSelectRange(this)">`;
        <c:forEach var="item" items="${rangeScopeList}">
        andRow += `
                                    <option value="<c:out value="${item.comCd}"/>">
                                        <c:out value="${item.comCdNm}"/>
                                    </option>
            `;
        </c:forEach>
        andRow += `
                                </select>
                                <div class="flex jc-start align-items-center gap5">
                                    <span class="td-tit ml10">데이터 값</span>
                                    <select class="put-basic put-select size-60" name="selectedEndCondOp">
        `;
        <c:forEach var="item" items="${condOpList}">
        andRow += `
                                        <option value="<c:out value="${item.comCd}"/>">
                                            <c:out value="${item.comCdNm}"/>
                                        </option>
        `;
        </c:forEach>
        andRow += `
                                    </select>
                                    <input type="text" class="put-basic put-txt size-100" name="endCrtrVl"
                                        placeholder="123.1234567"/>
                                </div>
                            </div>
                            <div class="btn-wrap center mt10">
                                <button type="button" class="btn btn-line with-icon addAndCondition" onclick="fnAddAndCondition(this)">
                                    <i class="fa-solid fa-plus"></i>
                                    AND
                                </button>
                                <button type="button" class="btn btn-line ml5 deleteAndCondition" onclick="fnDeleteAndCondition(this)">
                                    <i class="fa-solid fa-trash"></i>
                                    삭제
                                </button>
                            </div>
        `;

        button.remove();
        currentTr.after(andRow);
    }

    // AND 조건 tr을 삭제한다.
    function fnDeleteAndCondition(btnElem) {
        const button = $(btnElem);
        const currentTr = button.closest('tr');
        const allTrs = $("#alarmEventConditionTable tbody tr");

        const currentIndex = allTrs.index(currentTr);

        const prevTr = allTrs.eq(currentIndex - 1);
        const nextTr = allTrs.eq(currentIndex + 1);

        const prevClassName = prevTr.attr('class') || '';
        const nextClassName = nextTr.attr('class') || '';
        if (prevClassName === 'small-pad' && !nextClassName.includes('bg-blue')) {
            const target = prevTr.find('ul.unorder-list').last();
            if (prevTr.find('.addAndCondition').length === 0) {
                target.before(`
                    <button type="button" class="btn btn-line with-icon addAndCondition" onclick="fnAddAndCondition(this)">
                        <i class="fa-solid fa-plus"></i>
                        AND
                    </button>
                `);
            }
            currentTr.remove();
        } else if (prevClassName === 'small-pad' && nextClassName.includes('bg-blue')) {
            currentTr.remove();
        } else if (prevClassName.includes('bg-blue') && !nextClassName.includes('bg-blue')) {
            const target = prevTr.find('.btn-wrap');
            if (prevTr.find('.addAndCondition').length === 0) {
                target.prepend(`
                    <button type="button" class="btn btn-line with-icon addAndCondition" onclick="fnAddAndCondition(this)">
                        <i class="fa-solid fa-plus"></i>
                        AND
                    </button>
                `);
            }
            currentTr.remove();
        }
    }

    // OR 버튼 클릭 시 조건을 추가한다.
    function fnAddOrCondition() {
        if (srvcRi === '선택') {
            alert("서비스를 선택해 주세요.");
            return;
        }

        if (targetDvcArr.length === 0) {
            alert("기기를 선택해 주세요.");
            return;
        }

        const conditionTable = $("#alarmEventConditionTable > tbody");

        if (orConditionExist) {
            alert("대상은 최대 2개까지만 추가할 수 있습니다.");
            return;
        }

        let dataModelFldOptions;
        dataModelFldArr.forEach(mdl => {
            const value = mdl.dataFld;
            const name = mdl.dataFldNm;
            dataModelFldOptions += `<option value="\${value}">\${name}(\${value})</option>`;
        });

        let orRow = `
            <tr class="bg-gray">
                <th colSpan="2"><span class="td-tit">OR</span></th>
            </tr>
            <tr class="small-pad">
                <th><label for="" class="required">데이터</label></th>
                <td>
                    <div class="flex flex-wrap jc-start gap5">
                        <div class="flex jc-start align-items-center gap5">
            `;

        if (dataModelFldArr.length === 0) {
            orRow += `
                            <span class="td-tit mr1">데이터 모델 필드</span>
                                <select class="put-basic put-select size-220" name="selectedDataModelFld" style="display: none;">
                                    <option>선택</option>
                                </select>

                                <input type="text" class="put-basic put-txt size-220" name="dataModelFldInput"
                                    placeholder="데이터 모델 필드"/>
                            </div>
                            <ul class="unorder-list dataModelFldInputDescription">
                                <li class="color-orange">선택 가능한 데이터 모델 필드가 없습니다. 데이터 모델 필드를 직접 입력해 주세요.</li>
                            </ul>
            `;
        } else {
            orRow += `
                            <span class="td-tit mr1">데이터 모델 필드</span>
                                <select class="put-basic put-select size-220" name="selectedDataModelFld">
                                    <option>선택</option>
                                    \${dataModelFldOptions}
                                </select>
                                <input type="text" class="put-basic put-txt size-220" name="dataModelFldInput"
                                    placeholder="데이터 모델 필드" style="display: none;"/>
                            </div>
                            <ul class="unorder-list dataModelFldInputDescription" style="display: none;">
                                <li class="color-orange">선택 가능한 데이터 모델 필드가 없습니다. 데이터 모델 필드를 직접 입력해 주세요.</li>
                            </ul>
            `;
        }
        orRow += `
                        <div class="flex flex-basis-100 jc-start gap20">
                            <select class="put-basic put-select size-100" name="selectedRangeScope" onchange="fnSelectRange(this)">
        `;
        <c:forEach var="item" items="${rangeScopeList}">
        orRow += `
                                <option value="<c:out value="${item.comCd}"/>">
                                    <c:out value="${item.comCdNm}"/>
                                </option>
            `
        </c:forEach>
        orRow += `
                            </select>
                            <div class="flex jc-start align-items-center gap5">
                                <span class="td-tit ml10">데이터 값</span>
                                <select class="put-basic put-select size-60" name="selectedEndCondOp">
        `;
        <c:forEach var="item" items="${condOpList}">
        orRow += `
                                    <option value="<c:out value="${item.comCd}"/>">
                                        <c:out value="${item.comCdNm}"/>
                                    </option>
            `;
        </c:forEach>
        orRow += `
                                </select>
                                <input type="text" class="put-basic put-txt size-100" name="endCrtrVl"
                                    placeholder="123.1234567"/>
                            </div>
                        </div>
                        <button type="button" class="btn btn-line with-icon addAndCondition" onclick="fnAddAndCondition(this)">
                            <i class="fa-solid fa-plus"></i>
                            AND
                        </button>
                        <ul class="unorder-list">
                            <li class="color-orange">AND 조건은 데이터 당 최대 2개까지 추가할 수 있습니다.</li>
                        </ul>
        `;

        conditionTable.append(orRow);

        $(".deleteOrCondition").show();
        orConditionExist = true;
    }

    // 추가된 OR 조건을 삭제한다.
    function fnDeleteOrCondition() {
        const orRow = $("#alarmEventConditionTable").find('tr.bg-gray').first();

        orRow.nextAll().remove();
        orRow.remove();

        $(".deleteOrCondition").hide();
        orConditionExist = false;
    }

    // 데이터 모델을 선택하면 데이터 모델 필드 셀렉트 박스에 값을 출력한다.
    function fnSelectDataModel(selected) {

        const fldSelected = $('select[name="selectedDataModelFld"]');
        const fldInput = $('input[name="dataModelFldInput"]');
        const fldDesc = $('.dataModelFldInputDescription');

        fldSelected.empty().append('<option>선택</option>');

        const index = $(selected).prop('selectedIndex') - 1;
        const value = $(selected).val();

        if (value === '선택') {
            fldInput.hide();
            fldDesc.hide();
            fldSelected.show();
            return;
        }

        dataModelFldArr = dataModelArr[index].modelFieldVOList;
        if (dataModelFldArr.length === 0) {
            fldInput.show();
            fldDesc.show();
            fldSelected.hide();

            return;
        }

        fldInput.hide();
        fldDesc.hide();
        fldSelected.show();
        dataModelFldArr.forEach(fld => {
            let option = `<option value="\${fld.dataFld}">\${fld.dataFldNm}(\${fld.dataFld})</option>`;
            fldSelected.append(option);
        });
    }

    // 알람 조건의 데이터 범위를 변경한다.
    function fnSelectRange(selected) {
        const selectedValue = selected.value;

        const block = $(selected).closest('.flex-basis-100');
        const valueDiv = block.find('.jc-start.align-items-center');

        block.find('.cond-extra').remove();
        const spans = block.find('.td-tit');

        if (spans.length > 1) {
            spans.first().remove();
        }

        if (selectedValue === 'IN') {
            const condExtra = `
                <input type="text" class="put-basic put-txt size-100 cond-extra" name="bgngCrtrVl" placeholder="123.1234567"/>
                    <select class="put-basic put-select size-60 cond-extra" name="selectedStartCondOp">
                        <option value="<c:out value="${condOpList[2].comCd}"/>">
                            <c:out value="${condOpList[2].comCdNm}"/>
                        </option>
                        <option value="<c:out value="${condOpList[3].comCd}"/>">
                            <c:out value="${condOpList[3].comCdNm}"/>
                        </option>
                    </select>
            `;

            const endCondOp = block.find('select[name="selectedEndCondOp"]');
            block.find('span.td-tit.ml10').text('데이터 값');
            endCondOp.empty();

            const endCondOptions = `
                <option value="<c:out value="${condOpList[2].comCd}"/>">
                    <c:out value="${condOpList[2].comCdNm}"/>
                </option>
                <option value="<c:out value="${condOpList[3].comCd}"/>">
                    <c:out value="${condOpList[3].comCdNm}"/>
                </option>
            `;
            endCondOp.append(endCondOptions);
            valueDiv.prepend(condExtra);
        } else if (selectedValue === 'OUT') {
            const condExtra = `
                <span class="td-tit">데이터 값</span>
                <select class="put-basic put-select size-60 cond-extra" name="selectedStartCondOp">
                    <option value="<c:out value="${condOpList[4].comCd}"/>">
                        <c:out value="${condOpList[4].comCdNm}"/>
                    </option>
                    <option value="<c:out value="${condOpList[5].comCd}"/>">
                        <c:out value="${condOpList[5].comCdNm}"/>
                    </option>
                </select>
                <input type="text" class="put-basic put-txt size-100 cond-extra" name="bgngCrtrVl" placeholder="123.1234567"/>
            `;

            const endCondOp = block.find('select[name="selectedEndCondOp"]');
            block.find('span.td-tit.ml10').text('또는 데이터 값');
            endCondOp.empty();

            const endCondOptions = `
                <option value="<c:out value="${condOpList[2].comCd}"/>">
                    <c:out value="${condOpList[2].comCdNm}"/>
                </option>
                <option value="<c:out value="${condOpList[3].comCd}"/>">
                    <c:out value="${condOpList[3].comCdNm}"/>
                </option>
            `;
            endCondOp.append(endCondOptions);
            valueDiv.prepend(condExtra);
        } else {
            const endCondOp = block.find('select[name="selectedEndCondOp"]');
            block.find('span.td-tit.ml10').text('데이터 값');
            endCondOp.empty();

            let endCondOptions;
            <c:forEach var="item" items="${condOpList}">
            endCondOptions += `
                <option value="<c:out value="${item.comCd}"/>">
                    <c:out value="${item.comCdNm}"/>
                </option>
            `
            </c:forEach>
            endCondOp.append(endCondOptions);
        }
    }
</script>
