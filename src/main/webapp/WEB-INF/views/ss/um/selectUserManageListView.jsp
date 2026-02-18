<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />

    <title>시스템관리-사용자정보관리 목록</title>
</head>
<style>
    /* Don't show Table Header Checkbox Area Ordering */
    .no-sort > .dt-column-order {
        display: none;
    }
</style>
<body>
<script>
    sessionStorage.setItem("contextpath", "${pageContext.request.contextPath}");
    var domain = '';
    var dataTable;
    const date = new Date();
    const today = convertDateFormat(date);
    $(document).ready(function(){
        fnInit();
        $('.search-form').on('submit', function(event) {
            event.preventDefault();
        });
        modalpopUp($(".layerpop1"), $(".btn-popopen1"));
        
        $(".btn-popopen1").on("click", function() {
            $("#regUserPass").val('');
            $("#regUserId").val('');
            $("#regUserNm").val('');
            $("#regUserEmail").val('');
            $("#regTelNo").val('');
            $("#regUserId").prop('disabled', false);
            $("#regUserId").css('background-color', '');
            isDuplicateChecked = false;
        });
        
        $(".layerpop1 .btn-close").on("click", function() {
            $("#regUserPass").val('');
            $("#regUserId").val('');
            $("#regUserNm").val('');
            $("#regUserEmail").val('');
            $("#regTelNo").val('');
            $("#regUserId").prop('disabled', false);
            $("#regUserId").css('background-color', '');
            isDuplicateChecked = false;
        });
        $("#regUserId").on("input", function() {
            let value = $(this).val();
            value = value.replace(/[^a-zA-Z0-9]/g, '');
            $(this).val(value);
        });

        $("#regUserNm").on("input", function() {
            let value = $(this).val();
            let originalValue = value;
            let cleanedValue = value.replace(/[^가-힣a-zA-Z0-9\s]/g, '');
            
            // 특수문자가 제거되었으면 alert 표시
            if (originalValue !== cleanedValue) {
                alert('사용자 이름에는 한글, 영문, 숫자만 입력 가능합니다.\n특수문자는 입력할 수 없습니다.');
                $(this).val(cleanedValue);
                $(this).focus();
            } else {
                $(this).val(cleanedValue);
            }
        });

        // 연락처 자동 하이픈 처리
        $("#regTelNo").on("input", function() {
            let value = $(this).val().replace(/[^0-9]/g, '');
            let result = '';
            
            if (value.length <= 3) {
                result = value;
            } else if (value.length <= 7) {
                result = value.substr(0, 3) + '-' + value.substr(3);
            } else {
                result = value.substr(0, 3) + '-' + value.substr(3, 4) + '-' + value.substr(7, 4);
            }
            
            $(this).val(result);
        });
        
        /*$("#pageUnit").on("change", function() {
            fnSelectList();
        })
        fnSelectList();

        $('input[name="chk-all"]').change(function() {
            if ($(this).prop('checked')) {
                $('input[name="chkbox"]').prop('checked', true);
            } else {
                $('input[name="chkbox"]').prop('checked', false);
            }
        });

        $(document).on("change", 'input[name="chkbox"]', function() {
            if ($('input[name="chkbox"]:checked').length === $('input[name="chkbox"]').length) {
                $('input[name="chk-all"]').prop('checked', true);
            } else {
                $('input[name="chk-all"]').prop('checked', false);
            }
        });*/
    });

    function fnInit(){
        // 검색조건 datepicker 설정
        //cm.datepickerFromTo(document.frm.searchBeginRegDt, document.frm.searchEndRegDt);

        //데이터 테이블 설정
        dataTable = new DataTable('#grid',{
            searching:true,
            lengthChange:false,
            dom: 'lrtp',
            paging: true,
            ordering:true,
            pageLength: '<c:out value="${searchVO.pageUnit}"/>' ?? '10',
            language: {
                info: '',
                emptyTable: `<spring:message code="cm.cm.noData"/>`
            },
            columns: [
                {
                    data: null,
                    title: `<div class="check-wrap">
                                <span>
                                    <input type="checkbox" id="selectAll" class="put-check" onclick="fnSelectAll(this);"/>
                                    <label for="selectAll" class="check-label"></label>
                                </span>
                            </div>`,
                    render: function (data, type, row) {
                        return `<div class="check-wrap">
                                    <span>
                                        <input type="checkbox" name="" id="\${row.userId}" onclick="fnSelectValid();" class="put-check"/>
                                        <label for="\${row.userId}" class="check-label"></label>
                                    </span>
                                </div>`;
                    },
                },
                {data:'rnum', title:'번호'},
                {data:'userNm', title:'성명'},
                {data:'userId', title:'아이디'},
                {data:'emlAddr', title:'이메일'},
                {data:'telNo', title:'전화번호'},
                {data:'regDt', title:'가입일자'},
                {data:'sttsCd', title:'계정상태'},
                {data:'edit', title:'정보수정'},
            ],
            columnDefs: [
                {targets:0, className:'dt-head-center dt-body-center no-sort', orderable: false},
                { targets: 1, className: 'dt-head-center dt-body-center' },
                { targets: 2, className: 'dt-head-center dt-body-center' },
                { targets: 3, className: 'dt-head-center dt-body-center' },
                { targets: 4, className: 'dt-head-center dt-body-center' },
                { targets: 5, className: 'dt-head-center dt-body-center' },
                { targets: 6, className: 'dt-head-center dt-body-center' },
                { targets: 7, className: 'dt-head-center dt-body-center',
                    render: function(data) {
                        return data == 'ACTIVATE' ? '<span class="legend normal">활성화</span>' : '<span class="legend not">비활성화</span>';
                    }
                },
                { targets: 8 , className: 'dt-head-center dt-body-center',
                    render: function(data, type, row) {
                        return `<button type="button" onclick="fnDetail('\${row.userId}')" class="btn btn-line edit">정보수정</button>`;
                    }
                }
            ],
            initComplete: function() {
                // DataTable 초기화 완료 후 목록 호출
                setTimeout(function() {
                    fnSelectList();
                }, 100);
            }
        });
    }
    function fnSelectList(){
        sessionStorage.setItem('targetDomain', '');

        $('input[name="pageUnit"]').val($('#pageUnit option:selected').val());
        if (dataTable) {
            dataTable.page.len($('#pageUnit option:selected').val()).draw();
        }
        const selectAllElement = document.querySelector('input[id="selectAll"]');
        if (selectAllElement) {
            selectAllElement.checked = false;
        }
        cm.ajax(
            {
            url:  ctx +"/ss/um/selectUserManageListAjax.do",
            data : $(document.frm).serialize()
            },
            function(result){

                //게시물 건수 정보 설정
                var resultCnt = result.resultCnt ? result.resultCnt : 0;
                var currentPageNo = result.paginationInfo?.currentPageNo ? result.paginationInfo.currentPageNo : 0;
                var totalPageCount = result.paginationInfo?.totalPageCount ? result.paginationInfo.totalPageCount : 0;

                //페이징 설정
                // $(".pagination-wrap .pagination").html(result.pagination);
                $(".pagination").html(result.pagination);

                //데이터테이블 ROW 데이터 설정
                $.each(result.resultList, function(i,row){
                    row.rnum = cm.nullEscape(resultCnt - row.rnum + 1);
                });

                dataTable.clear();
                dataTable.rows.add(result.resultList);
                dataTable.draw();

            }
        );
    }
    function fnPaging(pageNo) {
        document.frm.pageIndex.value = pageNo;
        fnSelectList();
    }
    function fnSearch() {
        document.frm.pageIndex.value = 1;
        fnSelectList();

    }



    function fnSearchInit() {
        $(".search-form").find('input, select').each(
            function(i, v) {
                if ($(this).prop('tagName') === 'INPUT')
                    $(this).val("");
                if ($(this).prop('tagName') === 'SELECT')
                    $(this).find("option:eq(0)").prop('selected', true);
            });
        fnSearch();
    }
    // 사용자 탈퇴
    function fnDetail(userId){
        var action = "<c:url value='/ss/um/selectUserManageDetail.do'/>";
        document.frm.userId.value = userId;
        document.frm.action = action;
        document.frm.method = 'POST';
        document.frm.submit();

        /*$.ajax({
            url: "${contextPath}/ss/um/selectUserManageDetail.do",
            type: "POST",
            data: {
                userId: userId,
            },
            success: function(result) {
                console.log(result);
            },error: function(e) {
                console.log(e);
            }
        })*/
    }
    function fnSelectAll(e) {
        let tableEl = e.closest('table');
        let inputEls = tableEl.querySelectorAll('input[type="checkbox"]');

        if (tableEl.id == 'grid') {
            inputEls.forEach((el) => {
                el.checked = e.checked;
            });
        }
    }

    function fnSelectValid() {
        let tableEl = document.getElementById('grid');
        let allCheckEl = document.getElementById('selectAll');
        let inputEls = tableEl.querySelectorAll('#grid tbody input[type="checkbox"]');

        let checkValid = true;
        inputEls.forEach((el) => {
            if (!el.checked) {
                checkValid = false;
            }
        });

        allCheckEl.checked = checkValid;
    }

    // 사용자 등록
    let isDuplicateChecked = false;
    function insertUser(){

        const userAuth = $("#userAuth").val();
        let regTelNo = $("#regTelNo").val();
        const regUserId = $("#regUserId").val();
        let regUserPass = $("#regUserPass").val();
        const regUserNm = $("#regUserNm").val();
        let regUserEmail = $("#regUserEmail").val();

        if (regUserId === '' || regUserId === null || regUserId === undefined) {
            alert('사용자 ID를 입력해주세요.');
            $("#regUserId").focus();
            return false;
        }

        // ID 정규식 검증: 영문, 숫자만 허용 (특수문자 불가)
        const userIdPattern = /^[a-zA-Z0-9]+$/;
        if (!userIdPattern.test(regUserId)) {
            alert('사용자 ID는 영문과 숫자만 입력 가능합니다.');
            $("#regUserId").focus();
            return false;
        }

        if (regUserNm === '' || regUserNm === null || regUserNm === undefined) {
            alert('사용자 이름을 입력해주세요.');
            $("#regUserNm").focus();
            return false;
        }

        // 사용자 이름 정규식 검증: 한글, 영문, 숫자만 허용 (특수문자 불가)
        const userNamePattern = /^[가-힣a-zA-Z0-9\s]+$/;
        if (!userNamePattern.test(regUserNm)) {
            alert('사용자 이름은 한글, 영문, 숫자만 입력 가능합니다.');
            $("#regUserNm").focus();
            return false;
        }

        if(isDuplicateChecked == false){
            alert('사용자 ID 중복확인을 해주세요.');
            $("#regUserId").focus();
            return false;
        }

        if (!regUserPass || regUserPass.trim() === '') {
            alert('비밀번호를 입력해주세요.');
            $("#regUserPass").focus();
            return false;
        }

        // 비밀번호 형식 검증: 영문자 필수, 숫자 또는 특수문자(!@#$%) 필수, 최소 8자 이상
        const passwordPattern = /((?=.*[a-zA-Z])(?=.*[0-9!@#$%]).{8,})/;
        if (!passwordPattern.test(regUserPass)) {
            alert('비밀번호는 영문자, 숫자 또는 특수문자(!@#$%)를 포함한 8글자 이상이어야 합니다.');
            $("#regUserPass").focus();
            return false;
        }

        // 이메일 필수 입력 검증
        if (!regUserEmail || regUserEmail.trim() === '') {
            alert('올바른 이메일을 입력해주세요.');
            $("#regUserEmail").focus();
            return false;
        }

        // 이메일 앞뒤 공백 제거
        regUserEmail = regUserEmail.trim();

        const emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,3}$/;
        if (!emailPattern.test(regUserEmail)) {
            alert('올바른 이메일 형식을 입력해주세요.');
            $("#regUserEmail").focus();
            return false;
        }

        if (regTelNo && regTelNo.indexOf('-') > -1) {
            regTelNo = regTelNo.replace(/-/g, '');
        }

        let selectedServices = [];
        $('input[name="regSrvcId"]:checked').each(function() {
            selectedServices.push({srvcId: $(this).attr('id').replace('chk-', ''),userId: regUserId});
        });
        if (selectedServices.length === 0) {
            alert('서비스를 선택해주세요.');
            return false;
        }
        
        const pswdEncpt =  encryptPwd(regUserPass, regUserId);
        let data = {
            userId: regUserId,
            authrtCd:userAuth,
            pswdEncpt: pswdEncpt,
            userNm:regUserNm,
            emlAddr: regUserEmail,
            telNo: regTelNo,
            userSrvcList: selectedServices
        }

        $.ajax({
            url: "${contextPath}/ss/um/creatreUser.do",
            type: "POST",
            contentType: 'application/json',
            data : JSON.stringify(data),
            success: function(result) {
                if(result.status == 'SUCCESS'){
                    $('.layerpop1').fadeOut();
                    window.location.reload();
                    alert(result.message);
                }
            },
            error: function(result) {
                alert(result.responseJSON.message);
            }
        })
    }
    // 사용자 일괄 삭제
    function deleteUserAll(){
        let tableEl = document.getElementById('grid');
        let inputEls = tableEl.querySelectorAll('#grid tbody input[type="checkbox"]:checked');
        if (inputEls.length > 0) {
            if (confirm("<spring:message code="delete.confirm"/>")) {
                let loginUserId = '<c:out value="${sessionScope.loginVO.userId}"/>';
                let deletebbsInnbArr = [];
                inputEls.forEach(inputEl => {
                    let deleteObj = {
                        'userId': inputEl.id,
                        'mdfcnId': loginUserId,
                    };
                    deletebbsInnbArr.push(deleteObj);
            });
                cm.ajax({
                    url: "<c:url value="/ss/um/deleteUserAll.do"/>",
                    data: JSON.stringify(deletebbsInnbArr),
                    contentType : "application/json; charset=utf-8"
                }, fnDeleteSuccess);
            }
        } else {
            alert('<spring:message code="delete.noData.selected"/>');
            return false;
        }
    }
    function fnDeleteSuccess(){
        alert('<spring:message code="delete.confirm.success"/>');
        fnSelectList();
    }

    function fnExcelDownload() {
        cm.fnLoading(true);

        $.ajax({
            url: '/ss/um/downloadUserExcelAjax.do',
            type: 'POST',
            data: $(document.frm).serialize(),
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
                downloadLink.download = `사용자 관리 목록_\${currentDate}.xlsx`;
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
    function checkIdDuplicate() {
        let userId = $("#regUserId");
        if (userId.val() === "") {
            alert('사용자 ID를 입력해주세요.');
            userId.focus();
            return;
        }
        $.ajax({
            type: "POST",
            url: "${contextPath}/ua/ur/checkId.do",
            contentType: 'application/json',
            data: JSON.stringify({
                userId: userId.val()
            }),
            success: function (result) {
                if (result.status === 'SUCCESS') {
                    alert(result.message);
                    userId.prop('disabled', true);
                    userId.css('background-color', '#f5f5f5');
                    isDuplicateChecked = true;
                } else {
                    alert(result.message);
                    userId.val('');
                    userId.focus();
                    isDuplicateChecked = false;
                }
            },
            error: function (result) {
                alert(result.responseJSON.message);
                userId.val('');
                userId.focus();
                isDuplicateChecked = false;
            }
        })
    }
</script>
<!-- container START -->
        <div class="cont-wrap">
            <form class="search-form" name="frm">
                <input type="hidden" name="noIndex">
                <input type="hidden" name="pageIndex" value="${empty searchVO.pageIndex ? 1 : searchVO.pageIndex}">
                <%--<input type="hidden" name="searchSttsCd" id="searchSttsCd">--%>
                <input type="hidden" name="pageUnit" value="${empty searchVO.pageUnit ? 10 : searchVO.pageUnit}">
                <input type="hidden" name="userId" id="userId">
                <div class="search-form-rows flex">
                    <div class="row flex align-items-center">
                        <div class="flex jc-start put-label">
                            <label class="flex" for="">활성화여부</label>
                        </div>
                        <div class="flex jc-start">
                            <div class="radio-wrap">
                                <span>
                                    <input type="radio" name="searchSttsCd" id="radio-21" class="put-radio" value="ACTIVATE"
                                           <c:if test="${not empty searchVO.searchSttsCd and  searchVO.searchSttsCd eq 'ACTIVATE'}">checked="checked"</c:if> />
                                    <label for="radio-21" class="radio-label">활성화</label>
                                </span>
                                <span>
                                    <input type="radio" name="searchSttsCd" id="radio-22" class="put-radio" value="DEACTIVATE"
                                           <c:if test="${searchVO.searchSttsCd eq 'DEACTIVATE'}">checked="checked"</c:if> />
                                    <label for="radio-22" class="radio-label">비활성화</label>
                                </span>
                            </div>
                        </div>
                    </div>
                </div>
                <!-- /search-form-rows -->

                <div class="search-form-rows flex">
                    <div class="row flex align-items-center">
                        <div class="flex jc-start put-label">
                            <label class="flex" for="searchCondition">사용자검색</label>
                        </div>
                        <div class="flex jc-start gap15">
                            <div class="flex gap5">
                                <select class="put-basic put-select size-220" name="searchCondition" id="searchCondition">
                                    <option value="1" <c:if test="${searchVO.searchCondition eq '1' }">selected="selected"</c:if> selected>이름</option>
                                    <option value="2" <c:if test="${searchVO.searchCondition eq '2' }">selected="selected"</c:if>>ID</option>
                                    <option value="3" <c:if test="${searchVO.searchCondition eq '3' }">selected="selected"</c:if>>이메일</option>
                                    <option value="4" <c:if test="${searchVO.searchCondition eq '4' }">selected="selected"</c:if>>전화번호</option>
                                </select>
                                <input type="text" class="put-basic put-txt" id="searchKeyword" name="searchKeyword" placeholder="검색어를 입력해주세요." <c:if test="${not empty searchVO.searchKeyword}">value="${searchVO.searchKeyword}"</c:if>/>
                            </div>
                            <div class="btn-wrap search-btn-wrap gap5 mr90">
                                <button type="button" class="btn btn-basic gray" onclick="fnSearchInit();">초기화</button>
                                <button type="submit" class="btn btn-basic blue btn-search" onclick="fnSearch();">검색</button>
                            </div>
                        </div>
                    </div>
                </div>
                <!-- /search-form-rows -->
            </form>
            <!-- ./search-form -->

            <div class="result-wrap">
                <div class="result-top">
                    <div class="btn-wrap gap10">
                        <button type="button" class="btn btn-line-icon delete" onclick="deleteUserAll()">삭제</button>
                        <button type="button" class="btn btn-line with-icon download" onclick="fnExcelDownload()">다운로드</button>
                    </div>

                    <div class="table-info">
                        <div class="flex info-wrap">
                            <%--<option value="1" <c:if test="${searchVO.searchCondition eq '1' }">selected="selected"</c:if> selected>이름</option>
                            <option value="2" <c:if test="${searchVO.searchCondition eq '2' }">selected="selected"</c:if>>ID</option>
                            <option value="3" <c:if test="${searchVO.searchCondition eq '3' }">selected="selected"</c:if>>이메일</option>
                            <option value="4" <c:if test="${searchVO.searchCondition eq '4' }">selected="selected"</c:if>>전화번호</option>--%>
                            <h5 class="tit">보기</h5>
                            <select id="pageUnit" class="put-basic put-select min-w110" onchange="fnSearch()">
                                <option value="10"<c:out value="${(empty searchVO.pageUnit or searchVO.pageUnit eq 10) ? ' selected' : ''}"/>>10개씩</option>
                                <option value="25"<c:out value="${searchVO.pageUnit eq 25 ? ' selected' : ''}"/>>25개씩</option>
                                <option value="50"<c:out value="${searchVO.pageUnit eq 50 ? ' selected' : ''}"/>>50개씩</option>
                            </select>
                        </div>

                        <div class="flex info-wrap">
                            <h5 class="tit">범례</h5>
                            <div class="legend-wrap">
                                <span class="legend normal">활성화</span>
                                <span class="legend not">비활성화</span>
                            </div>
                        </div>
                    </div>
                </div>
                <!-- /result-top -->

                <div class="grid-wrap">
                    <table id="grid" class="grid-list-a" id="grid">
                        <%--<colgroup>
                            <col width="3%" />
                            <col width="3%" />
                            <col />
                            <col />
                            <col />
                            <col />
                            <col />
                            <col />
                            <col />
                            <col />
                        </colgroup>
                        <thead>
                        <tr>
                            <th>
                                <div class="check-wrap">
                          <span>
                            <input type="checkbox" name="chk-all" id="chk-all" class="put-check" />
                            <label for="chk-all" class="check-label"></label>
                          </span>
                                </div>
                            </th>
                            <th>번호</th>
                            <th>
                                <div class="sort-wrap">
                                    <span>이름</span>
                                    <div class="sort-btn-wrap">
                                        <button type="button" class="btn-icon sort asc">
                                            <i class="fa-solid fa-angle-up"></i>
                                        </button>
                                        <button type="button" class="btn-icon sort desc">
                                            <i class="fa-solid fa-angle-down"></i>
                                        </button>
                                    </div>
                                </div>
                            </th>
                            <th>
                                <div class="sort-wrap">
                                    <span>ID</span>
                                    <div class="sort-btn-wrap">
                                        <button type="button" class="btn-icon sort asc">
                                            <i class="fa-solid fa-angle-up"></i>
                                        </button>
                                        <button type="button" class="btn-icon sort desc">
                                            <i class="fa-solid fa-angle-down"></i>
                                        </button>
                                    </div>
                                </div>
                            </th>
                            <th>
                                <div class="sort-wrap">
                                    <span>이메일</span>
                                    <div class="sort-btn-wrap">
                                        <button type="button" class="btn-icon sort asc">
                                            <i class="fa-solid fa-angle-up"></i>
                                        </button>
                                        <button type="button" class="btn-icon sort desc">
                                            <i class="fa-solid fa-angle-down"></i>
                                        </button>
                                    </div>
                                </div>
                            </th>
                            <th>
                                <div class="sort-wrap">
                                    <span>전화번호</span>
                                    <div class="sort-btn-wrap">
                                        <button type="button" class="btn-icon sort asc">
                                            <i class="fa-solid fa-angle-up"></i>
                                        </button>
                                        <button type="button" class="btn-icon sort desc">
                                            <i class="fa-solid fa-angle-down"></i>
                                        </button>
                                    </div>
                                </div>
                            </th>
                            <th>
                                <div class="sort-wrap">
                                    <span>가입일자</span>
                                    <div class="sort-btn-wrap">
                                        <button type="button" class="btn-icon sort asc">
                                            <i class="fa-solid fa-angle-up"></i>
                                        </button>
                                        <button type="button" class="btn-icon sort desc">
                                            <i class="fa-solid fa-angle-down"></i>
                                        </button>
                                    </div>
                                </div>
                            </th>
                            <th>
                                <div class="sort-wrap">
                                    <span>활성화</span>
                                    <div class="sort-btn-wrap">
                                        <button type="button" class="btn-icon sort asc">
                                            <i class="fa-solid fa-angle-up"></i>
                                        </button>
                                        <button type="button" class="btn-icon sort desc">
                                            <i class="fa-solid fa-angle-down"></i>
                                        </button>
                                    </div>
                                </div>
                            </th>
                           &lt;%&ndash; <th>
                                <div class="sort-wrap">
                                    <span>메모</span>
                                    <div class="sort-btn-wrap">
                                        <button type="button" class="btn-icon sort asc">
                                            <i class="fa-solid fa-angle-up"></i>
                                        </button>
                                        <button type="button" class="btn-icon sort desc">
                                            <i class="fa-solid fa-angle-down"></i>
                                        </button>
                                    </div>
                                </div>
                            </th>&ndash;%&gt;
                            <th>
                                <div class="sort-wrap">
                                    <span>정보수정</span>
                                    <div class="sort-btn-wrap">
                                        <button type="button" class="btn-icon sort asc">
                                            <i class="fa-solid fa-angle-up"></i>
                                        </button>
                                        <button type="button" class="btn-icon sort desc">
                                            <i class="fa-solid fa-angle-down"></i>
                                        </button>
                                    </div>
                                </div>
                            </th>
                        </tr>
                        </thead>
                        <tbody>

                        </tbody>--%>
                    </table>
                </div>
                <!-- /grid-wrap -->

                <!-- pagination START -->
                <%--<div class="pagination"></div>--%>
                <!-- /pagination END -->

                <div class="btn-wrap right mt10">
                    <button type="button" class="btn btn-page navy btn-popopen1" >사용자 등록</button>
                </div>
            </div>
            <!-- /result-wrap -->
        </div>
        <!-- .cont-wrap -->
<!-- 모달(레이어) 팝업 : 기본크기 -->
<article class="modal-wrap layerpop1">
    <div class="layerpop-container h67">
        <!-- 모달 팝업 -->
        <header class="modal-header">
            <img class="logo" src="${contextPath}/static/img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼" />
            <button type="button" class="btn btn-close">닫기</button>
        </header>

        <form class="modal-body">
            <div class="modal-cont">
                <div class="flex jc-between">
                    <h3 class="title-lv3">사용자 등록</h3>
                    <p class="required-ment">필수입력</p>
                </div>

                <div class="input-form">
                    <table class="grid-list-b type3">
                        <colgroup>
                            <col width="15%" />
                            <col width="" />
                        </colgroup>
                        <tbody>
                        <tr>
                            <th class="va-t"><label for="userAuth" class="required">사용자 유형</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <select class="put-basic put-select size-230" id="userAuth">
                                        <c:forEach var="userAuth" items="${authorList}">
                                            <option value="${userAuth.authrtCd}">${userAuth.authrtNm}</option>
                                        </c:forEach>
                                    </select>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="regTelNo" class="">연락처</label></th>
                            <td>
                                <div class="flex jc-start gap5">
                                    <input type="text" id="regTelNo" class="put-basic put-txt size-230" placeholder="010-1234-5678" maxlength="13" />
                                </div>
                            </td>
                        </tr>
                        <%--<tr>
                            <th><label for="" class="">사용자 그룹</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <select class="put-basic put-select size-230" id="">
                                        <option>선택</option>
                                        <option>-</option>
                                        <option>-</option>
                                    </select>
                                </div>
                            </td>
                        </tr>--%>
                        <tr>
                            <th><label for="userId" class="required">사용자 ID</label></th>
                            <td>
                                <div class="flex flex-wrap jc-start gap5">
                                    <input type="text" id="regUserId" class="put-basic put-txt size-230" placeholder="" maxlength="20" />
                                    <button type="button" onclick="checkIdDuplicate()" class="btn btn-put">중복확인</button>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="regUserPass" class="required">비밀번호</label></th>
                            <td>
                                <div class="flex jc-start gap5">
                                    <input type="password" id="regUserPass" class="put-basic put-txt size-230" placeholder="8자 이상 영소문자/숫자 특수문자 포함" />
                                    <span class="help-text" style="color: #666; font-size: 13px; line-height: 36px;"></span>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="regUserNm" class="required">사용자 이름</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" id="regUserNm" class="put-basic put-txt size-230" placeholder="" maxlength="10" />
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="regUserEmail" class="required">E-Mail</label></th>
                            <td>
                                <div class="flex jc-start">
                                    <input type="text" id="regUserEmail" class="put-basic put-txt" placeholder="" maxlength="24" />
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <th><label for="" class="">서비스</label></th>
                            <td>
                                <div style="display: flex; flex-wrap: wrap">
                                <c:forEach var="serviceList" items="${serviceList}">
                                    <div class="check-wrap mr10">
                                        <span>
                                            <input type="checkbox" name="regSrvcId" id="chk-${serviceList.srvcId}" class="put-check" />
                                            <label for="chk-${serviceList.srvcId}" class="check-label">${serviceList.srvcNm}</label>
                                        </span>
                                    </div>
                                </c:forEach>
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
            <button type="button" class="btn btn-page navy" onclick="insertUser()">등록</button>
        </footer>
    </div>
</article>
</body>
</html>
