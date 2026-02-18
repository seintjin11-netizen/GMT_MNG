/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserManageVO.java
 * Author       : 정수지
 * Created on 2025. 02. 10.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.um.vo;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

import com.gcp.iot.web.cc.ComDefaultVO;
import org.apache.ibatis.type.Alias;

import lombok.Data;

/**
 * [시스템관리] 사용자 관리 VO 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 02. 10.</li>
 */
@Data
@Alias("userManageVO")
@SuppressWarnings("serial")
public class UserManageVO extends ComDefaultVO implements Serializable{

	/**
	 * row number
	 */
	private int rnum = 0;

	/**
	 * 사용자아이디
	 */
	@NotBlank(message = "아이디는 공백이 입력될 수 없습니다.")
	@Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9]{5,19}$",
			message = "아이디는 영문자로 시작하는 6~20자의 영문자 또는 숫자여야 합니다.")
	private String userId;

	/**
	 * 부서코드
	 */
	private String deptCd;

	/**
	 * 부서명
	 */
	private String deptNm;

	/**
	 * 비밀번호
	 */
	private String pswdEncpt;

	/**
	 * 사용자이름
	 */
	private String userNm;

	/**
	 * 암호와 전화번호
	 */
	private String telnoEncpt;

	/**
	 * 암호화 이메일
	 */
	private String emlAddrEncpt;

	/**
	 * 연락처
	 */
	private String telNo;

	/**
	 * 이메일
	 */
	private String emlAddr;

	/**
	 * 로그인실패횟수
	 */
	private String lgnFailNmtm;

	/**
	 * 최종접속일시
	 */
	private String lastLgnDt;

	/**
	 * 사용여부
	 */
	private String useYn;

	/**
	 * 사용여부명
	 */
	private String useYnNm;

	/**
	 * 등록일시
	 */
	private String regDt;

	/**
	 * 등록자
	 */
	private String register;

	/**
	 * 삭제여부
	 */
	private String delYn;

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
	 * 수정자
	 */
	private String updusr;

	/**
	 * 권한 코드
	 */
	private String authrtCd;

	/**
	 * 권한 명
	 */
	private String authrtNm;

	/**
	 * 비밀번호변경일시
	 */
	private String pswdChgDt;

	/**
	 * 검색사용자아이디
	 */
	private String searchUserId;

	/**
	 * 검색 활성화 여부
	 */
	private String searchSttsCd;

	/**
	 * 기관 코드
	 */
	private String instCd;

	/**
	 * 기관 명
	 */
	private String instCdNm;

	/**
	 * 활성화 여부
	 */
	private String sttsCd;

	/**
	 * 검색 권한 코드
	 */
	private String searchAuthrtCd;

	/**
	 * 검색등록시작일시
	 */
	private String searchBeginRegDt;

	/**
	 * 검색등록종료일시
	 */
	private String searchEndRegDt;

	/**
	 * 검색수정시작일시
	 */
	private String searchBeginMdfcnDt;

	/**
	 * 검색수정종료일시
	 */
	private String searchEndMdfcnDt;
	private String trackNo;
	private String certNo;
	private String regStts;
	private String regStsNm;
	/**
	 * 사용자 서비스
	 */
	private List<UserSrvcVO> userSrvcList;

	/**
	 * 변경할비밀번호
	 */
	@Pattern(regexp = "((?=.*[a-zA-Z])(?=.*[0-9!@#$%]).{8,})",
			message = "비밀번호는 영문자, 숫자 또는 특수문자를 포함한 8글자 이상이어야 합니다.")
	private String chgPassword;

	/**
	 * 비밀번호확인
	 */
	@Pattern(regexp = "((?=.*[a-zA-Z])(?=.*[0-9!@#$%]).{8,})",
			message = "비밀번호는 영문자, 숫자 또는 특수문자를 포함한 8글자 이상이어야 합니다.")
	private String cfmPassword;
}
