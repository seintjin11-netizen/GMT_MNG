function openPopup(popName, popW, popH) {
  popW = parseInt(popW);
  popH = parseInt(popH);

  var screenW = window.innerWidth;
  var screenH = window.innerHeight;
  var leftPosition = (screenW - popW) / 2;
  var topPosition = (screenH - popH) / 2;

  window.open(popName, '_blank', 'width=' + popW + ', height=' + popH + ', left=' + leftPosition + ', top=' + topPosition);
}

document.addEventListener('DOMContentLoaded', function () {
  var closeBtns = document.querySelectorAll('#popup .btn-close');
  var cancelBtns = document.querySelectorAll('#popup .btn-cancel');
  var popupBtns = document.querySelectorAll('.btn-popup');

  popupBtns.forEach(function (btn) {
    btn.addEventListener('click', function () {
      var popupId = btn.getAttribute('data-popup');
      var popup = document.querySelector('#popup[data-popup-id="' + popupId + '"]');
      if (popup) {
        popup.classList.add('active');
      }
    });
  });

  closeBtns.forEach(function (btn) {
    btn.addEventListener('click', function () {
      var popup = btn.closest('#popup');
      if (popup) {
        popup.classList.remove('active');
      }
    });
  });

  cancelBtns.forEach(function (btn) {
    btn.addEventListener('click', function () {
      var popup = btn.closest('#popup');
      if (popup) {
        popup.classList.remove('active');
      }
    });
  });
});
