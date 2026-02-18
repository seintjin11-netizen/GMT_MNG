<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<style>
    .error-input {
        border: 1px solid red !important;
    }
    .error-message {
        color: red;
        font-size: 12px;
        margin-left: 10px;
        align-self: flex-end;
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
    <form>
        <c:choose>
            <c:when test="${!empty result.ri and !empty result.dvcId}">
                <%-- mng에서 수정 --%>
                <input type="hidden" name="saveSe" value="u"/>
                <ul class="maintab">
                    <li class="active"><a>기기 수정</a></li>
                </ul>
            </c:when>
            <c:when test="${!empty result.ri and empty result.dvcId}">
                <%-- platform에서 직접 생성한 경우 (to create eb_mng) --%>
                <input type="hidden" name="saveSe" value="c"/>
                <ul class="maintab">
                    <li class="active"><a>관제 시스템 등록</a></li>
                </ul>
            </c:when>
            <c:otherwise>
                <%-- mng에서 새로 생성하는 경우 (to create plf & mng) --%>
                <input type="hidden" name="saveSe" value="cc"/>
            </c:otherwise>
        </c:choose>
        <input type="hidden" id="ri" name="ri" value="<c:out value="${result.ri}"/>">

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
                        <tr>
                            <th><label for="" class="required">서비스</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <select class="put-basic put-select size-230" id="selectedService"
                                            onchange="selectServiceInfo();">
                                        <c:choose>
                                            <c:when test="${result ne null and result.srvcId ne ''}">
                                                <c:forEach var="item" items="${serviceList}">
                                                    <c:if test="${item.srvcId eq result.srvcId}">
                                                        <option value="<c:out value="${item.ri}"/>" data-srvcid="<c:out value="${item.srvcId}"/>" selected><c:out value="${item.srvcNm}"/></option>
                                                    </c:if>
                                                </c:forEach>
                                            </c:when>
                                            <c:otherwise>
                                                <option>선택</option>
                                                <c:forEach var="item" items="${serviceList}">
                                                    <option value="<c:out value="${item.ri}"/>" data-srvcid="<c:out value="${item.srvcId}"/>">${item.srvcNm}</option>
                                                </c:forEach>
                                            </c:otherwise>
                                        </c:choose>
                                    </select>
                                </div>
                            </td>
                            <th><label for="">기기 그룹</label></th>
                            <td>
                                <div class="flex jc-start gap5">
                                    <select class="put-basic put-select size-230" id="selectedDvcGrp">
                                        <c:choose>
                                            <c:when test="${result ne null and result.dvcGroupId ne ''}">
                                                <option value="<c:out value="${result.dvcGroupId}"/>">
                                                    <c:out value="${result.dvcGroupNm}"/>
                                                </option>
                                            </c:when>
                                            <c:otherwise>
                                                <option>선택</option>
                                            </c:otherwise>
                                        </c:choose>
                                    </select>
<%--                                    <button type="button" class="btn btn-put">등록</button>--%>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="" class="required">기기 ID</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <c:choose>
                                        <c:when test="${!empty result.dvcId}">
                                            <input type="text" id="dvcId" name="dvcId" class="put-basic put-txt size-230"
                                                   value="<c:out value="${result.dvcId}"/>" readonly/>
                                            <button type="button" class="btn btn-put" onclick="copyDvcId()">복사</button>
                                            <div id="toastMessage" class="toast">기기 아이디를 복사했어요.</div>
                                        </c:when>
                                        <c:otherwise>
                                            <input type="text" id="dvcId" name="dvcId" class="put-basic put-txt size-230"
                                                   placeholder="기기 아이디는 자동으로 생성됩니다."/>
                                        </c:otherwise>
                                    </c:choose>
                                </div>
                            </td>
                            <th><label for="" class="required">기기 이름</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <c:choose>
                                        <c:when test="${!empty result.dvcNm}">
                                            <input type="text" id="dvcNm" name="dvcNm" class="put-basic put-txt size-230" placeholder=""
                                                   value="<c:out value="${result.dvcNm}"/>"/>
                                            <input type="hidden" id="dvcNmFlag" name="dvcNmFlag" value="Y">
                                        </c:when>
                                        <c:otherwise>
                                            <input type="text" id="dvcNm" name="dvcNm" class="put-basic put-txt size-230" placeholder=""/>
                                            <input type="hidden" id="dvcNmFlag" name="dvcNmFlag" value="N">
                                        </c:otherwise>
                                    </c:choose>

                                    <span id="dvcNmError" class="error-message"></span>
                                    <ul class="unorder-list">
                                        <li class="color-orange">영문(대소문자 구분), 숫자, 하이픈(-) 사용 가능</li>
                                    </ul>
                                </div>
                            </td>
                        </tr>

                        <tr>
                            <th><label for="" class="required">기기 유형</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                                    <c:forEach var="item" items="${aeCdList}" varStatus="status">
                                        <span>
                                            <input type="radio" name="aeCdRadio" id="<c:out value="${item.comCd}"/>" value="<c:out value="${item.comCd}"/>" class="put-radio"${status.first ? "checked" : ""}/>
                                            <label for="<c:out value="${item.comCd}"/>" class="radio-label"><c:out value="${item.comCdNm}"/></label>
                                        </span>
                                    </c:forEach>
                                </div>
                            </td>
                            <th><label for="" class="required">시리얼 넘버</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <c:choose>
                                        <c:when test="${!empty result.sn}">
                                            <input type="text" id="sn" name="sn" class="put-basic put-txt size-230" placeholder=""
                                                   value="<c:out value="${result.sn}"/>"/>
                                            <input type="hidden" id="snFlag" name="snFlag" value="Y">
                                        </c:when>
                                        <c:otherwise>
                                            <input type="text" id="sn" name="sn" class="put-basic put-txt size-230" placeholder=""/>
                                            <input type="hidden" id="snFlag" name="snFlag" value="N">
                                        </c:otherwise>
                                    </c:choose>
                                    <span id="snError" class="error-message"></span>
                                </div>
                            </td>
                        </tr>

                        <tr>
                            <th><label for="" class="required">제조사</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start">
                                    <c:choose>
                                        <c:when test="${!empty result.mkr}">
                                            <input type="text" id="mkr" name="mkr" class="put-basic put-txt size-230" placeholder=""
                                                   value="<c:out value="${result.mkr}"/>"/>
                                        </c:when>
                                        <c:otherwise>
                                            <input type="text" id="mkr" name="mkr" class="put-basic put-txt size-230" placeholder=""/>
                                        </c:otherwise>
                                    </c:choose>
                                    <span id="mkrError" class="error-message"></span>
                                </div>
                            </td>
                            <th><label for="" class="required">기기 제조일</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start">
                                    <c:choose>
                                        <c:when test="${!empty result.dvcMnftrYmd}">
                                            <input type="date" id="dvcMnftrYmd" name="dvcMnftrYmd" class="put-basic put-txt size-130" placeholder=""
                                                   value="<c:out value="${result.dvcMnftrYmd}"/>" onchange="dvcMnftrChange()"/>
                                        </c:when>
                                        <c:otherwise>
                                            <input type="date" id="dvcMnftrYmd" name="dvcMnftrYmd" class="put-basic put-txt size-130" placeholder=""
                                                   onchange="dvcMnftrChange()"/>
                                        </c:otherwise>
                                    </c:choose>
                                </div>
                            </td>
                        </tr>

                        <%-- TODO: 개별 수집일 경우 수집 주기를 커스텀 가능하도록 변경 --%>
                        <tr>
                            <th><label for="" class="required">데이터 수집 주기</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                                  <span>
                                    <input type="radio" name="dataClctCyclRadio" id="radio-31" class="put-radio"
                                           <c:choose>
                                               <c:when test='${empty result.dataClctCyclYn}'>
                                                   checked
                                               </c:when>
                                               <c:when test='${!empty result.dataClctCyclYn && result.dataClctCyclYn eq "N"}'>
                                                   checked
                                               </c:when>
                                           </c:choose>
                                    />
                                    <label for="radio-31" class="radio-label">미사용</label>
                                  </span>
                                  <span>
                                    <input type="radio" name="dataClctCyclRadio" id="dataClctCyclY" class="put-radio"
                                           <c:choose>
                                               <c:when test='${!empty result.dataClctCyclYn && result.dataClctCyclYn eq "Y"}'>
                                                   checked
                                               </c:when>
                                           </c:choose>
                                    />
                                    <label for="dataClctCyclY" class="radio-label">사용</label>
                                  </span>
                                  <div class="flex gap7 align-items-center jc-start clctCycl" style="<c:if test='${empty result.dataClctCyclYn || result.dataClctCyclYn eq "N"}'>display: none;</c:if>">
                                      <input type="number" class="put-basic put-number size-50" id="dataClctCycl" value="<c:out value="${result.dataClctCycl}"/>"/>
                                      <span class="put-between">분</span>
                                  </div>
                                </div>
                            </td>
                            <th><label for="" class="required">기기 만료일</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="expryRadio" id="exprySelect" class="put-radio"<c:if test='${empty result.dvcExpryYmd}'> checked</c:if>/>
                                <label for="exprySelect" class="radio-label">제조일로부터</label>
                              </span>
                                    <select class="put-basic put-select size-100" id="selectedExpry" onchange="expryChange()" <c:if test='${!empty result.dvcExpryYmd}'>disabled</c:if>>
                                        <option value="1">1년</option>
                                        <option value="3">3년</option>
                                        <option value="5">5년</option>
                                    </select>
                                    <span>
                                <input type="radio" name="expryRadio" id="expryCustom" class="put-radio"
                                        <c:if test='${!empty result.dvcExpryYmd}'> checked</c:if>
                                />
                                <label for="expryCustom" class="radio-label">직접입력</label>
                              </span>
                                    <input type="date" id="dvcExpryYmd" class="put-basic put-txt size-130" placeholder=""
                                           <c:choose>
                                               <c:when test='${!empty result.dvcExpryYmd}'>
                                                   value="<c:out value="${result.dvcExpryYmd}"/>"
                                               </c:when>
                                               <c:otherwise>
                                                   disabled
                                               </c:otherwise>
                                           </c:choose>
                                    />
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="">읍면동</label></th>
                            <td>
                                <div class="flex jc-start gap5">
                                    <select class="put-basic put-select size-230" id="selectedDtlRgnSeCd">
                                        <option>선택</option>
                                        <c:forEach var="item" items="${dtlRgnSeCdList}">
                                            <option value="<c:out value="${item.comCd}"/>"<c:if test="${item.comCd eq result.dtlRgnSeCd}"> selected</c:if>>${item.comCdNm}</option>
                                        </c:forEach>
                                    </select>
                                    <%--                                    <button type="button" class="btn btn-put">등록</button>--%>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">제어정보</h3>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="10%"/>
                            <col width="40%"/>
                            <col width="10%"/>
                            <col width="40%"/>
                        </colgroup>
                        <tbody>
                        <%--<tr>
                            <th><label for="" class="required">PoA</label></th>
                            <td>
                                <div class="flex jc-start gap5">
                                    <select class="put-basic put-select size-140" id="selectedPrtcl" onchange="prtclChange()">
                                        <option value="N">해당사항 없음</option>
                                        <option value="http://">http://</option>
                                        <option value="https://">https://</option>
                                        <option value="coap://">coap://</option>
                                        <option value="mqtt://">mqtt://</option>
                                    </select>
                                    <input type="text" class="put-basic put-txt size-230" id="prtcl" name="prtcl" disabled/>
                                </div>
                            </td>
                            <th><label for="" class="required">Node ID</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
&lt;%&ndash;                              <span>&ndash;%&gt;
&lt;%&ndash;                                <input type="radio" name="radio5" id="radio-51" class="put-radio" checked/>&ndash;%&gt;
&lt;%&ndash;                                <label for="radio-51" class="radio-label">유형001</label>&ndash;%&gt;
&lt;%&ndash;                              </span>&ndash;%&gt;
                                  <span>
                                    <input type="radio" name="radio5" id="radio-52" class="put-radio" checked/>
                                    <label for="radio-52" class="radio-label">직접입력</label>
                                  </span>
                                    <div class="flex flex-wrap jc-start gap5">
                                        <input type="text" id="" class="put-basic put-txt size-230" placeholder=""/>
&lt;%&ndash;                                        <button type="button" class="btn btn-put">중복확인</button>&ndash;%&gt;
                                    </div>
                                </div>
                            </td>
                        </tr>--%>
                        <tr>
                            <th><label for="">MQTT ID</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                                    <div class="flex flex-wrap jc-start gap5">
                                        <input type="text" id="mqttId" class="put-basic put-txt size-230" placeholder="" value="<c:out value="${result.mqttId}"/>"/>
                                    </div>
                                </div>
                            </td>
                            <th><label for="">MQTT 비밀번호</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                                    <div class="flex flex-wrap jc-start gap5">
                                        <input type="password" id="mqttPswd" class="put-basic put-txt size-230" placeholder="" value="<c:out value="${result.mqttPswd}"/>"/>
                                    </div>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="">IP</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                                    <div class="flex flex-wrap jc-start gap5">
                                        <input type="text" id="dvcIpAddr" class="put-basic put-txt size-230" placeholder="" value="<c:out value="${result.dvcIpAddr}"/>"/>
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
                <h3 class="title-lv3">데이터 모델 등록</h3>

                <div class="btn-wrap gap10">
                    <button type="button" class="btn btn-line-icon delete" onclick="fnDeleteDataModelList()">삭제</button>
<%--                    <button type="button" class="btn btn-line with-icon download">다운로드</button>--%>
                </div>

                <table class="grid-list-b td-center mt10">
                    <colgroup>
                        <col/>
                        <col/>
                        <col/>
                    </colgroup>
                    <thead>
                    <tr>
                        <th>
                            <div class="check-wrap">
                                <span>
                                    <input type="checkbox" id="selectAll" class="put-check" onclick="fnAllChk(this, 'dataModelTable')"/>
                                    <label for="selectAll" class="check-label"></label>
                                </span>
                            </div>
                        </th>
                        <th>Data Model</th>
                        <th>Container</th>
                        <th>Data Field</th>
                    </tr>
                    </thead>
                    <tbody id="dataModelTable">
                    <!-- 데이터모델 삽입 -->
                    </tbody>
                </table>

                <div class="btn-wrap right gap10 mt10">
                    <button type="button" class="btn btn-section edit off" onclick="dataModelPop(this);">수정</button>
                    <button type="button" class="btn btn-section off" onclick="dataModelPop(this);">등록</button>
                </div>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">위치정보</h3>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="10%"/>
                            <col width="90%"/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th><label for="" class="required">설치유형</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="dvcInstlTypeRadio" id="radio-61" value="고정형" class="put-radio"<c:out value='${result.dvcInstlType ne "이동형" ? " checked" : ""}'/>/>
                                <label for="radio-61" class="radio-label">고정형</label>
                              </span>
                                    <span>
                                <input type="radio" name="dvcInstlTypeRadio" id="radio-62" value="이동형" class="put-radio"<c:out value='${result.dvcInstlType eq "이동형" ? " checked" : ""}'/>/>
                                <label for="radio-62" class="radio-label">이동형</label>
                              </span>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="" class="required">설치위치</label></th>
                            <td>
                                <div class="flex jc-start flex-wrap gap5">
                                    <input type="text" class="put-basic put-txt w50" id="dvcAddr" name="dvcAddr" placeholder="주소" readonly onclick="execDaumPostCode()"/>
                                    <button type="button" class="btn btn-put" onclick="execDaumPostCode()">검색</button>
                                    <input type="text" class="put-basic put-txt w50" id="dvcDaddr" name="dvcDaddr" placeholder="상세주소"/>
                                    <div class="flex jc-start align-items-center flex-basis-100 gap5">
                                        <span class="td-tit">위도</span>
                                        <input type="text" class="put-basic put-txt size-100" id="dvcLat" name="dvcLat" readonly/>
                                        <span class="td-tit ml20">경도</span>
                                        <input type="text" class="put-basic put-txt size-100" id="dvcLot" name="dvcLot" readonly/>
<%--                                        <span class="td-tit ml20">고도</span>--%>
<%--                                        <input type="text" class="put-basic put-txt size-100" id="dvcAltd" name="dvcAltd" readonly/>--%>
                                    </div>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /cont -->

            <%--<div class="cont">
                <h3 class="title-lv3">부가정보</h3>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="10%"/>
                            <col width="90%"/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th><label for="" class="required">MAC Address</label></th>
                            <td><input type="text" class="put-basic put-txt w50" id=""/></td>
                        </tr>
                        <tr>
                            <th><label for="" class="required">디바이스 아이콘</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="radio7" id="radio-71" class="put-radio" checked/>
                                <label for="radio-71" class="radio-label">이미지 선택</label>
                              </span>
                                    <div class="btn-wrap gap10">
                                        <button type="button" class="btn btn-line-icon d-icon d-icon01"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon02"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon03"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon04"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon05"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon06"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon07"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon08"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon09"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon10"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon11"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon12"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon13"></button>
                                        <button type="button" class="btn btn-line-icon d-icon d-icon14"></button>
                                    </div>

                                    <span>
                                <input type="radio" name="radio7" id="radio-72" class="put-radio"/>
                                <label for="radio-72" class="radio-label">직접 등록</label>
                              </span>
                                    <div class="flex jc-start gap5">
                                        <input type="file" class="put-basic put-file size-230" id="putFile" readonly/>
                                        <label for="putFile" class="btn btn-put">파일 선택</label>
                                    </div>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>--%>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">Notification</h3>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="13%"/>
                            <col width="87%"/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th><label for="" class="required">Sensor Data Notification</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="radio8" id="radio-81" class="put-radio" checked/>
                                <label for="radio-81" class="radio-label">미사용</label>
                              </span>
                                    <span>
                                <input type="radio" name="radio8" id="radio-82" class="put-radio"/>
                                <label for="radio-82" class="radio-label">사용</label>
                              </span>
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
</div>

<!-- 모달(레이어) 팝업 : 기본크기 -->
<article class="modal-wrap layerpop1 off">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="<c:out value="${contextPath}/static/img/modal-logo.png"/>" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body">
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3">데이터 모델 등록</h3>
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
                            <th><label for="" class="required">Data Model 이름</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="hidden" name="srvcDataMdlId"/>
                                    <input type="text" name="dataMdlNm" id="dataMdlNm" class="put-basic put-txt" placeholder=""/>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="" class="required">Container 이름</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" name="cntanrNm" id="cntanrNm" class="put-basic put-txt" placeholder=""/>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /modal-cont -->

            <div class="modal-cont">
                <div class="btn-wrap gap10">
                    <button type="button" class="btn btn-line-icon delete" onclick="fnDeleteDataFldList()">삭제</button>
                    <button type="button" class="btn btn-line-icon" onclick="fnAddDataFld()">
                        <i class="fa-solid fa-plus"></i>
                    </button>
                </div>

                <div class="input-form mt10">
                    <table class="grid-list-b type2">
                        <colgroup>
                            <col width=""/>
                            <col width="32%"/>
                            <col width="32%"/>
                            <col width="32%"/>
                        </colgroup>
                        <thead>
                        <tr>
                            <th>
                                <div class="check-wrap">
                                        <span>
                                            <input type="checkbox" id="chk-all" class="put-check" onclick="fnAllChk(this, 'popDataMdlFldBody');"/>
                                            <label for="chk-all" class="check-label"></label>
                                        </span>
                                </div>
                            </th>
                            <th>Data Field</th>
                            <th>Data Field 이름</th>
                            <th>Data Format</th>
                        </tr>
                        </thead>
                        <tbody id="popDataMdlFldBody">
                        </tbody>
                    </table>
                </div>
            </div>
        </form>

        <footer class="modal-footer btn-wrap center gap10">
            <button type="button" class="btn btn-page gray btn-close">취소</button>
            <button type="button" class="btn btn-page navy" onclick="fnSetDataMdl()">등록</button>
        </footer>
    </div>
</article>
<!-- .cont-wrap -->

<div class="page-btn-wrap">
    <button type="button" onclick="location.href='<c:out value="${contextPath}/dm/dm/selectDeviceListView.do"/>'"
            class="btn btn-page gray">목록
    </button>
    <button type="button" class="btn btn-page navy" onclick="processDvc()">저장</button>
</div>

<script src="//t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>
<script type="text/javascript">

    // 기기 주소
    let dvcAddr = '';

    // 기기 상세주소
    let dvcDaddr = '';

    // 기기 위도
    let dvcLat = '';

    // 기기 경도
    let dvcLot = '';

    // 기기 고도
    let dvcAltd = 0;

    // 기기그룹
    const dvcGroupId = $("#selectedDvcGrp option:selected").val();

    // 기기아이디
    const dvcId = $("#dvcId");

    // 기기이름
    const dvcNm = $("#dvcNm");

    // 시리얼넘버
    const sn = $("#sn");

    // 제조사
    const mkr = $("#mkr");

    // 기기제조일 input
    let dvcMnftrYmd = $("#dvcMnftrYmd");

    // 데이터 수집 주기 사용
    const dataClctCyclY = $("#dataClctCyclY");
    // 데이터 수집 주기 div
    const clctCycl = $(".clctCycl");

    // 기기만료 제조일로부터 radio
    const exprySelect = $("#exprySelect");

    // 기기만료 제조일로부터 select
    const selectedExpry = $("#selectedExpry");

    // 기기만료 직접입력 radio
    const expryCustom = $("#expryCustom");

    // 기기만료 직접입력 input
    const dvcExpryYmd = $("#dvcExpryYmd");

    let date = new Date();

    // PoA select
    const selectedPrtcl = $("#selectedPrtcl");

    // PoA input
    const prtcl = $("#prtcl");

    // 기기 이름, 시리얼넘버 중복확인 flag
    const flagDuplicateNm = $("#dvcNmFlag");
    const flagDuplicateSn = $("#snFlag");

    // 서비스 데이터 모델 리스트
    let dataMdlArr = [];

    // 삭제할 데이터 모델 ID 배열
    let delDataMdlIdArr = [];

    // 삭제할 데이터 모델 필드 ID 배열
    let delDataFldIdArr = [];

    // 데이터 모델 순번
    let dataModelIndex = 0;

    // 데이터 모델 필드 순번
    let dataFldIdx = 0;

    // 수정, 등록할 데이터 모델 순번
    let targetDataMdlIdx = -1;

    $(document).ready(function () {
        // 기기를 수정하는 경우 관련 값들을 넣는다.
        if ($("input[name=saveSe]").val() === 'u') {
            dvcAddr = "${result.dvcAddr}";
            dvcDaddr = "${result.dvcDaddr}";
            dvcLat = "${result.dvcLat}";
            dvcLot = "${result.dvcLot}";
            dvcAltd = "${result.dvcAltd}";

            $("#dvcAddr").val(dvcAddr);
            $("#dvcDaddr").val(dvcDaddr);
            $("#dvcLat").val(dvcLat);
            $("#dvcLot").val(dvcLot);
            // $("#dvcAltd").val(dvcAltd);

            // 기기를 수정하는 경우 데이터 모델을 불러온다.
            $.ajax({
                url: "${contextPath}/dm/mm/selectDvcDataModelListAjax.do",
                type: "POST",
                contentType: "application/json",
                data: JSON.stringify({
                    dvcId: dvcId.val()
                }),
                success: function (result) {
                    const dataModelList = result.resultList;

                    dataMdlArr = dataModelList;
                    // 데이터 모델 리스트를 파싱한다.
                    let dataModelTr = "";
                    dataModelList.forEach(function (data) {
                        const fieldList = data.modelFieldVOList;
                        let fields = "";

                        if (fieldList.length === 0) {
                            fields += `-`;
                        }

                        // 데이터 모델의 필드 리스트를 파싱한다.
                        fieldList.forEach(function (data) {
                            fields += `\${data.dataFldNm} : \${data.dataFrmtSeCd} <br>`;
                        })

                        const isDefault = data.bscMdlYn === "Y";
                        let checkBoxTd;
                        if (isDefault) {
                            checkBoxTd = `
                            <input type="hidden" id="select_\${dataModelIndex}"/>
                        `;
                        } else {
                            checkBoxTd = `
                            <input type="checkbox" id="select_\${dataModelIndex}" class="put-check" onclick="fnChkValid(this, 'selectAll')"/>
                            <label for="select_\${dataModelIndex}" class="check-label"></label>
                        `
                        }

                        dataModelTr += `
                        <tr>
                            <td>
                                <div class="check-wrap">
                                    <span>
                                        \${checkBoxTd}
                                    </span>
                                </div>
                            </td>
                            <td>
                                <input type="hidden" name="srvcDataMdlId" value="\${data.srvcDataMdlId}"/>
                                <input type="hidden" name="bscMdlYn" value="\${data.bscMdlYn}">
                                \${data.dataMdlNm}
                            </td>
                            <td>\${data.cntanrNm}</td>
                            <td>\${fields}</td>
                        </tr>
                    `;
                        dataModelIndex++;
                    });
                    $("#dataModelTable").append(dataModelTr);
                }
            })

            // 서비스의 기기 그룹 목록을 조회한다.
            cm.ajax({
                    url: "<c:url value="/dm/gm/selectDeviceGroupListAjax.do"/>",
                    data: {
                        'searchCondition': 1,
                        'searchKeyword': $("#selectedService option:selected").text()
                    },
                },
                function (result) {
                    const groupList = result.resultList;

                    // 기기 그룹 목록을 아이디로 정렬한다.
                    groupList.sort((o1, o2) => {
                        return o1.dvcGroupId < o2.dvcGroupId ? -1 : 1;
                    })

                    groupList.forEach(grp => {
                        if (grp.dvcGroupId === dvcGroupId) {
                            return;
                        }

                        let value = grp.dvcGroupId;
                        let name = grp.dvcGroupNm;

                        let option = '<option value=' + value + '>' + name + '</option>';
                        $("#selectedDvcGrp").append(option);
                    });
                }
            )

        }

        // 매니저에 기기를 연동하는 경우 서비스 정보를 불러온다.
        if ($("input[name=saveSe]").val() === 'c') {
            selectServiceInfo();
        }

        $("input[name='dataClctCyclRadio']").change(function () {
            if (dataClctCyclY.is(":checked")) {
                clctCycl.show();
            } else {
                clctCycl.hide();
            }
        });

        // 기기 만료일 radio
        $("input[name='expryRadio']").change(function () {
            if (expryCustom.is(":checked")) {
                dvcExpryYmd.prop("disabled", false);
                selectedExpry.prop("disabled", true);
            } else {
                expryChange();
                dvcExpryYmd.prop("disabled", true);
                selectedExpry.prop("disabled", false);
            }
        });

        dvcNm.blur(function () {
            checkDuplicate("dvcNm", dvcNm);
        });

        sn.blur(function () {
            checkDuplicate("sn", sn);
        });

        mkr.blur(function () {
            if (mkr.val() === "") {
                mkr.addClass("error-input");
                $("#mkrError").html("필수로 입력되어야 합니다.");
            } else {
                mkr.removeClass("error-input");
                $("#mkrError").html("");
            }
        })
    })

    function execDaumPostCode() {
        new daum.Postcode({
            oncomplete: function(data) {
                // 도로명 주소로 통일한다.
                dvcAddr = data.roadAddress;

                $("#dvcAddr").val(dvcAddr);

                getLatLot();
            }
        }).open();

    }

    function getLatLot() {
        $.ajax({
            url: "${contextPath}/ext/kakao/selectLotLatByAddressAjax.do?address=" + encodeURI(dvcAddr),
            type: "GET",
            success: function (result) {
                dvcLat = result.y.substring(0, 10);
                dvcLot = result.x.substring(0, 11);

                $("#dvcLat").prop('readonly', true);
                $("#dvcLot").prop('readonly', true);

                $("#dvcLat").val(dvcLat);
                $("#dvcLot").val(dvcLot);
                // $("#dvcAltd").prop('readonly', true);

                // getAltitude(dvcLat, dvcLot);
            },
            error: function (result) {
                console.error("위도/경도 조회 실패:", result);
                $("#dvcLat").val('');
                $("#dvcLot").val('');
                $("#dvcAltd").val('');

                $("#dvcLat").prop('readonly', false);
                $("#dvcLot").prop('readonly', false);
                $("#dvcAltd").prop('readonly', false);
                console.log
                const errorMsg = (result.responseJSON && result.responseJSON.message)
                    ? result.responseJSON.message
                    : "좌표를 조회할 수 없습니다.";
                alert("좌표 정보를 가져올 수 없습니다." + errorMsg);
            }
        })
    }

    function getAltitude(lat, lot) {
        const location = lat + "," + lot;
        $.ajax({
            url: "${contextPath}/ext/google/selectElevationByLatLotAjax.do?latLot=" + encodeURI(location),
            type: "GET",
            success: function (result) {
                dvcAltd = result.elevation.toFixed(4);
                $("#dvcLat").val(dvcLat);
                $("#dvcLot").val(dvcLot);
                $("#dvcAltd").val(dvcAltd);
            },
            error: function (result) {
                console.error("고도 조회 실패:", result);
                $("#dvcLat").val(dvcLat);
                $("#dvcLot").val(dvcLot);
                $("#dvcAltd").val('');

                $("#dvcAltd").prop('readonly', false);

                const errorMsg = (result.responseJSON && result.responseJSON.message)
                    ? result.responseJSON.message
                    : "고도를 조회할 수 없습니다.";
                alert("고도 정보를 가져올 수 없습니다.\n지금 직접 입력하거나, 나중에 수정할 수 있습니다.\n\n오류: " + errorMsg);
            }
        })
    }

    function selectServiceInfo() {
        // 서비스 변경 시 데이터모델 테이블을 초기화한다.
        $("#dataModelTable").empty();

        const serviceRi = $("#selectedService option:selected").val();

        if (serviceRi === "선택") {
            $("#selectedDvcGrp option").remove();
            $("#selectedDvcGrp").append('<option>선택</option>');
            return;
        }

        $.ajax({
            url: "${contextPath}/sm/sm/selectServiceAjax.do",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify({
                ri: serviceRi,
                searchUseYn: "Y",
            }),
            success: function (result) {
                const response = result.result;

                // 데이터 수집 주기 값을 파싱한다.
                $("#dataClctCycl").val(response.dataClctCycl);

                const dataModelList = response.dataModelManageVOList;
                // 데이터 모델 배열을 설정한다.
                dataMdlArr = dataModelList;

                // 데이터 모델 리스트를 파싱한다.
                let dataModelTr = "";
                dataModelList.forEach(function (data) {
                    const fieldList = data.modelFieldVOList;
                    let fields = "";

                    if (fieldList.length === 0) {
                        fields += `-`;
                    }

                    // 데이터 모델의 필드 리스트를 파싱한다.
                    fieldList.forEach(function (data) {
                        fields += `\${data.dataFldNm} : \${data.dataFrmtSeCd} <br>`;
                    })

                    const isDefault = data.bscMdlYn === "Y";
                    let checkBoxTd;
                    if (isDefault) {
                        checkBoxTd = `
                            <input type="hidden" id="select_\${dataModelIndex}"/>
                        `;
                    } else {
                        checkBoxTd = `
                            <input type="checkbox" id="select_\${dataModelIndex}" class="put-check" onclick="fnChkValid(this, 'selectAll')"/>
                            <label for="select_\${dataModelIndex}" class="check-label"></label>
                        `
                    }

                    dataModelTr += `
                        <tr>
                            <td>
                                <div class="check-wrap">
                                    <span>
                                        \${checkBoxTd}
                                    </span>
                                </div>
                            </td>
                            <td>
                                <input type="hidden" name="srvcDataMdlId" value="\${data.srvcDataMdlId}"/>
                                <input type="hidden" name="bscMdlYn" value="\${data.bscMdlYn}">
                                \${data.dataMdlNm}
                            </td>
                            <td>\${data.cntanrNm}</td>
                            <td>\${fields}</td>
                        </tr>
                    `;
                    dataModelIndex++;
                });
                $("#dataModelTable").append(dataModelTr);
            }
        })

        const searchVO = {
            'searchCondition': 1,
            'searchKeyword': $("#selectedService option:selected").text()
        }

        // 서비스의 기기 그룹 목록을 조회한다.
        cm.ajax({
            url: "<c:url value="/dm/gm/selectDeviceGroupListAjax.do"/>",
            data: searchVO,
        },
        function (result) {
            $("#selectedDvcGrp option").remove();
            const groupList = result.resultList;

            // 기기 그룹 목록을 아이디로 정렬한다.
            groupList.sort((o1, o2) => {
                return o1.dvcGroupId < o2.dvcGroupId ? -1 : 1;
            })

            groupList.forEach(grp => {
                let value = grp.dvcGroupId;
                let name = grp.dvcGroupNm;

                let option = '<option value=' + value + '>' + name + '</option>';
                $("#selectedDvcGrp").append(option);
            });
        })
    }

    function checkDuplicate(target, input) {
        const val = input.val();
        const flag = input.attr("id") + "Flag";
        const flagInput = $("#" + flag);
        const error = input.attr("id") + "Error";
        const errorInput = $("#" + error);

        if (val === "") {
            input.addClass("error-input");
            errorInput.html("필수로 입력되어야 합니다.");
            flagInput.val("N");
            return;
        } else {
            input.removeClass("error-input");
            flagInput.val("Y");
        }

        if (target === "dvcNm" && ${!empty result} && val === "${result.dvcNm}") {
            input.removeClass("error-input");
            errorInput.html("");
            flagInput.val("Y");
            return;
        }

        if (target === "sn" && ${!empty result} && val === "${result.sn}") {
            input.removeClass("error-input");
            errorInput.html("");
            flagInput.val("Y");
            return;
        }

        const data = {
            "target": target,
            "targetValue": val
        };

        $.ajax({
            url: "${contextPath}/dm/dm/checkDuplicatedDvcAjax.do",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify(
                data
            ), success(result) {
                input.removeClass("error-input");
                errorInput.html(result.message);
                flagInput.val("Y");
            }, error(result) {
                const response = result.responseJSON;

                input.addClass("error-input");
                errorInput.html(response.message);
                flagInput.val("N");
            }
        })
    }

    // 기기 만료일 radio가 제조일로부터로 선택 되어있다면 만료일을 변경한다.
    function dvcMnftrChange() {
        if (exprySelect.is(":checked")) {
            expryChange();
        }
    }

    function expryChange() {
        let dvcMnftr = $("#dvcMnftrYmd").val();

        if (dvcMnftr === '') {
            return;
        }

        const value = $("#selectedExpry option:selected").val();

        const dvcMnftrDate = new Date(dvcMnftr);
        dvcMnftrDate.setFullYear(dvcMnftrDate.getFullYear() + Number(value));
        dvcExpryYmd.val(convertDateFormat(dvcMnftrDate));
    }

    function prtclChange() {
        const value = $("#selectedPrtcl option:selected").val();

        if (value === 'N') {
            prtcl.val('');
            prtcl.prop("disabled", true);
        } else {
            prtcl.val('');
            prtcl.prop("disabled", false);
        }
    }

    function processDvc() {
        if (hasInvalidField()) {
            return;
        }

        const srvcId = $("#selectedService option:selected").data("srvcid");
        const mdfcnId = "${loginVO.userId}";
        const dtlRgnSeCd = $("#selectedDtlRgnSeCd option:selected").val();
        let dataClctCyclYn = "N";
        if (dataClctCyclY.is(":checked")) {
            dataClctCyclYn = "Y";
        }

        let dataClctCycl = $("#dataClctCycl").val();
        if (dataClctCyclYn === "N") {
            dataClctCycl = null;
        }

        // 데이터 모델 리스트를 세팅한다.
        dataMdlArr.forEach((dataMdl) => {
            dataMdl.srvcId = srvcId;
        })

        // input 필드에서 직접 값을 가져와서 전역 변수에 동기화
        dvcAddr = $("#dvcAddr").val() || '';
        dvcDaddr = $("#dvcDaddr").val() || '';
        dvcLat = $("#dvcLat").val() || '';
        dvcLot = $("#dvcLot").val() || '';
        // dvcAltd = $("#dvcAltd").val() || '';

        $.ajax({
            url: "${contextPath}/dm/dm/processDeviceAjax.do",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify({
                saveSe: $("input[name=saveSe]").val(),
                dvcId: dvcId.val(),
                srvcId: srvcId,
                srvcRi: $("#selectedService option:selected").val(),
                dvcGroupId: $("#selectedDvcGrp option:selected").val(),
                ri: $("#ri").val(),
                dvcNm: dvcNm.val(),
                dvcType: $("input[name='aeCdRadio']:checked").val(),
                sn: sn.val(),
                mkr: mkr.val(),
                dataClctCyclYn: dataClctCyclYn,
                dataClctCycl: dataClctCycl,
                dvcMnftrYmd: dvcMnftrYmd.val(),
                dvcExpryYmd: dvcExpryYmd.val(),
                prtcl: 'MQTT',
                dvcInstlType: $("input[name='dvcInstlTypeRadio']:checked").val(),
                dvcLat: dvcLat,
                dvcLot: dvcLot,
                dvcAltd: dvcAltd,
                dvcAddr: dvcAddr,
                dvcDaddr: dvcDaddr,
                dvcActvtnYn: "Y",
                useYn: "Y",
                mdfcnId: mdfcnId,
                dataModelManageVOList: dataMdlArr,
                delDataMdlIdList: delDataMdlIdArr,
                delDataFldIdList: delDataFldIdArr,
                mqttId: $("#mqttId").val(),
                mqttPswd: $("#mqttPswd").val(),
                dvcIpAddr: $("#dvcIpAddr").val(),
                dtlRgnSeCd: dtlRgnSeCd
            }),
            success: function(result) {
                alert(result.message);
                window.location.href = "${contextPath}/dm/dm/selectDeviceListView.do";
            },
            error: function(result) {
                // 서버측 valid 에서 여러 필드가 실패했을 경우 가장 앞의 메시지만 alert 한다.
                const response = result.responseJSON;
                if (response && response.code === 400) {
                    const errorMessage = parseErrorMessage(response.message);
                    alert(errorMessage.description);
                } else {
                    alert("알 수 없는 오류가 발생했습니다.");
                }
            }
        });
    }

    function hasInvalidField() {
        if ($("#selectedService option:selected").data("srvcid") === undefined) {
            alert("서비스는 필수로 선택되어야 합니다.");
            return true;
        }

        // 이름 형식 검증, 중복 확인 flag
        if ($("#dvcNmFlag").val() === 'N') {
            alert("사용할 수 없는 기기 이름입니다.");
            return true;
        }

        if ($("#snFlag").val() === 'N') {
            alert("사용할 수 없는 시리얼넘버입니다.");
            return true;
        }

        if (mkr.val() === '') {
            alert("제조사는 필수로 입력되어야 합니다.");
            return true;
        }

        if (dvcMnftrYmd.val() === '') {
            alert("제조일은 필수로 선택되어야 합니다.");
            return true;
        }

        if (dvcExpryYmd.val() === '') {
            alert("만료일은 필수로 선택되어야 합니다.");
            return true;
        }

        // 설치유형이 고정형인 경우에만 주소를 필수로 체크
        const dvcInstlType = $("input[name='dvcInstlTypeRadio']:checked").val();
        if (dvcInstlType === '고정형') {
            // 전역 변수가 아닌 input 필드의 값을 직접 확인
            const dvcAddrValue = $("#dvcAddr").val();
            if (!dvcAddrValue || dvcAddrValue.trim() === '') {
                alert("고정형 기기는 주소가 필수로 입력되어야 합니다.");
                return true;
            }
        }

        return false;
    }

    function parseErrorMessage(message) {
        const errors = message.split(",");

        const match = errors[0].match(/^(\S+)\s+(.+)$/);
        const id = match[1];
        const description = match[2];

        return {id, description};
    }

    // check box function
    // 테이블 헤더 체크박스 체크
    function fnAllChk(el, target) {
        let chkInputs = document.querySelectorAll('#' + target + ' input[type="checkbox"]');
        chkInputs.forEach((input) => {
            input.checked = el.checked;
        });
    }

    // tbody 내 체크박스 체크/해제 시 thead 내 체크박스(selectAll, chk-all) 체크 유무 변경
    function fnChkValid(chkEl, targetId) {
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

    function dataModelPop(btnElem) {
        if ($("#selectedService option:selected").val() === '선택') {
            alert("서비스를 선택해 주세요.");
            return;
        }


        const pop = $(".layerpop1");
        const popBtn = $(btnElem);
        const isEdit = popBtn.hasClass("edit");
        let checks = $("#dataModelTable input[type='checkbox']:checked");

        if (isEdit) {
            if (checks.length === 0) {
                alert("수정할 데이터 모델을 선택해 주세요.");
                return false;
            } else if (checks.length > 1) {
                alert("한 개의 데이터 모델만 선택해 주세요.");
                return false;
            }
        }

        const popCloseBtns = pop.find('.btn-close');

        let btnPosition = popBtn;

        // 모달을 열 때 모든 인풋 값을 초기화
        $('.modal-body input[type="text"], .modal-body input[type="number"]').val('');
        $('.modal-body input[name="srvcDataMdlId"]').val('');

        if (!popBtn.hasClass('on')) {
            popBtn.addClass('on').removeClass('off');
            pop.attr('tabindex', 0).fadeIn().focus();
        }
        // web page scroll lock on
        $('body').addClass('scrollLock');
        pop.find('#popDataMdlFldBody').html('');

        if (isEdit) {
            let dataMdlSn = checks[0].id.replace('select_', '');
            targetDataMdlIdx = dataMdlSn;
            let dataMdlObj = dataMdlArr[dataMdlSn];

            let srvcDataMdlIdEl = pop.find('input[name="srvcDataMdlId"]');
            let dataMdlNmEl = pop.find('#dataMdlNm');
            let cntanrNmEl = pop.find('#cntanrNm');
            let dataMdlFldBodyEl = document.querySelector('.layerpop1 #popDataMdlFldBody');

            srvcDataMdlIdEl.val(dataMdlObj.srvcDataMdlId);
            dataMdlNmEl.val(dataMdlObj.dataMdlNm);
            cntanrNmEl.val(dataMdlObj.cntanrNm);

            dataMdlObj.modelFieldVOList?.forEach((dataMdlFld) => {
                let trEl = document.createElement('tr');
                let dataMdlFldBodyInnerHtml = `
                    <td>
                        <div class="check-wrap">
                            <span>
                                <input type="checkbox" name="chkDataFld" id="chkDataFld_\${dataFldIdx}" class="put-check" onclick="fnChkValid(this, 'chk-all')"/>
                                <label for="chkDataFld_\${dataFldIdx}" class="check-label"></label>
                            </span>
                        </div>
                    </td>
                    <td>
                        <input type="hidden" name="dataMdlFldId" value="\${dataMdlFld.dataMdlFldId}"/>
                        <input type="text" name="dataFld" class="put-basic put-txt" placeholder="" value="\${dataMdlFld.dataFld}"/>
                    </td>
                    <td>
                        <input type="text" name="dataFldNm" class="put-basic put-txt" placeholder="" value="\${dataMdlFld.dataFldNm}"/>
                    </td>
                    <td>
                        <div class="flex">
                            <select class="put-basic put-select" name="dataFrmtSeCd">
                `;
                <c:forEach items="${dataFrmtCdList}" var="dataFrmtSeCd">
                dataMdlFldBodyInnerHtml += `
                                <option value="${dataFrmtSeCd.comCd}">${dataFrmtSeCd.comCdNm}</option>
                `;
                </c:forEach>
                dataMdlFldBodyInnerHtml +=`
                            </select>
                        </div>
                    </td>
                `;
                trEl.innerHTML = dataMdlFldBodyInnerHtml;
                $(trEl).find('select[name="dataFrmtSeCd"] option').each((_, item) => {
                    $(item).prop('selected', $(item).val() == dataMdlFld.dataFrmtSeCd);
                })
                dataMdlFldBodyEl.appendChild(trEl);
                dataFldIdx++;
            });
        } else {
            targetDataMdlIdx = -1;
        }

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

    // 데이터 필드 row 추가
    function fnAddDataFld() {
        const popDataMdlFldBodyEl = document.querySelector('#popDataMdlFldBody');

        let trEl = document.createElement('tr');
        let trInnerHtml = `
        <td>
            <div class="check-wrap">
                <span>
                    <input type="checkbox" name="chkDataFld" id="chkDataFld_\${dataFldIdx}" class="put-check" onclick="fnChkValid(this, 'chk-all')"/>
                    <label for="chkDataFld_\${dataFldIdx}" class="check-label"></label>
                </span>
            </div>
        </td>
        <td>
            <input type="hidden" name="dataMdlFldId"/>
            <input type="text" name="dataFld" class="put-basic put-txt" placeholder=""/>
        </td>
        <td>
            <input type="text" name="dataFldNm" class="put-basic put-txt" placeholder=""/>
        </td>
        <td>
            <div class="flex">
                <select class="put-basic put-select" name="dataFrmtSeCd">
        `;
        <c:forEach items="${dataFrmtCdList}" var="dataFrmtSeCd">
        trInnerHtml += `
            <option value="${dataFrmtSeCd.comCd}">${dataFrmtSeCd.comCdNm}</option>
        `;
        </c:forEach>
        trInnerHtml +=`
                </select>
            </div>
        </td>
        `;
        trEl.innerHTML = trInnerHtml;
        popDataMdlFldBodyEl.appendChild(trEl);
        document.querySelector('#chk-all').checked = false;
        dataFldIdx++;
    }

    // 데이터 모델 필드 row 리스트 삭제
    function fnDeleteDataFldList() {
        const dataFldChks = document.querySelectorAll('#popDataMdlFldBody input[type="checkbox"]:checked');
        dataFldChks.forEach((delItem) => {
            delItem.closest('tr').remove();
        });
    }

    // 데이터 모델 row 리스트 삭제
    function fnDeleteDataModelList() {
        const dataModelChks = document.querySelectorAll('#dataModelTable input[type="checkbox"]:checked');

        if (dataModelChks.length === 0) {
            alert("삭제할 데이터 모델을 선택해 주세요.");
            return;
        }

        dataModelChks.forEach((delItem) => {
            let delIndex = delItem.id.replace('select_', '');
            let delDataMdlObj = dataMdlArr[delIndex];

            if (delDataMdlObj.srvcDataMdlId) {
                delDataMdlIdArr.push(delDataMdlObj.srvcDataMdlId);
            }
            if (delDataMdlObj.modelFieldVOList && delDataMdlObj.modelFieldVOList.length > 0) {
                delDataMdlObj.modelFieldVOList.forEach((delFldItem) => {
                    delDataFldIdArr.push(delFldItem.dataMdlFldId);
                });
            }
            delItem.closest('tr').remove();
        });
    }

    // 데이터 모델 저장 / 수정
    function fnSetDataMdl() {
        // 추가
        if (!isValidDataModel()) {
            return false;
        }

        const dataMdlPopEl = $(".layerpop1");
        const srvcDataMdlIdEl = dataMdlPopEl.find('input[name="srvcDataMdlId"]');
        let dataFldArr = [];
        const dataMdlFldTrEl = dataMdlPopEl.find('#popDataMdlFldBody tr');

        dataMdlFldTrEl.each((_, mdlFldItem) => {
            let dataMdlFld = {
                'dataFld': $(mdlFldItem).find('input[name="dataFld"]').val(),
                'dataFldNm': $(mdlFldItem).find('input[name="dataFldNm"]').val(),
                'dataFrmtSeCd': $(mdlFldItem).find('select[name="dataFrmtSeCd"] option:selected').val(),
            };

            if ($(mdlFldItem).find('input[name="dataMdlFldId"]').val()) {
                dataMdlFld.dataMdlFldId = $(mdlFldItem).find('input[name="dataMdlFldId"]').val();
            }

            if (srvcDataMdlIdEl.val()) {
                dataMdlFld.srvcDataMdlId = srvcDataMdlIdEl.val();
            }

            dataFldArr.push(dataMdlFld);
        });

        let dataMdl = {
            'dataMdlNm': $(dataMdlPopEl).find('#dataMdlNm').val(),
            'cntanrNm': $(dataMdlPopEl).find('#cntanrNm').val(),
            'bscMdlYn': 'N',
            'useYn': 'Y',
            'modelFieldVOList': dataFldArr,
        };

        if (srvcDataMdlIdEl.val()) {
            dataMdl.srvcDataMdlId = srvcDataMdlIdEl.val();
        }

        let dataMdlBodyEl = document.querySelector("#dataModelTable");

        if (targetDataMdlIdx === -1) {
            dataMdlArr.push(dataMdl);

            let trEl = document.createElement('tr');
            let trInnerHtml = `
            <td>
                <div class="check-wrap">
                    <span>
                        <input type="checkbox" id="select_\${dataModelIndex}" class="put-check" onclick="fnChkValid(this, 'selectAll')"/>
                        <label for="select_\${dataModelIndex}" class="check-label"></label>
                    </span>
                </div>
            </td>
            <td>\${dataMdl.dataMdlNm}</td>
            <td>\${dataMdl.cntanrNm}</td>
            <td>`;
            if (dataMdl.modelFieldVOList.length > 0) {
                for (let i = 0; i < dataMdl.modelFieldVOList.length; i++) {
                    trInnerHtml += `<span>\${dataMdl.modelFieldVOList[i].dataFld} : \${dataMdl.modelFieldVOList[i].dataFrmtSeCd}</span>`;
                    if (i !== dataMdl.modelFieldVOList.length - 1) {
                        trInnerHtml += `<br/>`;
                    }
                }
            } else {
                trInnerHtml += '-'
            }
            trInnerHtml += `
            </td>
            `;

            trEl.innerHTML = trInnerHtml;
            dataMdlBodyEl.appendChild(trEl);
            document.querySelector('#selectAll').checked = false;
            dataModelIndex++;
        } else {
            // 수정
            // 일치하지 않는 데이터 필드 확인
            const delDataMdlFldIdArr = dataMdlArr[targetDataMdlIdx].modelFieldVOList.filter(prevDataMdlFld => !dataFldArr.some(newDataMdlFld => (newDataMdlFld.dataMdlFldId && newDataMdlFld.dataMdlFldId == prevDataMdlFld.dataMdlFldId)));
            delDataMdlFldIdArr.forEach((delDataFldItem) => {
                delDataFldIdArr.push(delDataFldItem.dataMdlFldId);
            });

            dataMdlArr[targetDataMdlIdx] = dataMdl;

            let trEl = document.querySelector('#select_' + targetDataMdlIdx).closest('tr');
            $($(trEl).find('td')[1]).text(dataMdl.dataMdlNm);
            $($(trEl).find('td')[2]).text(dataMdl.cntanrNm);
            if (dataMdl.modelFieldVOList.length === 0) {
                $($(trEl).find('td')[3]).text('-');
            } else {
                let trElInnerHtml = '';
                for (let i = 0; i < dataMdl.modelFieldVOList.length; i++) {
                    trElInnerHtml += `<span>\${dataMdl.modelFieldVOList[i].dataFld} : \${dataMdl.modelFieldVOList[i].dataFrmtSeCd}</span>`;
                    if (i !== dataMdl.modelFieldVOList.length - 1) {
                        trElInnerHtml += '<br/>';
                    }
                }
                $($(trEl).find('td')[3]).html(trElInnerHtml);
            }
        }

        // 모달 해제
        dataMdlPopEl.fadeOut().addClass('off');
        $('.btn-section').removeClass('on').addClass('off');

        $('body').removeClass('scrollLock');

        document.querySelector('#selectAll').checked = false;
        document.querySelectorAll('#dataMdlBody input[type="checkbox"]').forEach((chkItem) => {
            chkItem.checked = false;
        });
    }

    function isValidDataModel() {
        let isValid = true;

        $(".layerpop1 input[type='text'], .layerpop1 input[type='number']").each(function () {
            if ($(this).val().trim() === '' || $(this).val() === null) {
                alert("누락된 필드가 존재합니다.");
                $(this).focus();

                isValid = false;

                return false;
            }
        })

        return isValid;
    }

    function copyDvcId() {
        navigator.clipboard.writeText(dvcId.val()).then(() => {
            const toast = document.getElementById("toastMessage");
            toast.classList.add("show");

            setTimeout(() => {
                toast.classList.remove("show");
            }, 1000);
        })
    }
</script>
