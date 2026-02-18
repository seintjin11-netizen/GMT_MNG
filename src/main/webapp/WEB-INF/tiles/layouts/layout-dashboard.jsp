<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0 shrink-to-fit=no">
    <%
        response.setHeader("Cache-Control","no-store");
        response.setHeader("Pragma","no-cache");
        response.setDateHeader("Expires",0);

        if (request.getProtocol().equals("HTTP/1.1")) {
            response.setHeader("Cache-Control", "no-cache");
        }
    %>

    <title>EyesBox IoT 플랫폼</title>

    <link rel="stylesheet" type="text/css" href="<c:out value="${contextPath}/static/css/_guide.css"/>">
    <link rel="stylesheet" type="text/css" href="<c:out value="${contextPath}/static/css/_client.css"/>">
    <link rel="stylesheet" type="text/css" href="<c:out value="${contextPath}/static/js/fontawesome/all.min.css"/>"/>
    <script type="text/javascript" src="<c:out value="${contextPath}/static/js/fontawesome/all.min.js"/>" charset="utf-8"></script>

    <!-- Import JS -->
    <script type="text/javascript" src="<c:out value="${contextPath}/static/js/jquery-3.6.4.min.js"/>"></script>
    <script type="text/javascript" src="<c:out value="${contextPath}/static/js/jquery/jquery-ui.min.js"/>"></script>
    <script type="text/javascript" src="<c:out value="${contextPath}/static/js/common.js"/>"></script>
    <script type="text/javascript" src="<c:out value="${contextPath}/static/js/inno-common.js"/>"></script>
    <script type="text/javascript" src="<c:out value="${contextPath}/static/js/guide.js"/>"></script>

    <!-- Crypto JS -->
    <script src="<c:out value="${contextPath}/static/js/cryptojs/core.js"/>"></script>
    <script src="<c:out value="${contextPath}/static/js/cryptojs/sha256.js"/>"></script>

    <%-- DataTable JS --%>
    <link rel="stylesheet" type="text/css" href="<c:out value="${contextPath}/static/css/datatables/datatables.css"/>">
    <script src="<c:out value="${contextPath}/static/js/datatables/datatables.min.js"/>"></script>
    <script src="<c:out value="${contextPath}/static/js/datatables/dataTables.rowsGroup.js"/>"></script>
    <script src="<c:out value="${contextPath}/static/js/datatables/dataTables.custom.paging.js"/>"></script>

    <%-- Chart JS --%>
    <script src="<c:out value="${contextPath}/static/js/chart.umd.js"/>"></script>

    <!-- FullCalendar JS -->
    <script src="<c:out value="${contextPath}/static/js/fullcalendar/index.global.min.js"/>"></script>
</head>
<body>
<div class="site-wrap dashboard">
    <tiles:insertAttribute name="header"/>
    <div id="container" class="full">
        <div class="contents">
            <tiles:insertAttribute name="top"/>
            <tiles:insertAttribute name="contents"/>
        </div>
        <!-- LoadingBar -->
        <div class="loading-container" style="display: none;">
            <div class="loading-box">
                <div class="loading"></div>
                <div id="loading-text">LOADING</div>
            </div>
        </div>
    </div>

    <!-- 알람패널 -->
    <article class="panel alarm-panel">
        <div class="top">
            <h3 class="tit">알림</h3>
            <button type="button" class="btn btn-icon btn-close-panel"></button>
        </div>

        <div class="cont">
            <div class="alarm-box-wrap" id="alarmListWrap">
            </div>

            <div class="cont alarm-detail-wrap" id="alarmDetailWrap" style="display: none;">
                <div class="alarm-box-wrap detail">
                    <div class="alarm-box">
                        <input type="hidden" name="alarmDetailSndngInnb"/>
                        <strong class="tit" id="alarmDetailTitle"></strong>
                        <p class="alarm-txt" id="alarmDetailText"></p>
                        <span class="alarm-date" id="alarmDetailDate"></span>
                    </div>

                    <div class="btn-wrap center gap10">
                        <button type="button" class="btn btn-line alarm-delete" onclick="deleteNtcn()">삭제</button>
                        <button type="button" class="btn btn-put" onclick="backToList()">목록</button>
                    </div>
                </div>
            </div>
        </div>
    </article>
