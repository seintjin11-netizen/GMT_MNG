/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : UserManageServiceImpl.java
 * Author       : 정수지
 * Created on 2025. 02. 10.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.um.service.impl;

import com.gcp.iot.web.cc.CryptoARIAUtil;
import com.gcp.iot.web.cc.EgovFileScrty;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.ss.um.mapper.UserManageMapper;
import com.gcp.iot.web.ss.um.service.UserManageService;
import com.gcp.iot.web.ss.um.vo.AuthorCodeVO;
import com.gcp.iot.web.ss.um.vo.UserManageVO;
import com.gcp.iot.web.ua.uc.mapper.UserUpdateMapper;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.gcp.iot.web.ua.ul.vo.LoginVO;
import com.gcp.iot.web.ua.ur.mapper.UserRegistMapper;
import com.gcp.iot.web.ua.ur.vo.UserRegistVO;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 사용자 관리 서비스 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 2. 10.</li>
 */
@Service
@RequiredArgsConstructor
public class UserManageServiceImpl implements UserManageService {

	private static final String TELNO_REGEX = "\\d+";
	private static final int TELNO_MAX_LENGTH = 11;
	private static final String EMAIL_REGEX = "^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$";

	private final UserManageMapper userManageMapper;
	private final UserUpdateMapper userUpdateMapper;
	private final CryptoARIAUtil cryptoARIAUtil;
	private final UserRegistMapper userRegistMapper;

	@Value("${user.init_password}")
	private String initPw;

	/**
	 * 사용자 관리 목록을 조회
	 * @param userManageVO
	 * @return List<UserManageVO>
	 * @throws Exception
	 */
	@Override
	public List<UserManageVO> selectUserManageList(UserManageVO userManageVO) throws Exception {
		List<UserManageVO> list = userManageMapper.selectUserManageList(userManageVO);
		if (userManageVO.getSearchCondition().equals("3")) {
			list = list.stream()
					.filter(vo -> {
						String email = cryptoARIAUtil.decryptData(vo.getEmlAddrEncpt());
						return email.contains(userManageVO.getSearchKeyword());
					}).collect(Collectors.toList());
		} else if (userManageVO.getSearchCondition().equals("4")) {
			list = list.stream()
					.filter(vo -> {
						String tel = cryptoARIAUtil.decryptData(vo.getTelnoEncpt());
						return tel.contains(userManageVO.getSearchKeyword());
					}).collect(Collectors.toList());
		}
		for (UserManageVO vo : list) {
			String telEncpt = vo.getTelnoEncpt();
			String emailEncpt = vo.getEmlAddrEncpt();

			vo.setTelNo((telEncpt != null && !telEncpt.isEmpty()) ? formatPhoneNumber(cryptoARIAUtil.decryptData(telEncpt)) : "");
			vo.setEmlAddr((emailEncpt != null && !emailEncpt.isEmpty()) ? cryptoARIAUtil.decryptData(emailEncpt) : "");
		}
		return list;
	}

	/**
	 * 사용자 관리 목록 갯수를 조회
	 * @param userManageVO
	 * @return Integer
	 * @throws Exception
	 */
	@Override
	public int selectUserManageListCnt(UserManageVO userManageVO) throws Exception {

		return userManageMapper.selectUserManageListCnt(userManageVO);
	}

	/**
	 * 사용자 관리 상세 조회
	 * @param userManageVO
	 * @return UserManageVO
	 * @throws Exception
	 */
	@Override
	public UserManageVO selectUserManageDetail(UserManageVO userManageVO) throws Exception {
		UserManageVO result = userManageMapper.selectUserManageDetail(userManageVO);
		String telEncpt = result.getTelnoEncpt();
		if(telEncpt != null){
        	result.setTelNo((!telEncpt.isEmpty()) ? formatPhoneNumber(cryptoARIAUtil.decryptData(telEncpt)) : "");
		}
		String emailEncpt = result.getEmlAddrEncpt();
		if(emailEncpt != null){
        	result.setEmlAddr((!emailEncpt.isEmpty()) ? cryptoARIAUtil.decryptData(emailEncpt) : "");
		}
        return result;
	}

