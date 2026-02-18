package com.gcp.iot.web.cc.fm.service.impl;

import com.gcp.iot.web.cc.Constants;
import com.gcp.iot.web.cc.FileUtil;
import com.gcp.iot.web.cc.MessageUtil;
import com.gcp.iot.web.cc.fm.mapper.CmFileMapper;
import com.gcp.iot.web.cc.fm.service.CmFileService;
import com.gcp.iot.web.cc.fm.vo.DetailFileVO;
import com.gcp.iot.web.cc.fm.vo.FileUploadResultVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;


/**
 * [시스템관리]첨부파일 관리 서비스 클래스
 * @author syoh
 * @since 2022.05.12
 * @version 1.0
 *
 * <pre>
 * == 개정이력(Modification Information)==
 * 수정일                 수정자          수정내용
 * -------      -------   ----------------------------
 * 2022.05.12   syoh           최초 작성
 *
 * COPYRIGHT 2023 GMT.. ALL RIGHT RESERVED.
 * </pre>
 */
@Service
@Primary
public class CmFileServiceImpl implements CmFileService {

	@Resource(name = "cmFileMapper")
	CmFileMapper cmFileMapper;

	@Autowired(required = false)
	private MessageUtil messageUtil;

	@Value("${save.file.folder.root.path}")
	private String SAVE_FILE_FOLDER_ROOT_PATH;

	@Value("${notice.file.size}")
	private String NOTICE_FILE_SIZE;

	@Value("${notice.file.totalSize}")
	private String NOTICE_FILE_TOTALSIZE;

	@Value("${notice.file.mimetype}")
	private String NOTICE_FILE_MIMETYPE;

//	@Value("${upload.root.system.path}")
//	private String UPLOAD_ROOT_SYSTEM_PATH;
	/**
	 * 첨부파일 정보 조회
	 * @param fileVO 파일조회조건
	 * @return FileVO
	 * @throws Exception
	 */
	@Override
	public DetailFileVO selectFileInfo(DetailFileVO fileVO) {
		return cmFileMapper.selectFileInfo(fileVO);
	}

	/**
	 * 첨부파일 정보 등록
	 * @param fileList 업로드 파일 목록
	 * @param user 업로드 사용자
	 * @return Integer
	 * @throws Exception
	 */

	@Override
	public HashMap<String, Object> insertFileUpload(List<DetailFileVO> fileList , String user) throws Exception {
		HashMap<String, Object> rtnMap = new HashMap<String, Object>();

		// 상세저장을 위해 추가
		int num = 1;

		// 결과 상태 초기화
		rtnMap.put("result", "false");

		if(!fileList.isEmpty()){

			String fileId = fileList.get(0).getFileId();
			rtnMap.put("fileId", fileId);

			DetailFileVO fileGrpVO = new DetailFileVO();
			fileGrpVO.setFileId(fileId);
			fileGrpVO.setRegId(user);
			fileGrpVO.setMdfcnId(user);
			int grpInsertCnt = cmFileMapper.insertFileUpload(fileGrpVO);

			for(DetailFileVO fileVO: fileList){
				String name = fileVO.getAtchFileNm();

				if(name != null) {
					name = name.replaceAll("<", "&lt;");
					name = name.replaceAll(">", "&gt;");
				}

				fileVO.setFileId(fileId);
				fileVO.setAtchFileNm(name);
				fileVO.setFileSn(Integer.toString(num));
				if(user != null) {
					fileVO.setMdfcnId(user);	// 수정자ID
					fileVO.setRegId(user);	// 등록자ID
				}

				//첨부파일 정보 업로드 체크
				if(grpInsertCnt > 0) {
					//첨부파일 정보 디테일 업로드 체크
					if(cmFileMapper.insertFileUploadDetail(fileVO) > 0) {
						num++;
						rtnMap.put("result", "true");
					}else {
						//첨부파일 정보 디테일 insert 실패 시
						FileUtil.removeMultipleFileVO(fileList);
						rtnMap.put("result", "false");
						break;
					}
				}else {
					//첨부파일 정보 insert 실패 시
					FileUtil.removeMultipleFileVO(fileList);
					rtnMap.put("result", "false");
					break;
				}
			}
		}

		return rtnMap;
	}

	/**
	 * 첨부파일 정보 삭제
	 * @param fileVO
	 * @return Integer
	 * @throws Exception
	 */
	@Override
	public int deleteFile(DetailFileVO fileVO) throws Exception {
		return cmFileMapper.deleteFile(fileVO);
	}

