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
    <h2 class="title-lv2">김천시청 센서시설</h2>

    <div class="detail-cont">
        <div class="cont">
            <h3 class="title-lv3">기본정보</h3>

            <table class="grid-list-b">
                <colgroup>
                    <col width="8%" />
                    <col width="25%" />
                    <col width="8%" />
                    <col width="25%" />
                    <col width="8%" />
                    <col width="25%" />
                </colgroup>
                <tbody>
                <tr class="small-pad">
                    <th>서비스</th>
                    <td>김천시청 센서시설</td>
                    <th>기기 그룹</th>
                    <td>-</td>
                    <th>기기 상태</th>
                    <td>
                        <div class="flex jc-start align-items-center gap10">
                            <span class="legend normal">활성화</span>
                            <span class="date-time">(2023-11-04 01:53:53)</span>
                            <button type="button" class="btn btn-put">사용중지</button>
                        </div>
                    </td>
                </tr>
                <tr>
                    <th>데이터 수집 주기</th>
                    <td>70분</td>
                    <th>기기 ID</th>
                    <td>DOP-PSLMS23-3552871101685</td>
                    <th>기기 이름</th>
                    <td>DOP-PSLMS23-3552871101685</td>
                </tr>
                <tr>
                    <th>제조사</th>
                    <td>DOP-PSLMS23-3552871101685</td>
                    <th>기기 제조일</th>
                    <td>2024-04-12</td>
                    <th>기기 만료일</th>
                    <td>2099-12-31</td>
                </tr>
                <tr>
                    <th>Serial No.</th>
                    <td>DOP-PSLMS23-3552871101685</td>
                    <th>기기 유형</th>
                    <td>AE</td>
                    <th>딜리버리 타입</th>
                    <td>IPv4</td>
                </tr>
                </tbody>
            </table>
        </div>
        <!-- /cont -->

        <div class="cont">
            <h3 class="title-lv3">제어 정보</h3>

            <table class="grid-list-b">
                <colgroup>
                    <col width="5%" />
                    <col width="45%" />
                    <col width="5%" />
                    <col width="45%" />
                </colgroup>
                <tbody>
                <tr>
                    <th>PoA</th>
                    <td>mqtt:///oneM2M/req/CB00002/S6da1e106113d7fc1905e5cec3cdca02a/json</td>
                    <th>Node ID</th>
                    <td>node-38cbbddf4e9b4a5ca2486d2c9c87569e</td>
                </tr>
                </tbody>
            </table>
        </div>
        <!-- /cont -->

        <div class="cont">
            <h3 class="title-lv3">연결 상태</h3>

            <table class="grid-list-b">
                <colgroup>
                    <col width="8%" />
                    <col width="25%" />
                    <col width="8%" />
                    <col width="25%" />
                    <col width="8%" />
                    <col width="25%" />
                </colgroup>
                <tbody>
                <tr>
                    <th>AE ID</th>
                    <td>S6da1e106113d7fc1905e5cec3cdca02a</td>
                    <th>프로토콜</th>
                    <td>MQTT</td>
                    <th>주기보고 상태</th>
                    <td>
                        <span class="legend abnormal">비정상</span>
                    </td>
                </tr>
                <tr>
                    <th>IP</th>
                    <td>-</td>
                    <th>최종 수집 일시</th>
                    <td colspan="4">2023-11-04 01:53:48</td>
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
                        <col width="10%" />
                        <col width="" />
                    </colgroup>
                    <tbody>
                    <tr>
                        <th>설치 유형</th>
                        <td>고정형</td>
                    </tr>
                    <tr>
                        <th>설치 위치</th>
                        <td>
                            <span class="td-tit">주소</span>
                            경기도 파주시 교하로 220
                        </td>
                    </tr>
                    <tr>
                        <th></th>
                        <td>
                            <span class="td-tit">위도</span>
                            37.71
                        </td>
                    </tr>
                    <tr>
                        <th></th>
                        <td>
                            <span class="td-tit">경도</span>
                            126.74
                        </td>
                    </tr>
                    </tbody>
                </table>
            </div>

            <div class="cont-box">
                <div class="map-wrap">
                    <iframe
                            src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d3156.0340623508646!2d126.73986837641118!3d37.718878315377026!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x357c8e54675e93b9%3A0xa77257d15fd84cf3!2z6rK96riw64-EIO2MjOyjvOyLnCDqtZDtlZjroZwgMjIw!5e0!3m2!1sko!2skr!4v1734918453922!5m2!1sko!2skr"
                            width="100%"
                            height="100%"
                            style="border: 0"
                            allowfullscreen=""
                            loading="lazy"
                            referrerpolicy="no-referrer-when-downgrade"
                    ></iframe>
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
                            <col width="38%" />
                            <col width="38%" />
                            <col />
                        </colgroup>
                        <thead>
                        <tr>
                            <th>Data Model 이름</th>
                            <th>Resource 이름</th>
                            <th>데이터</th>
                        </tr>
                        </thead>
                        <tbody>
                        <tr class="small-pad">
                            <td>cnt-defaultLocation</td>
                            <td>cnt-defaultLocation</td>
                            <td>
                                <div class="btn-wrap center gap10">
                                    <button type="button" class="btn btn-line-icon data1"></button>
                                    <button type="button" class="btn btn-line-icon data2"></button>
                                </div>
                            </td>
                        </tr>
                        <tr class="small-pad">
                            <td>cnt-report</td>
                            <td>cnt-report</td>
                            <td>
                                <div class="btn-wrap center gap10">
                                    <button type="button" class="btn btn-line-icon data1"></button>
                                    <button type="button" class="btn btn-line-icon data2"></button>
                                </div>
                            </td>
                        </tr>
                        <tr class="small-pad">
                            <td>cnt-image</td>
                            <td>cnt-images</td>
                            <td>
                                <div class="btn-wrap center gap10">
                                    <button type="button" class="btn btn-line-icon data1"></button>
                                    <button type="button" class="btn btn-line-icon data2"></button>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
                <div>
                    <h4 class="title-lv4">제어</h4>
                    <table class="grid-list-b td-center">
                        <colgroup>
                            <col width="38%" />
                            <col width="38%" />
                            <col />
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
                            <td>mgc-DOP-PSLMS23-355287110168980-control</td>
                            <td>mgc-DOP-PSLMS23-355287110168980-control</td>
                            <td>
                                <div class="btn-wrap center gap10">
                                    <button type="button" class="btn btn-line-icon play"></button>
                                    <button type="button" class="btn btn-line-icon data2"></button>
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
                        <col width="38%" />
                        <col width="38%" />
                        <col />
                    </colgroup>
                    <thead>
                    <tr>
                        <th>Data Model 이름</th>
                        <th>Subscription 이름</th>
                        <th></th>
                    </tr>
                    </thead>

                    <tbody>
                    <tr>
                        <td rowspan="2">cnt-defaultLocation</td>
                        <td>sub-cnt-defaultLocation_cin</td>
                        <td rowspan="2">
                            <div class="btn-wrap center">
                                <button type="button" class="btn btn-line-icon data2"></button>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td>sub-cnt-defaultLocation</td>
                    </tr>
                    <tr>
                        <td rowspan="2">cnt-report</td>
                        <td>sub-cnt-report_cin</td>
                        <td rowspan="2">
                            <div class="btn-wrap center">
                                <button type="button" class="btn btn-line-icon data2"></button>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td>sub-cnt-report</td>
                    </tr>
                    <tr>
                        <td rowspan="2" class="bb0">cnt-image</td>
                        <td>sub-cnt-image_cin</td>
                        <td rowspan="2" class="bb0">
                            <div class="btn-wrap center">
                                <button type="button" class="btn btn-line-icon data2"></button>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td>sub-cnt-image</td>
                    </tr>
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
                        <col width="15%" />
                        <col width="10%" />
                        <col width="10%" />
                        <col width="15%" />
                        <col width="10%" />
                        <col width="15%" />
                        <col width="10%" />
                        <col width="15%" />
                    </colgroup>
                    <tbody>
                    <tr>
                        <th>Mac Address</th>
                        <td>-</td>
                        <th>펌웨어</th>
                        <td>-</td>
                        <th>현재 버전</th>
                        <td>-</td>
                        <th>최신 버전</th>
                        <td>-</td>
                    </tr>
                    <tr class="blank small-pad">
                        <td colspan="8">
                            <div class="flex">
                                <div class="state-wrap">
                                    <p>2023.04.19 19:39:00</p>
                                    <strong>1.0.7</strong>
                                    <span class="legend success">성공</span>
                                </div>
                                <div class="btn-wrap right">
                                    <button type="button" class="btn btn-line-icon link"></button>
                                </div>
                            </div>
                        </td>
                    </tr>
                    </tbody>
                </table>
            </div>

            <div class="cont-box">
                <table class="grid-list-b">
                    <colgroup>
                        <col width="15%" />
                        <col width="10%" />
                        <col width="10%" />
                        <col width="15%" />
                        <col width="10%" />
                        <col width="15%" />
                        <col width="10%" />
                        <col width="15%" />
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
            </div>
        </div>
        <!-- /cont -->

        <div class="cont">
            <h3 class="title-lv3">Notification</h3>

            <table class="grid-list-b">
                <colgroup>
                    <col width="12%" />
                    <col width="" />
                </colgroup>
                <tbody>
                <tr>
                    <th>Sensor Data Notification</th>
                    <td>Notification설정 URL이 없습니다.</td>
                </tr>
                </tbody>
            </table>
        </div>
        <!-- /cont -->
    </div>
