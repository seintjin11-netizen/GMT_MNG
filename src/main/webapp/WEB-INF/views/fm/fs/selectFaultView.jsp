<%--
파일명    : selectFaultView.jsp
프로그램명 : 장애 관리 상세 조회
설 명     : 장애 정보를 상세 조회하는 화면
작성자    : 송백호
작성일    : 2025.04.16
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<div class="cont-wrap">
<c:if test='${serviceInfo.srvcId ne null and serviceInfo.srvcId ne ""}'>
    <h2 class="title-lv2"><c:out value="${serviceInfo.srvcNm}"/></h2>
</c:if>

    <div class="detail-cont">
    <c:if test='${serviceInfo.srvcId ne null and serviceInfo.srvcId ne ""}'>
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
                    <th>서비스 ID</th>
                    <td><c:out value="${serviceInfo.srvcId}"/></td>
                    <th>서비스 이름</th>
                    <td><c:out value="${serviceInfo.srvcNm}"/></td>
                    <th>서비스 상태</th>
                    <%-- TODO --%>
            <c:choose>
                <c:when test='${serviceInfo.useYn eq "Y"}'>
                    <td><span class="legend normal">정상</span></td>
                </c:when>
                <c:when test='${serviceInfo.useYn eq "N"}'>
                    <td><span class="legend abnormal">비정상</span></td>
                </c:when>
                <c:otherwise>
                    <td><span class="legend not">미수신</span></td>
                </c:otherwise>
            </c:choose>
                    <%--<td>
                        <div class="flex jc-start align-items-center">
                            <span class="legend normal">사용중</span>
                        </div>
                    </td>--%>
                </tr>
                <tr>
                    <th>데이터 수집 주기</th>
                    <td>
                        <c:out value="${serviceInfo.dataClctCycl}" />분
                        <span class="color-gray">
                        <c:if test='${serviceInfo.dataClctCyclSeCd eq "Y"}'>
                            (전체 설정)
                        </c:if>
                        <c:if test='${serviceInfo.dataClctCyclSeCd ne "Y"}'>
                            (개별 기기 설정)
                        </c:if>
                        </span>
                    </td>
                    <th>서비스 접근 URI</th>
                    <td colspan="3"><c:out value="${serviceInfo.ri}"/></td>
                </tr>
                <tr>
                    <th>생성 날짜</th>
                    <td><c:out value="${serviceInfo.regDt}" /></td>
                    <th>수정 날짜</th>
                    <td colspan="3"><c:out value="${serviceInfo.mdfcnDt}" /></td>
                </tr>
                </tbody>
            </table>
        </div>
        <!-- /cont -->

        <div class="cont">
            <h3 class="title-lv3">보안</h3>

            <table class="grid-list-b">
                <colgroup>
                    <col width="7%"/>
                    <col/>
                    <col width="10%"/>
                    <col/>
                    <col width="8%"/>
                    <col/>
                    <col width="8%"/>
                    <col/>
                </colgroup>
                <tbody>
                <tr>
                    <th>기기 등록 정책</th>
                    <td><c:out value="${serviceInfo.dvcRegPlcySe}" /></td>
                    <th>Service Access Key</th>
                    <td><c:out value='${serviceInfo.srvcAcsKeyUseYn eq "Y" ? (!empty(serviceInfo.srvcAcsKey) ? serviceInfo.srvcAcsKey : "-") : "-"}' /></td>
                    <th>MQTT 인증 ID</th>
                    <td><c:out value='${serviceInfo.mqttUseYn eq "Y" ? serviceInfo.mqttId : "-"}' /></td>
                    <th>MQTT 인증 키</th>
                    <td><c:out value='${serviceInfo.mqttUseYn eq "Y" ? serviceInfo.mqttPswd : "-"}' /></td>
                </tr>
                </tbody>
            </table>
        </div>
        <!-- /cont -->

        <div class="cont">
            <h3 class="title-lv3">데이터 통지</h3>

            <table class="grid-list-b">
                <colgroup>
                    <col width="5%"/>
                    <col width="10%"/>
                    <col width="5%"/>
                    <col width="10%"/>
                    <col width="5%"/>
                    <col width="10%"/>
                    <col width="7%"/>
                    <col/>
                </colgroup>
                <tbody>
                <tr>
                    <th>주기 보고</th>
                    <td><c:out value='${result.cyclRptYn eq "Y" ? "사용" : "미사용"}'/></td>
                    <th>단말등록</th>
                    <td><c:out value='${result.trmnlRegYn eq "Y" ? "사용" : "미사용"}'/></td>
                    <th>제어결과</th>
                    <td><c:out value='${result.cntrlRsltYn eq "Y" ? "사용" : "미사용"}'/></td>
                    <c:if test='${result.cntrlRsltYn eq "Y"}'>
                        <th>Target URL</th>
                        <td><c:out value='${result.cntrlRsltAddr}'/></td>
                    </c:if>
                </tr>
                </tbody>
            </table>
        </div>
        <!-- /cont -->
    </c:if>

        <div class="cont">
            <h3 class="title-lv3">장애현황 상세</h3>

            <%--<form class="search-form">
                <div class="search-form-rows flex">
                    <div class="row flex w20 align-items-center">
                        <div class="flex jc-start put-label">
                            <label class="flex" for="">기기상태</label>
                        </div>
                        <div class="flex jc-start">
                            <select class="put-basic put-select size-100" id="">
                                <option>전체</option>
                                <option>-</option>
                                <option>-</option>
                            </select>
                        </div>
                    </div>

                    <div class="row flex w20 align-items-center">
                        <div class="flex jc-start put-label">
                            <label class="flex" for="">장애구분</label>
                        </div>
                        <div class="flex jc-start">
                            <select class="put-basic put-select size-100" id="">
                                <option>전체</option>
                                <option>-</option>
                                <option>-</option>
                            </select>
                        </div>
                    </div>

                    <div class="row w60 align-items-center">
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
                        </div>
                    </div>
                </div>
                <!-- /search-form-rows -->

                <div class="search-form-rows flex">
                    <div class="row flex align-items-center">
                        <div class="flex jc-start put-label">
                            <label class="flex" for="">기기검색</label>
                        </div>
                        <div class="flex jc-start gap15">
                            <div class="flex gap5">
                                <select class="put-basic put-select size-220" id="">
                                    <option>서비스 전체</option>
                                    <option>-</option>
                                    <option>-</option>
                                </select>
                                <input type="text" class="put-basic put-txt" id="" placeholder="기기 이름을 입력해주세요."/>
                            </div>
                            <div class="btn-wrap search-btn-wrap gap5 mr90">
                                <button type="button" class="btn btn-basic gray">초기화</button>
                                <button type="submit" class="btn btn-basic blue btn-search">검색</button>
                            </div>
                        </div>
                    </div>
                </div>
                <!-- /search-form-rows -->
            </form>--%>
            <!-- ./search-form -->

            <div class="grid-wrap">
                <table class="grid-list-a">
                    <colgroup>
                        <%--<col width="3%"/>
                        <col width="3%"/>
                        <col/>
                        <col/>
                        <col/>
                        <col/>--%>
                        <col width="3%"/>
                        <col/>
                        <col/>
                        <col/>
                        <col/>
                        <col/>
                        <col/>
                    </colgroup>
                    <thead>
                        <tr class="lg-pad">
                            <%--<th>
                                <div class="check-wrap">
                                <span>
                                  <input type="checkbox" name="" id="chk-all" class="put-check"/>
                                  <label for="chk-all" class="check-label"></label>
                                </span>
                                </div>
                            </th>
                            <th>번호</th>
                            <th>서비스명</th>
                            <th>기기ID</th>
                            <th>장애구분</th>
                            <th>조치구분</th>--%>
                                <th>번호</th>
                                <th>기기ID</th>
                                <th>장애구분</th>
                                <th>장애코드</th>
                                <th>장애내용</th>
                                <th>최종수집일시</th>
                                <th>장애일시</th>
                        </tr>
                    </thead>
                    <tbody>
                <c:choose>
                    <c:when test='${!empty faultDeviceList}'>
                        <c:forEach items="${faultDeviceList}" var="faultDevice" varStatus="status">
                        <tr>
                            <td><c:out value="${status.count}"/></td>
                            <td><c:out value="${faultDevice.eqpmntId}"/></td>
                            <td>
                                <div class="flex">
                                <c:choose>
                                    <c:when test='${faultDevice.dsbltySe eq "NORMAL"}'>
                                        <span class="legend normal icon-only">정상</span>
                                    </c:when>
                                    <c:when test='${faultDevice.dsbltySe eq "ABNORMAL"}'>
                                        <span class="legend abnormal icon-only">비정상</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="legend not icon-only">-</span>
                                    </c:otherwise>
                                </c:choose>
                                </div>
                            </td>
                            <td><c:out value="${faultDevice.dsbltyCd}"/></td>
                            <td><c:out value="${faultDevice.dsbltyCn}"/></td>
                            <td><c:out value="${faultDevice.lastDataClctDt}"/></td>
                            <td><c:out value="${faultDevice.dsbltyDt}"/></td>
                        </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr><td colspan="7">장애 기기가 없습니다.</td></tr>
                    </c:otherwise>
                </c:choose>
                        <%--<tr>
                            <td>
                                <div class="check-wrap">
                                <span>
                                  <input type="checkbox" name="" id="chk-1" class="put-check"/>
                                  <label for="chk-1" class="check-label"></label>
                                </span>
                                </div>
                            </td>
                            <td>4</td>
                            <td>김천시청 센서시설</td>
                            <td>DOP-PSLM23</td>
                            <td>
                                <div class="flex">
                                    <span class="legend normal icon-only">정상</span>
                                </div>
                            </td>
                            <td>
                                <div class="flex">
                                    <span class="legend normal">정상</span>
                                </div>
                            </td>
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
                            <td>3</td>
                            <td>김천시청 센서시설</td>
                            <td>DOP-PSLM23</td>
                            <td>
                                <div class="flex">
                                    <span class="legend abnormal icon-only">비정상</span>
                                </div>
                            </td>
                            <td>
                                <div class="flex">
                                    <span class="legend not">조치중</span>
                                </div>
                            </td>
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
                            <td>2</td>
                            <td>김천시청 센서시설</td>
                            <td>DOP-PSLM23</td>
                            <td>
                                <div class="flex">
                                    <span class="legend not icon-only">-</span>
                                </div>
                            </td>
                            <td>
                                <div class="flex">
                                    <span class="legend not">조치중</span>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div class="check-wrap">
                                <span>
                                  <input type="checkbox" name="" id="chk-4" class="put-check"/>
                                  <label for="chk-4" class="check-label"></label>
                                </span>
                                </div>
                            </td>
                            <td>1</td>
                            <td>김천시청 센서시설</td>
                            <td>DOP-PSLM23</td>
                            <td>
                                <div class="flex">
                                    <span class="legend normal icon-only">정상</span>
                                </div>
                            </td>
                            <td>
                                <div class="flex">
                                    <span class="legend normal">정상</span>
                                </div>
                            </td>
                        </tr>--%>
                    </tbody>
                </table>
            </div>
            <!-- /grid-wrap -->
        </div>
        <!-- /cont -->

        <div class="cont">
            <h4 class="title-lv4">장애현황 대응이력</h4>

            <div class="result-top">
                <div class="btn-wrap gap10">
                    <%--<button type="button" class="btn btn-line-icon delete">삭제</button>--%>
                    <button type="button" class="btn btn-line with-icon download" onclick="fnExcelDownload();">다운로드</button>
                </div>
            </div>
            <!-- /result-top -->

            <table class="grid-list-b td-center">
                <colgroup>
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
                    <th>번호</th>
                    <th>장애원인구분</th>
                    <th>장애원인</th>
                    <th>담당자</th>
                    <th>조치내용</th>
                    <th>조치결과</th>
                    <th>조치일시</th>
                </tr>
                </thead>
                <tbody>
        <c:choose>
            <c:when test='${!empty faultResponseHistoryList}'>
                <c:forEach items="${faultResponseHistoryList}" var="faultResponseHistory" varStatus="status">
                    <tr>
                        <td><c:out value="${status.count}"/></td>
                        <td><c:out value="${faultResponseHistory.dsbltyCsSeNm}"/></td>
                        <td><c:out value="${faultResponseHistory.dsbltyCs}"/></td>
                        <td><c:out value="${faultResponseHistory.actnPicId}"/></td>
                        <td><c:out value="${faultResponseHistory.actnCn}"/></td>
                        <td>
                            <div class="flex">
                        <c:choose>
                            <c:when test='${faultResponseHistory.actnRslt eq "CNF" or faultResponseHistory.actnRslt eq "NRM" or faultResponseHistory.actnRslt eq "CMPLT"}'>
                                <span class="legend normal"><c:out value="${faultResponseHistory.actnRsltNm}"/></span>
                            </c:when>
                            <c:when test='${faultResponseHistory.actnRslt eq "NOT_CMPLT"}'>
                                <span class="legend abnormal"><c:out value="${faultResponseHistory.actnRsltNm}"/></span>
                            </c:when>
                            <c:otherwise>
                                <span class="legend not"><c:out value="${faultResponseHistory.actnRsltNm}"/></span>
                            </c:otherwise>
                        </c:choose>
                            </div>
                        </td>
                        <td><c:out value="${faultResponseHistory.actnDt}"/></td>
                    </tr>
                </c:forEach>
            </c:when>
            <c:otherwise>
                    <tr><td colspan="7">장애 대응 이력이 없습니다.</td></tr>
            </c:otherwise>
        </c:choose>
                <%--<tr>
                    <td>3</td>
                    <td>오류</td>
                    <td>기기 계측 데이터 오류</td>
                    <td>gangwon23</td>
                    <td>기기 허용치 조정</td>
                    <td>
                        <div class="flex"><span class="legend normal">정상</span></div>
                    </td>
                    <td>2024-09-12 11:01:04</td>
                </tr>
                <tr>
                    <td>2</td>
                    <td>통신이상</td>
                    <td>기기 통신이상으로 데이터 순간 결측</td>
                    <td>gangwon23</td>
                    <td>통신 정상화</td>
                    <td>
                        <div class="flex"><span class="legend normal">정상</span></div>
                    </td>
                    <td>2024-09-12 11:01:04</td>
                </tr>
                <tr>
                    <td>1</td>
                    <td>오류</td>
                    <td>기기 계측 데이터 오류</td>
                    <td>gangwon23</td>
                    <td>기기 허용치 조정</td>
                    <td>
                        <div class="flex"><span class="legend normal">정상</span></div>
                    </td>
                    <td>2024-09-12 11:01:04</td>
                </tr>--%>
                </tbody>
            </table>

            <div class="btn-wrap right gap10 mt10">
                <button type="button" class="btn btn-section" onclick="fnCreateHistoryPop(this);">등록</button>
            </div>
        </div>
        <!-- /cont -->
    </div>
    <form id="moveFrm" name="moveFrm" method="post">
        <input type="hidden" name="pageIndex" value="<c:out value="${searchVO.pageIndex }"/>"/>
        <input type="hidden" name="pageUnit" value="<c:out value="${searchVO.pageUnit }"/>"/>
        <input type="hidden" name="dsbltySe" value="<c:out value="${searchVO.dsbltySe}"/>"/>
        <input type="hidden" name="dsbltyCd" value="<c:out value="${searchVO.dsbltyCd}"/>"/>
        <input type="hidden" name="searchBeginRegDt" value="<c:out value="${searchVO.searchBeginRegDt}"/>"/>
        <input type="hidden" name="searchEndRegDt" value="<c:out value="${searchVO.searchEndRegDt}"/>"/>
        <input type="hidden" name="dsbltyId" value="<c:out value="${searchVO.dsbltyId}"/>"/>
        <input type="hidden" name="srvcId" value="<c:out value="${searchVO.srvcId}"/>"/>
        <input type="hidden" name="searchSrvcId" value="<c:out value="${searchVO.searchSrvcId}"/>"/>
        <input type="hidden" name="searchKeyword" value="<c:out value="${searchVO.searchKeyword }"/>"/>
    </form>