	/**
	 * 사용자 비밀번호 초기화
	 * @param userManageVO
	 * @throws Exception
	 */
	@Override
	public void updateUserPasswordInitl(UserManageVO userManageVO) throws Exception {
		String encryptPassword = EgovFileScrty.encryptPassword(userManageVO.getPswdEncpt(), userManageVO.getUserId());
		userManageVO.setPswdEncpt(encryptPassword);

		userManageMapper.updateUserPasswordInitl(userManageVO);
	}


	@Override
	public List<AuthorCodeVO> selectAuthorCodeList() throws Exception {

		return userManageMapper.selectAuthorCodeList();
	}

	// TODO: 사용자 정보 관리 작업 하면서 수정
	// @Override
	// public void updateUserAuthorCode(UserManageVO userManageVO) throws Exception {
	//
	// 	userUpdateMapper.updateUserAuthorCode(userManageVO);
	// }

	@Override
	public UserManageVO selectClientUserManageDetail(UserManageVO userManageVO) throws Exception {
		return userManageMapper.selectClientUserManageDetail(userManageVO);
	}

	@Override
	public void updateClientUserPasswordInitl(UserManageVO userManageVO) throws Exception {
		String enpassword = initPw;
		userManageVO.setPswdEncpt(enpassword);
//		userManageVO.setPswdEncpt(EgovProperties.getProperty("user.init_password"));
		userManageMapper.updateClientUserPasswordInitl(userManageVO);
	}

	/**
	 * 관리자 사용자 정보 수정
	 * @param userManageVO
	 */
	@Override
	public void ManageUpdateUserInfo(LoginVO loginVO,UserManageVO userManageVO) {

		userManageVO.setTelnoEncpt(cryptoARIAUtil.encryptData(userManageVO.getTelNo()));
		userManageVO.setEmlAddrEncpt(cryptoARIAUtil.encryptData(userManageVO.getEmlAddr()));
		validatePhoneNumber(userManageVO.getTelNo());
		validateEmail(userManageVO.getEmlAddr());
		userManageVO.setMdfcnId(loginVO.getMdfcnId());
		userManageMapper.ManageUpdateUserInfo(userManageVO);
		userManageMapper.deleteUserSrvc(userManageVO);
		userManageMapper.insertUserSrvc(userManageVO);
	}
	/**
	 * 사용자 서비스 변경
	 * @param userManageVO
	 */
	@Override
	public void updateUserSrvc(UserManageVO userManageVO) {
		userManageMapper.deleteUserSrvc(userManageVO);
		userManageMapper.insertUserSrvc(userManageVO);
	}

	@Override
	public void ManageUpdateUserPassword(LoginVO loginVO, UserManageVO userManageVO) {
		// 새 비밀번호가 현재 비밀번호와 같다면 예외가 발생한다.
		if (EgovFileScrty.checkPassword(userManageVO.getChgPassword(), loginVO.getPswdEncpt(),
				loginVO.getUserId().getBytes())) {
			throw new EyesBoxException(ErrorCode.CHANGE_PASSWORD_MISMATCH);
		}

		// 새 비밀번호가 새 비밀번호 확인과 일치하지 않다면 예외가 발생한다.
		if (!userManageVO.getChgPassword().equals(userManageVO.getCfmPassword())) {
			throw new EyesBoxException(ErrorCode.CFM_PASSWORD_MISMATCH);
		}
		String encryptPassword = EgovFileScrty.encryptPassword(userManageVO.getChgPassword(), userManageVO.getUserId());
		userManageVO.setPswdEncpt(encryptPassword);
		userManageVO.setMdfcnId(loginVO.getUserId());
		userManageMapper.ManageUpdateUserPassword(userManageVO);

	}

