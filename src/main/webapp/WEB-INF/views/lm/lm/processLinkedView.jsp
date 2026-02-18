<%--
    파일명    : processLinkedView.jsp
    프로그램명 : 연계 시스템 관리 등록/수정
    설 명     : 연계 시스템을 등록/수정하는 화면
    작성자    : 김영남
    작성일    : 2025.04.29
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<script>

    // 파라미터 등록중인지 수정중인지 확인용
    let isReg = true;

    // 페이지 이동
    function fnMove(page) {
        if (page == 'list') {
            document.listFrm.action = "<c:url value='/lm/lm/selectLinkedSystemView.do'/>";
        } else if (page == 'detail') {
            document.listFrm.action = "<c:url value='/lm/lm/selectLinkedDetailView.do'/>";
        }
        document.listFrm.submit();
    }

    // 연계시스템 등록/수정 전 유효성 검사
    function fnValid() {
        let frm = document.frm;

        // input text, input number 빈 값 검증
        let textInputs = frm.querySelectorAll('input[type="text"], input[type="number"], select');
        let textInputValid = true;
        textInputs.forEach((input) => {
            if (!input.value && (input.id != 'linkApiId') && textInputValid) {
                alert($(input).closest('td').prev().find('label').text() + '은(는) 필수 항목입니다.');
                input.focus();
                textInputValid = false;
                return;
            }
        });
        if (!textInputValid) {
            return false;
        }

        return true;
    }

    // 연계시스템 등록/수정
    function fnProcess() {
        if (!fnValid()) {
            return false;
        }

        if (confirm("<spring:message code="process.confirm"/>")) {
            let formData = new FormData(document.frm);
            let linkedApiInfoVO = {};

            // API정보
            formData.forEach((value, key) => {
                linkedApiInfoVO[key] = value;
            });

            // 파라미터
            let linkApiHdrList = [];
            $('#hdrTbody').find('tr').each((_, trItem) => {
                let hdrVO = {
                    'hdrKey' : $(trItem).find('td').eq(1).text(),
                    'hdrExpln' : $(trItem).find('td').eq(2).text(),
                    'bscVl' : $(trItem).find('td').eq(4).text(),
                    'esntlInptYn' : $(trItem).find('td').eq(5).text()
                };
                linkApiHdrList.push(hdrVO);
            });
            linkedApiInfoVO['linkApiHdrList'] = linkApiHdrList;

            // 테스트 입력 여부
            linkedApiInfoVO['linkApiBodyYn'] = $('#linkApiBodyYn').is(':checked') ? 'Y' : 'N';

            // 테스트 입력 예시
            linkedApiInfoVO['linkApiBodyVl'] = $('#linkApiBodyVl').val();

            console.log(linkedApiInfoVO);

            cm.ajax({
                url : "<c:url value='/lm/lm/processLinkedSystemAjax.do'/>",
                type: "POST",
                data: JSON.stringify(linkedApiInfoVO),
                contentType: 'application/json',
                dataType: 'json',
            }, fnProcessSuccess);
        }
    }

    // 연계시스템 등록/수정 성공 시 리턴 함수
    function fnProcessSuccess(result) {
        if (result.status === 'SUCCESS') {
            alert('<spring:message code="process.confirm.success"/>');
            document.listFrm.linkApiId.value = result.result.linkApiId;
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

    // 파라미터 수정/등록 버튼 클릭 시 팝업 출력
    function fnHdrPop(btnEl) {
        const anypop = $('.layerpop1');
        const popBtn = $(btnEl);
        const editBool = popBtn.hasClass('edit');
        let checkEls = document.querySelectorAll('#hdrTbody input[type="checkbox"]:checked');

        if (editBool) {
            if (checkEls && checkEls.length == 0) {
                alert('수정할 파라미터를 선택해주세요.');
                return false;
            } else if (checkEls && checkEls.length > 1) {
                alert('수정할 파라미터를 1가지만 선택해주세요.');
                return false;
            }
        }

        const popcloseBtns = anypop.find('.btn-close');

        //btn position
        let btnPositon = popBtn;

        // 모달을 열 때 모든 인풋 값을 초기화
        $('.modal-body input[type="text"]').val('');
        $('.modal-body input[name="hdrRequireYn"]').prop('checked', true);

        if (!popBtn.hasClass('on')) {
            popBtn.addClass('on').removeClass('off');
            anypop.attr('tabindex', 0).fadeIn().focus();
        }

        // web page scroll lock on
        $('body').addClass('scrollLock');

        // 파라미터 수정 팝업 시
        if (editBool) {
            // 수정중
            isReg = false;

            document.querySelector('#modalTitleEl').innerText = '파라미터 수정';
            document.querySelector('#setHdrBtn').innerText = '수정';

            // 값 옮기기
            let chkTdArr = $(checkEls).closest('tr').find('td');
            $('#hdrKey').val($(chkTdArr).eq(1).text());
            $('#hdrExpln').val($(chkTdArr).eq(2).text());
            $('#bscVl').val($(chkTdArr).eq(4).text());
            let isRequired = $(chkTdArr).eq(5).text() === 'Y';
            $('#hdrRequireYn').prop('checked', isRequired);

        } else {
            // 등록중
            isReg = true;

            document.querySelector('#modalTitleEl').innerText = '파라미터 등록';
            document.querySelector('#setHdrBtn').innerText = '등록';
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

    // 파라미터 row 리스트 삭제
    function fnDeleteHdrList() {
        const target = $('#hdrTbody input[type="checkbox"]:checked');

        // 선택 안했을시
        if(target.length == 0){
            alert('하나 이상의 파라미터를 선택해주세요.');
            return false;
        }

        // 파라미터 삭제할껀지 물어보기
        if(confirm("선택된 파라미터를 삭제하시겠습니까?")){
            $(target).each((_, item) => {
                item.closest('tr').remove();
            });
            alert('삭제되었습니다.');
        }
    }

    // 팝업 내 파라미터 저장/수정 버튼 클릭 시
    function fnSetHdr() {

        // 유효성 검증
        if (!hdrValid()) {
            return false;
        }

        // 모달 입력 데이터 객체화
        let hdrObj = {
            hdrKey : $('#hdrKey').val(),
            hdrExpln : $('#hdrExpln').val(),
            bscVl : $('#bscVl').val(),
            hdrRequireYn : $('#hdrRequireYn').is(':checked') ? 'Y' : 'N',
        };

        // 등록중이면
        if(isReg) {
            let hdrHtml = `
                <tr>
                    <td>
                        <div class="check-wrap">
                            <span>
                                <input type="checkbox" id="select_\${hdrObj.hdrKey}" class="put-check" onclick="fnChkValid(this, 'selectAll')"/>
                                <label for="select_\${hdrObj.hdrKey}" class="check-label"></label>
                            </span>
                        </div>
                    </td>
                    <td>\${hdrObj.hdrKey}</td>
                    <td>\${hdrObj.hdrExpln}</td>
                    <td>Header</td>
                    <td>\${hdrObj.bscVl}</td>
                    <td class="d-none">\${hdrObj.hdrRequireYn}</td>
                </tr>`;

            $('#hdrTbody').append(hdrHtml);

        // 수정중이면
        } else {
            let chkTdArr = $('#hdrTbody input[type="checkbox"]:checked').closest('tr').find('td');
            $(chkTdArr).eq(1).text(hdrObj.hdrKey);
            $(chkTdArr).eq(2).text(hdrObj.hdrExpln);
            $(chkTdArr).eq(4).text(hdrObj.bscVl);
            $(chkTdArr).eq(5).text(hdrObj.hdrRequireYn);
        }

        // 모달 닫기
        $('.layerpop1').fadeOut().addClass('off');
        $(document.frm).find('.btn-section').each((_, btnItem) => {
            $(btnItem).removeClass('on').addClass('off');
        });

        $('body').removeClass('scrollLock');

        document.querySelector('#selectAll').checked = false;
        document.querySelectorAll('#hdrTbody input[type="checkbox"]').forEach((chkItem) => {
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

    // 파라미터 등록 전 유효성 검사
    function hdrValid() {
        let result = true;
        document.querySelectorAll('.layerpop1 input[type="text"]').forEach((validItem) => {
            if (validItem.value == null || validItem.value == '') {

                // 필수값 체크
                if(!$(validItem).closest('tr').find('label').first().hasClass('required')) return;

                result = false;
                alert($(validItem).closest('tr').find('label')[0].innerText + '은(는) 필수 항목입니다.');
                validItem.focus();
                return false;
            }
            // 등록중이라면, 기존의 Key값과 겹치는게 있는지 확인
            if (validItem.id == 'hdrKey' && isReg) {
                let keyVal = validItem.value;
                $('#hdrTbody tr').each((_, trItem) => {
                    // 겹치면
                    if ($(trItem).find('td').eq(1).text() == keyVal) {
                        alert('Key값은 중복될 수 없습니다.');
                        result = false;
                        return false;
                    }
                });
            }
        });

        return result;
    }

    // 테스트 입력 여부 체크박스
    var tempBodyVal = "";
    function fnBodyYnChk(){

        // 체크라면
        if($('#linkApiBodyYn').is(':checked')){
            $('#linkApiBodyVl').val(tempBodyVal);
            $('#linkApiBodyVl').attr('readonly', false);
        // 체크 해제라면
        } else {
            tempBodyVal = $('#linkApiBodyVl').val();
            $('#linkApiBodyVl').val("");
            $('#linkApiBodyVl').attr('readonly', true);
        }
    }
</script>

<div class="cont-wrap p0">
    <form id="frm" name="frm" method="post">
        <c:choose>
            <%-- 수정 --%>
            <c:when test="${result.linkApiId != null && result.linkApiId != ''}">
                <input type="hidden" name="saveSe" value="u"/>
            </c:when>
            <%-- 저장 --%>
            <c:otherwise>
                <input type="hidden" name="saveSe" value="c"/>
            </c:otherwise>
        </c:choose>
        <input type="hidden" name="linkApiId" value="<c:out value="${result.linkApiId}"/>"/>
        <div class="detail-cont">
            <div class="cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3">API정보</h3>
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
                                <th>
                                    <label for="linkApiId" class="required">API ID</label>
                                </th>
                                <td>
                                    <div class="flex flex-wrap jc-start gap5">
                                        <input type="text" name="linkApiId" id="linkApiId" class="put-basic put-txt size-230" placeholder="등록 시 자동으로 생성됩니다." value="<c:out value="${result.linkApiId}"/>" readonly/>
                                    </div>
                                </td>
                                <th>
                                    <label for="linkApiNm" class="required">API명</label>
                                </th>
                                <td>
                                    <div class="flex jc-start gap5">
                                        <input type="text" name="linkApiNm" id="linkApiNm" class="put-basic put-txt size-230" value="<c:out value="${result.linkApiNm}"/>" />
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <th>
                                    <label for="linkApiTypeSeCd" class="required">유형</label>
                                </th>
                                <td>
                                    <div class="flex flex-wrap jc-start gap5">
                                        <select id="linkApiTypeSeCd" name="linkApiTypeSeCd" class="put-basic put-select size-230">
                                            <option value="" disabled selected>유형 선택</option>
                                            <c:forEach var="linkApiTypeSeCd" items="${typeCodeVOList}">
                                                <option value="<c:out value="${linkApiTypeSeCd.comCd}"/>" <c:if test="${linkApiTypeSeCd.comCd eq result.linkApiTypeSeCd}">selected</c:if>>
                                                    <c:out value="${linkApiTypeSeCd.comCdNm}"/>
                                                </option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                </td>
                                <th>
                                    <label for="linkApiMthdSeCd" class="required">메소드</label>
                                </th>
                                <td>
                                    <div class="flex flex-wrap jc-start gap5">
                                        <select id="linkApiMthdSeCd" name="linkApiMthdSeCd" class="put-basic put-select size-230">
                                            <option value="" disabled selected>메소드</option>
                                            <c:forEach var="linkApiMthdSeCd" items="${mthdCodeVOList}">
                                                <option value="<c:out value="${linkApiMthdSeCd.comCd}"/>" <c:if test="${linkApiMthdSeCd.comCd eq result.linkApiMthdSeCd}">selected</c:if>>
                                                    <c:out value="${linkApiMthdSeCd.comCdNm}"/>
                                                </option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <th>
                                    <label for="linkApiUrl" class="required">URL</label>
                                </th>
                                <td>
                                    <div class="flex flex-wrap jc-start gap5">
                                        <input type="text" name="linkApiUrl" id="linkApiUrl" class="put-basic put-txt size-320" value="<c:out value="${result.linkApiUrl}"/>" />
                                    </div>
                                </td>
                                <th>
                                    <label for="linkApiNm" class="required">설명</label>
                                </th>
                                <td>
                                    <div class="flex jc-start gap5">
                                        <input type="text" name="linkApiExpln" id="linkApiExpln" class="put-basic put-txt size-320" value="<c:out value="${result.linkApiExpln}"/>" />
                                    </div>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">파라미터</h3>

                <div class="btn-wrap gap10">
                    <button type="button" class="btn btn-line-icon delete" onclick="fnDeleteHdrList()">삭제</button>
                </div>

                <table class="grid-list-b type3 td-center mt10">
                    <colgroup>
                        <col width="3%"/>
                        <col width="15%"/>
                        <col width="15%"/>
                        <col width="15%"/>
                        <col width="52%"/>
                    </colgroup>
                    <thead>
                        <tr>
                            <th>
                                <div class="check-wrap">
                                    <span>
                                        <input type="checkbox" id="selectAll" class="put-check" onclick="fnAllChk(this, 'hdrTbody')"/>
                                        <label for="selectAll" class="check-label"></label>
                                    </span>
                                </div>
                            </th>
                            <th>Key</th>
                            <th>Destination</th>
                            <th>Type</th>
                            <th>Value</th>
                        </tr>
                    </thead>
                    <tbody id="hdrTbody">
                        <c:if test="${not empty result.linkApiHdrList}">
                            <c:forEach items="${result.linkApiHdrList}" var="item">
                                <tr>
                                    <td>
                                        <div class="check-wrap">
                                                <span>
                                                    <input type="checkbox" id="select_${item.hdrKey}" class="put-check" onclick="fnChkValid(this, 'selectAll')"/>
                                                    <label for="select_${item.hdrKey}" class="check-label"></label>
                                                </span>
                                        </div>
                                    <td>${item.hdrKey}</td>
                                    <td>${item.hdrExpln}</td>
                                    <td>Header</td>
                                    <td>${item.bscVl}</td>
                                    <td class="d-none">${item.esntlInptYn}</td>
                                </tr>
                            </c:forEach>
                        </c:if>
                    </tbody>
                </table>

                <div class="btn-wrap right gap10 mt10">
                    <button type="button" class="btn btn-section edit off" onclick="fnHdrPop(this);">수정</button>
                    <!-- 레이어팝업 오픈 버튼 -->
                    <button type="button" class="btn btn-section off" onclick="fnHdrPop(this);">등록</button>
                </div>
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">테스트 입력 예시</h3>

                <form class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="7%">
                            <col>
                        </colgroup>
                        <tbody>
                            <tr>
                                <th>
                                    <label for="linkApiBodyYn" class="">테스트 입력 여부</label>
                                </th>
                                <td>
                                    <input type="checkbox" id="linkApiBodyYn" class="put-check" onclick="fnBodyYnChk();"
                                        <c:if test="${result.linkApiBodyYn == 'Y'}">checked</c:if>
                                    />
                                </td>
                            </tr>
                            <tr>
                                <th>
                                    <label for="linkApiBodyVl" class="">테스트 입력</label>
                                </th>
                                <td>
                                    <textarea id="linkApiBodyVl" class="put-basic put-textarea" placeholder=""<c:if test="${result.linkApiBodyYn != 'Y'}">readonly</c:if>>${result.linkApiBodyVl}</textarea>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </form>
            </div>
            <!-- /cont -->
        </div>
    </form>
    <form id="listFrm" name="listFrm" method="post">
        <input type="hidden" name="linkApiId"       value="<c:out value="${result.linkApiId}"/>"/>
        <input type="hidden" name="pageIndex"       value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}"/>
        <input type="hidden" name="pageUnit"        value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}"/>
        <input type="hidden" name="searchCondition" value="<c:out value="${searchVO.searchCondition }"/>"/>
        <input type="hidden" name="searchKeyword"   value="<c:out value="${searchVO.searchKeyword }"/>"/>
        <input type="hidden" name="linkApiMthdSeCd" value="<c:out value="${searchVO.linkApiMthdSeCd}"/>"/>
    </form>
</div>
<!-- .cont-wrap -->

<div class="page-btn-wrap">
    <c:choose>
        <%-- 수정 --%>
        <c:when test="${result.linkApiId != null && result.linkApiId != ''}">
            <button type="button" class="btn btn-page gray" onclick="fnMove('detail');">취소</button>
        </c:when>
        <%-- 저장 --%>
        <c:otherwise>
            <button type="button" class="btn btn-page gray" onclick="fnMove('list');">목록</button>
        </c:otherwise>
    </c:choose>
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
                    <h3 id="modalTitleEl" class="title-lv3">파라미터 등록</h3>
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
                                <th><label for="hdrKey" class="required">Key</label></th>
                                <td>
                                    <div class="flex jc-start">
                                        <input type="text" name="hdrKey" id="hdrKey" class="put-basic put-txt" placeholder=""/>
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <th><label for="hdrExpln">Destination</label></th>
                                <td>
                                    <div class="flex jc-start">
                                        <input type="text" name="hdrExpln" id="hdrExpln" class="put-basic put-txt" placeholder=""/>
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <th><label for="hdrExpln" class="required">Value 기본값</label></th>
                                <td>
                                    <div class="flex jc-start">
                                        <input type="text" name="bscVl" id="bscVl" class="put-basic put-txt" placeholder=""/>
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <th><label for="hdrRequireYn">필수입력여부</label></th>
                                <td>
                                    <div class="flex jc-start">
                                        <input type="checkbox" name="hdrRequireYn" id="hdrRequireYn" class="put-basic put-txt" checked placeholder=""/>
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
            <button type="button" id="setHdrBtn" class="btn btn-page navy" onclick="fnSetHdr()">등록</button>
        </footer>
    </div>
</article>