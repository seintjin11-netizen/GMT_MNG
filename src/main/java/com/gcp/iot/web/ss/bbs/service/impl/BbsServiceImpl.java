/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : BbsServiceImpl.java
 * Author       : 정수지
 * Created on 2025. 03. 10.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.ss.bbs.service.impl;

import com.gcp.iot.web.cc.Constants;
import com.gcp.iot.web.cc.CryptoARIAUtil;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fc.ExcelDownloadUtil;
import com.gcp.iot.web.config.ConfigSysLog;
import com.gcp.iot.web.ss.bbs.mapper.BbsMapper;
import com.gcp.iot.web.ss.bbs.service.BbsService;
import com.gcp.iot.web.ss.bbs.vo.BbsVO;
import com.gcp.iot.web.cc.fm.service.CmFileService;
import com.gcp.iot.web.cc.fm.vo.DetailFileVO;
import com.gcp.iot.web.cc.fm.vo.FileUploadResultVO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.gcp.iot.web.ua.ul.vo.LoginVO;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

/**
 * 게시판 관리 서비스 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 3. 10.</li>
 */

@Service("bbsService")
public class BbsServiceImpl implements BbsService {

    @Resource(name = "bbsMapper")
    private BbsMapper bbsMapper;

    @Autowired
    private CmFileService cmFileService;

    @Value("${notice.file.size}")
    private String NOTICE_FILE_SIZE;

    @Value("${notice.file.totalSize}")
    private String NOTICE_FILE_TOTALSIZE;

    @Value("${notice.file.mimetype}")
    private String NOTICE_FILE_MIMETYPE;
    @Autowired
    private CryptoARIAUtil cryptoARIAUtil;
    @Autowired
    private ConfigSysLog configSysLog;

    /**
     * 게시판 목록을 조회한다.
     * @param bbsVO
     * @return
     * @throws Exception
     */
    @Override
    public List<BbsVO> selectBbsList(BbsVO bbsVO) throws Exception {
        return bbsMapper.selectBbsList(bbsVO);
    }

    /**
     * 대쉬보드를 위한 게시판 목록 조회
     * @param bbsVO
     * @return
     * @throws Exception
     */
    @Override
    public List<BbsVO> selectNoticeDashboardList(BbsVO bbsVO) throws Exception {
        return bbsMapper.selectNoticeDashboardList(bbsVO);
    }

    /**
     * 게시판파일 목록을 조회한다.
     * @param bbsVO
     * @return
     * @throws Exception
     */
    @Override
    public List<DetailFileVO> selectFileInfoList(BbsVO bbsVO) throws Exception {
        return bbsMapper.selectFileInfoList(bbsVO);
    }

    /**
     * 게시판을 등록한다.
     * @param bbsVO
     * @return
     * @throws Exception
     */
    @Override
    public HashMap<String, Object> insertBbs(BbsVO bbsVO) throws Exception {
        HashMap<String, Object> rtnMap = new HashMap<String, Object>();

        bbsMapper.insertBbs(bbsVO);

        rtnMap.put("code", Constants.SUCCESS_CODE);

        return rtnMap;
    }

    /**
     * 게시글 갯수를 조회한다.
     * @param bbsVO
     * @return
     * @throws Exception
     */
    @Override
    public int selectBbsCnt(BbsVO bbsVO) throws Exception {

        return bbsMapper.selectBbsCnt(bbsVO);
    }

    /**
     * 게시판 상세를 조회한다.
     * @param bbsVO
     * @return
     * @throws Exception
     */
    @Override
    public Map<String, Object> selectBbs(BbsVO bbsVO) throws Exception {
        Map<String, Object> result = bbsMapper.selectBbs(bbsVO);
        String emlAddrEncpt = (String) result.get("emlAddrEncpt");

        if (emlAddrEncpt != null && !emlAddrEncpt.isEmpty()) {
            String decryptedEmail = cryptoARIAUtil.decryptData(emlAddrEncpt);
            result.put("emlAddr", decryptedEmail);
        }
        return result;
    }

    @Override
    public BbsVO selectClientBbs(BbsVO bbsVO) throws Exception {

        return bbsMapper.selectClientBbs(bbsVO);
    }

