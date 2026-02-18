<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<div class="cont-wrap">
    <form id="frm" enctype="multipart/form-data">
        <ul class="maintab">
            <li><a href="<c:out value="${contextPath}/dm/dm/processDeviceView.do"/>">개별등록</a></li>
            <li class="active"><a href="<c:out value="${contextPath}/dm/dm/createBulkDeviceView.do"/>">일괄등록</a></li>
        </ul>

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
                                    <select class="put-basic put-select size-230" id="selectedService" onchange="selectServiceInfo();">
                                        <option>선택</option>
                                        <c:forEach var="item" items="${serviceList}">
                                            <option value="<c:out value="${item.ri}"/>" data-srvcid="${item.srvcId}"><c:out value="${item.srvcNm}"/> </option>
                                        </c:forEach>
                                    </select>
                                </div>
                            </td>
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
                        </tr>

                        <tr>
                            <th><label for="" class="required">데이터 수집 주기</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                                  <span>
                                    <input type="radio" name="dataClctCyclRadio" id="dataClctCyclN" class="put-radio"/>
                                    <label for="dataClctCyclN" class="radio-label">미사용</label>
                                  </span>
                                    <span>
                                    <input type="radio" name="dataClctCyclRadio" id="dataClctCyclY" class="put-radio"/>
                                    <label for="dataClctCyclY" class="radio-label">사용</label>
                                  </span>
                                    <div class="flex gap7 align-items-center jc-start clctCycl"
                                         style="display: none;">
                                        <input type="number" class="put-basic put-number size-50" id="dataClctCycl"/>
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

            <!-- TODO: 이후 추가 -->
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
                        <tr>
                            <th><label for="" class="required">Node ID</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="radio5" id="radio-51" class="put-radio" checked/>
                                <label for="radio-51" class="radio-label">자동등록</label>
                              </span>
                                    <span>
                                <input type="radio" name="radio5" id="radio-52" class="put-radio"/>
                                <label for="radio-52" class="radio-label">Node ID</label>
                              </span>
                                    <div class="flex flex-wrap jc-start gap5">
                                        <input type="text" id="" class="put-basic put-txt size-230" placeholder=""/>
                                        <button type="button" class="btn btn-put">ID 선택</button>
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
                    <button type="button" class="btn btn-line with-icon download">다운로드</button>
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
                <h3 class="title-lv3">부가정보</h3>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="10%"/>
                            <col width="90%"/>
                        </colgroup>
                        <tbody>
                        <tr>
                            <th><label for="" class="required">기기 아이콘</label></th>
                            <td>
                                <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="radio7" id="radio-71" class="put-radio" checked/>
                                <label for="radio-71" class="radio-label">이미지 선택</label>
                              </span>
                                    <div class="btn-wrap gap10">
                                        <button type="button" class="btn btn-line-icon d-icon d-icon01 active"></button>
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
            </div>
            <!-- /cont -->

            <div class="cont">
                <h3 class="title-lv3">Notification</h3>

                <div class="input-form">
                    <table class="grid-list-b">
                        <colgroup>
                            <col width="13%"/>
                            <col width="37%"/>
                            <col width="8%"/>
                            <col width="42%"/>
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
                            <th class="va-m"><label for="">엑셀 파일 등록</label></th>
                            <td>
                                <div class="flex jc-start gap5">
                                    <input type="file" class="put-basic put-file size-230" id="bulkDevice" readonly/>
                                    <label for="bulkDevice" class="btn btn-put">파일 선택</label>
                                    <button type="button" class="btn btn-put" onclick="downloadUploadTemplate()">샘플 다운로드</button>
                                </div>
                                <ul class="unorder-list">
                                    <li class="color-orange">샘플 다운로드 후, 양식에 맞게 입력하여 파일을 등록해 주세요.</li>
                                </ul>
                                <ul class="unorder-list" id="excelInvalid">
                                </ul>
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
            <img class="logo" src="<c:out value="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼"/>"/>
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
    <button type="button" class="btn btn-page gray" onclick="location.href='<c:out value="${contextPath}/dm/dm/selectDeviceListView.do"/>'">목록</button>
    <button type="button" class="btn btn-page navy" onclick="createBulkDevice()">저장</button>
</div>

