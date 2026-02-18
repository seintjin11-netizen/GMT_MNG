/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DeviceManageVO
 * Author       : 윤재영
 * Created on   : 2025-02-21
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.dm.vo;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

import org.egovframe.rte.psl.dataaccess.util.EgovMap;

import com.gcp.iot.web.cc.ComDefaultVO;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;
import com.gcp.iot.web.vo.dvo.PlfDefaultVO;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * [기기 관리] 기기 정보가 담긴 VO <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-21</li>
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class DeviceManageVO extends ComDefaultVO implements Serializable {

	/**
	 * 번호
	 */
	private int rnum = 0;

	/**
	 * 기기아이디
	 */
	private String dvcId;

	/**
	 * 서비스아이디
	 */
	@NotBlank(message = "서비스는 필수로 선택되어야 합니다.")
	private String srvcId;

	/**
	 * 서비스 RI
	 */
	private String srvcRi;

	/**
	 * 서비스명
	 */
	private String srvcNm;

	/**
	 * 기기그룹아이디
	 */
	private String dvcGroupId;

	/**
	 * 기기그룹이름
	 */
	private String dvcGroupNm;

	/**
	 * 펌웨어버전정보아이디
	 */
	private String frmwVerId;

	/**
	 * AE_RI
	 */
	private String ri;

	/**
	 * 노드아이디
	 */
	private String nodeId;

	/**
	 * 기기명
	 */
//	@Pattern(regexp = "^(?!-)(?!.*-$)[A-Za-z0-9ㄱ-힣]+$", message = "올바르지 않은 기기 이름 형식입니다.")
	@Pattern(regexp = "^(?!-)(?!.*-$)[A-Za-z0-9ㄱ-힣\\s]+$", message = "올바르지 않은 기기 이름 형식입니다.")
	private String dvcNm;

	/**
	 * 기기유형
	 */
	@NotBlank(message = "기기유형은 필수로 선택되어야 합니다.")
	private String dvcType;

	/**
	 * 시리얼넘버
	 */
	@NotBlank(message = "시리얼넘버는 필수로 입력되어야 합니다.")
	private String sn;

	/**
	 * 제조사
	 */
	@NotBlank(message = "제조사는 필수로 입력되어야 합니다.")
	private String mkr;

	/**
	 * 데이터수집주기여부
	 */
	@NotBlank(message = "데이터수집주기는 필수로 선택되어야 합니다.")
	private String dataClctCyclYn;

	/**
	 * 데이터수집주기
	 */
	private String dataClctCycl;

	/**
	 * 분석평가주기여부
	 */
	private String dataAnlsEvlCyclYn;

	/**
	 * 분석평가주기
	 */
	private String dataAnlsEvlCycl;

	/**
	 * 기기제조일
	 */
	@NotBlank(message = "제조일은 필수로 선택되어야 합니다.")
	private String dvcMnftrYmd;

	/**
	 * 기기만료일
	 */
	@NotBlank(message = "만료일은 필수로 선택되어야 합니다.")
	private String dvcExpryYmd;

	/**
	 * 포로토콜
	 * TODO: 테이블 분리
	 */
	private String prtcl;

	/**
	 * 설치유형
	 */
	@NotBlank(message = "설치유형은 필수로 선택되어야 합니다.")
	private String dvcInstlType;

	/**
	 * 손망실상태
	 */
	private String snsrLsdmStts;

	/**
	 * 손망실처리일시
	 */
	private String snsrLsdmDt;

	/**
	 * 기기위도
	 */
	@NotBlank(message = "위도는 필수로 입력되어야 합니다.")
	private String dvcLat;

	/**
	 * 기기경도
	 */
	@NotBlank(message = "경도는 필수로 입력되어야 합니다.")
	private String dvcLot;

	/**
	 * 기기고도
	 */
	private String dvcAltd;

	/**
	 * 기기주소
	 */
	@NotBlank(message = "주소는 필수로 입력되어야 합니다.")
	private String dvcAddr;

	/**
	 * 기기상세주소
	 */
	private String dvcDaddr;

	/**
	 * 기기활성여부
	 */
	private String dvcActvtnYn;

	/**
	 * 기기활성여부변경일시
	 */
	private String dvcActvtnChgDt;

	/**
	 * 주기보고상태
	 */
	private String cyclRptStts
;

	/**
	 * 주기보고누락일시
	 */
	private String cyclRptMsngDt;

	/**
	 * 기기MAC주소
	 */
	private String dvcMacAddr;

	/**
	 * 기기IP주소
	 */
	private String dvcIpAddr;

	/**
	 * 기기아이콘이미지명
	 */
	private String dvcIconImgNm;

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
	 * 수정아이디
	 */
	private String mdfcnId;

	/**
	 * 수정일시
	 */
	private String mdfcnDt;

	private String mqttId;
	private String mqttPswd;
	private String lastUpdtDt;
	private String telNo1;
	private String telNo2;
	private String telNo3;
	private String telNo4;
	private String telNo5;
	private String telNo6;
	private String telNo7;
	private String telNo8;
	private String telNo9;
	private String telNo10;
	private String dtlRgnSeCd;
	private String dtlRgnSeCdNm;

	/**
	 * 데이터모델목록
	 */
	private List<DataModelManageVO> dataModelManageVOList = new ArrayList<>();

	private List<String> delDataMdlIdList = new ArrayList<>();

	private List<String> delDataFldIdList = new ArrayList<>();

	/**
	 * 검색조건 시작일
	 */
	private String searchBeginRegDt;

	/**
	 * 검색조건 종료일
	 */
	private String searchEndRegDt;

	/**
	 * 검색조건 상태
	 */
	private String searchStts;

	/**
	 * Platform DB에서 조회한 AE를 Manager에서 사용 가능하도록 생성한다.
	 */
	public DeviceManageVO(PlfDefaultVO plfDefaultVO, EgovMap srvcMap) {
		this.ri = plfDefaultVO.getRi();

		String plfEt = plfDefaultVO.getEt();
		DateTimeFormatter plfFormat = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss");
		DateTimeFormatter mngFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");

		LocalDate date = LocalDateTime.parse(plfEt, plfFormat).toLocalDate();
		this.dvcExpryYmd = date.format(mngFormat);
		this.srvcNm = (String)srvcMap.get("srvcNm");
	}
}
