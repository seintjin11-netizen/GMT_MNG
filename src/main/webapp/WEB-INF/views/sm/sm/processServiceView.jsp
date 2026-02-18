<%--
    파일명    : processServiceView.jsp
    프로그램명 : 서비스 관리 등록/수정
    설 명     : 서비스를 등록/수정하는 화면
    작성자    : 송백호
    작성일    : 2025.02.19
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<div class="cont-wrap p0">
    <form id="frm" name="frm" method="post">
<c:choose>
    <c:when test='${!empty result.ri and !empty result.srvcId}'>
        <%-- 수정하는 경우 (to update eb_mng) --%>
        <input type="hidden" name="saveSe" value="u"/>
    </c:when>
    <c:when test='${!empty result.ri and empty result.srvcId}'>
        <%-- platform에서 직접 서비스를 생성한 경우 (to create eb_mng) --%>
        <input type="hidden" name="saveSe" value="c"/>
    </c:when>
    <c:otherwise>
        <%-- manager에서 새로 생성하는 경우 (to create eb_plf & eb_mng) --%>
        <input type="hidden" name="saveSe" value="cc"/>
    </c:otherwise>
</c:choose>
        <input type="hidden" name="ri" id="ri" value="<c:out value="${result.ri}"/>"/>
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
                            <th><label for="" class="required">서비스 ID</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <input type="text" name="srvcId" id="srvcId" class="put-basic put-txt size-230" placeholder="등록 시 자동으로 생성됩니다." value="<c:out value="${result.srvcId}"/>" readonly/>
                                    <%--<button type="button" class="btn btn-put" onclick="fnCheckDuplicate('srvcId')">중복확인</button>--%>
                                    <%--<button type="button" class="btn btn-put">등록 정보 복사</button>--%>
                                    <%--<ul class="unorder-list">
                                        <li class="color-orange">서비스 세팅 후 수정 불가 및 한글 입력 불가</li>
                                        <li>영문(대소문자 구분), 숫자, 언더바 사용 가능</li>
                                    </ul>--%>
                                </div>
                            </td>
                            <th><label for="" class="required">서비스 이름</label></th>
                            <td>
                                <div class="flex jc-start gap5">
                                    <input type="text" name="srvcNm" id="srvcNm" class="put-basic put-txt w60" placeholder="" value="<c:out value="${result.srvcNm}"/>"  onchange="fnChangeDuplicate(this)"/>
                                    <input type="hidden" name="chkDuplicate_srvcNm" value="<c:out value='${(!empty result.srvcNm) ? "Y" : "N"}'/>"/>
                                    <button type="button" class="btn btn-put" onclick="fnCheckDuplicate('srvcNm')">중복확인</button>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <%-- TODO: 공통코드로 대체해야함 --%>
                            <th><label for="" class="required">데이터 수집 주기</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="dataClctCyclSeCd" id="dataClctCyclSeCd-all" class="put-radio" value="Y"<c:out value='${result.dataClctCyclSeCd ne "N" ? " checked" : ""}'/>/>
                                <label for="dataClctCyclSeCd-all" class="radio-label">전체설정</label>
                              </span>
                                    <span>
                                <input type="radio" name="dataClctCyclSeCd" id="dataClctCyclSeCd-1" class="put-radio" value="N"<c:out value='${result.dataClctCyclSeCd eq "N" ? " checked" : ""}'/>/>
                                <label for="dataClctCyclSeCd-1" class="radio-label">개별기기설정</label>
                              </span>

                                    <div class="flex gap7 align-items-center jc-start">
                                        <input type="number" class="put-basic put-number size-50" name="dataClctCycl" id="dataClctCycl" value="<c:out value="${result.dataClctCycl}"/>"/>
                                        <span class="put-between">분</span>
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
                <h3 class="title-lv3">보안</h3>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="10%"/>
                            <col width=""/>
                            <col width="12%"/>
                            <col width=""/>
                            <col width="10%"/>
                            <col width=""/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th><label for="" class="required">기기 등록 정책</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                                    <span>
                                        <input type="radio" name="dvcRegPlcySe" id="dvcRegPlcySe-private" class="put-radio" value="Private"<c:out value='${result.dvcRegPlcySe ne "Public" ? " checked" : ""}'/>/>
                                        <label for="dvcRegPlcySe-private" class="radio-label">Private</label>
                                    </span>
                                    <span>
                                        <input type="radio" name="dvcRegPlcySe" id="dvcRegPlcySe-public" class="put-radio" value="Public"<c:out value='${result.dvcRegPlcySe eq "Public" ? " checked" : ""}'/>/>
                                        <label for="dvcRegPlcySe-public" class="radio-label">Public</label>
                                    </span>
                                </div>
                            </td>

                            <th><label for="" class="required">Service Access Key</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                                    <span>
                                        <input type="radio" name="srvcAcsKeyUseYn" id="srvcAcsKeyUseYn-Y" class="put-radio" value="Y"<c:out value='${result.srvcAcsKeyUseYn ne "N" ? " checked" : ""}'/>/>
                                        <label for="srvcAcsKeyUseYn-Y" class="radio-label">사용</label>
                                    </span>
                                    <span>
                                        <input type="radio" name="srvcAcsKeyUseYn" id="srvcAcsKeyUseYn-N" class="put-radio" value="N"<c:out value='${result.srvcAcsKeyUseYn eq "N" ? " checked" : ""}'/>/>
                                        <label for="srvcAcsKeyUseYn-N" class="radio-label">미사용</label>
                                    </span>
                                </div>
                            </td>

                            <th><label for="" class="required">MQTT 인증 ID</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                                    <span>
                                        <input type="radio" name="mqttUseYn" id="mqttUseYn-Y" class="put-radio" value="Y"<c:out value='${result.mqttUseYn ne "N" ? " checked" : ""}'/>/>
                                        <label for="mqttUseYn-Y" class="radio-label">사용</label>
                                    </span>
                                    <span>
                                        <input type="radio" name="mqttUseYn" id="mqttUseYn-N" class="put-radio" value="N"<c:out value='${result.mqttUseYn eq "N" ? " checked" : ""}'/>/>
                                        <label for="mqttUseYn-N" class="radio-label">미사용</label>
                                    </span>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">데이터 통지</h3>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="10%"/>
                            <col width=""/>
                            <col width="12%"/>
                            <col width=""/>
                            <col width="10%"/>
                            <col width=""/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th><label for="" class="required">주기 보고</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="cyclRptYn" id="cyclRptYn-Y" class="put-radio" value="Y"<c:out value='${result.cyclRptYn ne "N" ? " checked" : ""}'/>/>
                                <label for="cyclRptYn-Y" class="radio-label">사용</label>
                              </span>
                                    <span>
                                <input type="radio" name="cyclRptYn" id="cyclRptYn-N" class="put-radio" value="N"<c:out value='${result.cyclRptYn eq "N" ? " checked" : ""}'/>/>
                                <label for="cyclRptYn-N" class="radio-label">미사용</label>
                              </span>
                                </div>
                            </td>

                            <th><label for="" class="required">단말 등록</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="trmnlRegYn" id="trmnlRegYn-Y" class="put-radio" value="Y"<c:out value='${result.trmnlRegYn ne "N" ? " checked" : ""}'/>/>
                                <label for="trmnlRegYn-Y" class="radio-label">사용</label>
                              </span>
                                    <span>
                                <input type="radio" name="trmnlRegYn" id="trmnlRegYn-N" class="put-radio" value="N"<c:out value='${result.trmnlRegYn eq "N" ? " checked" : ""}'/>/>
                                <label for="trmnlRegYn-N" class="radio-label">미사용</label>
                              </span>
                                </div>
                            </td>

                            <th><label for="" class="required">제어결과</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="cntrlRsltYn" id="cntrlRsltYn-Y" class="put-radio" value="Y"<c:out value='${result.cntrlRsltYn ne "N" ? " checked" : ""}'/>/>
                                <label for="cntrlRsltYn-Y" class="radio-label">사용</label>
                              </span>
                                    <span>
                                <input type="radio" name="cntrlRsltYn" id="cntrlRsltYn-N" class="put-radio" value="N"<c:out value='${result.cntrlRsltYn eq "N" ? " checked" : ""}'/>/>
                                <label for="cntrlRsltYn-N" class="radio-label">미사용</label>
                              </span>
                                </div>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /cont -->

            <div class="cont">
                <%--<h3 class="title-lv3">데이터 모델 등록</h3>--%>
                    <h3 class="title-lv3">데이터 모델</h3>

                <div class="btn-wrap gap10">
                    <button type="button" class="btn btn-line-icon delete" onclick="fnDeleteDataModelList()">삭제</button>
                    <%--<button type="button" class="btn btn-line with-icon download">다운로드</button>--%>
                </div>

                <table class="grid-list-b td-center mt10">
                    <colgroup>
                        <col/>
                        <col/>
                        <col/>
                        <col/>
                    </colgroup>
                    <thead>
                    <tr>
                        <th>
                            <div class="check-wrap">
                                <span>
                                    <input type="checkbox" id="selectAll" class="put-check" onclick="fnAllChk(this, 'dataMdlBody')"/>
                                    <label for="selectAll" class="check-label"></label>
                                </span>
                            </div>
                        </th>
                        <th>Data Model 이름</th>
                        <th>Container 이름</th>
                        <th>Data Field 이름</th>
                    </tr>
                    </thead>
                    <c:set var="dataMdlIdx" value="0"/>
                    <tbody id="dataMdlBody">
                <c:if test='${!empty(result.dataModelManageVOList)}'>
                    <c:forEach var="item" items="${result.dataModelManageVOList}" varStatus="status">
                        <tr>
                            <td>
                                <div class="check-wrap">
                                    <span>
                                        <input type="checkbox" id="select_<c:out value="${status.index}"/>" class="put-check" onclick="fnChkValid(this, 'selectAll')"/>
                                        <label for="select_<c:out value="${status.index}"/>" class="check-label"></label>
                                    </span>
                                </div>
                            </td>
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
                        <c:set var="dataMdlIdx" value="${status.count}"/>
                    </c:forEach>
                </c:if>
                    </tbody>
                </table>

                <div class="btn-wrap right gap10 mt10">
                    <button type="button" class="btn btn-section edit off" onclick="fnDataMdlPop(this);">수정</button>
                    <!-- 레이어팝업 오픈 버튼 -->
                    <button type="button" class="btn btn-section off" onclick="fnDataMdlPop(this);">등록</button>
                </div>
            </div>
            <!-- /cont -->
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
    <button type="button" class="btn btn-page gray" onclick="fnMove('list');">목록</button>
    <button type="button" class="btn btn-page navy" onclick="fnProcess();">저장</button>
