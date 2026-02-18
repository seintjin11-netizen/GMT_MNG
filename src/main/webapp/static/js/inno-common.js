var ctx = getContextPath();	// contextPath
var cm = {};

$(function(){

	var options = {
			closeText: "CLOSE",
			prevText: "이전달",
			nextText: "다음달",
			currentText: "TODAY",
			monthNames: ["1월(JAN)","2월(FEB)","3월(MAR)","4월(APR)","5월(MAY)","6월(JUN)", "7월(JUL)","8월(AUG)","9월(SEP)","10월(OCT)","11월(NOV)","12월(DEC)"],
			monthNamesShort: ["1월","2월","3월","4월","5월","6월", "7월","8월","9월","10월","11월","12월"],
			dayNames: ["SUN","MON","TUE","WED","THU","FRI","SAT"],
			dayNamesShort: ["SUN","MON","TUE","WED","THU","FRI","SAT"],
			dayNamesMin: ["SUN","MON","TUE","WED","THU","FRI","SAT"],
			weekHeader: "Wk",
			dateFormat: "yy-mm-dd",
			firstDay: 0,
			isRTL: false,
			showMonthAfterYear: true,
			yearSuffix: ""
	};

	// datepicker 예제
	$.datepicker.setDefaults(options);

	// number 클래스 숫자만 입력
	$(document).on('keypress keyup blur', 'input.number', function(e){
		if(e.type === 'keypress'){
			return cm.numberKeypress(e);
		}else{
			cm.numberKeyup(e);
		}
	});

});
// serializeObject
jQuery.fn.serializeObject = function() {
	var obj = null;
	try {
		if(this[0].tagName && this[0].tagName.toUpperCase() == "FORM" ) {
			var arr = this.serializeArray();
			if(arr){
				obj = {};
				jQuery.each(arr, function() {
					if(obj[this.name]){
						obj[this.name]+=","+this.value
					}else{
						obj[this.name] = this.value;
					}
				});
			}
		}
	}catch(e) {
		console.log(e.message);
	}finally  {}
	return obj;
}

// $(document).ready(function () {
//   // gnb
//   $('#gnb .depth1 > li > a').click(function () {
//     var $parentLi = $(this).parent('li');
//     var isOpen = $parentLi.hasClass('on');
//
//     $parentLi.toggleClass('on').siblings().removeClass('on');
//     $('#gnb .depth2-wrap').removeClass('on').hide();
//
//     if (!isOpen) {
//       $parentLi.addClass('on').children('#gnb .depth2-wrap').show();
//       $(".ntcn-wrap").css("display","none");
//       $("#ntcn-detail").css("display","none");
//     } else {
//     }
//
//     updateExpandState();
//
//     return false;
//   });
//
//   $('#gnb .depth2 > li > a').click(function () {
//     $(this).parent('li').addClass('on').siblings().removeClass('on');
//   });
//
//   var $siteWrap = $('.site-wrap');
//   var $gnbDepth1Items = $('#gnb .depth1 > li:has(.depth2-wrap)');
//
//   // header fold/expand
//   $('#header .btn-fold').click(function () {
//     $('.site-wrap, #header').toggleClass('fold');
//
//     if ($gnbDepth1Items.hasClass('on')) {
//       $siteWrap.toggleClass('expand');
//     } else {
//       $siteWrap.removeClass('expand');
//       $(".ntcn-wrap").css("display","none");
//       $("#ntcn-detail").css("display","none");
//     }
//   });
//
//   function updateExpandState() {
//     if ($gnbDepth1Items.hasClass('on')) {
//       $siteWrap.addClass('expand');
//     } else {
//       $siteWrap.removeClass('expand');
//     }
//   }
//
//   // 상세보기 on/off버튼
//   $('.btn-tag').click(function () {
//     $(this).toggleClass('on');
//
//     var colClass = $(this).data('col') + '-col';
//
//     if ($(this).hasClass('on')) {
//       $(`.${colClass}`).show();
//     } else {
//       $(`.${colClass}`).hide();
//     }
//   });
//
//   // bottom 버튼 있을 경우 container padding 조절
//   if ($('.container .bottom-btn-wrap').length) {
//     $('.container').addClass('has-bottom-btn');
//   }
//
//   var swiper = new Swiper('.slide-tab', {
//     slidesPerView: 10,
//     slidesPerGroup: 1,
//     spaceBetween: 0,
//     navigation: {
//       nextEl: '.swiper-button-next',
//       prevEl: '.swiper-button-prev',
//     },
//     on: {
//       slideChange: function () {
//         var slideWidth = document.querySelector('.swiper-slide').offsetWidth;
//         var transformValue = -slideWidth * this.activeIndex;
//         this.wrapperEl.style.transform = `translate3d(${transformValue}px, 0, 0)`;
//       },
//     },
//   });
//
//   slidesPerView 값을 업데이트하는 함수
//   function updateSlidesPerView() {
//     var siteWrap = document.querySelector('.site-wrap');
//     var isFolded = siteWrap.classList.contains('fold');
//     var isExpanded = siteWrap.classList.contains('expand');
//
//     if (!isExpanded) {
//       swiper.params.slidesPerView = 11;
//     } else if (isFolded) {
//       swiper.params.slidesPerView = 12;
//     } else {
//       swiper.params.slidesPerView = 10;
//     }
//
//     swiper.update();
//   }
//
//   var observer = new MutationObserver(function (mutations) {
//     mutations.forEach(function (mutation) {
//       if (mutation.attributeName === 'class') {
//         updateSlidesPerView();
//       }
//     });
//   });
//
//   observer.observe(document.querySelector('.site-wrap'), {
//     attributes: true,
//   });
//
//   updateSlidesPerView();
//
//   $('#tab').each(function () {
//     $(this)
//       .find('li')
//       .on('click', function () {
//         $(this).addClass('on').siblings().removeClass('on');
//         var index = $(this).index();
//         $(this).closest('#tab').next('.tab-container').find('.cont').removeClass('on').eq(index).addClass('on');
//       });
//   });
// });

/**
 * 스크립트용 contextPath 설정
 *
 * @returns
 */
