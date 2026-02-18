/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ErrorCode
 * Author       : 윤재영
 * Created on   : 2025-02-13
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.exception;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * EyesBoxException의 에러 코드와 메시지를 관리한다. <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-13</li>
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ErrorCode {

    /**
     * Bad Request
     */
    REQUEST_INVALID(400, "올바르지 않은 입력입니다."),
    MAIL_SEND_ERROR(400, "메일 전송 중 오류가 발생했습니다."),

    /**
     * USER
     */
    INITIAL_PASSWORD_CHANGE_REQUIRED(301, "초기 비밀번호를 변경 후 이용해 주세요."),
    USER_PASSWORD_CHANGE_REQUIRED(301, "비밀번호를 변경한지 90일이 지났습니다. 비밀번호를 변경해 주세요."),
    TELNO_EMAIL_IS_EMPTY(301, "연락처와 이메일을 입력 후 이용해 주세요."),
    USER_NAME_IS_EMPTY(400, "이름은 필수로 입력되어야 합니다."),
    USER_ID_IS_EMPTY(400, "아이디는 필수로 입력되어야 합니다."),
    USER_ID_MISMATCH(400, "아이디는 영문자로 시작하는 6~20자의 영문자 또는 숫자여야 합니다."),
    USER_ID_INVALID(400, "사용할 수 없는 아이디입니다."),
    USER_DEL(400, "사용할 수 없는 계정입니다."),
    CURRENT_PASSWORD_INVALID(400, "현재 비밀번호가 일치하지 않습니다."),
    CHANGE_PASSWORD_MISMATCH(400, "변경할 비밀번호는 현재 비밀번호와 같을 수 없습니다."),
    CFM_PASSWORD_MISMATCH(400, "변경할 비밀번호가 일치하지 않습니다."),
    TELNO_MISMATCH(400, "올바르지 않은 연락처 형식입니다."),
    TELNO_REQUIRED(400, "연락처는 필수로 입력되어야 합니다."),
    TELNO_LENGTH_INVALID(400, "연락처는 최대 11자리까지 입력할 수 있습니다."),
    EMAIL_REQUIRED(400, "이메일은 필수로 입력되어야 합니다."),
    EMAIL_MISMATCH(400, "올바르지 않은 이메일 형식입니다."),
    USER_ACCOUNT_NOT_LOCKED(400, "이미 사용 가능한 계정입니다."),
    VERIFICATION_FAIL(400, "인증에 실패했습니다."),
    VERIFICATION_CODE_IS_EXPIRED(400, "만료된 인증번호입니다."),
    SESSION_INVALID(401, "로그인 후 이용해 주세요."),
    USER_NOT_FOUND(404, "존재하지 않는 사용자입니다."),

    /**
     * COMMON CODE
     */
    CODE_DUPLICATED(400, "이미 사용중인 코드입니다."),

    /**
     * Security
     */
    SIGNUP_REQUEST_PENDING(401, "해당 계정은 승인 대기중입니다."),
    SIGNUP_REQUEST_DENIED(401, "해당 계정 신청은 반려되었습니다. 시스템 관리자에게 문의해 주세요."),
    USER_INACTIVE_6_MONTH(401, "6개월 장기 미접속자입니다. 계정 잠김 해제 후 이용해 주세요."),
    USER_LOGIN_FAIL_COUNT_OVER(401, "5회이상 로그인에 실패하였습니다. 계정 잠김 해제 후 이용해 주세요."),
    USER_LOGIN_INVALID(401, "아이디 또는 비밀번호가 일치하지 않습니다."),
    ACCESS_DENIED(403, "접근 권한이 없습니다."),

    /**
     * REPORT
     */
    SOURCE_NOT_EXIST(400, "소스코드가 존재하지 않습니다. 소스코드를 확인해 주세요."),

    /**
     * HISTORY
     */
    HISTORY_NOT_EXIST(404, "해당 로그가 존재하지 않습니다."),

    /**
     * File
     */
    FILE_EXTENSION_INVALID(400, "올바르지 않은 파일 형식입니다."),
    FILE_UPLOAD_FAIL(500, "파일 업로드에 실패했습니다."),
    REPORT_ISSUE_FAIL(500, "보고서 발급에 실패했습니다."),

    /**
     * Internal Server Error
     */
    DATABASE_ERROR(500, "데이터베이스 오류가 발생했습니다. 시스템관리자에게 문의해주세요."),

    /**
     * SERVICE MANAGE
     */
    DELETE_SERVICE_FAIL(500, "서비스 삭제에 실패했습니다."),
    PROCESS_SERVICE_FAIL(500, "서비스 저장에 실패했습니다."),
    DELETE_SERVICE_NOT_FOUND(500, "삭제할 서비스가 존재하지 않습니다."),

    /**
     * DEVICE MANAGE
     */
    DEVICE_NM_DUPLICATE(400, "이미 사용중인 기기 이름입니다."),
    DEVICE_SN_DUPLICATE(400, "이미 사용중인 시리얼 번호입니다."),
    DEVICE_NOT_SELECTED(400, "선택된 기기가 없습니다."),
    DEVICE_DELETE_FAIL(500, "기기 삭제에 실패했습니다."),
    DEVICE_PLATFORM_API_FAIL(500, "플랫폼 연동 중 오류가 발생했습니다."),

    /**
     * DEVICE GROUP MANAGE
     */
    DEVICE_GROUP_NOT_FOUND(400, "존재하지 않는 기기 그룹입니다."),
    PROCESS_DEVICE_GROUP_FAIL(500, "기기 그룹 저장에 실패했습니다."),
    DELETE_DEVICE_GROUP_FAIL(500, "기기 그룹 삭제에 실패했습니다."),

    /**
     * DATA COLLECTION MANAGE
     */
    CREATE_DATA_COLLECTION_FAIL(500, "데이터 저장에 실패했습니다."),

    /**
     * FAULT MANAGE
     */
    CREATE_FAULT_RESPONSE_HISTORY_FAIL(500, "장애현황 대응이력 등록에 실패했습니다."),

    /**
     * EXTERNAL API ERROR
     */
    KAKAO_LOCATION_PARSE_FAIL(500, "위치 정보 추출 중 오류가 발생했습니다."),
    LOCATION_INVALID(400, "올바르지 않은 주소입니다. 입력한 주소를 확인해 주세요."),
    GOOGLE_ELEVATION_PASRSE_FAIL(500, "위치 정보 추출 중 오류가 발생했습니다."),

    /**
     * ALARM EVENT MANAGE
     */
    ALARM_EVENT_NOT_SELECTED(400, "선택된 알람(이벤트)이 없습니다."),

    /**
     * COMMON UTIL ERROR
     */
    EXCEL_DOWNLOAD_FAIL(500, "엑셀 다운로드 중 오류가 발생했습니다.");

    private final long code;
    private final String message;
}