	/**
	 * 첨부파일 정보 디테일 삭제
	 * @param fileVO
	 * @return Integer
	 * @throws Exception
	 */
	@Override
	public int deleteDetailFile(DetailFileVO fileVO) throws Exception {
		return cmFileMapper.deleteDetailFile(fileVO);
	}

	/**
	 * File 그룹 저장
	 *
	 * @param request : multipartHttpServletRequest
	 * @param originFileId : 기존 fileId. 기존에 fileId가 없었다면 null로 전달할 것
	 * @param deleteFileList : 삭제할 file 목록. 삭제할 파일이 없다면 null로 전달할 것
	 * @return FileUploadResultVO
	 */
	@Override
	public FileUploadResultVO saveFileGroup(HttpServletRequest request, String originFileId, List<DetailFileVO> deleteFileList) throws Exception{

		FileUploadResultVO resultVO = new FileUploadResultVO();

		//파일경로, 크기, 총크기, 파일타입
		String filePath = "Upload";
		long fileSize = Long.parseLong(NOTICE_FILE_SIZE);
		long fileTotalSize = Long.parseLong(NOTICE_FILE_TOTALSIZE);
		String[] fileType = NOTICE_FILE_MIMETYPE.split(",");
		String strRtFileFullPath;
		MultipartHttpServletRequest multipartHttpServletRequest = (MultipartHttpServletRequest)request;
		List<MultipartFile> arrMultipartFiles = multipartHttpServletRequest.getFiles(Constants.FILE_UPLOAD_FIELD_NAME);

		String strFileName, strExtension, strFileMimeType;
		File objFile = null;

		ArrayList<DetailFileVO> arrDetailFileVO = new ArrayList<>();
		long lngTotalSize = 0L;

		String newFileId = UUID.randomUUID().toString();

		//네트워크드라이버에 저장할 패스 z:
		String strSaveDirPath = SAVE_FILE_FOLDER_ROOT_PATH + File.separatorChar + filePath + File.separatorChar + newFileId + File.separator;
		String dbFilePath = File.separatorChar + filePath + File.separatorChar + newFileId + File.separator;

		if (!FileUtil.makeDirGenerator(SAVE_FILE_FOLDER_ROOT_PATH, filePath + File.separatorChar + newFileId)) {
			resultVO.setResultCd(Constants.FILE_UPLOAD_DIRECTORY_CODE);
//			resultVO.setResultMsg(messageUtil.getMessage("fileupload.directory.msg"));
			resultVO.setResultMsg("파일업로드 메시지");
			return resultVO;
		}


		//기존에 파일ID가 있었다면
		if(originFileId != null){
			//기존에 있던 파일 목록을 새로운 그룹으로 복사
			DetailFileVO originFileVO = new DetailFileVO();
			originFileVO.setFileId(originFileId);
			List<DetailFileVO> originFileList = cmFileMapper.selectFileInfoList(originFileVO);
			if(!originFileList.isEmpty()){
				for(DetailFileVO detailFileVO : originFileList){

					boolean isDeleteFile = false;

					//파일이 삭제 파일 목록에 있는지 확인
					if(deleteFileList!=null && !deleteFileList.isEmpty()) {
						for (DetailFileVO deleteFileVO : deleteFileList) {
							if (detailFileVO.getFileId().equals(deleteFileVO.getFileId())
									&& detailFileVO.getFileSn().equals(deleteFileVO.getFileSn())) {
								isDeleteFile = true;
								break;
							}
						}
					}

					//파일이 삭제된 파일 목록에 포함되어 있지 않으면
					if(!isDeleteFile){
						//파일을 복사해서 새로운 그룹으로 넣는다.
						String newFileName = UUID.randomUUID().toString();
						strRtFileFullPath = FileUtil.getUniqueFileName(strSaveDirPath + newFileName);

						File originFile = new File(SAVE_FILE_FOLDER_ROOT_PATH + File.separatorChar + detailFileVO.getFilePath());
						File copyFile = new File(strRtFileFullPath);

						FileUtils.copyFile(originFile, copyFile);

						detailFileVO.setFileId(newFileId);
						detailFileVO.setFilePath(dbFilePath + newFileName);

						arrDetailFileVO.add(detailFileVO);
					}
				}
			}
		}

		//새로 추가한 파일을 업로드
		for (MultipartFile multipartFile : arrMultipartFiles) {
			if (!multipartFile.isEmpty()) {
				if (multipartFile.getSize() > 0) {

					strFileName = multipartFile.getOriginalFilename();
					strExtension = FilenameUtils.getExtension(strFileName);
					strFileMimeType = FileUtil.findMimeType(strFileName);

					// MimeType 체크
					/*if (!FileUtil.isAllowedMimeType(multipartFile, fileMimeType)) {
						FileUtil.removeMultipleFile(arrCacheFullFilePath);

						objRtMap.put("RT_CODE", Constants.FILE_UPLOAD_MIMETYPE_CODE);
						objRtMap.put("RT_MSG", messageUtil.getMessage("fileupload.mimetype.msg"));
						return objRtMap;
					}*/

					// Size 체크
					if (multipartFile.getSize() > fileSize) {
						FileUtil.removeMultipleFileVO(arrDetailFileVO);

						resultVO.setResultCd(Constants.FILE_UPLOAD_SIZE_CODE);
						resultVO.setResultMsg(messageUtil.getMessage("fileupload.size.msg"));
						return resultVO;
					}

					lngTotalSize += multipartFile.getSize();

					// 총 Size 체크
					if (lngTotalSize > fileTotalSize) {
						FileUtil.removeMultipleFileVO(arrDetailFileVO);
						resultVO.setResultCd(Constants.FILE_UPLOAD_TOTALSIZE_CODE);
						resultVO.setResultMsg(messageUtil.getMessage("fileupload.totalsize.msg"));
						return resultVO;
					}

					String newFileName = UUID.randomUUID().toString();
					strRtFileFullPath = FileUtil.getUniqueFileName(strSaveDirPath + newFileName);

					objFile = new File(strRtFileFullPath);

					multipartFile.transferTo(objFile);

					DetailFileVO detailFileVO = new DetailFileVO();
					detailFileVO.setFileId(newFileId);
					detailFileVO.setFileSz(multipartFile.getSize());
					detailFileVO.setAtchFileNm(strFileName);
					detailFileVO.setFilePath(dbFilePath + newFileName);
					detailFileVO.setFileExtn(strExtension);
					detailFileVO.setUseYn("Y");

					arrDetailFileVO.add(detailFileVO);

				}
			}
		}

		DetailFileVO deleteFileVO = new DetailFileVO();
		if(!arrDetailFileVO.isEmpty()) {
			//사용자정보
			SecurityContext securityContext = SecurityContextHolder.getContext();
			Authentication authentication = securityContext.getAuthentication();
			String user = "";
			if (authentication != null) {
				LoginVO loginVO = (LoginVO) authentication.getDetails();
				user = loginVO.getUserId();
			}

			//파일 공통 테이블에 insert
			insertFileUpload(arrDetailFileVO, user);

			//기존 파일ID 그룹 USE_YN을 N으로 업데이트
			deleteFileVO.setFileId(originFileId);
			cmFileMapper.deleteFile(deleteFileVO);

			resultVO.setResultMsg("Success to fileupload");
			resultVO.setFileId(newFileId);
			resultVO.setFileCount(arrDetailFileVO.size());
			resultVO.setResultCd(Constants.FILE_UPLOAD_SUCCESS_CODE);

			return resultVO;
		}

		deleteFileVO.setFileId(originFileId);
		cmFileMapper.deleteFile(deleteFileVO);
		resultVO.setFileId(null);
		resultVO.setResultCd(Constants.FILE_UPLOAD_SUCCESS_CODE);

		return resultVO;
	}