</div>
<!-- .cont-wrap -->

<div class="page-btn-wrap">
<%--    <button type="button" class="btn btn-page red">삭제</button>--%>
<%--    <button type="button" class="btn btn-page blue">수정</button>--%>
    <button type="button" class="btn btn-page gray" onclick="fnMove();">목록</button>
</div>

<!-- 모달(레이어) 팝업 : 기본크기 -->
<article class="modal-wrap layerpop1">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="<c:out value="${contextPath}"/>/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body" id="historyPopFrm" name="historyPopFrm">
            <input type="hidden" name="dsbltyId" value="<c:out value="${searchVO.dsbltyId}"/>"/>
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3">장애현황 대응이력 등록</h3>

                    <p class="required-ment">필수입력</p>
                </div>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="12%"/>
                            <col width=""/>
                        </colgroup>
                        <tbody>
                            <tr>
                                <th class="va-m"><label for="">장애 원인 구분</label></th>
                                <td>
                                    <div class="flex jc-start">
                                        <select class="put-basic put-select size-230" name="dsbltyCsSe" id="selDsbltyCsSe">
                                            <option value="">선택</option>
                                        <c:forEach items="${dsbltyCsSeList}" var="dsbltyCsSe">
                                            <option value="<c:out value="${dsbltyCsSe.comCd}"/>"><c:out value="${dsbltyCsSe.comCdNm}"/></option>
                                        </c:forEach>
                                        </select>
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <th class="va-m"><label for="">장애 원인</label></th>
                                <td>
                                    <div class="flex jc-start gap5">
                                        <input type="text" name="dsbltyCs" id="dsbltyCs" class="put-basic put-txt size-230" placeholder=""/>
                                    </div>
                                </td>
                            </tr>

                            <tr>
                                <th><label for="" class="">조치 내용</label></th>
                                <td>
                                    <textarea class="put-basic put-txtarea" name="actnCn" id="actnCn" placeholder="조치내용을 입력해주세요"></textarea>
                                </td>
                            </tr>
                            <tr>
                                <th><label for="" class="">조치 일시</label></th>
                                <td>
                                    <input type="date" name="actnDtYmd" id="actnDtYmd" class="put-basic size-220 put-date" value=""/>
                                    <input type="time" name="actnDtHms" id="actnDtHms" class="put-basic size-220 put-date"/>
                                    <input type="hidden" name="actnDt" id="actnDt"/>
                                </td>
                            </tr>
                            <tr>
                                <th class="va-m"><label for="" class="">조치 결과</label></th>
                                <td>
                                    <div class="flex jc-start radio-wrap">
                                        <c:forEach items="${actnRsltSeList}" var="actnRsltSe" varStatus="status">
                                            <span>
                                                <input type="radio" name="actnRslt" id="actnRslt-<c:out value="${actnRsltSe.comCd}"/>" class="put-radio"<c:out value='${status.index == 0 ? " checked" : ""}'/> value="<c:out value="${actnRsltSe.comCd}"/>"/>
                                                <label for="actnRslt-<c:out value="${actnRsltSe.comCd}"/>" class="radio-label"><c:out value="${actnRsltSe.comCdNm}"/></label>
                                            </span>
                                        </c:forEach>
                                  <%--<span>
                                    <input type="radio" name="radio2" id="radio-21" class="put-radio" checked/>
                                    <label for="radio-21" class="radio-label">정상</label>
                                  </span>
                                        <span>
                                    <input type="radio" name="radio2" id="radio-22" class="put-radio"/>
                                    <label for="radio-22" class="radio-label">확인</label>
                                  </span>
                                        <span>
                                    <input type="radio" name="radio2" id="radio-23" class="put-radio"/>
                                    <label for="radio-23" class="radio-label">조치중</label>
                                  </span>
                                        <span>
                                    <input type="radio" name="radio2" id="radio-24" class="put-radio"/>
                                    <label for="radio-24" class="radio-label">조치 완료</label>
                                  </span>
                                        <span>
                                    <input type="radio" name="radio2" id="radio-25" class="put-radio"/>
                                    <label for="radio-25" class="radio-label">미조치 완료</label>
                                  </span>--%>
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
            <button type="button" class="btn btn-page navy" onclick="fnCreateHistory();">등록</button>
        </footer>
    </div>