function getContextPath() {
    return sessionStorage.getItem("contextpath");

}

// 함수명 : cm.fnDatepickerFromTo
// 내 용 : Datepicker 시작일-종료일을 설정한다.
// 인 자 : fromObj, toObj
// 반환값 : 없음
// 사용법
// cm.datepickerFromTo(document.frm.searchBeginRegDt,
// document.frm.searchEndRegDt)
cm.datepickerFromTo = function(fromObj, toObj){
	$(fromObj).datepicker();
	$(fromObj).datepicker("option", "maxDate", $(toObj).val());
	$(fromObj).datepicker("option", "onClose", function(selectedDate) {
		$(toObj).datepicker("option", "minDate", selectedDate);
	});

	$(fromObj).prop('readonly', true);
	var fromBtn = document.createElement( 'button' );
	fromBtn.innerText = '시작날짜선택';
	$(fromBtn).prop('type', 'button');
	$(fromBtn).addClass('btn-calendar');
	$(fromObj).after(fromBtn);


	$(toObj).datepicker();
	$(toObj).datepicker("option", "minDate", $(toObj).val())
	$(toObj).datepicker("option", "onClose", function(selectedDate) {
		$(fromObj).datepicker("option", "maxDate", selectedDate);
	});

	$(toObj).prop('readonly', true);
	var toBtn = document.createElement( 'button' );
	toBtn.innerText = '종료날짜선택';
	$(toBtn).prop('type', 'button');
	$(toBtn).addClass('btn-calendar');
	$(toObj).after(toBtn);

	$(fromBtn).on('click', function(){
		$(fromObj).datepicker("show");
	});
	$(toBtn).on('click', function(){
		$(toObj).datepicker("show");
	});
};

// 함수명 : cm.fnDatepickerFromToClient(클라이언트 데이터피커)
// 내 용 : Datepicker 시작일-종료일을 설정한다.
// 인 자 : fromObj, toObj
// 반환값 : 없음
// 사용법
// cm.datepickerFromToClient(document.frm.searchBeginRegDt,
// document.frm.searchEndRegDt)
// cm.datepickerFromToClient = function(fromObj, toObj){
// 	$(fromObj).datepicker();
// 	$(fromObj).datepicker("option", "maxDate", $(toObj).val());
// 	$(fromObj).datepicker("option", "onClose", function(selectedDate) {
// 		$(toObj).datepicker("option", "minDate", selectedDate);
// 	});
//
// 	$(fromObj).prop('readonly', true);
// 	var fromBtn = document.createElement( 'button' );
// 	$(fromBtn).prop('type', 'button');
// 	$(fromBtn).addClass('btn');
// 	$(fromBtn).addClass('btn-icon');
// 	$(fromBtn).addClass('btn-calendar-client');
// 	$(fromObj).after(fromBtn);
//
//
// 	$(toObj).datepicker();
// 	$(toObj).datepicker("option", "minDate", $(toObj).val())
// 	$(toObj).datepicker("option", "onClose", function(selectedDate) {
// 		$(fromObj).datepicker("option", "maxDate", selectedDate);
// 	});
//
// 	$(toObj).prop('readonly', true);
// 	var toBtn = document.createElement( 'button' );
// 	$(toBtn).prop('type', 'button');
// 	$(toBtn).addClass('btn');
// 	$(toBtn).addClass('btn-icon');
// 	$(toBtn).addClass('btn-calendar-client');
// 	$(toObj).after(toBtn);
//
// 	$(fromBtn).on('click', function(){
// 		$(fromObj).datepicker("show");
// 	});
// 	$(toBtn).on('click', function(){
// 		$(toObj).datepicker("show");
// 	});
// };

// 함수명 : cm.datepickerClient(클라이언트 캘린더)
// 내 용 : Datepicker를 생성한다
// 인 자 : timeObj
// 반환값 : 없음
// 사용법
// cm.datepickerClient(timeObj)
// cm.datepickerClient = function(timeObj){
//
// 	$(timeObj).datepicker();
// 	$(timeObj).prop('readonly', true);
// 	var timeBtn = document.createElement( 'button' );
// 	$(timeBtn).prop('type', 'button');
// 	$(timeBtn).addClass('btn');
// 	$(timeBtn).addClass('btn-icon');
// 	$(timeBtn).addClass('btn-calendar-client');
// 	$(timeObj).after(timeBtn);
//
// 	$(timeBtn).on('click', function(){
// 		$(timeObj).datepicker("show");
// 	});
// };

// timepicker
cm.timepickerFromTo = function(fromObj,fromTime,toObj,toTime){
	$(fromObj).timepicker({
		timeFormat: 'HH:mm',
        interval: 10,
        minTime: '09',
        maxTime: '6:00pm',
        dynamic: false,
        dropdown: true,
        scrollbar: true,
        zindex:9998,
        change: function(time){
        	var toTime = $(toObj).timepicker('getTime');
        	if(toTime < time){
        		$(toObj).timepicker('setTime', time);
        	}
        	$(toObj).timepicker('option', 'minTime',time);
        }
	});

	$(toObj).timepicker({
		timeFormat: 'HH:mm',
		interval: 10,
		minTime: '09',
		maxTime: '6:00pm',
		dynamic: false,
		dropdown: true,
		scrollbar: true,
		zindex:9998,
		change: function(time){

        }
	});

	if(fromTime != '' && fromTime != null){
		$(toObj).timepicker('option', 'minTime',fromTime);
	}

	$(fromObj).prop('readonly', true);
	$(toObj).prop('readonly', true);
};

// el객체, 기본날짜 설정 여부
cm.datepicker = function(elObj, defaultDateFlag){
	$(elObj).datepicker();
	if($(elObj).val() === "" && defaultDateFlag){
		$(elObj).datepicker("setDate", new Date());
	}

	$(elObj).prop('readonly', true);
	var elBtn = document.createElement( 'button' );
	elBtn.innerText = '날짜선택';
	$(elBtn).prop('type', 'button');
	$(elBtn).addClass('btn-calendar');
	$(elObj).after(elBtn);

	$(elBtn).on('click', function(){
		$(elObj).datepicker("show");
	});
};

