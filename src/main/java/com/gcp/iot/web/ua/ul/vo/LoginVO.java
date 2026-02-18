/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LoginVO
 * Author       : 윤재영
 * Created on   : 2025-02-14
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ua.ul.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * [사용자 접속] 사용자 정보 VO <br>
 * 서비스 이용에 전반적으로 사용되는 사용자 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-14</li>
 */
@Data
public class LoginVO implements Serializable{

	private static final long serialVersionUID = -8274004534207618049L;

	/**
	 * 사용자아이디
	 */
	private String userId;

	/**
	 * 기관코드
	 */
	private String instCd;

	/**
	 * 부서코드
	 */
	private String deptCd;

	/**
	 * 암호화 된 비밀번호
	 */
	private String pswdEncpt;

	/**
	 * 사용자이름
	 */
	private String userNm;

	/**
	 * 암호화 된 연락처
	 */
	private String telnoEncpt;

	/**
	 * 암호화 된 이메일
	 */
	private String emlAddrEncpt;

	/**
	 * 로그인실패횟수
	 */
	private String lgnFailNmtm;

	/**
	 * 최종접속일시
	 */
	private String lastLgnDt;

	/**
	 * 비밀번호변경일시
	 */
	private String pswdChgDt;

	/**
	 * 사용여부
	 */
	private String useYn;

	/**
	 * 등록일시
	 */
	private String regDt;

	/**
	 * 등록아이디
	 */
	private String regId;

	/**
	 * 수정일시
	 */
	private String mdfcnDt;

	/**
	 * 수정아이디
	 */
	private String mdfcnId;

	/**
	 * 사용자 등록 상태
	 */
	private String sttsCd;

	/**
	 * 권한코드
	 */
	private String authorCode;

	/**
	 * 비밀번호변경(지난)일
	 */
	private Integer pswdChangeDd;

	/**
	 * 장기 미접속 여부
	 */
	private String inorgNoLoginYn;

	/**
	 * 복호화 한 연락처
	 */
	private String phoneNumber;

	/**
	 * 복호화 한 이메일
	 */
	private String email;

	/**
	 * 임시 비밀번호
	 */
	private String tempPswd;

	/**
	 * 삭제여부
	 */
	private String delYn;

	/**
	 * 인증코드
	 */
	private String certCd;

	private String linkLoginYn;
}