</article>
<script>
    $(document).ready(function(){
        cm.fnLoading(false);
    });

    // 페이지 이동
    function fnMove(page) {
        document.moveFrm.action = "<c:url value='/fm/fs/selectFaultListView.do'/>";
        document.moveFrm.submit();
    }

    // 장애현황 대응이력 등록 팝업 출력
    function fnCreateHistoryPop(btnEl) {
        const anypop = $('.layerpop1');
        const popBtn = $(btnEl);
        const popcloseBtns = anypop.find('.btn-close');

        let btnPositon = popBtn;

        $('.modal-body input[type="text"], .modal-body input[type="date"]').val('');
        $('.modal-body textarea').val('');
        $('.modal-body input[name="actnDt"]').val('');
        $('.modal-body select option:eq(0)').prop("selected", true);
        $('.modal-body input[type="radio"]').eq(0).prop("checked", true);

        if (!popBtn.hasClass('on')) {
            popBtn.addClass('on').removeClass('off');
            anypop.attr('tabindex', 0).fadeIn().focus();
        }
        // web page scroll lock on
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

    // 장애현황 대응이력 등록
    function fnCreateHistory() {
        if (!fnValidHistory()) {
            return false;
        }

        let actnDtYmd = $('.modal-body #actnDtYmd').val();
        let actnDtHms = $('.modal-body #actnDtHms').val();
        let actnDt = `\${actnDtYmd} \${actnDtHms}:00`;
        $('.modal-body #actnDt').val(actnDt);

        let historyPopFrm = document.historyPopFrm;

        if (confirm("<spring:message code="add.confirm"/>")) {
            cm.ajax({
                url: "<c:url value='/fm/fs/createFaultResponseHistoryAjax.do'/>",
                data: $(historyPopFrm).serialize(),
            }, fnCreateSuccess);
        }
    }

    // 장애현황 대응이력 등록 성공 시 실행
    function fnCreateSuccess(result) {
        if (result.status === 'SUCCESS') {
            alert('<spring:message code="add.confirm.success"/>');
            location.reload();
        } else {
            alert(result.message);
            return false;
        }
    }

    // 장애현황 대응이력 등록 전 유효성 검사
    function fnValidHistory() {
        if ($('.modal-body #selDsbltyCsSe').val() == '') {
            $('.modal-body #selDsbltyCsSe').focus();
            alert('장애 원인 구분을 선택해주세요.');
            return false;
        }

        if (!$('.modal-body #dsbltyCs').val()) {
            $('.modal-body #dsbltyCs').focus();
            alert('장애 원인을 입력해주세요.');
            return false;
        }

        if (!$('.modal-body #actnCn').val()) {
            $('.modal-body #actnCn').focus();
            alert('조치 내용을 입력해주세요.');
            return false;
        }

        if (!$('.modal-body #actnDtYmd').val()) {
            $('.modal-body #actnDtYmd').focus();
            alert('조치 일시를 입력해주세요.');
            return false;
        }

        if (!$('.modal-body #actnDtHms').val()) {
            $('.modal-body #actnDtHms').focus();
            alert('조치 일시를 입력해주세요.');
            return false;
        }

        return true;
    }

    // 장애현황 대응이력 목록 엑셀 다운로드
    function fnExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: '/fm/fs/downloadFaultResponseHistoryListExcelAjax.do',
            type: 'POST',
            data: $(document.moveFrm).serialize(),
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
                downloadLink.download = `장애현황_대응이력_목록_\${currentDate}.xlsx`;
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