// 함수명 : cm.alert
// 내 용 : 공통 alert 컴포넌트
// 인 자 : options, callbackFnc
// 반환값 : 없음
// 사용법
// paramObj = {icon : success, title : '제목', text : '내용'}
// callbackFnc = 콜백함수
cm.alert = function(paramObj, callbackFnc){
	let defaultOption = {
		icon : 'success',
		title: '',
		text: '',
	};
	let options = {};
	if(typeof paramObj === 'string'){
		options = Object.assign(defaultOption, options);
		options.title = paramObj;
	}else if(typeof paramObj === 'object'){
		options = Object.assign(defaultOption, paramObj);
	}else{
		options = defaultOption;
	}

};

// 함수명 : cm.confirm
// 내 용 : 공통 confirm 컴포넌트
// 인 자 : options, callbackFnc
// 반환값 : 없음
// 사용법
// paramObj = {icon : success, title : '제목', text : '내용'}
// callbackFnc = 콜백함수
cm.confirm = function(paramObj, callbackFnc, cancelCallbackFnc){
	let defaultOption = {
		title: '',
		text: '',
		icon: 'warning',
		showCancelButton: true, // cancel버튼 보이기. 기본은 원래 없음
		confirmButtonColor: '#3085d6', // confrim 버튼 색깔 지정
		cancelButtonColor: '#d33', // cancel 버튼 색깔 지정
		confirmButtonText: '확인', // confirm 버튼 텍스트 지정
		cancelButtonText: '취소', // cancel 버튼 텍스트 지정
		reverseButtons: false, // 버튼 순서 거꾸로
	};

	let options = {};
	if(typeof paramObj === 'string'){
		options = Object.assign(defaultOption, options);
		options.title = paramObj;
	}else if(typeof paramObj === 'object'){
		options = Object.assign(defaultOption, paramObj);
	}else{
		options = defaultOption;
	}

};

//함수명 : cm.ajax
//내 용 : 공통 ajax 컴포넌트
//인 자 : paramObj, callbackFnc
//반환값 : 없음
//사용법
//paramObj = {url : /.../.../..do, data : $(paramObj.frm).serialize()}
//callbackFnc = 콜백함수
cm.ajax = function(paramObj, callbackFnc){

	// var csrfToken = $("meta[name='_csrf']").attr("content");
	// var csrfHeader = $("meta[name='_csrf_header']").attr("content");


	var contentType;
	var processData;
	var async = true;
	// 컨텐츠 타입
	if(paramObj.contentType === undefined){
		contentType = "application/x-www-form-urlencoded; charset=utf-8";
	}else{
		contentType = paramObj.contentType;
	}
	if(paramObj.processData === undefined){
		processData = true;
	}else{
		processData = paramObj.processData;
	}
	// 비동기 여부
	if(paramObj.async !== undefined){
		async = paramObj.async;
	}

	$.ajax({
		  url: paramObj.url,
		  type: 'POST',
		  async: async,
		  cache: true,
		  /*timeout: 3000,*/
		  data: paramObj.data !== undefined ? paramObj.data : {},
		  contentType: contentType,
		  processData: processData,
		  dataType: 'json',
		  beforeSend: function(xhr) {
			  // xhr.setRequestHeader(csrfHeader, csrfToken);
		    // XHR Header를 포함해서 HTTP Request를 하기전에 호출됩니다.
			  cm.fnLoading(true);	// 로딩 시작
		  },
		  success: function(data, status, xhr) {
		    // 정상적으로 응답 받았을 경우에는 success 콜백이 호출되게 됩니다.
		    // 이 콜백 함수의 파라미터에서는 응답 바디, 응답 코드 그리고 XHR 헤더를 확인할 수 있습니다.
			if(data && data.status === 'FAIL_AUTH'){
				cm.alert({title : '로그인이 필요한 서비스 입니다. 로그인페이지로 이동합니다.', icon: 'warning'}, function(){
					location.href = '/ua/ul/loginForm.do';
				});
				return;
			}
			if (typeof callbackFnc === 'function') {
				callbackFnc(data);
			}
		  },
		  error: function(xhr, status, error) {
		    // 응답을 받지 못하였다거나 정상적인 응답이지만 데이터 형식을 확인할 수 없기 때문에
		    // error 콜백이 호출될 수 있습니다.
		    // 예를 들어, dataType을 지정해서 응답 받을 데이터 형식을 지정하였지만,
		    // 서버에서는 다른 데이터형식으로 응답하면 error 콜백이 호출되게 됩니다.
			cm.alert({title : '요청처리를 실패하였습니다.', icon: 'warning'});
		  },
		  complete: function(xhr, status) {
		    // success와 error 콜백이 호출된 후에 반드시 호출됩니다.
		    // try - catch - finally의 finally 구문과 동일합니다.
			  cm.fnLoading(false);	// 로딩 종료
		  },
		});
};

//함수명 : cm.defaultAjax
//내 용 : 공통 ajax 컴포넌트
//인 자 : paramObj, callbackFnc
//반환값 : 없음
//사용법
//paramObj = {url : /.../.../..do, data : $(paramObj.frm).serialize()}
//callbackFnc = 콜백함수
cm.defaultAjax = function(paramObj, callbackFnc){

	// var csrfToken = $("meta[name='_csrf']").attr("content");
	// var csrfHeader = $("meta[name='_csrf_header']").attr("content");

	var contentType;
	var async = true;
	// 컨텐츠 타입
	if(paramObj.contentType === undefined){
		contentType = "application/x-www-form-urlencoded; charset=utf-8";
	}else{
		contentType = paramObj.contentType;
	}
	// 비동기 여부
	if(paramObj.async !== undefined){
		async = paramObj.async;
	}

	$.ajax({
		  url: paramObj.url,
		  type: 'POST',
		  async: async,
		  cache: true,
		  /*timeout: 3000,*/
		  data: paramObj.data !== undefined ? paramObj.data : {},
		  contentType: contentType,
		  dataType: 'json',
		  beforeSend: function(xhr) {
			  // xhr.setRequestHeader(csrfHeader, csrfToken);
		    // XHR Header를 포함해서 HTTP Request를 하기전에 호출됩니다.
		  },
		  success: function(data, status, xhr) {
		    // 정상적으로 응답 받았을 경우에는 success 콜백이 호출되게 됩니다.
		    // 이 콜백 함수의 파라미터에서는 응답 바디, 응답 코드 그리고 XHR 헤더를 확인할 수 있습니다.
			if (typeof callbackFnc === 'function') {
				callbackFnc(data);
			}
		  },
		  error: function(xhr, status, error) {
		    // 응답을 받지 못하였다거나 정상적인 응답이지만 데이터 형식을 확인할 수 없기 때문에
		    // error 콜백이 호출될 수 있습니다.
		    // 예를 들어, dataType을 지정해서 응답 받을 데이터 형식을 지정하였지만,
		    // 서버에서는 다른 데이터형식으로 응답하면 error 콜백이 호출되게 됩니다.
		  },
		  complete: function(xhr, status) {
		    // success와 error 콜백이 호출된 후에 반드시 호출됩니다.
		    // try - catch - finally의 finally 구문과 동일합니다.
		  },
		})
};

