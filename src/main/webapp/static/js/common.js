$(document).ready(function () {
  const $menuLinks = $('#gnb > ul > li > a');
  const $container = $('#container');

  $menuLinks.on('click', function (e) {
    e.preventDefault();

    const $this = $(this);
    const isActive = $this.hasClass('on');

    $menuLinks.removeClass('on').next('.lnb-wrap').removeClass('active');

    if (!isActive) {
      $this.addClass('on');
      $this.next('.lnb-wrap').addClass('active');
    }

    const hasActiveLink = $menuLinks.hasClass('on');
    if (!hasActiveLink) {
      $container.addClass('full');
    } else {
      $container.removeClass('full');
    }
  });

  // 상세페이지에서 페이지버튼이 있을때 container padding 조절
  if ($container.find('.page-btn-wrap').length > 0) {
    $container.addClass('has-btn');
  } else {
    $container.removeClass('has-btn');
  }

  // file-path 하위 리스트 있으면 btn-extend 클래스 추가
  $('.file-path')
    .find('li')
    .each(function () {
      if ($(this).children('ul').length > 0) {
        $(this).children('a').addClass('btn-extend');
      }
    });

  // 파일목록확장
  $('.btn-extend').on('click', function (e) {
    // 다른 영역 클릭 시 해당 이벤트 취소하도록 변경 (+ 버튼 클릭시에만 실행)
    if (e.target.tagName != 'A') {
      $('.file-path a').removeClass('act');
      $(this).toggleClass('act');
      return false;
    }
    e.preventDefault();
    $(this).toggleClass('open');

    var $li = $(this).closest('li');

    var $subMenu = $li.children('ul');

    if ($(this).hasClass('open')) {
      $subMenu.stop(true, true).slideDown(function () {
        // $(".depth3 a").removeClass("act");

        //$(this).find("li:first-child a").addClass("act");
      });
    } else {
      $subMenu.stop(true, true).slideUp();
    }
    $(".depth1 a").removeClass("act");
    $(this).addClass("act");
  });

  $('.file-path ul li > ul').hide();

  $('.file-path .btn-extend.open').each(function () {
    var $li = $(this).closest('li');
    var $subMenu = $li.children('ul');
    $subMenu.stop(true, true).slideDown();
  });


  $(".depth3 li:first-child a").addClass("act");

  // 클릭하면 활성화 변경
  $(".depth3 a").click(function() {
    // $(".depth3 a").removeClass("act"); // 기존 활성화 제거
    $(".depth1 a").removeClass("act"); // 기존 활성화 제거
    $(this).addClass("act"); // 클릭된 요소에 활성화 추가
  });


  // 대시보드 막대그래프

  // const total = parseInt($('.state-total b').text(), 10); // 전체 값 가져오기

  // $('.bar-graph .value').each(function () {
  //   const count = parseInt($(this).find('b').text(), 10); // 숫자값 가져오기
  //   const percentage = (count / total) * 100; // 비율 계산

  //   // width 설정
  //   $(this).css('width', `${percentage}%`);
  // });

  $('.bar-graph-wrap').each(function () {
    // 각 bar-graph-wrap마다 처리
    const total = parseInt($(this).find('.state-total b').text(), 10); // 전체 값 가져오기

    $(this)
      .find('.value')
      .each(function () {
        const count = parseInt($(this).find('b').text(), 10);
        const percentage = (count / total) * 100;

        $(this).css('width', `${percentage}%`);
      });
  });

  // 알림패널
  $('.btn-line-icon.alarm').on('click', function () {
    $('#container').addClass('shadow');
    $('.alarm-panel').addClass('open');
  });

  $('.alarm-panel .btn-close-panel').on('click', function () {
    $('.alarm-panel').removeClass('open');
    $('#container').removeClass('shadow');
  });
});

// 난수로 이루어진 비밀번호를 생성한다.
function generatePassword() {
  const letters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
  const numbersAndSymbols = "0123456789!@#$%";
  const allChars = letters + numbersAndSymbols;

  let result = "";

  result += letters[Math.floor(Math.random() * letters.length)];
  result += numbersAndSymbols[Math.floor(Math.random() * numbersAndSymbols.length)];

  for (let i = 0; i < 6; i++) {
      result += allChars[Math.floor(Math.random() * allChars.length)];
  }

  return result.split('').sort(() => Math.random() - 0.5).join('');
}

// 비밀번호를 암호화한다. (암호화 할 비밀번호, 사용자 아이디)
function encryptPwd(pwd, id) {
  // 솔트와 패스워드 결합
  const saltedPassword = pwd + id;

  // SHA-256 해시 생성
  const encodedInput = CryptoJS.enc.Utf8.parse(saltedPassword);

  // SHA-256 hash
  return CryptoJS.SHA256(encodedInput).toString(CryptoJS.enc.Hex);
}

// 날짜 형식을 %Y-%m-%d 로 변환한다.
function convertDateFormat(date) {
  const year = date.getFullYear();
  const month = ('0' + (date.getMonth() + 1)).slice(-2);
  const day = ('0' + date.getDate()).slice(-2);

  return `${year}-${month}-${day}`;
}
