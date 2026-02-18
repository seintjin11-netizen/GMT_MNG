/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : MailTemplates
 * Author       : 윤재영
 * Created on   : 2025-02-17
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.templates;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * [공통사항] 메일 전송에 필요한 템플릿을 관리한다. <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-17</li>
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MailTemplates {

	public static final String PASSWORD_INITIALIZE_SUBJECT = "[아이스박스] 비밀번호 찾기 결과를 안내해 드립니다.";
	public static final String UNLOCK_ACCOUNT_VERIFICATION_SUBJECT = "[아이스박스] 계정 잠김 해제 인증번호";

	/**
	 * 비밀번호 찾기 기능에 사용할 임시 비밀번호 발급 템플릿
	 * 리소스 사용을 최적화 하기 위해 StringBuilder 를 사용하여 초기화한다.
	 * @param userNm 사용자명
	 * @param password 임시 비밀번호
	 * @return html 문자열
	 */
	public static String getPasswordTemplate(String userNm, String password) {
		StringBuilder sb = new StringBuilder();
		sb.append("<div style=\"font-family: 'Apple SD Gothic Neo', 'sans-serif' !important; width: 540px; height: 600px; border-top: 4px solid #02b875; margin: 100px auto; padding: 30px 0; box-sizing: border-box;\">")
				.append("<h1 style=\"margin: 0; padding: 0 5px; font-size: 28px; font-weight: 400;\">")
				.append("<span style=\"color: #02b875;\">EyesBox(IoT 통합관제시스템)</span></h1>")
				.append("<p style=\"font-size: 16px; line-height: 26px; margin-top: 50px; padding: 0 5px;\">")
				.append(userNm).append("님 안녕하세요, EyesBox를 이용해 주셔서 감사합니다.<br />")
				.append("비밀번호 찾기를 통해 발급된 <b style=\"color: #02b875;\">임시 비밀번호</b>를 전해드립니다.<br/>")
				.append("아래 <b style=\"color: #02b875;\">임시 비밀번호</b>로 로그인 후 반드시 비밀번호를 변경해 주세요.<br /><br />")
				.append("감사합니다.</p>")
				.append("<p style=\"font-size: 16px; margin: 40px 5px 20px; line-height: 28px;\">")
				.append("임시 비밀번호: <br /><span style=\"font-size: 24px;\">")
				.append(password).append("</span></p>")
				.append("<div style=\"border-top: 1px solid #DDD; padding: 5px;\">")
				.append("<p style=\"font-size: 13px; line-height: 21px; color: #555;\">COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.</p>")
				.append("</div></div>");

		return sb.toString();
	}

	/**
	 * 알람(이벤트) 발생 알림 이메일 템플릿
	 * @param deviceInfo 기기 정보 VO
	 * @param condition 알람(이벤트) 조건
	 * @param receiveData 수신 데이터
	 * @return html 문자열
	 */
	public static String getAlarmEventTemplate(String deviceInfo, String condition, String receiveData) {
		StringBuilder sb = new StringBuilder();
		sb.append("<div style=\"font-family: 'Apple SD Gothic Neo', 'sans-serif' !important; width: 540px; height: 600px; border-top: 4px solid #02b875; margin: 100px auto; padding: 30px 0; box-sizing: border-box;\">")
				.append("<h1 style=\"margin: 0; padding: 0 5px; font-size: 28px; font-weight: 400;\">")
				.append("<span style=\"color: #02b875;\">EyesBox(IoT 통합관제시스템)</span></h1>")
				.append("<p style=\"font-size: 16px; line-height: 26px; margin-top: 50px; padding: 0 5px;\">")
				.append("${name}님 안녕하세요, EyesBox를 이용해 주셔서 감사합니다.<br /><br/>")
				.append("<b style=\"color: #02b875;\">")
				.append(deviceInfo).append("</b>에서 발생한 알람(이벤트)을 전해드립니다.<br/><br/>")
				.append("설정한 알람(이벤트) 조건<br/>")
				.append(condition).append("<br/><br/>")
				.append("<b style=\"color: #02b875;\">기기에서 수신한 값</b><br/>")
				.append(receiveData).append("<br/>")
				.append("</p>")
				.append("<div style=\"border-top: 1px solid #DDD; padding: 5px;\">")
				.append("<p style=\"font-size: 13px; line-height: 21px; color: #555;\">COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.</p>")
				.append("</div></div>");

		return sb.toString();
	}

	/**
	 * 계정 잠김 해제 인증번호 전송 템플릿
	 * @return html 문자열
	 */
	public static String getUnlockAccountTemplate() {
		StringBuilder sb = new StringBuilder();
		sb.append("<div style=\"font-family: 'Apple SD Gothic Neo', 'sans-serif' !important; width: 540px; height: 600px; border-top: 4px solid #02b875; margin: 100px auto; padding: 30px 0; box-sizing: border-box;\">")
				.append("<h1 style=\"margin: 0; padding: 0 5px; font-size: 28px; font-weight: 400;\">")
				.append("<span style=\"color: #02b875;\">EyesBox(IoT 통합관제시스템)</span></h1>")
				.append("<p style=\"font-size: 16px; line-height: 26px; margin-top: 50px; padding: 0 5px;\">")
				.append("${name}님 안녕하세요, EyesBox를 이용해 주셔서 감사합니다.<br />")
				.append("계정 잠김 해제를 통해 발급된 <b style=\"color: #02b875;\">인증번호</b>를 전해드립니다.<br/>")
				.append("아래 <b style=\"color: #02b875;\">인증번호</b>로 계정 잠김 해제 페이지에서 인증해 주세요.<br /><br />")
				.append("감사합니다.</p>")
				.append("<p style=\"font-size: 16px; margin: 40px 5px 20px; line-height: 28px;\">")
				.append("인증번호: <br/><span style=\"font-size: 24px; color: #02b875;\">${certCd}</span>")
				.append("</p>")
				.append("<div style=\"border-top: 1px solid #DDD; padding: 5px;\">")
				.append("<p style=\"font-size: 13px; line-height: 21px; color: #555;\">COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.</p>")
				.append("</div></div>");

		return sb.toString();
	}
}