//함수명 : cm.fileAjax
//내 용 : 파일 다운로드 ajax 컴포넌트
//인 자 : paramObj, callbackFnc
//반환값 : 없음
//사용법
//paramObj = {url : /.../.../..do, data : $(paramObj.frm).serialize()}
//callbackFnc = 콜백함수
// cm.fileAjax = function(paramObj){
//
// 	var csrfToken = $("meta[name='_csrf']").attr("content");
// 	var csrfHeader = $("meta[name='_csrf_header']").attr("content");
//
// 	var async = true;
// 	// 컨텐츠 타입
// 	if(paramObj.contentType === undefined){
// 		contentType = "application/x-www-form-urlencoded; charset=utf-8";
// 	}
// 	// 비동기 여부
// 	if(paramObj.async !== undefined){
// 		async = paramObj.async;
// 	}
//
// 	$.ajax({
// 		  url: paramObj.url,
// 		  type: 'POST',
// 		  data: paramObj.data !== undefined ? paramObj.data : {},
// 		  async: async,
// 	      xhrFields: {
// 	          responseType: 'blob'
// 	      },
// 		  beforeSend: function(xhr) {
// 				xhr.setRequestHeader(csrfHeader, csrfToken);
// 		  },
//      	  success:function(data,status,xhr){
// 		    let contentDisposition = xhr.getResponseHeader('Content-Disposition');
//
// 		    console.log(xhr);
//
// 		    if (data && contentDisposition && contentDisposition.indexOf('attachment') !== -1) {
// 		    	var filename = contentDisposition.split('filename*=UTF-8\'\'')[1] || contentDisposition.split('filename=')[1];
// 		    	filename = decodeURIComponent(filename).replace(/"/g, '');
//
// 		        let downLink = document.createElement('a'); // 태그 상성
// 		        let url = window.URL.createObjectURL(data); // url 생성
// 		        downLink.href = url;
//
// 		        downLink.download = filename; // 파일명 설정
//
// 		        document.body.append(downLink);
//
// 		        downLink.click();
// 		        downLink.remove();
// 		        window.URL.revokeObjectURL(downLink); // url 해제
// 		    }
// 		},
// 		error:function(xhr){
// 		    if (xhr.status === 403) {
// 		        alert("권한이 없습니다.");
// 		    } else if (xhr.status === 404) {
// 		        alert("파일이 존재하지 않습니다.");
// 		    } else if (xhr.status === 302) {
// 		        alert("오류가 발생하였습니다. 관리자에게 문의 바랍니다.");
// 		    }else{
// 				alert("오류가 발생하였습니다. 관리자에게 문의 바랍니다.");
// 			}
// 		}
// 	});
// };

cm.valid = function(validObj){
	let validFlag = true;
	let errObj = {};
	if(validObj && typeof validObj === 'object' && validObj.length > 0){
		$.each(validObj, function(i, v){
			var el = $(v.frm).find('[name="'+v.name+'"]');
			if(el && v.isRequired){
				if($.trim(el.val()) === ''){
					let title = v.title !== undefined ? v.title : el.attr('title');
					errObj.msg = title + '은(는) 필수입니다.';
					errObj.obj = v;
					validFlag = false;
					return false;
				}
			}

			if(el && v.minLength){
				if($.trim(el.val()) === '' || el.val().length < v.minLength){
					let title = v.title !== undefined ? v.title : el.attr('title');
					errObj.msg = title + '은(는) ' + v.minLength + '자 이상 입력해야 합니다.';
					errObj.obj = v;
					validFlag = false;
					return false;
				}
			}

			if(el && v.maxLength){
				if($.trim(el.val()) === '' || el.val().length > v.maxLength){
					let title = v.title !== undefined ? v.title : el.attr('title');
					errObj.msg = title + '은(는) ' + v.minLength + '자까지 입력 가능 합니다.';
					errObj.obj = v;
					validFlag = false;
					return false;
				}
			}
		});
	}

	if(!validFlag){
		var focusObj = errObj.obj;
		$(focusObj.frm).find('[name="'+focusObj.name+'"]').focus();
		cm.alert({title : errObj.msg, icon: 'warning'});
	}

	return validFlag;
};

//함수명 : cm.numberKeypress
//내 용 : 공통 ajaxSave 컴포넌트
//인 자 : event
//반환값 : 없음
//사용법
//onkeypress = "return cm.numberKeypress(event);"
cm.numberKeypress = function(e){
	var keyValue = event.keyCode;
	if( ((keyValue >= 48) && (keyValue <= 57)) ) return true;
	else return false;
};

cm.numberKeyup = function(e) {
	var regExp = /[^0-9]/g;
	var ele = e.target;
	if (regExp.test(ele.value)) {
		ele.value = ele.value.replace(regExp, '');
	}
};

cm.nullEscape = function(str){
	if(!str || str === null || str.toString().toLowerCase() === 'null'){
		if(typeof str === 'number'){
			return '0';
		}else{
			return '';
		}
	}else{
		return str;
	}
};

