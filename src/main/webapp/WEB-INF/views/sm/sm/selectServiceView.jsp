<%--
    파일명    : selectServiceView.jsp
    프로그램명 : 서비스 관리 상세 조회
    설 명     : 서비스 정보를 조회하는 화면
    작성자    : 송백호
    작성일    : 2025.02.18
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<div class="cont-wrap">
    <h2 class="title-lv2"><c:out value="${result.srvcNm}" /></h2>

    <form id="frm" name="frm" method="post">
        <input type="hidden" name="srvcId" value="<c:out value="${result.srvcId}" />"/>
        <input type="hidden" name="ri" value="<c:out value="${result.ri}" />"/>
        <input type="hidden" name="useYn" value="<c:out value="${result.useYn}" />"/>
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
                            <th>서비스 ID</th>
                            <td><c:out value="${result.srvcId}" /></td>
                            <th>서비스 이름</th>
                            <td><c:out value="${result.srvcNm}" /></td>
                            <th>서비스 상태</th>
                    <c:choose>
                        <c:when test='${result.useYn eq "Y"}'>
                            <td><span class="legend normal">정상</span></td>
                        </c:when>
                        <c:when test='${result.useYn eq "N"}'>
                            <td><span class="legend abnormal">비정상</span></td>
                        </c:when>
                        <c:otherwise>
                            <td><span class="legend not">미수신</span></td>
                        </c:otherwise>
                    </c:choose>
                        </tr>
                        <tr>
                            <th>데이터 수집 주기</th>
                            <td>
                                <c:out value="${result.dataClctCycl}" />분
                                <span class="color-gray">
                                <c:if test='${result.dataClctCyclSeCd eq "Y"}'>
                                    (전체 설정)
                                </c:if>
                                <c:if test='${result.dataClctCyclSeCd ne "Y"}'>
                                    (개별 기기 설정)
                                </c:if>
                                </span>
                            </td>
                            <th>서비스 접근 URI</th>
                            <td><c:out value="${result.ri}"/></td>
                            <th></th>
                            <td></td>
                        </tr>
                        <tr>
                            <th>생성 날짜</th>
                            <td><c:out value="${result.regDt}" /></td>
                            <th>수정 날짜</th>
                            <td><c:out value="${result.mdfcnDt}" /></td>
                            <th></th>
                            <td></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">보안</h3>

                <table class="grid-list-b">
                    <colgroup>
                        <col width="8%"/>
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
                            <td><c:out value="${result.dvcRegPlcySe}" /></td>
                            <th>Service Access Key</th>
                            <td><c:out value='${result.srvcAcsKeyUseYn eq "Y" ? (!empty(result.srvcAcsKey) ? result.srvcAcsKey : "-") : "-"}' /></td>
                            <th>MQTT 인증 ID</th>
                            <td><c:out value='${result.mqttUseYn eq "Y" ? result.mqttId : "-"}' /></td>
                            <th>MQTT 인증 키</th>
                            <td><c:out value='${result.mqttUseYn eq "Y" ? result.mqttPswd : "-"}' /></td>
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

            <%--<div class="cont cont-2">
                <h3 class="title-lv3">접속정보</h3>

                <div class="cont-box">
                    <h4 class="title-lv4">서비스 접근 URL</h4>
                    <table class="grid-list-b td-center">
                        <colgroup>
                            <col/>
                            <col/>
                            <col/>
                            <col/>
                        </colgroup>
                        <tbody>
                            <tr>
                                <td>HTTP</td>
                                <td>106.22.0.58</td>
                                <td>20001</td>
                                <td>HTTP SSL</td>
                            </tr>
                            <tr>
                                <td>MQTT</td>
                                <td>106.22.0.58</td>
                                <td>26000</td>
                                <td>MQTT SSL</td>
                            </tr>
                            <tr>
                                <td>COAP</td>
                                <td>106.22.0.58</td>
                                <td>50021</td>
                                <td>COAP SSL</td>
                            </tr>
                            <tr>
                                <td>WEB SOCKET</td>
                                <td>106.22.0.58</td>
                                <td>50061</td>
                                <td>WEB SOCKET SSL</td>
                            </tr>
                        </tbody>
                    </table>
                </div>

                <div class="cont-box">
                    <h4 class="title-lv4">어플리케이션 접속 정보</h4>
                    <table class="grid-list-b td-center">
                        <colgroup>
                            <col/>
                            <col/>
                            <col/>
                            <col/>
                        </colgroup>
                        <tbody>
                            <tr>
                                <td>HTTP</td>
                                <td>106.22.0.58</td>
                                <td>20001</td>
                                <td>HTTP SSL</td>
                            </tr>
                            <tr>
                                <td>MQTT</td>
                                <td>106.22.0.58</td>
                                <td>26000</td>
                                <td>MQTT SSL</td>
                            </tr>
                            <tr class="blank">
                                <td colspan="4">&nbsp;</td>
                            </tr>
                            <tr class="blank">
                                <td colspan="4">&nbsp;</td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>--%>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">데이터 모델</h3>

                <table class="grid-list-b td-center">
                    <colgroup>
                        <col/>
                        <col/>
                        <col/>
                    </colgroup>
                    <thead>
                        <tr>
                            <th>Data Model 이름</th>
                            <th>Container 이름</th>
                            <th>Data Field 이름</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%--<tr>
                            <td>cnt-default Location</td>
                            <td>cnt-default Location</td>
                            <td>-</td>
                        </tr>
                        <tr>
                            <td>cnt-default Location</td>
                            <td>cnt-default Location</td>
                            <td>-</td>
                        </tr>
                        <tr>
                            <td>cnt-default Location</td>
                            <td>cnt-default Location</td>
                            <td>-</td>
                        </tr>--%>
            <c:choose>
                <c:when test='${!empty(result.dataModelManageVOList)}'>
                    <c:forEach var="item" items="${result.dataModelManageVOList}">
                        <tr>
                            <td><c:out value="${item.dataMdlNm}"/></td>
                            <td><c:out value="${item.cntanrNm}"/></td>
                            <td>
                    <c:choose>
                        <c:when test="${fn:length(item.modelFieldVOList) > 0}">
                            <c:forEach var="fldItem" items="${item.modelFieldVOList}" varStatus="fldStatus">
                                <span><c:out value="${fldItem.dataFld}"/>(<c:out value="${fldItem.dataFrmtSeCd}"/>)</span>
                            <c:if test="${!fldStatus.last}">
                                <br/>
                            </c:if>
                            </c:forEach>
                        </c:when>
                            <c:otherwise>
                                -
                            </c:otherwise>
                    </c:choose>
                            </td>
                        </tr>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                        <tr>
                            <td colspan="3">
                                <spring:message code="cm.cm.noData"/>
                            </td>
                        </tr>
                </c:otherwise>
            </c:choose>
                    </tbody>
                </table>
            </div>
            <!-- /cont -->

            <%-- TODO --%>
            <div class="cont cont-2">
                <h3 class="title-lv3">기기 통계</h3>

                <div class="cont-box">
                    <h4 class="title-lv4">전체 통계</h4>
                    <div class="grid-list-c">
                        <dl>
                            <dt>전체</dt>
                            <dd><c:out value="${result.dvcCnt}"/></dd>
                            <dt><span class="legend normal">활성화</span></dt>
                            <dd><c:out value="${result.activated}"/></dd>
                            <dt><span class="legend not">비활성화</span></dt>
                            <dd><c:out value="${result.deactivated}"/></dd>
                            <dt><span class="legend abnormal">미사용</span></dt>
                            <dd>0</dd>
                        </dl>
                    </div>
                </div>

                <div class="cont-box">
                    <h4 class="title-lv4">데이터 수집 건 수</h4>
                    <div class="grid-list-c">
                        <dl>
                            <dt>전체</dt>
                            <dd><c:out value="${result.dataCollectTotCnt}"/></dd>
                            <dt><span class="legend success">성공</span></dt>
                            <dd><c:out value="${result.dataCollectSuccessCnt}"/></dd>
                            <dt><span class="legend abnormal">실패</span></dt>
                            <dd><c:out value="${result.dataCollectFailCnt}"/></dd>
                        </dl>
                    </div>
                </div>

                <div class="cont-box">
                    <h4 class="title-lv4">제어 실행 건 수</h4>
                    <div class="grid-list-c">
                        <dl>
                            <dt>전체</dt>
                            <dd><c:out value="${result.controlTotCnt}"/></dd>
                            <dt><span class="legend success">성공</span></dt>
                            <dd><c:out value="${result.controlSuccessCnt}"/></dd>
                            <dt><span class="legend ing">실행중</span></dt>
                            <dd><c:out value="${result.controlExcnCnt}"/></dd>
                            <dt><span class="legend abnormal">실패</span></dt>
                            <dd><c:out value="${result.controlFailCnt}"/></dd>
                        </dl>
                    </div>
                </div>
            </div>
        </div>
    </form>
    <form id="moveFrm" name="moveFrm" method="post">
        <input type="hidden" name="ri" value="<c:out value="${result.ri}"/>"/>
        <input type="hidden" name="pageIndex" value="<c:out value="${searchVO.pageIndex }"/>"/>
        <input type="hidden" name="pageUnit" value="<c:out value="${searchVO.pageUnit }"/>"/>
        <input type="hidden" name="searchCondition" value="<c:out value="${searchVO.searchCondition }"/>"/>
        <input type="hidden" name="searchKeyword" value="<c:out value="${searchVO.searchKeyword }"/>"/>
    </form>
