/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : NtcnVO
 * Author       : 윤재영
 * Created on   : 2025-04-17
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.bp.vo;

import com.gcp.iot.web.cc.ComDefaultVO;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * [공통] 알림 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-17</li>
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class NtcnVO extends ComDefaultVO {

	private int rnum = 0;

	/**
	 * 발송고유번호
	 */
	private String sndngInnb;

	/**
	 * 알림아이디
	 */
	private String ntcnId;

	/**
	 * 발송방법
	 */
	private String sndngMthd;

	/**
	 * 발송방법명
	 */
	private String sndngMthdNm;

	/**
	 * 발송구분
	 */
	private String sndngSe;

	/**
	 * 발송구분명
	 */
	private String sndngSeNm;

	/**
	 * 사용자아이디
	 */
	private String userId;

	/**
	 * 사용자이메일
	 */
	private String email;

	/**
	 * 발송제목
	 */
	private String sndngTtl;

	/**
	 * 발송내용
	 */
	private String sndngCn;

	/**
	 * 발송일시
	 */
	private String sndngDt;

	/**
	 * 발송여부
	 */
	private String sndngYn;

	/**
	 * 읽음여부
	 */
	private String idntyYn;

	/**
	 * 삭제여부
	 */
	private String delYn;

	/**
	 * 등록일시
	 */
	private String regDt;

	/**
	 * 등록아이디
	 */
	private String regId;

	/**
	 * 팩토리 메소드 패턴으로 알림을 생성한다.
	 * @param ntcnInfoVO 알림정보 VO
	 * @param sndngDt 발송일시
	 * @return 알림 VO
	 */
	public static NtcnVO of(NtcnInfoVO ntcnInfoVO, String sndngDt) {
		NtcnVO ntcnVO = new NtcnVO();
		ntcnVO.setNtcnId(ntcnInfoVO.getNtcnId());
		ntcnVO.setSndngMthd(ntcnInfoVO.getSndngMthd());
		ntcnVO.setSndngSe(ntcnInfoVO.getSndngSe());
		ntcnVO.setSndngTtl(ntcnInfoVO.getNtcnTtl());
		ntcnVO.setSndngCn(ntcnInfoVO.getNtcnCn());
		ntcnVO.setSndngDt(sndngDt);
		ntcnVO.setIdntyYn("N");
		ntcnVO.setRegId(ntcnInfoVO.getRegId());

		return ntcnVO;
	}
}
