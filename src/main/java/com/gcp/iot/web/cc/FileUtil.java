package com.gcp.iot.web.cc;

import com.gcp.iot.web.cc.fm.vo.DetailFileVO;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.activation.MimetypesFileTypeMap;

import org.apache.commons.io.FilenameUtils;

public final class FileUtil {

//	private static String UPLOAD_ROOT_SYSTEM_PATH = ContextLoader.getCurrentWebApplicationContext().getServletContext().getRealPath(Constants.UPLOAD_ROOT_WEB_PATH);

//	public static String getSystemPathForUpload() {
//		return UPLOAD_ROOT_SYSTEM_PATH;
//	}

	/**
	 * 저장 될 Directory가 없을 경우 생성 시킨다.
	 * @author choimunsik
	 * @param strDirPath : 확인 할 폴더 경로 값
	 * 	ex) "C:\\Sample"
	 * @throws IOException
	 */
	public static boolean makeDirGenerator(String strDirPath, String filePath) throws IOException {
		File uploadPath = new File(strDirPath);
		//System.out.println("uploadPath :"+uploadPath);
		if(!uploadPath.exists()){
			if(uploadPath.mkdirs()){
				//System.out.println("directory생성 성공");
			}else{
				System.err.println("directory생성 실패1");
			}
		}
		File objFile = new File(strDirPath + File.separatorChar + filePath + File.separatorChar);
		if (!objFile.exists()) {
			if(objFile.mkdirs()){
				//System.out.println("directory생성 성공");
				return true;
			}else{
				System.err.println("directory생성 실패2");
				return false;
			}
		} else {
			return true;
		}
	}


	/**
	 * MultipartFile의 MimeType 조회
	 * @author choimunsik
	 * @param multipartFile : 조회 할 MultipartFile
	 * @throws Exception
	 */
/*	public static String getMimeType(MultipartFile mFile) throws Exception {
		//확장자를 변경하여 업로드 할 수도 있기에 파일의 header에서 mimetype정보를 가져옴.
		File file = new File(mFile.getOriginalFilename());

		AutoDetectParser parser = new AutoDetectParser();
		parser.setParsers(new HashMap<MediaType, Parser>());

		Metadata metadata = new Metadata();
		metadata.add(TikaMetadataKeys.RESOURCE_NAME_KEY, file.getName());

		//InputStream stream = new FileInputStream(file);
		InputStream stream = mFile.getInputStream();
		parser.parse(stream, new DefaultHandler(), metadata, new ParseContext());
		stream.close();

		return metadata.get(HttpHeaders.CONTENT_TYPE);
	}	*/


	/**
	 * 허용 된 MimeType 여부를 확인
	 * @author choimunsik
	 * @param multipartFile : 확인 할 MultipartFile
	 * @param allowedMimeTypes : 승인 된 MimeType 배열
	 * @throws Exception
	 * @return : true(Allowed), false(Block)
	 */
/*	public static boolean isAllowedMimeType(MultipartFile multipartFile, String[] allowedMimeTypes) throws Exception {
		if (multipartFile.isEmpty()){
			return false;
		}

		if (allowedMimeTypes.length == 0){
			return true;
		}

		String strMimeType = getMimeType(multipartFile).trim();
		for (String allowdMimeType : allowedMimeTypes) {
			if(strMimeType.startsWith(allowdMimeType.trim()) )
				return true;
		}

		return false;
	}	*/


	/**
	 * 지정한 strFullFilePath(파일경로+파일명포함)의 파일을 삭제한다.
	 * @author choimunsik
	 * @param strFullFilePath : 삭제할 파일 전체 경로
	 * @throws IOException
	 */
	public static Map<String, Object> removeSingleFile(String strFullFilePath) throws IOException {
		Map<String, Object> objRtMap = new HashMap<String, Object>();
		File objFile = null;
		int intFileCount = 0;
		long lngFileSize = 0;

		if (!(strFullFilePath == null)) {
			objFile = new File(strFullFilePath);

			if (objFile.exists()) {

				if (objFile.exists()) {
					long lngSpotFileSize = objFile.length();

					if (objFile.delete()) {

						intFileCount++;
						lngFileSize += lngSpotFileSize;

	        		}
	        	}
        	}
    	}

		objRtMap.put("RT_FILE_COUNT", intFileCount);
		objRtMap.put("RT_FILE_SIZE", lngFileSize);
		return objRtMap;
	}

	public static Map<String, Object> removeMultipleFileVO(List<DetailFileVO> arrFullFilePath) throws IOException {
		Map<String, Object> objRtMap = new HashMap<String, Object>();
		File objFile = null;
		int intTotalFileCount = 0;
		long lngTotalFileSize = 0;

		if (!(arrFullFilePath == null)) {
			for (DetailFileVO detailFileVO : arrFullFilePath) {
				objFile = new File(detailFileVO.getFilePath());
				if (objFile.exists()) {
					long lngFileSize = objFile.length();

	        		if (objFile.delete()) {
		        		intTotalFileCount++;
		        		lngTotalFileSize += lngFileSize;
	        		}
	        	}
	    	}
    	}

    	objRtMap.put("RT_TOTAL_FILE_COUNT", intTotalFileCount);
    	objRtMap.put("RT_TOTAL_FILE_SIZE", lngTotalFileSize);
    	return objRtMap;
    }


	/**
	 * 파일명 중복 체크 후 Suffix 추가
	 * @author choimunsik
	 * @param strFullFilePath : 중복 확인 할 전체 파일 경로
	 * 	ex) "C:\\Sample\\Sample.jpg"
     * @throws IOException
	 * @return : 치환 된 전체 파일 경로
	 */
	public static String getUniqueFileName(String strFullFilePath) throws IOException {
		File objFile = null;
		String strFullPath = FilenameUtils.getFullPath(strFullFilePath);
		String strBaseName = FilenameUtils.getBaseName(strFullFilePath);
		String strExtension = FilenameUtils.getExtension(strFullFilePath);
		int intCnt = 0;

		do {
			objFile = new File (strFullFilePath);
			if (objFile.exists()) {
				intCnt++;

				strBaseName += intCnt;

				strFullFilePath = strFullPath + strBaseName + "." + strExtension;
			}
		} while (objFile.exists());

	    return strFullFilePath;
	}


	/**
	 * 해당파일의 MimeType을 가져옴.
	 * @param fileName
	 * @return
	 */
	public static String findMimeType(String fileName) {
		return new MimetypesFileTypeMap().getContentType(fileName);
	}



}