    /**
     * 게시판 파일을 수정한다.
     * @param bbsVO
     * @return
     * @throws Exception
     */
    @Override
    public HashMap<String, Object> updateBbsWithoutFile(BbsVO bbsVO) throws Exception {
        HashMap<String, Object> rtnMap = new HashMap<String, Object>();
        bbsMapper.updateBbs(bbsVO);
        rtnMap.put("code", Constants.SUCCESS_CODE);

        return rtnMap;
    }
    public void updateBbs(BbsVO bbsVO) throws Exception {
        bbsMapper.updateBbs(bbsVO);
    }
    /**
     * 게시판 답글을 수정한다.
     * @param bbsVO
     * @throws Exception
     */
    @Override
    public void updateAns(BbsVO bbsVO) throws Exception {
        bbsMapper.updateAns(bbsVO);
    }

    /**
     * 게시판을 삭제한다.
     * @param bbsVO
     * @throws Exception
     */
    @Override
    public void deleteBbs(BbsVO bbsVO) throws Exception {

        bbsMapper.deleteBbs(bbsVO);
    }

    /**
     * 게시판 답글을 삭제한다.
     * @param bbsVO
     * @throws Exception
     */
    @Override
    public void deletebbsAns(BbsVO bbsVO) throws Exception {
        bbsMapper.deletebbsAns(bbsVO);
    }

    /**
     * 게시판 등록한다.
     * @param vo
     * @param request
     * @return
     * @throws Exception
     */
    @Override
    public HashMap<String, Object> insertBbs(BbsVO vo, HttpServletRequest request) throws Exception {
        HashMap<String, Object> returnMap = new HashMap<String, Object>();
        FileUploadResultVO fileUploadResultVO = cmFileService.saveFileGroup(request, null, null);
        try {
            if (Constants.FILE_UPLOAD_SUCCESS_CODE.equals(fileUploadResultVO.getResultCd())) {
                String fileId = fileUploadResultVO.getFileId();

                vo.setFileId(fileId);
                HashMap<String, Object> resellerMap = insertBbs(vo);

                if (resellerMap.get("code").equals(Constants.SUCCESS_CODE)) {
                    returnMap.put("code", Constants.SUCCESS_CODE);
                    returnMap.put("success", "success");
                } else {
                    returnMap.put("code", Constants.ERROR_CODE);
                    returnMap.put("success", "fail");
                }
            } else {
                returnMap.put("code", Constants.ERROR_CODE);
                returnMap.put("success", "fail");
            }

        } catch (Exception e) {
//        	ArrayList<String> deleteFileList = (ArrayList<String>) savefiles.get("RT_FILE_PATH");
//        	FileUtil.removeMultipleFile(deleteFileList);
//            returnMap.put("code", Constants.ERROR_CODE);
//            //returnMap.put("message", messageUtil.getMessage("insert.etc.error.msg"));
//            returnMap.put("success", "fail");
//            return returnMap;
            throw e;
        }

        return returnMap;

    }