cm.fnCmMoveMenu = function(el, menuId){
	if($(el).attr('href') && $(el).attr('href').indexOf('.do') > 0){	// 접속 로그 쌓기
		cm.ajax({url : ctx + '/com/sicis/cm/log/saveCntnLog.do', data : {menuId : menuId}});
	}

	document.location.href = $(el).attr('href');
};

// 접속한 도메인 정보를 리턴한다.
cm.fnDefaultDomain = function(){
	var rtnDomain = getContextPath();
	var domainInfo = JSON.parse(sessionStorage.getItem(sessionStorage.getItem('active')));
	if(domainInfo.ctx) rtnDomain = domainInfo.domain + domainInfo.ctx;
	return rtnDomain;
};

// 로딩바
cm.fnLoading = function(flag){
	if(flag){
		$(".loading-container").show();
	}else{
		$(".loading-container").hide();
	}

}

// 전화번호 검증
cm.fnCttcValid = function(str){
	var regPhone = /^01([0|1|6|7|8|9])?([0-9]{7,8})$/;
	if(!regPhone.test(str)) return false;
	return true;
};

// 생년월일 검증
cm.fnBrthdyValid = function(dateStr){
	/*var regBrthdy = /^(19[0-9][0-9]|20\d{2})(0[0-9]|1[0-2])(0[1-9]|[1-2][0-9]|3[0-1])$/;
	if(!regBrthdy.test(str)) return false;
	return true;*/

	var year = Number(dateStr.substr(0,4)); // 입력한 값의 0~4자리까지 (연)
	var month = Number(dateStr.substr(4,2)); // 입력한 값의 4번째 자리부터 2자리 숫자 (월)
	var day = Number(dateStr.substr(6,2)); // 입력한 값 6번째 자리부터 2자리 숫자 (일)
	var today = new Date(); // 날짜 변수 선언
	var yearNow = today.getFullYear(); // 올해 연도 가져옴

	if (dateStr.length === 8) {
	// 연도의 경우 1900 보다 작거나 yearNow 보다 크다면 false를 반환합니다.
		if (1900 > year || year > yearNow){
			return false;
		} else if (month < 1 || month > 12) {
			return false;
		} else if (day < 1 || day > 31) {
			return false;
		} else if ((month==4 || month==6 || month==9 || month==11) && day==31) {
			return false;
		} else if (month == 2) {

			var isleap = (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0));
			if (day>29 || (day==29 && !isleap)) {
				return false;
			} else {
				return true;
			} //end of if (day>29 || (day==29 && !isleap))
		} else {
			return true;
		}//end of if
	}
	else {
		//1.입력된 생년월일이 8자 초과할때 :  auth:false
		return false;
	}
};

//위,경도의  DMS(도분초) 변환
cm.getValueDMS = function(ddVAlue) {

	if(isNaN(parseInt(ddVAlue))) return '-';

	var dValue = parseInt(ddVAlue);
	var mValue = parseInt((ddVAlue - dValue) * 60);
	var sValue = ((ddVAlue - dValue) * 60 - mValue) * 60;

	return dValue + '° ' + mValue + '\' ' + sValue.toFixed(4) + '" ';
};

// 두 지점 사이의 거리 계산
cm.getDistance = function(lat1, lon1, lat2, lon2) {
    if ((lat1 == lat2) && (lon1 == lon2))
        return 0;

    var radLat1 = Math.PI * lat1 / 180;
    var radLat2 = Math.PI * lat2 / 180;
    var theta = lon1 - lon2;
    var radTheta = Math.PI * theta / 180;
    var dist = Math.sin(radLat1) * Math.sin(radLat2) + Math.cos(radLat1) * Math.cos(radLat2) * Math.cos(radTheta);
    if (dist > 1)
        dist = 1;

    dist = Math.acos(dist);
    dist = dist * 180 / Math.PI;
    dist = dist * 60 * 1.1515 * 1.609344 * 1000;
    if (dist < 100) dist = Math.round(dist / 10) * 10;
    else dist = Math.round(dist / 100) * 100;

    if (dist >= 1000) {
    	dist = (Math.round(dist / 1000 * 100) / 100) + ' ' + 'km';
    } else {
    	dist = Math.round(dist) + ' ' + 'm';
    }

    return dist;
};

//두 지점 사이의 거리 계산 ( 미터 )
cm.getDistanceMeter = function(lat1, lon1, lat2, lon2) {
    if ((lat1 == lat2) && (lon1 == lon2))
        return 0;

    var radLat1 = Math.PI * lat1 / 180;
    var radLat2 = Math.PI * lat2 / 180;
    var theta = lon1 - lon2;
    var radTheta = Math.PI * theta / 180;
    var dist = Math.sin(radLat1) * Math.sin(radLat2) + Math.cos(radLat1) * Math.cos(radLat2) * Math.cos(radTheta);
    if (dist > 1)
        dist = 1;

    dist = Math.acos(dist);
    dist = dist * 180 / Math.PI;
    dist = dist * 60 * 1.1515 * 1.609344 * 1000;
    if (dist < 100) dist = Math.round(dist / 10) * 10;
    else dist = Math.round(dist / 100) * 100;


    dist = Math.round(dist);

    return dist;
};

// 공백 하이픈 처리
cm.nullToHyphen = function(str){
	if(str){
		return str;
	}else{
		return '-';
	}
}

