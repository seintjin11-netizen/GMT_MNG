//브라우저 체크
let agent = navigator.userAgent.toLowerCase()

if ((navigator.appName == 'Netscape' && navigator.userAgent.search('Trident') != -1) || agent.indexOf('msie') != -1) {
	console.log('IE 브라우저')
} else if (agent.indexOf('chrome') != -1) {
	if (agent.indexOf('edg') != -1) {
		console.log('Edge 브라우저')
	} else {
		console.log('크롬 브라우저')
	}
} else if (agent.indexOf('firefox') != -1) {
	console.log('FireFox')
}

//windows size
let delay = 300
let timer = null

let windowSize = window.innerWidth

console.log('- Default Window Size:', windowSize)

// 레이어팝업 함수  // 파라미터(팝업창 클래스, 실행버튼 클래스)
function modalpopUp(anypop, popBtn) {
	const popcloseBtn = anypop.find('.btn-close')

	//btn position
	let btnPositon = popBtn

	//popup reset
	anypop.hide().addClass('off')
	popBtn.addClass('off')

	// popup open
	popBtn.on('click', function () {
		// 모달을 열 때 모든 인풋 값을 초기화한다.
		$('.modal-body input[type="text"], .modal-body input[type="number"]').val('');

		if (popBtn.hasClass('on')) {
			popBtn.addClass('off').removeClass('on')
			anypop.fadeOut()
		} else {
			popBtn.addClass('on').removeClass('off')
			anypop.attr('tabindex', 0).fadeIn().focus()
		}
		// web page scroll lock on
		$('body').addClass('scrollLock')
	})

	// popup close
	popcloseBtn.on('click', function () {
		anypop.fadeOut().addClass('off')
		popBtn.removeClass('on').addClass('off')

		// web page scroll lock off
		$('body').removeClass('scrollLock')

		btnPositon.focus()
	})
}
// table modal
function dataModal(modal) {
	const ModalClose = modal.find('.btn-close')

	modal.fadeIn()

	ModalClose.on('click', function () {
		modal.fadeOut()
	})
}

//윈도우 팝업 함수 // 파라미터(경로, 팝업 이름, 옵션)
function openWindowPop(url, name, width, height) {
	var options = 'top=0, left=0, width=' + width + ', height=' + height + ', status=no, menubar=no, toolbar=no, resizable=no'
	window.open(url, name, options)
}

//thumnail list
// function thumnailList(thumnail) {
// 	let item = thumnail.find('.link-item')
// 	let itemSelected = thumnail.find('li.selected').length
// 	console.log(itemSelected)
// 	//click event
// 	item.on('click', function (itemSelected) {
// 		if (itemSelected) {
// 			$(this).parent().siblings().removeClass('selected')
// 			$(this).parent().addClass('selected')
// 			return false
// 		} else if (itemSelected == 0) {
// 			$(this).parent().addClass('selected')
// 			return false
// 		}
// 	})
// }

//LNB 3depth check
// LNB 3depth 유무 체크 변수
let lnb3DepChk = $('.lnb').find('.lnb-ul').length
// LNB 2depth 갯수 체크
let lnb2DepEaChk = $('.lnb').find(' > li').length

function lnbSizeCheck(lnb3DepChk, lnb2DepEaChk, windowSize) {
	//LNB PC ver
	if (windowSize > 1024) {
		console.log('PC LNB')
		$('.lnb').removeClass('lnb-lv3')

		if (lnb3DepChk >= 1) {
			$('.lnb').addClass('lnb-lv2')
			console.log('LNB-PC')
		} else if (lnb3DepChk == 0) {
			$('.lnb').removeClass('lnb-lv2', 'lnb-lv3')
			console.log('LNB-PC-NONE')
		}
	}

	//LNB mobile ver
	else if (windowSize <= 1024) {
		//LNB mobile ver
		console.log('Mobile LNB')

		// 모바일 3epth 유무 check
		if (lnb3DepChk >= 1) {
			console.log('Mobile LNB - 3depth ON')

			$('.lnb').addClass('lnb-lv2')
		} else if (lnb3DepChk == 0) {
			console.log('Mobile LNB - 3depth OFF')
			$('.lnb').removeClass('lnb-lv2', 'lnb-lv3')
		}

		// 모바일 2depth 4개 이상일 경우
		if (lnb3DepChk >= 1 && lnb2DepEaChk > 4) {
			console.log('Mobile LNB - 2Depth 2-row + 3depth ON')
			$('.lnb').removeClass('lnb-lv2')
			$('.lnb').addClass('lnb-lv3')
		}
	}
}