</div>
<!-- .cont-wrap -->

<div class="page-btn-wrap">
    <button type="button" class="btn btn-page red" onclick="fnDelete();">삭제</button>
    <button type="button" class="btn btn-page blue" onclick="fnMove('form')">수정</button>
    <button type="button" class="btn btn-page gray" onclick="fnMove('list');">목록</button>
</div>

<script type="text/javascript">
    $(document).ready(function(){
        cm.fnLoading(false);
    });

    function fnMove(page) {
        if (page == 'list') {
            document.moveFrm.action = "<c:url value='/sm/sm/selectServiceListView.do'/>";
        } else if (page == 'form') {
            document.moveFrm.action = "<c:url value='/sm/sm/processServiceView.do'/>";
        }
        document.moveFrm.submit();
    }

    // 해당 서비스 삭제
    function fnDelete(){
        if(confirm("<spring:message code="delete.confirm"/>")){
            document.frm.useYn.value = 'N'
            cm.ajax({
                url : "<c:url value='/sm/sm/deleteServiceAjax.do'/>",
                data : $(document.frm).serialize()
            }, fnSaveSuccess);
        }
    }

    function fnSaveSuccess(result){
        if(result.status === 'SUCCESS'){
            alert('<spring:message code="delete.confirm.success"/>');
            fnMove('list');
        }else{
            alert(result.message);
        }
    }
</script>