    /**
     * 게시판 파일 업데이트 후 수정저장
     * @param vo
     * @param request
     * @return
     * @throws Exception
     */
    @Override
    public HashMap<String, Object> updateBbsWithFile(BbsVO vo, HttpServletRequest request) throws Exception {

        HashMap<String, Object> returnMap = new HashMap<String, Object>();

        List<DetailFileVO> deleteFileList = new ArrayList<>();
        if (request.getParameter("deleteFileList") != null) {
            JSONParser parser = new JSONParser();
            JSONArray jsonArray = (JSONArray) parser.parse(request.getParameter("deleteFileList"));
            for (int i = 0; i < jsonArray.size(); i++) {
                JSONObject jsonObject = (JSONObject) jsonArray.get(i);
                DetailFileVO detailFileVO = new DetailFileVO();
                detailFileVO.setFileId(jsonObject.get("fileId").toString());
                detailFileVO.setFileSn(jsonObject.get("fileSn").toString());
                deleteFileList.add(detailFileVO);
            }
        }
        FileUploadResultVO fileUploadResultVO = cmFileService.saveFileGroup(request, vo.getFileId(), deleteFileList);

        try {
            if (Constants.FILE_UPLOAD_SUCCESS_CODE.equals(fileUploadResultVO.getResultCd())) {
                String fileId = fileUploadResultVO.getFileId();
                vo.setFileId(fileId);
                HashMap<String, Object> resellerMap = updateBbsWithoutFile(vo);

                if (resellerMap.get("code").equals(Constants.SUCCESS_CODE)) {
                    returnMap.put("code", Constants.SUCCESS_CODE);
                    returnMap.put("success", "success");
                } else {
                    returnMap.put("code", Constants.ERROR_CODE);
                    returnMap.put("success", "fail");
                }
            } else {
                returnMap.put("code", Constants.ERROR_CODE);
                returnMap.put("success", "fail");
            }

        } catch (Exception e) {
//        	ArrayList<String> deleteFileList = (ArrayList<String>) savefiles.get("RT_FILE_PATH");
//        	FileUtil.removeMultipleFile(deleteFileList);
//            returnMap.put("code", Constants.ERROR_CODE);
//            //returnMap.put("message", messageUtil.getMessage("insert.etc.error.msg"));
//            returnMap.put("success", "fail");
//            return returnMap;
            throw e;
        }

        return returnMap;
    }

    /**
     * 게시판 다중 삭제한다.
     * @param deleteBbsMapList
     * @return
     * @throws SQLException
     */
    @Override
    public int deleteBbsList(List<Map<String, Object>> deleteBbsMapList) throws SQLException {
        // TODO: Platform DB 연동 필요
        int result = bbsMapper.deleteBbsList(deleteBbsMapList);

        return result;
    }

    /**
     * 게시판 엑셀다운로드
     * @param loginVO
     * @param bbsVO
     * @param request
     * @param response
     * @throws Exception
     */
    @Override
    public void downloadBbsExcel(LoginVO loginVO, BbsVO bbsVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            bbsVO.setLoginUserId(loginVO.getUserId());
            List<Map<String, Object>> bbsList = bbsMapper.selectBbsListExcel(bbsVO);
            if (bbsList.isEmpty()) {
                throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
            }
            String[] headerKey = new String[0];
            String excelTemplate = "";
            if(bbsVO.getBbsSe().equals("SMQA")) {
                headerKey = new String[]{"rnum", "bbsDtlSeNm", "bbsTtl", "bbsAns", "regId", "regDt", "mdfcnDt"};
                excelTemplate = "excelTemplates/question_template.xlsx";
            }else if(bbsVO.getBbsSe().equals("SMFQ")) {
                headerKey = new String[]{"rnum", "bbsDtlSeNm", "bbsTtl", "regId", "regDt"};
                excelTemplate = "excelTemplates/FAQ_template.xlsx";
            }else if(bbsVO.getBbsSe().equals("SMRT")) {
                headerKey = new String[]{"rnum", "bbsInnb","bbsSrvcNm", "bbsTtl", "bbsDtlSeNm", "regDt"};
                excelTemplate = "excelTemplates/reportform_template.xlsx";
            }else if(bbsVO.getBbsSe().equals("SMGM")) {
                headerKey = new String[]{"rnum", "bbsDtlSeNm","bbsTtl", "regId", "regDt"};
                excelTemplate = "excelTemplates/guideManage_template.xlsx";
            }else if(bbsVO.getBbsSe().equals("SMRM")) {
                headerKey = new String[]{"rnum", "bbsSrvcNm","bbsTtl", "bbsDtlSeNm", "regId", "regDt"};
                excelTemplate = "excelTemplates/reportmanagement_template.xlsx";
            }

            XSSFWorkbook workbook = ExcelDownloadUtil.renderWorkBook(new ClassPathResource(excelTemplate), headerKey, bbsList);
            ExcelDownloadUtil.renderMergedOutputModel(workbook, request, response, "게시판목록");
        } catch (Exception e) {
//            e.printStackTrace();
            throw new EyesBoxException(ErrorCode.EXCEL_DOWNLOAD_FAIL);
        }
    }
}
