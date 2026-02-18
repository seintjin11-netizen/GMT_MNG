<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>시스템관리-사용자정보관리 비밀번호변경</title>

    <link rel="stylesheet" href="css/_guide.css" type="text/css" />
    <link rel="stylesheet" href="css/_client.css" type="text/css" />
</head>
<body>

<!-- container START -->
<div id="container">
    <div class="contents">
        <div class="top">
            <div class="title">
                <h2 class="title-lv1">사용자정보관리</h2>
                <ul class="breadcrumb">
                    <li class="home">홈</li>
                    <li>시스템 관리</li>
                    <li>사용자 정보 관리</li>
                </ul>
            </div>

            <div class="user-info">
                <!-- prettier-ignore -->
                <a href="#" class="user">
                    안녕하세요! <b class="name">신소연</b>
                </a>
                <!-- 새 알림 발생 시 new클래스 추가 -->
                <button type="button" class="btn btn-line-icon alarm new">알림</button>
            </div>
        </div>
        <!-- /top -->

        <div class="cont-wrap p0">
            <form>
                <div class="detail-cont">
                    <div class="cont">
                        <h3 class="title-lv3">사용자 기본정보</h3>

                        <div class="input-form">
                            <table class="grid-list-b type3">
                                <colgroup>
                                    <col width="7%" />
                                    <col width="43%" />
                                    <col width="8%" />
                                    <col width="42%" />
                                </colgroup>
                                <tbody>
                                <tr class="small-pad">
                                    <th><label for="" class="">사용자 유형</label></th>
                                    <td>운영자</td>
                                    <th><label for="" class="">연락처</label></th>
                                    <td>
                                        <div class="flex jc-start">
                                            <input type="text" id="" class="put-basic put-txt size-230" placeholder="" value="010-1234-5678" />
                                        </div>
                                    </td>
                                </tr>
                                <tr class="small-pad">
                                    <th>사용자 그룹</th>
                                    <td>Operator</td>
                                    <th>접속 기간 제한</th>
                                    <td>
                                        <div class="flex jc-start radio-wrap">
                              <span>
                                <input type="radio" name="radio4" id="radio-41" class="put-radio" checked />
                                <label for="radio-41" class="radio-label">미사용</label>
                              </span>

                                            <span>
                                <input type="radio" name="radio4" id="radio-42" class="put-radio" />
                                <label for="radio-42" class="radio-label">사용</label>
                              </span>
                                            <div class="flex jc-start date-wrap gap5">
                                                <input type="date" id="" class="put-basic put-txt size-130" placeholder="" disabled />
                                                <span class="put-between">~</span>
                                                <input type="date" id="" class="put-basic put-txt size-130" placeholder="" disabled />
                                            </div>
                                        </div>
                                    </td>
                                </tr>
                                <tr class="small-pad">
                                    <th><label for="" class="">사용자 ID</label></th>
                                    <td>gangwon23</td>
                                    <th><label for="" class="">E-Mail</label></th>
                                    <td>
                                        <div class="flex jc-start">
                                            <input type="text" id="" class="put-basic put-txt size-230" placeholder="" value="gangwon23@gmail.com" />
                                        </div>
                                    </td>
                                </tr>
                                <tr>
                                    <th>사용자 이름</th>
                                    <td>김강원</td>
                                    <th>Access Token</th>
                                    <td>-</td>
                                </tr>
                                <tr>
                                    <th>서비스 이름</th>
                                    <td>김천시청 조리실 센서시설물 모니터링 관제, 김천시청 화재안전관리 서비스</td>
                                    <th>활성화</th>
                                    <td>
                                        <div class="btn-switch-wrap">
                                            <input type="checkbox" id="switch-1" checked />
                                            <label for="switch-1" class="switch-label"></label>
                                        </div>
                                    </td>
                                </tr>
                                </tbody>
                            </table>
                        </div>
                    </div>
                    <!-- /cont -->

                    <div class="cont">
                        <h3 class="title-lv3">로그인 이력</h3>

                        <table class="grid-list-b td-center">
                            <colgroup>
                                <col width="33%" />
                                <col width="33%" />
                                <col width="33%" />
                            </colgroup>
                            <thead>
                            <tr>
                                <th>로그인 일시</th>
                                <th>접속IP</th>
                                <th>접속 브라우저</th>
                            </tr>
                            </thead>
                            <tbody>
                            <tr>
                                <td>2024-10-10 00:54:54</td>
                                <td>210.197.205.211</td>
                                <td>Chrome 190.0.0.0</td>
                            </tr>
                            <tr>
                                <td>2024-10-10 00:54:54</td>
                                <td>210.197.205.211</td>
                                <td>Chrome 190.0.0.0</td>
                            </tr>
                            <tr>
                                <td>2024-10-10 00:54:54</td>
                                <td>210.197.205.211</td>
                                <td>Chrome 190.0.0.0</td>
                            </tr>
                            <tr>
                                <td>2024-10-10 00:54:54</td>
                                <td>210.197.205.211</td>
                                <td>Chrome 190.0.0.0</td>
                            </tr>
                            <tr>
                                <td>2024-10-10 00:54:54</td>
                                <td>210.197.205.211</td>
                                <td>Chrome 190.0.0.0</td>
                            </tr>
                            </tbody>
                        </table>

                        <!-- pagination START -->
                        <div class="pagination">
                            <a href="#none" class="first">처음 페이지로 이동</a>
                            <a href="#none" class="prev">이전 페이지로 이동</a>
                            <a href="#none">1</a>
                            <a href="#none">2</a>
                            <a href="#none">3</a>
                            <a href="#none">4</a>
                            <a href="#none" class="on">5</a>
                            <a href="#none">6</a>
                            <a href="#none">7</a>
                            <a href="#none">8</a>
                            <a href="#none">9</a>
                            <a href="#none">10</a>
                            <a href="#none" class="next">다음 페이지로 이동</a>
                            <a href="#none" class="last">마지막 페이지로 이동</a>
                        </div>
                        <!-- /pagination END -->
                    </div>
                    <!-- /cont -->
                </div>
            </form>
        </div>
        <!-- .cont-wrap -->

        <div class="page-btn-wrap">
            <button type="button" class="btn btn-page red">탈퇴</button>
            <button type="button" class="btn btn-page blue btn-popopen1">비밀번호 변경</button>
            <button type="button" class="btn btn-page blue">수정</button>
            <button type="button" class="btn btn-page gray">목록</button>
        </div>

        <!-- 모달(레이어) 팝업 : 기본크기 -->
        <article class="modal-wrap layerpop1">
            <div class="layerpop-container">
                <!-- 모달 팝업 -->
                <header class="modal-header">
                    <img class="logo" src="./img/modal-logo.png" alt="EyesBox V2.0 IoT플랫폼" />
                    <button type="button" class="btn btn-close">닫기</button>
                </header>

                <form class="modal-body">
                    <div class="modal-cont">
                        <div class="flex jc-between">
                            <h3 class="title-lv3">비밀번호변경</h3>
                            <p class="required-ment">필수입력</p>
                        </div>

                        <div class="input-form">
                            <table class="grid-list-b">
                                <colgroup>
                                    <col width="20%" />
                                    <col width="" />
                                </colgroup>
                                <tbody>
                                <tr>
                                    <th><label for="" class="required">현재 비밀번호</label></th>
                                    <td>
                                        <div class="flex jc-start">
                                            <input type="password" id="" class="put-basic put-txt size-230" placeholder="" />
                                        </div>
                                    </td>
                                </tr>
                                <tr>
                                    <th><label for="" class="required">새 비밀번호</label></th>
                                    <td>
                                        <div class="flex flex-wrap jc-start gap5">
                                            <input type="password" id="" class="put-basic put-txt size-230" placeholder="" />
                                            <ul class="unorder-list">
                                                <li class="color-orange">8~20자 영문, 숫자, 특수문자 사용 가능</li>
                                            </ul>
                                        </div>
                                    </td>
                                </tr>
                                <tr>
                                    <th><label for="" class="required">새 비밀번호 확인</label></th>
                                    <td>
                                        <div class="flex jc-start">
                                            <input type="password" id="" class="put-basic put-txt size-230" placeholder="" />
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
                    <button type="button" class="btn btn-page gray">취소</button>
                    <button type="button" class="btn btn-page navy">등록</button>
                </footer>
            </div>
        </article>
    </div>
</div>
<!-- /container END -->
</body>

<!-- FontAwesom Icon Free Ver 6.4.0 -->
<link rel="stylesheet" type="text/css" href="js/fontawesome/all.min.css" />
<script src="js/fontawesome/all.min.js" charset="utf-8"></script>

<!-- JS 임포트 -->
<script src="js/jquery-3.6.4.min.js"></script>
<script src="js/common.js"></script>
<script src="js/guide.js"></script>

<script>
    //기본 모달팝업
    let pop1 = modalpopUp($('.layerpop1'), $('.btn-popopen1'));
</script>
</html>
