/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : VerificationManageMapper
 * Author       : 윤재영
 * Created on   : 2025-04-22
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.mapper;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import com.gcp.iot.web.cc.bp.vo.VerificationCodeVO;

/**
 * [공통] 인증코드 관리 매퍼 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-22</li>
 */
@Mapper
public interface VerificationCodeManageMapper {

	/**
	 * 인증코드를 생성한다.
	 * @param verificationCodeVO 인증코드 VO
	 */
	void createVerificationCode(VerificationCodeVO verificationCodeVO);

	/**
	 * 인증코드를 조회한다.
	 * @param verificationCodeVO 인증코드 VO
	 * @return 인증코드 VO
	 */
	VerificationCodeVO selectVerificationCode(VerificationCodeVO verificationCodeVO);

	/**
	 * 만료일시가 지난 인증코드를 삭제한다.
	 */
	void deleteExpiredVerificationCode();
}