	/**
	 * 파일 다운로드
	 *
	 * @return
	 * @throw Exception
	 * */
	@Override
	public void fileDownload(DetailFileVO fileVo,HttpServletResponse response) throws Exception {
		String noticePath = SAVE_FILE_FOLDER_ROOT_PATH;
		String filePath = fileVo.getFilePath();// 파일 경로
		String realFileName = fileVo.getAtchFileNm(); //원본 파일 명
		String encodedFileName = URLEncoder.encode(realFileName, "UTF-8").replaceAll("\\+", "%20"); // 파일명 인코딩

		//파일 생성
		File downloadFile = new File(noticePath + filePath);

		//파일이 존재할 때
		if (downloadFile.exists()) {
			// 응답 헤더 설정
			response.setContentType("application/octet-stream");
			response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + encodedFileName);
			response.setContentLength((int)downloadFile.length());

			try (
					BufferedInputStream in = new BufferedInputStream(new FileInputStream(downloadFile));
					BufferedOutputStream out = new BufferedOutputStream(response.getOutputStream())
			) {

				byte[] buffer = new byte[4096];
				int bytesRead;
				while ((bytesRead = in.read(buffer)) != -1) {
					out.write(buffer, 0, bytesRead);
				}

                out.flush();
            }
        } else {
            throw new FileNotFoundException("파일이 존재하지 않음");
        }
	}
}