	/**
	 * 관리자 사용자 등록
	 * @param loginVO
	 * @param userManageVO
	 */
	@Override
	public void creatreUser(LoginVO loginVO, UserManageVO userManageVO) {
		userManageVO.setRegId(loginVO.getRegId());
		if (!userManageVO.getTelNo().isEmpty()) {
			userManageVO.setTelnoEncpt(cryptoARIAUtil.encryptData(userManageVO.getTelNo()));
			validatePhoneNumber(userManageVO.getTelNo());
		}
		if (!userManageVO.getTelNo().isEmpty()) {
			userManageVO.setEmlAddrEncpt(cryptoARIAUtil.encryptData(userManageVO.getEmlAddr()));
			validateEmail(userManageVO.getEmlAddr());
		}

		UserRegistVO userRegistVO = UserRegistVO.builder().userId(userManageVO.getUserId()).build();

		//사용자 ID중복 검사
		if (userRegistMapper.selectUserIdDuplicate(userRegistVO) != 0) {
			throw new EyesBoxException(ErrorCode.USER_ID_INVALID);
		}

		String encryptPassword = EgovFileScrty.encryptPassword(userManageVO.getPswdEncpt(), userManageVO.getUserId());
		userManageVO.setPswdEncpt(encryptPassword);

		userManageMapper.creatreUser(userManageVO);

		userManageMapper.insertUserAuth(userManageVO);

		if(userManageVO.getUserSrvcList() != null){
			userManageMapper.insertUserSrvc(userManageVO);
		}

	}

	/**
	 * 사용자 일괄 삭제
	 * @param deleteUserList
	 * @throws Exception
	 */
	@Override
	public int deleteUserAll(List<Map<String, Object>> deleteUserList) throws Exception {
		int result = userManageMapper.deleteUserAll(deleteUserList);
		return result;
	}

	/**
	 * 사용자관리 목록 엑셀 다운로드
	 * @param loginVO
	 * @param userManageVO
	 * @param request
	 * @param response
	 * @throws Exception
	 */
	@Override
	public void downloadUserExcel(LoginVO loginVO, UserManageVO userManageVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			userManageVO.setLoginUserId(loginVO.getUserId());
			List<Map<String, Object>> UserList = userManageMapper.selectUserListExcel(userManageVO);
			for (Map<String, Object> user : UserList) {
				String telEncpt = (String) user.get("telnoEncpt");
				String emailEncpt = (String) user.get("emlAddrEncpt");

				// 전화번호 복호화 및 포맷팅
				String telNo = (telEncpt != null && !telEncpt.isEmpty())
						? formatPhoneNumber(cryptoARIAUtil.decryptData(telEncpt))
						: "";
				user.put("telNo", telNo);

				// 이메일 복호화
				String emlAddr = (emailEncpt != null && !emailEncpt.isEmpty())
						? cryptoARIAUtil.decryptData(emailEncpt)
						: "";
				user.put("emlAddr", emlAddr);
			}
			if (UserList.isEmpty()) {
				throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
			}
			String[] headerKey = {
					"rnum", "userNm", "userId", "emlAddr", "telNo", "regDt", "sttsCd"
			};
			XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource("excelTemplates/userManage_template.xlsx"), headerKey, UserList);
			ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "사용자_관리_목록");
		} catch (Exception e) {
//			e.printStackTrace();
			throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
		}
	}

	/**
	 * 전화번호 형식 변경
	 * @param phoneNumber
	 * @return
	 */
	public String formatPhoneNumber(String phoneNumber) {
		if (phoneNumber == null || phoneNumber.length() != 11) {
			return phoneNumber;
		}
		return phoneNumber.replaceAll("^(\\d{3})(\\d{4})(\\d{4})$", "$1-$2-$3");
	}

	private void validatePhoneNumber(String telno) {
		// 연락처 형식에 맞지 않으면 예외가 발생한다.
		if (!telno.matches(TELNO_REGEX)) {
			throw new EyesBoxException(ErrorCode.TELNO_MISMATCH);
		}
		if (telno.length() != TELNO_MAX_LENGTH) {
			throw new EyesBoxException(ErrorCode.TELNO_MISMATCH);
		}
		// 연락처가 11자를 초과하면 예외가 발생한다.
		if (telno.length() > TELNO_MAX_LENGTH) {
			throw new EyesBoxException(ErrorCode.TELNO_LENGTH_INVALID);
		}
	}
	/**
	 * 변경할 사용자 정보 VO의 이메일 원문을 검증한다.
	 * @param email 변경할 사용자 정보 VO의 email 필드
	 */
	private void validateEmail(String email) {
		// 이메일 형식에 맞지 않으면 예외가 발생한다.
		if (!email.matches(EMAIL_REGEX)) {
			throw new EyesBoxException(ErrorCode.EMAIL_MISMATCH);
		}
	}


}