//공통파일모달
//매개변수로 파일 Id와 모달창 title을 받는다.
// cm.fileModal = function(title,fileId){
// 	cm.ajax(
// 		{
// 			url:'/cc/fm/selectFileListAjax.do',
// 			data:{
// 				fileId : fileId,
// 			},
// 		},
// 		function(result){
// 			if(result != null && result != undefined){
// 				let fileList = result.fileList;
// 				let fileListHtml = '';
//
// 				fileList.forEach((val)=>{
// 					fileListHtml += `
// 						<li style="
// 							cursor:pointer;
// 							padding:2.4rem;
// 							background:#fff;
// 							width:100%;
// 							justify-content:flex-start;
// 							border:1px solid #3d86dc;
// 							border-radius:.5rem"
// 							onclick="fnFileDownload('${val.fileId}', '${val.fileSn}')"
// 						>
// 			                <span class="icon-doc row ${val.fileExt}" style="justify-content: flex-start !important;">
// 			                    ${val.atchFileNm}
// 			                </span>
// 			            </li>
// 					`
// 				})
//
// 				let html = `
// 			    <article class="modal-wrap modal layerpop2 fileCm" style="display:flex">
// 			      <div class="layerpop-container">
// 			        <header class="modal-header">
// 			        	<!-- 타이틀 -->
// 			          <h2 class="title-lv2" style="color:#fff;">${title}</h2>
// 			          <button type="button" class="btn btn-close">닫기</button>
// 			        </header>
// 			        <section class="modal-body">
// 			          <!--contxt Start -->
// 			          <div class="contxt">
// 							<ul class="attach-list">
// 								${fileListHtml}
// 							</ul>
// 			          </div>
// 			          <!--contxt end-->
// 			        </section>
// 			      </div>
// 			    </article>
// 			    <script>
// 			    	//파일 다운로드
// 					function fnFileDownload(fileId,fileSn){
//
// 				       if(!confirm("첨부파일 다운로드를 하시겠습니까?")){
// 					          return
// 					   }
//
// 						cm.fileAjax({
// 							url:'/cc/fm/fileDownload.do',
// 							//임시
// 							data:{
// 								fileId : fileId,
// 								fileSn : fileSn
// 							}
// 						});
// 					}
// 			    </script>
// 				`
// 				//모달을 html에 추가한다
// 				$("body").append(html);
//
// 				//모달닫기
// 				$(".btn-close").on("click",function(){
// 					$(".fileCm").remove();
// 				})
// 			}
// 		}
// 	);
// }

// 숫자 사이 ,
cm.toLocalString = function(num, locales, option){
	locales = typeof locales === 'undefined' ? 'ko-KR' : locales;
	return typeof option === 'undefined' ? num.toLocaleString(locales) : num.toLocaleString(locales, option);

}