</div>
<!-- .cont-wrap -->

<div class="page-btn-wrap">
    <button type="button" class="btn btn-page red" onclick="">삭제</button>
    <button type="button" class="btn btn-page blue">수정</button>
    <button type="button" class="btn btn-page gray">목록</button>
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

<script type="text/javascript">

    <%--function changeDvcActvtnYn() {--%>
    <%--    const dvcActvtnText = $("#dvcActvtnYn").text();--%>
    <%--    let changeDvcActvntnYn;--%>

    <%--    if (dvcActvtnText === '활성화') {--%>
    <%--        changeDvcActvntnYn = 'N';--%>
    <%--    } else {--%>
    <%--        changeDvcActvntnYn = 'Y';--%>
    <%--    }--%>

    <%--    $.ajax({--%>
    <%--        url: "<c:url value="/dm/dm/updateDeviceSttsAjax.do"/>",--%>
    <%--        method: "POST",--%>
    <%--        data: JSON.stringify({--%>
    <%--            ri: ri,--%>
    <%--            dvcActvtnYn: changeDvcActvntnYn--%>
    <%--        }),--%>
    <%--        contentType: "application/json; charset=utf-8",--%>
    <%--        success: function (result) {--%>
    <%--            document.location.reload();--%>
    <%--        },--%>
    <%--        error: function (result) {--%>
    <%--            alert("요청 처리에 실패하였습니다.");--%>
    <%--        }--%>
    <%--    })--%>
    <%--}--%>
</script>