$(function () {
	//default LNB addclass 실행 // LNB 3depth 유무, 2뎁스 갯수 체크 // 윈도우사이즈 체크
	lnbSizeCheck(lnb3DepChk, lnb2DepEaChk, windowSize)

	//1depth menu active
	let menucntLv1 = 0
	$('.gnb > li').on('mouseenter keyup', function (e) {
		$(this).siblings().removeClass('active')
		$(this).addClass('active')
		menucntLv1++
		if (e.key == 'Tab' || e.keyCode == '9') {
			$(this).siblings().removeClass('active')
			$(this).addClass('active')
			menucntLv1++
		}
	})
	$('.gnb').on('mouseleave', function () {
		$(this).find('li').removeClass('active')
		menucntLv1 = 0
	})

	$('.gnb li:last-child > .gnb-ul> li:last-child').on('focusout', function () {
		$('.gnb').find('li').removeClass('active')
		menucntLv1 = 0
	})

	// Main Tab
	$('.maintab-wrap').each(function () {
		const mainTab = $(this).children('.maintab')
		const mainTabBtn = mainTab.children('li')
		const tabConBox = $(this).children('.tabcontents').children('.tabcon')

		// mainTab.addClass('activeTab')

		mainTabBtn.on('click focusin', function () {
			console.log($(this))

			//변수 할당
			let current = mainTabBtn.index($(this))

			//Tab Reset
			mainTabBtn.removeClass('active')
			tabConBox.removeClass('active')

			//Click Tab, Tab Con Active
			$(this).addClass('active')
			tabConBox.eq(current).addClass('active')
		})
	})

	//페이지 위로 버튼 : Scroll Top 구현
	$('.goTop').on('click', function () {
		$('html, body').animate({ scrollTop: 1 }, 400)
		return false
	})

	// FAQ toggle
	$('.faq-list > li').on('click', function () {
		var faqA = $(this).find('.faq-a')
		$(this).toggleClass('active')
		faqA.slideToggle('fast')
	})

	// Grid mobile responsive line addclass :: 그리드 모바일 버전 일때 2열 컬럼 이상이면 오른쪽에 라인 추가 클래스
	$('.m-row').each(function () {
		let m_row = $(this).children()
		// 1행 2개 이상시 열추가
		if (m_row.length >= 2) {
			$(this).children().addClass('m-r-line')
			$(this).children().last().removeClass('m-r-line')
		}
		// 1행 2개 이상 이지만 각 행으로 출력시 중간 선 클래스 삭제
		if (m_row.hasClass('m-w100')) {
			$(this).children().removeClass('m-r-line')
		}
	})

	// 콘텐츠 접기 펼치기
	const btnFold = $('.btn-fold')
	const optConbox = $('.optConbox')

	for (let i = 0; i < btnFold.length; i++) {
		btnFold.eq(i).on('click', function () {
			console.log($(this))
			if ($(this).text() == '접기') {
				$(this).text('펼치기')
			} else {
				$(this).text('접기')
			}
			$(this).toggleClass('btn-unfold')
			optConbox.eq(i).toggleClass('d-block')
		})
	}

	// 라디오 버튼 바타입
	const radiobar = $('.radio-bar-type').find('.radio-wrap')
	radiobar.each(function () {
		$(this).on('click', function () {
			$(this).parent().find('.radio-wrap').removeClass('active')
			$(this).addClass('active')
		})
	})

	//썸네일 목록 선택 삭제

	// let thumnailStart = thumnailList($('.thumnail-list'))
})

// 반응형 리사이즈 체크 시 실행 // delay 이후 실행 1회 실행
$(window).on('resize', function () {
	// timer
	clearTimeout(timer)

	timer = setTimeout(function () {
		// windowSize resize 윈도우 크기 변수에 할당
		windowSize = window.innerWidth

		// 반응형 LNB class 변경
		lnbSizeCheck(lnb3DepChk, lnb2DepEaChk, windowSize)
	}, delay)
})

// 윈도우 스크롤 스크립트
$(window).on('scroll', function () {
	// 스크롤 최상단 저장 변수
	let scrollPos = $(window).scrollTop()

	// 위로 버튼 on // off 100px 이상이면 실행
	if (scrollPos > 100) {
		$('.btn-pagetop').fadeIn()
		$('.site-wrap').css('margin-bottom', '80px')
	} else {
		$('.btn-pagetop').fadeOut()
		$('.site-wrap').css('margin-bottom', '0')
	}
})
