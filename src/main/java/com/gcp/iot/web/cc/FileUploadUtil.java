package com.gcp.iot.web.cc;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

/**
 * 파일 업로드 util
 * @author syoh
 * @since 2022.05.16
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *  수정일      수정자      수정내용
 *  -------            --------        ---------------------------
 *  2022.05.16  syoh     최초 생성
 *
 *  </pre>
 */

@Component
public class FileUploadUtil {


	/**
	 * 이미지 파일 확장자 목록
	 */
	public static final String[] IMG_EXT_ARR = {"JPG","JPEG","PNG","GIF","BMP"};

	/**
	 * 업로드 허용 파일 전체 확장자 목록
	 */
	public static final String[] ALL_EXT_ARR = {"JPG","JPEG","PNG","GIF","BMP","DOC","HWP","PDF","XLS","XLSX","TXT","PPT","PPTX","ZIP"};

	/**
	 * 파일 확장자 체크
	 * @param mtrq
	 * @param fileName form의 input file name
	 * @param allowExtArray 허용할 파일 확장자
	 * @return
	 */
	public static boolean checkFileExt(MultipartHttpServletRequest mtrq, String fileName, String[] allowExtArray) {
		List<MultipartFile> files = mtrq.getFiles(fileName);
		boolean resultValue = true;

		if(files.size()>0){
			for(int i=0; i<files.size(); i++){
				MultipartFile file = files.get(i);

				if(null == file) continue;

				String orgFileNm = file.getOriginalFilename();							// 원본 파일 명
				String upFileExt = orgFileNm.substring(orgFileNm.lastIndexOf(".") + 1);	// 파일 확장자

				// 파일 여부
				boolean fileSe = seFile(upFileExt, allowExtArray);

				if(!(fileSe)){
					resultValue = false;
					break;
				}

			}
		}
		return resultValue;
	}

	/**
	 * 파일 확장자 체크2
	 * @param fileNm
	 * @param allowExts
	 * @return
	 */
	public static boolean checkFileExt(String fileNm, String allowExts) {

		String ext = fileNm.substring(fileNm.lastIndexOf(".")).toLowerCase();

		for (String allow : allowExts.split(",")) {

			if (allow.equals(ext)) {
				return true;
			}
		}

		return false;
	}


	/**
	* @method 설명 : 이미지파일여부 확인
	* @param String 확장자
	* @return boolean 확장자 일치 여부
	* @exception
	*/
	public static boolean seImgFile(String ext){
		boolean imgSe = false;

		for(int j=0; j<IMG_EXT_ARR.length; j++){
			if(ext.equalsIgnoreCase(IMG_EXT_ARR[j])){
				imgSe = true;
				break;
			}
		}

		return imgSe;
	}

	/**
	* @method 설명 : 파일여부 확인
	* @param String 확장자
	* @return boolean 확장자 일치 여부
	* @exception
	*/
	public static boolean seFile(String ext, String[] allowExtArray){
		boolean fileSe = false;

		for(int i=0; i<allowExtArray.length; i++){
			if(ext.equalsIgnoreCase(allowExtArray[i])){
				fileSe = true;
				break;
			}
		}

		return fileSe;
	}

