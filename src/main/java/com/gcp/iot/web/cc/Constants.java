/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : Constants
 * Author       : 윤재영
 * Created on   : 2025-02-13
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc;

/**
 * 전역 상수를 정의한다. <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-13</li>
 */
public final class Constants {
	/**
	 * Result Code
	 */
	public static final String SUCCESS_CODE = "S";
	public static final String ERROR_CODE = "E";
	public static final String WARNING_CODE = "W";

	/**
	 * Common
	 */
	public static final String USE = "Y";
	public static final String NOT_USE  = "N";

	/**
	 * User
	 */
	// 활성화
	public static final String USER_STS_ACTIVATE = "ACTIVATE";

	// 비활성화
	public static final String USER_STS_DEACTIVATE = "DEACTIVATE";

	// 잠김
	public static final String USER_STS_LOCK = "LOCK";

	// 초기 비밀번호로 가입된 계정
	public static final String USER_STS_INIT = "INIT";

	// 탈퇴
	public static final String USER_STS_DEL = "DEL";

	/**
	 * Author
	 */
	// 시스템관리자
	public static final String AUTHOR_CODE_ROLE_ADMIN = "ROLE_ADMIN";

	// 업무책임자
	public static final String AUTHOR_CODE_ROLE_GNOFCE = "ROLE_GNOFCE";

	// 임시권한
	public static final String AUTHOR_CODE_ROLE_TEMPORARY = "ROLE_TEMPORARY";

	// 익명사용자
	public static final String AUTHOR_CODE_ROLE_ANONYMOUS = "ROLE_ANONYMOUS";

	// 대민
	public static final String AUTHOR_CODE_ROLE_USER = "ROLE_USER";

	/**
	 * File
	 */
	public static final String UPLOAD_ROOT_PATH = "Upload";
	public static final String FILE_UPLOAD_FIELD_NAME = "attach";
	public static final String FILE_UPLOAD_SUCCESS_CODE	= "0";
	public static final String FILE_UPLOAD_ERROR_CODE = "1";
	public static final String FILE_UPLOAD_MIMETYPE_CODE = "1";
	public static final String FILE_UPLOAD_SIZE_CODE = "2";
	public static final String FILE_UPLOAD_DIRECTORY_CODE = "3";
	public static final String FILE_UPLOAD_TOTALSIZE_CODE = "4";

	public static final String FILE_DELETE_SUCCESS_CODE = "0";
	public static final String FILE_DELETE_ERROR_CODE = "1";
	public static final String FILE_DELETE_DIRECTORY_CODE = "2";
	public static final String FILE_DELETE_DATA_CODE = "3";
}