// 함수명 : cm.getFullResourceName
// 내 용 : IoT_Platform resource의 약어를 전체 용어로 변경
// 인 자 : shortName
// 반환값 : fullName
// 사용법
// cm.getFullResourceName(shortName)
cm.getFullResourceName = function(shortName) {
	let result = '';
	switch (shortName) {
		case "acpi":
			result = "accessControlPolicyIDs";
			break;
		case "aa":
			result = "announcedAttribute";
			break;
		case "at":
			result = "announceTo";
			break;
		case "ct":
			result = "creationTime";
			break;
		case "et":
			result = "expirationTime";
			break;
		case "lbl":
			result = "labels";
			break;
		case "lt":
			result = "lastModifiedTime";
			break;
		case "pi":
			result = "parentID";
			break;
		case "ri":
			result = "resourceID";
			break;
		case "ty":
			result = "resourceType";
			break;
		case "st":
			result = "stateTag";
			break;
		case "rn":
			result = "resourceName";
			break;
		case "pv":
			result = "privileges";
			break;
		case "pvs":
			result = "selfPrivileges";
			break;
		case "api":
			result = "App-ID";
			break;
		case "aei":
			result = "AE-ID";
			break;
		case "apn":
			result = "appName";
			break;
		case "poa":
			result = "pointOfAccess";
			break;
		case "or":
			result = "ontologyRef";
			break;
		case "nl":
			result = "nodeLink";
			break;
		case "cr":
			result = "creator";
			break;
		case "mni":
			result = "maxNrOfInstances";
			break;
		case "mbs":
			result = "maxByteSize";
			break;
		case "mia":
			result = "maxInstanceAge";
			break;
		case "cni":
			result = "currentNrOfInstances";
			break;
		case "cbs":
			result = "currentByteSize";
			break;
		case "li":
			result = "locationID";
			break;
		case "cnf":
			result = "contentInfo";
			break;
		case "cs":
			result = "contentSize";
			break;
		case "pc":
			result = "primitiveContent";
			break;
		case "con":
			result = "content";
			break;
		case "cst":
			result = "cseType";
			break;
		case "csi":
			result = "CSE-ID";
			break;
		case "srt":
			result = "supportedResourceType";
			break;
		case "ncp":
			result = "notificationCongestionPolicy";
			break;
		case "sr":
			result = "source";
			break;
		case "tg":
			result = "target";
			break;
		case "ls":
			result = "lifespan";
			break;
		case "ec":
			result = "eventCat";
			break;
		case "dmd":
			result = "deliveryMetaData";
			break;
		case "arq":
			result = "aggregatedRequest";
			break;
		case "evi":
			result = "eventID";
			break;
		case "evs":
			result = "evenStart";
			break;
		case "eve":
			result = "eventEnd";
			break;
		case "opt":
			result = "operationType";
			break;
		case "ds":
			result = "dataSize";
			break;
		case "exs":
			result = "execStatus";
			break;
		case "exr":
			result = "execResult";
			break;
		case "exd":
			result = "execDisable";
			break;
		case "ext":
			result = "execTarget";
			break;
		case "exm":
			result = "execMode";
			break;
		case "exf":
			result = "execFrequency";
			break;
		case "exy":
			result = "execDelay";
			break;
		case "exn":
			result = "execNumber";
			break;
		case "exra":
			result = "execReqArgs";
			break;
		case "exe":
			result = "execEnable";
			break;
		case "mt":
			result = "memberType";
			break;
		case "cnm":
			result = "currentNrOfMembers";
			break;
		case "mnm":
			result = "maxNrOfMembers";
			break;
		case "mid":
			result = "memberIDs";
			break;
		case "macp":
			result = "membersAccessControlPolicyIDs";
			break;
		case "mtv":
			result = "memberTypeValidated";
			break;
		case "csy":
			result = "consistencyStrategy";
			break;
		case "gn":
			result = "groupName";
			break;
		case "los":
			result = "locationSource";
			break;
		case "lou":
			result = "locationUpdatePeriod";
			break;
		case "lot":
			result = "locationTargetId";
			break;
		case "lor":
			result = "locationServer";
			break;
		case "loi":
			result = "locationContainerID";
			break;
		case "lon":
			result = "locationContainerName";
			break;
		case "lost":
			result = "locationStatus";
			break;
		case "svr":
			result = "serviceRoles";
			break;
		case "dc":
			result = "description";
			break;
		case "cmt":
			result = "cmdType";
			break;
		case "mgd":
			result = "mgmtDefinition";
			break;
		case "obis":
			result = "objectIDs";
			break;
		case "obps":
			result = "objectPaths";
			break;
		case "ni":
			result = "nodeID";
			break;
		case "hcl":
			result = "hostedCSELink";
			break;
		case "cb":
			result = "CSEBase";
			break;
		case "mei":
			result = "M2M-Ext-ID";
			break;
		case "tri":
			result = "Trigger-Recipient-ID";
			break;
		case "rr":
			result = "requestReachability";
			break;
		case "og":
			result = "originator";
			break;
		case "mi":
			result = "metaInformation";
			break;
		case "rs":
			result = "requestStatus";
			break;
		case "ol":
			result = "operationResult";
			break;
		case "opn":
			result = "operation";
			break;
		case "rid":
			result = "requestID";
			break;
		case "se":
			result = "scheduleElement";
			break;
		case "di":
			result = "deviceIdentifier";
			break;
		case "rlk":
			result = "ruleLinks";
			break;
		case "sci":
			result = "statsCollectID";
			break;
		case "cei":
			result = "collectingEntityID";
			break;
		case "cdi":
			result = "collectedEntityID";
			break;
		case "ss":
			result = "devStatus";
			break;
		case "srs":
			result = "statsRuleStatus";
			break;
		case "sm":
			result = "statModel";
			break;
		case "cp":
			result = "collectPeriod";
			break;
		case "enc":
			result = "eventNotificationCriteria";
			break;
		case "exc":
			result = "expirationCounter";
			break;
		case "nu":
			result = "notificationURI";
			break;
		case "gpi":
			result = "groupID";
			break;
		case "bn":
			result = "batchNotify";
			break;
		case "rl":
			result = "rateLimit";
			break;
		case "psn":
			result = "preSubscriptionNotify";
			break;
		case "pn":
			result = "pendingNotification";
			break;
		case "nsp":
			result = "notificationStoragePriority";
			break;
		case "ln":
			result = "latestNotify";
			break;
		case "nct":
			result = "notificationContentType";
			break;
		case "nec":
			result = "notificationEventCat";
			break;
		case "su":
			result = "subscriberURI";
			break;
		case "vr":
			result = "version";
			break;
		case "url":
			result = "URL";
			break;
		case "ud":
			result = "update";
			break;
		case "uds":
			result = "updateStatus";
			break;
		case "in":
			result = "install";
			break;
		case "un":
			result = "uninstall";
			break;
		case "ins":
			result = "installStatus";
			break;
		case "act":
			result = "activate";
			break;
		case "dea":
			result = "deactivate";
			break;
		case "acts":
			result = "activeStatus";
			break;
		case "mma":
			result = "memAvailable";
			break;
		case "mmt":
			result = "memTotal";
			break;
		case "ant":
			result = "areaNwkType";
			break;
		case "ldv":
			result = "listOfDevices";
			break;
		case "dvd":
			result = "devId";
			break;
		case "dvt":
			result = "devType";
			break;
		case "awi":
			result = "areaNwkId";
			break;
		case "sli":
			result = "sleepInterval";
			break;
		case "sld":
			result = "sleepDuration";
			break;
		case "lnh":
			result = "listOfNeighbors";
			break;
		case "btl":
			result = "batteryLevel";
			break;
		case "bts":
			result = "batteryStatus";
			break;
		case "dlb":
			result = "deviceLabel";
			break;
		case "man":
			result = "manufacturer";
			break;
		case "mod":
			result = "model";
			break;
		case "dty":
			result = "deviceType";
			break;
		case "fwv":
			result = "fwVersion";
			break;
		case "swv":
			result = "swVersion";
			break;
		case "hwv":
			result = "hwVersion";
			break;
		case "can":
			result = "capabilityName";
			break;
		case "att":
			result = "attached";
			break;
		case "cas":
			result = "capabilityActionStatus";
			break;
		case "ena":
			result = "enable";
			break;
		case "dis":
			result = "disable";
			break;
		case "cus":
			result = "currentState";
			break;
		case "rbo":
			result = "reboot";
			break;
		case "far":
			result = "factoryReset";
			break;
		case "lgt":
			result = "logTypeId";
			break;
		case "lgd":
			result = "logData";
			break;
		case "lgs":
			result = "logActionStatus";
			break;
		case "lgst":
			result = "logStatus";
			break;
		case "lga":
			result = "logStart";
			break;
		case "lgo":
			result = "logStop";
			break;
		case "fwnnam":
			result = "firmwareNames";
			break;
		case "swn":
			result = "softwareName";
			break;
		case "cpn":
			result = "cmdhPolicyName";
			break;
		case "cmlk":
			result = "mgmtLink";
			break;
		case "acmlk":
			result = "activeCmdhPolicyLink";
			break;
		case "od":
			result = "order";
			break;
		case "dev":
			result = "defEcValue";
			break;
		case "ror":
			result = "requestOrigin";
			break;
		case "rct":
			result = "requestContext";
			break;
		case "rctn":
			result = "requestContextNotification";
			break;
		case "rch":
			result = "requestCharacteristics";
			break;
		case "aecs":
			result = "applicableEventCategories";
			break;
		case "aec":
			result = "applicableEventCategory";
			break;
		case "dqet":
			result = "defaultRequestExpTime";
			break;
		case "dset":
			result = "defaultResultExpTime";
			break;
		case "doet":
			result = "defaultOpExecTime";
			break;
		case "drp":
			result = "defaultRespPersistence";
			break;
		case "dda":
			result = "defaultDelAggregation";
			break;
		case "lec":
			result = "limitsEventCategory";
			break;
		case "lqet":
			result = "limitsRequestExpTime";
			break;
		case "lset":
			result = "limitsResultExpTime";
			break;
		case "loet":
			result = "limitsOpExecTime";
			break;
		case "lrp":
			result = "limitsRespPersistence";
			break;
		case "lda":
			result = "limitsDelAggregation";
			break;
		case "ttn":
			result = "targetNetwork";
			break;
		case "mrv":
			result = "minReqVolume";
			break;
		case "bop":
			result = "backOffParameters";
			break;
		case "ohc":
			result = "otherConditions";
			break;
		case "mbfs":
			result = "maxBufferSize";
			break;
		case "sgp":
			result = "storagePriority";
			break;
		case "apci":
			result = "applicableCredIDs";
			break;
		case "aai":
			result = "allowedApp-IDs";
			break;
		case "aae":
			result = "allowedAEs";
			break;
		case "rsp":
			result = "responsePrimitive";
			break;
		case "dsp":
			result = "descriptor";
			break;
		case "dcrp":
			result = "descriptorRepresenation";
			break;
		case "soe":
			result = "semanticOpExec";
			break;
		case "rels":
			result = "relatedSemantics";
			break;
		case "pei":
			result = "periodicInterval";
			break;
		case "mdd":
			result = "missingDataDetect";
			break;
		case "mdn":
			result = "missingDataMaxNr";
			break;
		case "mdlt":
			result = "missingDataList";
			break;
		case "mdc":
			result = "missingDataCurrentNr";
			break;
		case "mdt":
			result = "missingDataDetectTimer";
			break;
		case "dgt":
			result = "dataGenerationTime";
			break;
		case "sqn":
			result = "sequenceNr";
			break;
		case "sid":
			result = "sessionID";
			break;
		case "soid":
			result = "sessionOriginatorID";
			break;
		case "stid":
			result = "SessionTargetID";
			break;
		case "asd":
			result = "acceptedSessionDescription";
			break;
		case "osd":
			result = "offeredSessionDescriptions";
			break;
		case "sst":
			result = "sessionState";
			break;
		case "crb":
			result = "createdBefore";
			break;
		case "cra":
			result = "createdAfter";
			break;
		case "ms":
			result = "modifiedSince";
			break;
		case "us":
			result = "unmodifiedSince";
			break;
		case "sts":
			result = "stateTagSmaller";
			break;
		case "stb":
			result = "stateTagBigger";
			break;
		case "exb":
			result = "expireBefore";
			break;
		case "exa":
			result = "expireAfter";
			break;
		case "sza":
			result = "sizeAbove";
			break;
		case "szb":
			result = "sizeBelow";
			break;
		case "cty":
			result = "contentType";
			break;
		case "lim":
			result = "limit";
			break;
		case "ofst":
			result = "offset";
			break;
		case "lvl":
			result = "level";
			break;
		case "atr":
			result = "attribute";
			break;
		case "net":
			result = "notificationEventType";
			break;
		case "om":
			result = "operationMonitor";
			break;
		case "rep":
			result = "representation";
			break;
		case "fu":
			result = "filterUsage";
			break;
		case "ect":
			result = "eventCatType";
			break;
		case "ecn":
			result = "eventCatNo";
			break;
		case "num":
			result = "number";
			break;
		case "dur":
			result = "duration";
			break;
		case "sgn":
			result = "notification";
			break;
		case "nev":
			result = "notificationEvent";
			break;
		case "vrq":
			result = "verificationRequest";
			break;
		case "sud":
			result = "subscriptionDeletion";
			break;
		case "sur":
			result = "subscriptionReference";
			break;
		case "nfu":
			result = "notificationForwardingURI";
			break;
		case "op":
			result = "operation";
			break;
		case "aci":
			result = "accessId";
			break;
		case "msd":
			result = "MSISDN";
			break;
		case "acn":
			result = "action";
			break;
		case "sus":
			result = "status";
			break;
		case "ch":
			result = "childResource";
			break;
		case "acr":
			result = "accessControlRule";
			break;
		case "acor":
			result = "accessControlOriginators";
			break;
		case "acop":
			result = "accessControlOperations";
			break;
		case "acco":
			result = "accessControlContexts";
			break;
		case "actw":
			result = "accessControlWindow";
			break;
		case "acip":
			result = "accessControlIpAddresses";
			break;
		case "ipv4":
			result = "ipv4Addresses";
			break;
		case "ipv6":
			result = "ipv6Addresses";
			break;
		case "aclr":
			result = "accessControlLocationRegion";
			break;
		case "accc":
			result = "countryCode";
			break;
		case "accr":
			result = "circRegion";
			break;
		case "nm":
			result = "name";
			break;
		case "val":
			result = "value";
			break;
		case "typ":
			result = "type";
			break;
		case "mnn":
			result = "maxNrOfNotify";
			break;
		case "tww":
			result = "timeWindow";
			break;
		case "sce":
			result = "scheduleEntry";
			break;
		case "agn":
			result = "aggregatedNotification";
			break;
		case "atrl":
			result = "attributeList";
			break;
		case "agr":
			result = "aggregatedResponse";
			break;
		case "uril":
			result = "URIList";
			break;
		case "any":
			result = "anyArg";
			break;
		case "ftyp":
			result = "fileType";
			break;
		case "unm":
			result = "username";
			break;
		case "pwd":
			result = "password";
			break;
		case "fsi":
			result = "filesize";
			break;
		case "tgf":
			result = "targetFile";
			break;
		case "dss":
			result = "delaySeconds";
			break;
		case "surl":
			result = "successURL";
			break;
		case "stt":
			result = "startTime";
			break;
		case "cpt":
			result = "completeTime";
			break;
		case "uuid":
			result = "UUID";
			break;
		case "eer":
			result = "executionEnvRef";
			break;
		case "rst":
			result = "reset";
			break;
		case "uld":
			result = "upload";
			break;
		case "dld":
			result = "download";
			break;
		case "swin":
			result = "softwareInstall";
			break;
		case "swup":
			result = "softwareUpdate";
			break;
		case "swun":
			result = "softwareUninstall";
			break;
		case "tcop":
			result = "tracingOption";
			break;
		case "tcin":
			result = "tracingInfo";
			break;
		case "rtv":
			result = "responseTypeValue";
			break;
	}
	return result;
}