	/**
	* @method 설명 : 파일 업로드
	* @param Map<String, Object>, MultipartHttpServletRequest
	* @return String 파일 ID
	* @exception RuntimeException, IOException
	*/
	/*public static List<HashMap<String, Object>> fileListUpload(String jobSe, Map<String, UploadFile[]> uploadFiles) throws RuntimeException, IOException {
		List<HashMap<String, Object>> resultList = new ArrayList<HashMap<String, Object>>();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd", Locale.KOREA);
		Calendar cal = Calendar.getInstance();
		String toDay = sdf.format(cal.getTime());

		String path = EgovProperties.getProperty("upload.real.path");
//		String jobByPath = EgovProperties.getProperty( jobSe+".jobby.path");
		String jobByPath = jobSe + File.separator;
		String dtlPath = toDay + File.separator;

		// 파일 디렉토리 존재여부 확인 후 없으면 생성
		//String upPathStr = path + jobByPath + dtlPath;
		File upPath = new File(Util.removeRelativePath(path + jobByPath + dtlPath));
		if(!upPath.exists()){
			upPath.mkdirs();
		}

		for(String key : uploadFiles.keySet()) {
			UploadFile[] list = uploadFiles.get(key);
			for(int i=0; i<list.length; i++) {
				UploadFile uploadFile = list[i];
				HashMap<String, Object> resultMap = new HashMap<String, Object>();

				String orgFileNm = uploadFile.getFileName();							// 원본 파일 명
				String upFileExt = orgFileNm.substring(orgFileNm.lastIndexOf(".") + 1);	// 파일 확장자
				String saveFileNm = KeyHelper.getStringKey() + "." + upFileExt;			// 저장 파일명
				long fileSize = uploadFile.getFile().length();

				File file = uploadFile.getFile();
				File myfile = new File(Util.removeRelativePath(path + jobByPath + dtlPath), FilenameUtils.getName(saveFileNm));
				Files.copy(file.toPath(), myfile.toPath(), StandardCopyOption.REPLACE_EXISTING);

				resultMap.put("filePath", path + jobByPath + dtlPath);
				resultMap.put("orgFileNm", orgFileNm);
				resultMap.put("fileExt", upFileExt);
				resultMap.put("saveFileNm", saveFileNm);
				resultMap.put("fileSize", fileSize);

				resultList.add(resultMap);
			}
		}
		return resultList;
	}*/


	/**
	* @method 설명 : 파일 업로드 return map
	* @param Map<String, Object>, MultipartHttpServletRequest
	* @return Map<String, String>
	* @exception RuntimeException, IOException
	*/
//	public static Map<String, String> fileUploadReturnMap(DataRequest dataRequest,String dmName) throws Exception {
//
//		Map<String, String> fileMap = new HashMap<String, String>();
//		Map<String, UploadFile[]> uploadedFiles = dataRequest.getUploadFiles();
//
//		if(uploadedFiles.isEmpty()) {
//			return fileMap;
//		}
//
//		//Map<String, Object> reqParam = XBUtil.getParamMap(dataRequest, dmName);
//		Map<String, Object> reqParam = new HashMap<String, Object>();	// 파일 업로드 새로 작성 필요.
//		String strMasterId = reqParam.get("strMasterId") != null ? String.valueOf(reqParam.get("strMasterId")) : "";
//		String strUserDefinePgmId = reqParam.get("strUserDefinePgmId") != null ? String.valueOf(reqParam.get("strUserDefinePgmId")) : "rep";
//		String strAttcFileNo = reqParam.get("strAttcFileNo") != null ? String.valueOf(reqParam.get("strAttcFileNo")) : "";
//
//		List<HashMap<String, Object>> atchFileList = fileListUpload(strUserDefinePgmId, uploadedFiles);
//
//		int atchFileNo = -1;
//		if("".equals(strAttcFileNo)) {
//			atchFileNo = 0;
//		} else {
//			atchFileNo = Integer.parseInt(strAttcFileNo);
//		}
//
//		// 파일 아이디가 없는 경우(최초 파일 업로드)
//		if(atchFileNo == 0) {
//			atchFileNo = cmFileSVC.getAtchFileNo();
//
//			// 첨부파일 마스터 등록
//			HashMap<String, String> masterFile = new HashMap<String, String>();
//			masterFile.put("fileId", String.valueOf(atchFileNo));
//			masterFile.put("fileSeCd", strUserDefinePgmId);
//			cmFileSVC.insertMasterFile(masterFile);
//		}
//
//		for(HashMap<String, Object> file : atchFileList) {
//			file.put("fileId", atchFileNo);
//			if("".equals(strMasterId) || "".equals(strAttcFileNo)) {
//				file.put("fileSts", "T");
//			} else {
//				file.put("fileSts", "S");
//			}
//			cmFileSVC.insertFile(file);
//		}
//		// 1. 첨부파일 등록 하여야 함.
//		fileMap.put("attcFileNo", String.valueOf(atchFileNo));
//
//		return fileMap;
//
//	}
}
