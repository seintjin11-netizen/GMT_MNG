package com.gcp.iot.web.cc.fm.web;



import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.gcp.iot.web.cc.Constants;
import com.gcp.iot.web.cc.aa.LoginUser;
import com.gcp.iot.web.cc.fm.service.CmFileService;
import com.gcp.iot.web.cc.fm.vo.DetailFileVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import org.springframework.security.core.Authentication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class FileController {
	private static final Logger LOGGER = LoggerFactory.getLogger(FileController.class);

/*    @Autowired
    private MessageUtil messageUtil;	*/

	@Autowired
	private CmFileService cmfileServiceImpl;

	@RequestMapping(value="/cc/fm/fileDownload.do" , method = RequestMethod.POST)
	public void fileDownload(@LoginUser LoginVO loginVO, @RequestParam(value="fileId", required=true) String fileId, @RequestParam(value="fileSn", required=true) String fileSn, HttpServletRequest request, HttpServletResponse response) throws Exception {

		SecurityContext securityContext = SecurityContextHolder.getContext();
		Authentication authentication = securityContext.getAuthentication();
		String user = "";

    	/*if(authentication != null) {
			LoginVO loginVO = (LoginVO)authentication.getDetails();
			user = loginVO.getUserId();
		}
*/
	    DetailFileVO fileVO = new DetailFileVO();
	    fileVO.setFileId(fileId); // 파일 ID
	    fileVO.setFileSn(fileSn); // 파일 시퀀스
	    fileVO = cmfileServiceImpl.selectFileInfo(fileVO);
		if (fileVO != null) {
			cmfileServiceImpl.fileDownload(fileVO, response);
		}
	    //String accsAuth = fileVO.getAcsAuthrt(); // 접근권한

	    /*if (fileVO != null) {
	        // 파일에 걸려있는 접근 권한 체크
	        if (accsAuth.equals("public")) {
	        	//파일 다운로드
	        //파일 접근 권한이 없는 경우
	        } else {
	        	String fileAuthId = fileVO.getRegId();
	        	//작성자 아디디와 현재 세션 아이디 비교
	        	if(user.equals(fileAuthId)) {
	        		//파일 다운로드
	        		cmfileServiceImpl.fileDownload(fileVO, response);
	        	}else {
	        		// 접근 권한이 없을 경우
	        		response.setStatus(HttpServletResponse.SC_FORBIDDEN);
	        	}
	        }
	    }*/
	}

    @RequestMapping(value = "/cc/fm/deleteFile.do", method = RequestMethod.POST, produces="application/json;charset=UTF-8")
	@ResponseBody
	public ModelMap deleteFile(@RequestParam(value="fileId",required=true) String fileId,@RequestParam(value="fileSn",required=true) String fileSn,HttpServletRequest request) throws Exception {

		SecurityContext securityContext = SecurityContextHolder.getContext();
		Authentication authentication = securityContext.getAuthentication();
		String user = "";

    	if(authentication != null) {
			LoginVO loginVO = (LoginVO)authentication.getDetails();
			user = loginVO.getUserId();
    	}

    	ModelMap resultMap = new ModelMap();

		DetailFileVO fileVO = new DetailFileVO();
		fileVO.setFileId(fileId);//파일 아이디
		fileVO.setFileSn(fileSn); //파일 시퀀스

		fileVO = cmfileServiceImpl.selectFileInfo(fileVO);

		//작성자와 현재 세션 유저 비교
		if(fileVO.getRegId().equals(user)){
			if(cmfileServiceImpl.deleteFile(fileVO) < 1 ) {
				resultMap.put("code", Constants.FILE_DELETE_DATA_CODE);
				//resultMap.put("message", messageUtil.getMessage("filedelete.database.msg"));
				resultMap.put("success", "fail");
				return resultMap;
			}
			if(cmfileServiceImpl.deleteDetailFile(fileVO)< 1) {
				resultMap.put("code", Constants.FILE_DELETE_DATA_CODE);
				//resultMap.put("message", messageUtil.getMessage("filedelete.database.msg"));
				resultMap.put("success", "fail");
				return resultMap;
			}
			resultMap.put("success", "success");
		}else {
			resultMap.put("success", "noAuth");
		}

 		resultMap.put("success", "success");

		return new ModelMap("data", resultMap);
	}

    @RequestMapping(value = "/cc/fm/downloadFile.do", method = RequestMethod.GET)
    public void downloadFile(@RequestParam(value="fileId",required=true) String fileId,
                           HttpServletRequest request, HttpServletResponse response) throws Exception {

		DetailFileVO fileVO = new DetailFileVO();
		fileVO.setFileId(fileId); // 파일 ID
		fileVO.setFileSn("1"); // 파일 시퀀스
		fileVO = cmfileServiceImpl.selectFileInfo(fileVO);
		if (fileVO != null) {
			cmfileServiceImpl.fileDownload(fileVO, response);
		}
    }
}