</div>

<!-- 모달(레이어) 팝업 : 기본크기 -->
<article class="modal-wrap layerpop1 off">
    <div class="layerpop-container">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼"/>
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body">
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 id="modalTitleEl" class="title-lv3">데이터 모델 등록</h3>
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
            <button type="button" id="setDataMdlBtn" class="btn btn-page navy" onclick="fnSetDataMdl()">등록</button>
        </footer>
    </div>
</article>

<script>
    //기본 모달팝업
    // let pop1 = modalpopUp($('.layerpop1'), $('.btn-popopen1'));

    // 서비스 데이터 모델 리스트
    let dataMdlArr = [];
    // 삭제할 데이터 모델 ID 배열
    let delDataMdlIdArr = [];
    // 삭제할 데이터 모델 필드 ID 배열
    let delDataFldIdArr = [];
    // 데이터 모델 순번
    let dataMdlIdx = '<c:out value="${dataMdlIdx}"/>';
    // 데이터 모델 필드 순번
    let dataFldIdx = 0;
    // 수정, 등록할 데이터 모델 순번
    let targetDataMdlIdx = -1;

    $(document).ready(function(){
        // 데이터 모델 배열 세팅
        cm.ajax({
            url: '<c:url value='/sm/sm/selectServiceAjax.do'/>',
            contentType: 'application/json',
            data: JSON.stringify({
                ri: document.querySelector('#ri').value
            }),
        }, function(result) {
            if (result.result) {
                dataMdlArr = result.result.dataModelManageVOList || [];
            }
        });

        cm.fnLoading(false);
    });

    // 페이지 이동
    function fnMove(page) {
        if (page == 'list') {
            document.moveFrm.action = "<c:url value='/sm/sm/selectServiceListView.do'/>";
        } else if (page == 'detail') {
            document.moveFrm.action = "<c:url value='/sm/sm/selectServiceView.do'/>";
        }
        document.moveFrm.submit();
    }

    // 서비스 ID, 서비스 이름 중복 체크
    function fnCheckDuplicate(check) {
        let targetValue = document.querySelector('#' + check).value;
        let duplicateEl = document.querySelector('input[name="chkDuplicate_' + check + '"]');
        let riValue = document.querySelector('#ri').value;
        let argument = '';

        if (check === 'srvcNm') {
            if (targetValue.trim() === '') {
                alert("서비스 이름은 필수로 입력되어야 합니다.");
                return;
            }

            argument = '서비스 이름';
        }

        let data = {
            'ri': riValue,
            'target': check,
            'targetValue': targetValue,
        }
        cm.ajax({
            url : "<c:url value='/sm/sm/checkDuplicateServiceAjax.do'/>",
            data : JSON.stringify(data),
            contentType: "application/json",
        }, function (result) {
            let msg = ''
            if (result.status === 'SUCCESS') {
                msg = '<spring:message code="cm.cm.check.duplicate.ok" arguments="###"/>';
            } else if (result.status === 'DUPLICATE') {
                msg = '<spring:message code="cm.cm.check.duplicate.no" arguments="###"/>';
            } else {
                msg = '<spring:message code="fail.common.msg" arguments="###"/>';
            }
            msg = msg.replace('###', argument);
            alert(msg);
            duplicateEl.value = (result.status === 'SUCCESS' ? 'Y' : 'N');
        });
    }

    // 중복체크 input value 변경 시 Y -> N 으로 변경하는 함수
    function fnChangeDuplicate(el) {
        let targetId = el.id;
        let duplicateEl = document.querySelector('input[name="chkDuplicate_' + targetId + '"]');
        duplicateEl.value = 'N';
    }

    // 서비스 등록/수정 전 유효성 검사
    function fnValid() {
        let frm = document.frm;
        let srvcNmEl = document.querySelector('#srvcNm');

        // 서비스 이름 중복체크
        let duplicateNmValue = document.querySelector('input[name="chkDuplicate_srvcNm"]').value;
        if (duplicateNmValue != 'Y') {
            alert('서비스 이름은 중복체크가 필수입니다.');
            srvcNmEl.focus();
            return false;
        }

        // input text, input number 빈 값 검증
        let textInputs = frm.querySelectorAll('input[type="text"], input[type="number"]');
        let textInputValid = true;
        textInputs.forEach((input) => {
            if (!input.value && (input.id != 'srvcId')) {
                alert('해당 값은 필수 항목입니다.');
                input.focus();
                textInputValid = false;
                return false;
            }
        });
        if (!textInputValid) {
            return false;
        }

        return true;
    }

    // 서비스 등록/수정
    function fnProcess() {
        if (!fnValid()) {
            return false;
        }

        let formData = new FormData(document.frm);

        let serviceManageVO = {};

        let srvcNm = formData.get("srvcNm");
        if (!srvcNm || srvcNm.trim() === '') {
            alert("서비스 이름은 필수로 입력되어야 합니다.");
            return;
        }

        formData.forEach((value, key) => {
            serviceManageVO[key] = value;
        });

        if (serviceManageVO['srvcId']) {
            dataMdlArr.forEach((dataMdl) => {
                dataMdl.srvcId = serviceManageVO['srvcId'];
            });
        }

        serviceManageVO.dataModelManageVOList = dataMdlArr;
        serviceManageVO.delDataMdlIdList = delDataMdlIdArr;
        serviceManageVO.delDataFldIdList = delDataFldIdArr;

        if (confirm("<spring:message code="process.confirm"/>")) {
            cm.ajax({
                url : "<c:url value='/sm/sm/processServiceAjax.do'/>",
                type: "POST",
                // data : sendData,
                data: JSON.stringify(serviceManageVO),
                contentType: 'application/json',
                dataType: 'json',
            }, fnProcessSuccess);
        }
    }

    // 서비스 등록/수정 성공 시 리턴 함수
    function fnProcessSuccess(result) {
        if (result.status === 'SUCCESS') {
            alert('<spring:message code="process.confirm.success"/>');
            document.moveFrm.ri.value = result.result.ri;
            fnMove('detail');
        } else {
            alert(result.message);
        }
    }

    // 테이블 헤더 체크박스 체크
    function fnAllChk(el, target) {
        let chkInputs = document.querySelectorAll('#' + target + ' input[type="checkbox"]');
        chkInputs.forEach((input) => {
            input.checked = el.checked;
        });
    }

    // 데이터 모델 수정/등록 버튼 클릭 시 팝업 출력
    function fnDataMdlPop(btnEl) {
        const anypop = $('.layerpop1');
        const popBtn = $(btnEl);
        const editBool = popBtn.hasClass('edit');
        let checkEls = document.querySelectorAll('#dataMdlBody input[type="checkbox"]:checked');

        if (editBool) {
            if (checkEls && checkEls.length == 0) {
                alert('수정할 데이터 모델을 선택해주세요.');
                return false;
            } else if (checkEls && checkEls.length > 1) {
                alert('수정할 데이터 모델을 1가지만 선택해주세요.');
                return false;
            }
        }

        const popcloseBtns = anypop.find('.btn-close');

        //btn position
        let btnPositon = popBtn;

        // 모달을 열 때 모든 인풋 값을 초기화
        $('.modal-body input[type="text"], .modal-body input[type="number"]').val('');
        $('.modal-body input[name="srvcDataMdlId"]').val('');

        if (!popBtn.hasClass('on')) {
            popBtn.addClass('on').removeClass('off');
            anypop.attr('tabindex', 0).fadeIn().focus();
        }
        // web page scroll lock on
        $('body').addClass('scrollLock');
        anypop.find('#popDataMdlFldBody').html('');

        // 데이터 모델 수정 팝업 시
        if (editBool) {
            document.querySelector('#modalTitleEl').innerText = '데이터 모델 수정';
            document.querySelector('#setDataMdlBtn').innerText = '수정';
            let dataMdlSn = checkEls[0].id.replace('select_', '');
            targetDataMdlIdx = dataMdlSn;
            let dataMdlObj = dataMdlArr[dataMdlSn];

            let srvcDataMdlIdEl = anypop.find('input[name="srvcDataMdlId"]');
            let dataMdlNmEl = anypop.find('#dataMdlNm');
            let cntanrNmEl = anypop.find('#cntanrNm');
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
            <c:forEach items="${cmmnCodeList}" var="dataFrmtSeCd">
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
            document.querySelector('#modalTitleEl').innerText = '데이터 모델 등록';
            document.querySelector('#setDataMdlBtn').innerText = '등록';
            targetDataMdlIdx = -1;
        }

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
    <c:forEach items="${cmmnCodeList}" var="dataFrmtSeCd">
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
        const dataModelChks = document.querySelectorAll('#dataMdlBody input[type="checkbox"]:checked');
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

    // 팝업 내 데이터 모델 저장 버튼 클릭 시
    function fnSetDataMdl() {
        // 추가인 경우
        if (!dataMdlValid()) {
            return false;
        }
        const dataMdlPopEl = $('.layerpop1');
        const srvcDataMdlIdEl = dataMdlPopEl.find('input[name="srvcDataMdlId"]');
        let dataFldArr = [];
        const dataMdlFldTrEl = dataMdlPopEl.find('#popDataMdlFldBody tr');

        dataMdlFldTrEl.each((_, mdlFldItem) => {
            let dataMdlFld = {
                'dataFld': $(mdlFldItem).find('input[name="dataFld"]').val(),
                'dataFldNm': $(mdlFldItem).find('input[name="dataFldNm"]').val(),
                'dataFrmtSeCd': $(mdlFldItem).find('select[name="dataFrmtSeCd"] option:selected').val(),
                // 'dataMdlFldId': ,
                // 'srvcDataMdlId': ,
            }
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
            'bscMdlYn': 'Y',
            'modelFieldVOList': dataFldArr,
        };
        if (srvcDataMdlIdEl.val()) {
            dataMdl.srvcDataMdlId = srvcDataMdlIdEl.val();
        }

        let dataMdlBodyEl = document.querySelector('#dataMdlBody');

        if (targetDataMdlIdx == -1) {
            dataMdlArr.push(dataMdl);

            let trEl = document.createElement('tr');
            let trInnerHtml = `
            <td>
                <div class="check-wrap">
                    <span>
                        <input type="checkbox" id="select_\${dataMdlIdx}" class="put-check" onclick="fnChkValid(this, 'selectAll')"/>
                        <label for="select_\${dataMdlIdx}" class="check-label"></label>
                    </span>
                </div>
            </td>
            <td>\${dataMdl.dataMdlNm}</td>
            <td>\${dataMdl.cntanrNm}</td>
            <td>`;
            if (dataMdl.modelFieldVOList.length > 0) {
                for (let i = 0; i < dataMdl.modelFieldVOList.length; i++) {
                    trInnerHtml += `<span>\${dataMdl.modelFieldVOList[i].dataFld}(\${dataMdl.modelFieldVOList[i].dataFrmtSeCd})</span>`;
                    if (i != dataMdl.modelFieldVOList.length - 1) {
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
            dataMdlIdx++;
        } else { // 수정인 경우
            // 일치하지 않는 데이터 필드 확인
            const delDataMdlFldIdArr = dataMdlArr[targetDataMdlIdx].modelFieldVOList.filter(prevDataMdlFld => !dataFldArr.some(newDataMdlFld => (newDataMdlFld.dataMdlFldId && newDataMdlFld.dataMdlFldId == prevDataMdlFld.dataMdlFldId)));
            delDataMdlFldIdArr.forEach((delDataFldItem) => {
                delDataFldIdArr.push(delDataFldItem.dataMdlFldId);
            });

            dataMdlArr[targetDataMdlIdx] = dataMdl;

            let trEl = document.querySelector('#select_' + targetDataMdlIdx).closest('tr');
            $($(trEl).find('td')[1]).text(dataMdl.dataMdlNm);
            $($(trEl).find('td')[2]).text(dataMdl.cntanrNm);
            if (dataMdl.modelFieldVOList.length == 0) {
                $($(trEl).find('td')[3]).text('-');
            } else {
                let trElInnerHtml = '';
                for (let i = 0; i < dataMdl.modelFieldVOList.length; i++) {
                    trElInnerHtml += `<span>\${dataMdl.modelFieldVOList[i].dataFld}(\${dataMdl.modelFieldVOList[i].dataFrmtSeCd})</span>`;
                    if (i != dataMdl.modelFieldVOList.length - 1) {
                        trElInnerHtml += '<br/>';
                    }
                }
                $($(trEl).find('td')[3]).html(trElInnerHtml);
            }
        }

        // 모달 해제
        dataMdlPopEl.fadeOut().addClass('off');
        $(document.frm).find('.btn-section').each((_, btnItem) => {
            $(btnItem).removeClass('on').addClass('off');
        });

        $('body').removeClass('scrollLock');

        document.querySelector('#selectAll').checked = false;
        document.querySelectorAll('#dataMdlBody input[type="checkbox"]').forEach((chkItem) => {
            chkItem.checked = false;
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

    // 데이터 모델 저장 전 유효성 검사
    function dataMdlValid() {
        let result = true;
        document.querySelectorAll('.layerpop1 input[type="text"], .layerpop1 input[type="number"]').forEach((validItem) => {
            if (validItem.value == null || validItem.value == '') {
                result = false;
                alert('해당 값은 필수 항목입니다.');
                validItem.focus();
                return false;
            }
        });

        return result;
    }

</script>