</div>
<script type="text/javascript">
    const date = new Date();
    const today = convertDateFormat(date);

    let ntcnList = [];

    $(document).ready(function () {
        updateCurrentTime();
        selectSysNtcnList();
    })

    // 현재 시간을 갱신한다.
    function updateCurrentTime() {
        const now = new Date();
        const formatted = now.getFullYear() + "-" +
            String(now.getMonth() + 1).padStart(2, '0') + "-" +
            String(now.getDate()).padStart(2, '0') + " " +
            String(now.getHours()).padStart(2, '0') + ":" +
            String(now.getMinutes()).padStart(2, '0') + ":" +
            String(now.getSeconds()).padStart(2, '0');

        $("#currentTime").text(formatted);
    }
    setInterval(function () {
        updateCurrentTime();
    }, 1000)

    // 알림을 조회한다.
    $(document).on('click', '.alarm-box', function () {
        const sndngInnb = $(this).find('input[name="sndngInnb"]').val();
        const elem = $(this);

        $.ajax({
            url: "<c:url value="/ic/rn/updateReadSysNtcnAjax.do"/>",
            method: "POST",
            data: JSON.stringify({
                sndngInnb: sndngInnb
            }),
            contentType: "application/json; charset=utf-8",
            success: function (result) {
                const title = elem.find('.tit').text();
                let text = elem.find('.alarm-txt').html();
                const date = elem.find('.alarm-date').text();

                text = text.replace(/\n/g, '<br/>')

                $('input[name="alarmDetailSndngInnb"]').val(sndngInnb)
                $('#alarmDetailTitle').text(title);
                $('#alarmDetailText').html(text);
                $('#alarmDetailDate').text(date);

                $('#alarmListWrap').hide();
                $('#alarmDetailWrap').show();

                elem.addClass("read");
            }
        })
    })

    // 사용자가 수신한 알림 목록 폴링(5초) 방식으로 조회한다.
    function selectSysNtcnList() {
        $.ajax({
            url: "<c:url value="/ic/rn/selectSysNtcnListAjax.do"/>",
            method: "POST",
            contentType: "application/json; charset=utf-8",
            success: function (result) {
                const alarmListWrap = $('#alarmListWrap');
                alarmListWrap.empty();

                ntcnList = result.resultList;

                ntcnList.forEach(ntcn => {
                    let sndngDate = ntcn.sndngDt.substring(0, 10);
                    let sndngDt = sndngDate;
                    if (today === sndngDate) {
                        const sndngDateObj = new Date(ntcn.sndngDt.replace(/-/g, '/'));
                        const now = new Date();
                        const diffMs = now - sndngDateObj;
                        const diffMin = Math.floor(diffMs / 60000);
                        const diffHour = Math.floor(diffMin / 60);

                        if (diffMin < 1) {
                            sndngDt = `방금 전`;
                        } else if (diffMin < 60) {
                            sndngDt = `\${diffMin}분 전`;
                        } else {
                            sndngDt = `\${diffHour}시간 전`;
                        }
                    }

                    const idntyYn = ntcn.idntyYn === 'Y' ? 'read' : '';
                    alarmListWrap.append(`
							<a href="#" class="alarm-box \${idntyYn}" data-sndng-innb="\${ntcn.sndngInnb}">
								<input type="hidden" name="sndngInnb" value="\${ntcn.sndngInnb}"/>
								<strong class="tit">\${ntcn.sndngTtl}</strong>
								<p class="alarm-txt">\${ntcn.sndngCn}</p>
								<span class="alarm-date">\${sndngDt}</span>
							</a>
						`);
                });

                if (result.unreadCount === 0) {
                    $('.btn.btn-line-icon.alarm').removeClass("new");
                } else {
                    $('.btn.btn-line-icon.alarm').addClass("new");
                }
            }
        });
    }
    setInterval(function () {
        selectSysNtcnList();
    }, 5000);

    // 알림을 삭제한다.
    function deleteNtcn() {
        const sndngInnb = $('input[name="alarmDetailSndngInnb"]').val();

        $.ajax({
            url: "<c:url value="/ic/rn/deleteSysNtcnAjax.do"/>",
            method: "POST",
            data: JSON.stringify({
                sndngInnb: sndngInnb
            }),
            contentType: "application/json; charset=utf-8",
            success: function (result) {
                $(`.alarm-box[data-sndng-innb="\${sndngInnb}"]`).remove();
                backToList();
            }
        })
    }

    // 알림 목록으로 돌아간다.
    function backToList() {
        $('#alarmDetailWrap').hide();
        $('#alarmListWrap').show();
    }
</script>
</body>
</html>