<script type="text/javascript">

    // 데이터 수집 주기 사용
    const dataClctCyclY = $("#dataClctCyclY");

    // 데이터 수집 주기 미사용
    const dataClctCyclN = $("#dataClctCyclN");

    // 데이터 수집 주기 div
    const clctCycl = $(".clctCycl");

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
        $("input[name='dataClctCyclRadio']").change(function () {
            if (dataClctCyclY.is(":checked")) {
                clctCycl.show();
            } else {
                clctCycl.hide();
            }
        })
    })

    function selectServiceInfo() {
        // 서비스 변경 시 데이터모델 테이블을 초기화한다.
        $("#dataModelTable").empty();

        const serviceRi = $("#selectedService option:selected").val();

        if (serviceRi === "선택") {
            return;
        }

        $.ajax({
            url: "${contextPath}/sm/sm/selectServiceAjax.do",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify({
                ri: serviceRi,
            }),
            success: function (result) {
                const response = result.result;

                // 데이터 수집 주기 값을 파싱한다.
                $("#dataClctCycl").val(response.dataClctCycl);

                if (response.dataClctCyclSeCd === "Y") {
                    dataClctCyclY.prop('checked', true);
                    clctCycl.show();
                } else {
                    dataClctCyclN.prop('checked', true);
                    clctCycl.hide();
                }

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

    function createBulkDevice() {
        if (hasInvalidField()) {
            return;
        }

        let formData = new FormData();
        formData.append("file", $("#bulkDevice")[0].files[0]);

        let dataClctCyclYn = "N";
        if (dataClctCyclY.is(":checked")) {
            dataClctCyclYn = "Y";
        }

        let dataClctCycl = $("#dataClctCycl").val();
        if (dataClctCyclYn === "N") {
            dataClctCycl = null;
        }

        let data = {
            srvcRi: $("#selectedService option:selected").val(),
            srvcId: $("#selectedService option:selected").data("srvcid"),
            dvcType: $("input[name='aeCdRadio']:checked").val(),
            dataClctCyclYn: dataClctCyclYn,
            dataClctCycl: dataClctCycl,
            dvcActvtnYn: "Y",
            useYn: "Y",
            dataModelManageVOList: dataMdlArr,
        }

        formData.append("deviceManageVO", new Blob([JSON.stringify(data)], {type: "application/json"}));

        $.ajax({
            url: "${contextPath}/dm/dm/checkBulkDeviceAjax.do",
            method: "POST",
            data: formData,
            contentType: false,
            processData: false,
            beforeSend: function(xhr) {
                // xhr.setRequestHeader(csrfHeader, csrfToken);
                // XHR Header를 포함해서 HTTP Request를 하기전에 호출됩니다.
                cm.fnLoading(true);	// 로딩 시작
            },
            success: function (result) {
                if (result.status === "FAIL") {
                    alert("셀의 입력 값을 확인해 주세요.");

                    const positions = result.result.positions;
                    let value = "";
                    positions.forEach(function (data) {
                        value += `\${data}, `;
                    })

                    value = value.trimEnd().slice(0, -1);
                    console.log(value);
                    cm.fnLoading(false)
                    $("#excelInvalid").append(`<li class="color-orange">\${value} 셀의 값이 올바르지 않습니다.</li>`);

                    return;
                }

                cm.fnLoading(false);
                $("#excelInvalid").empty();
                $.ajax({
                    url: "${contextPath}/dm/dm/createDeviceBulkUploadAjax.do",
                    method: "POST",
                    data: formData,
                    contentType: false,
                    processData: false,
                    beforeSend: function(xhr) {
                        // xhr.setRequestHeader(csrfHeader, csrfToken);
                        // XHR Header를 포함해서 HTTP Request를 하기전에 호출됩니다.
                        cm.fnLoading(true);	// 로딩 시작
                    },
                    success: function (result) {
                        alert(result.message);
                        window.location.href = "${contextPath}/dm/dm/selectDeviceListView.do";
                        cm.fnLoading(false);
                    },
                    error: function (result) {
                        const response = result.responseJSON;
                        alert(response.message);
                        cm.fnLoading(false);
                    }
                })
            },
            error: function (result) {
                alert(result.responseJSON.message);
                cm.fnLoading(false);
            }
        })
    }

    function hasInvalidField() {
        if ($("#selectedService option:selected").data("srvcid") === undefined) {
            alert("서비스는 필수로 선택되어야 합니다.");
            return true;
        }

        if ($("#bulkDevice")[0].files.length === 0) {
            alert("기기 목록 엑셀 파일을 등록해 주세요.");
            return true;
        }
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

    function downloadUploadTemplate() {
        cm.fnLoading(true);

        $.ajax({
            url: "<c:url value="/dm/dm/downloadUploadTemplateAjax.do"/>",
            type: "POST",
            xhrFields: {
                responseType: 'blob'
            },
            success: function (result) {
                let downloadLink = document.createElement("a");
                let blob = result;
                let url = window.URL.createObjectURL(blob);

                downloadLink.href = url;
                downloadLink.download = `기기_일괄등록_양식.xlsx`;
                document.body.appendChild(downloadLink);
                downloadLink.click();
                downloadLink.remove();

                cm.fnLoading(false);
            },
            error: function (result) {
                alert(result.message);
                cm.fnLoading(false);
            }
        })
    }
</script>
