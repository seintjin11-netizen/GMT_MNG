/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : AlarmEventManageVO
 * Author       : 윤재영
 * Created on   : 2025-04-03
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.em.vo;

import java.io.Serializable;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

import com.gcp.iot.web.cc.ComDefaultVO;
import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.ss.um.vo.UserManageVO;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * [알람(이벤트) 관리] 알람(이벤트) 관리 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-04-03</li>
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class AlarmEventManageVO extends ComDefaultVO implements Serializable {

	private static final long serialVersionUID = 3156796932315336234L;

	/**
	 * 번호
	 */
	private int rnum = 0;

	/**
	 * 알람(이벤트)아이디
	 */
	private String srvcNtcnId;

	/**
	 * 서비스아이디
	 */
	@NotBlank(message = "서비스는 필수로 선택되어야 합니다.")
	private String srvcId;

	/**
	 * 서비스명
	 */
	private String srvcNm;

	/**
	 * 알림명
	 */
	@NotBlank(message = "알림명은 필수로 입력되어야 합니다.")
	@Size(max = 50, message = "이름은 최대 50자 까지 입력 가능합니다.")
	private String ntcnNm;

	/**
	 * 기간제한여부
	 */
	@NotBlank(message = "기간제한여부는 필수로 선택되어야 합니다.")
	private String prdLmtYn;

	/**
	 * 시작일
	 */
	private String bgngYmd;

	/**
	 * 종료일
	 */
	private String endYmd;

	/**
	 * 서비스데이터모델아이디
	 */
	private String srvcDataMdlId;

	/**
	 * 알람(이벤트) 요일 목록
	 */
	@NotEmpty(message = "요일은 최소 한 개 이상 선택되어야 합니다.")
	private List<AlarmEventDowVO> alarmEventDowVOList;

	/**
	 * 알람(이벤트) 대상 기기 목록
	 */
	@NotEmpty(message = "기기는 최소 한 개 이상 선택되어야 합니다.")
	private List<DeviceManageVO> alarmEventTargetDeviceManageVOList;

	/**
	 * 알람(이벤트) 조건 목록
	 */
	@NotEmpty(message = "알람(이벤트) 조건은 필수로 입력되어야 합니다.")
	@Valid
	private List<AlarmEventConditionManageVO> alarmEventConditionManageVOList;

	/**
	 * 알람(이벤트) 대상 사용자 목록
	 */
	@NotEmpty(message = "사용자는 최소 한 명 이상 선택되어야 합니다.")
	private List<UserManageVO> alarmEventTargetUserManageVOList;

	/**
	 * 메시지설정
	 */
	@NotBlank(message = "메시지는 필수로 입력되어야 합니다.")
	private String msgStng;

	/**
	 * 시스템알림수신여부
	 */
	private String sysNtcnRcptnYn;

	/**
	 * 이메일수신여부
	 */
	private String emlRcptnYn;

	/**
	 * SMS수신여부
	 */
	private String smsRcptnYn;

	/**
	 * URL수신여부
	 */
	private String urlRcptnYn;

	/**
	 * URL 목록
	 */
	private List<AlarmEventUrlVO> alarmEventUrlVOList;

	/**
	 * 수신제한여부
	 */
	@NotBlank(message = "수신제한여부는 필수로 선택되어야 합니다.")
	private String rcptnLmtYn;

	/**
	 * 수신제한시작시간
	 */
	private String rcptnLmtBgngHm;

	/**
	 * 수신제한종료시간
	 */
	private String rcptnLmtEndHm;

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
	 * 검색조건 시작일
	 */
	private String searchBeginRegDt;

	/**
	 * 검색조건 종료일
	 */
	private String searchEndRegDt;

	/**
	 * 삭제 알람(이벤트) 목록
	 */
	private List<AlarmEventManageVO> delAlarmEventIdList;
}
