package com.gcp.iot.web.ss.rm.service.impl;

import com.gcp.iot.web.cc.Constants;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fm.service.CmFileService;
import com.gcp.iot.web.cc.fm.vo.DetailFileVO;
import com.gcp.iot.web.cc.fm.vo.FileUploadResultVO;
import com.gcp.iot.web.ss.rm.mapper.ReportFormMapper;
import com.gcp.iot.web.ss.rm.service.ReportFormService;
import com.gcp.iot.web.ss.rm.vo.ReportVO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.apache.commons.text.StringEscapeUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReportFormServiceImpl implements ReportFormService {

    private final ReportFormMapper reportFormMapper;
    private final CmFileService cmFileService;

    @Override
    public HashMap<String, Object> insertReportFormWithFile(ReportVO reportVO, HttpServletRequest request) throws Exception {
        HashMap<String, Object> result = new HashMap<>();

        FileUploadResultVO fileUploadResultVO = cmFileService.saveFileGroup(request, null, null);

        if (!fileUploadResultVO.getResultCd().equals(Constants.FILE_UPLOAD_SUCCESS_CODE)) {
            throw new EyesBoxException(ErrorCode.FILE_UPLOAD_FAIL);
        }
        reportVO.setRprtFrmFileId(fileUploadResultVO.getFileId());
        reportFormMapper.insertReportForm(reportVO);

        result.put("code", Constants.SUCCESS_CODE);

        return result;
    }

    @Override
    public HashMap<String, Object> insertReportFormWithSource(ReportVO reportVO) throws Exception {
        HashMap<String, Object> result = new HashMap<>();

        if (reportVO.getRprtFrmSrce() == null || reportVO.getRprtFrmSrce().isEmpty()) {
            throw new EyesBoxException(ErrorCode.SOURCE_NOT_EXIST);
        }
        String source = StringEscapeUtils.escapeHtml4(reportVO.getRprtFrmSrce());
        reportVO.setRprtFrmSrce(source);
        reportFormMapper.insertReportForm(reportVO);

        result.put("code", Constants.SUCCESS_CODE);

        return result;
    }

    @Override
    public List<ReportVO> selectReportFormList(ReportVO reportVO) throws Exception {
        return reportFormMapper.selectReportFormList(reportVO);
    }

    @Override
    public ReportVO selectReportForm(ReportVO reportVO) throws Exception {
        ReportVO result = reportFormMapper.selectReportForm(reportVO);

        if (result.getRprtFrmSe().equals("S")) {
            result.setRprtFrmSrce(StringEscapeUtils.unescapeHtml4(result.getRprtFrmSrce()));
        }

        return result;
    }

    @Override
    public HashMap<String, Object> updateReportForm(ReportVO reportVO, HttpServletRequest request) throws Exception {
        HashMap<String, Object> result = new HashMap<>();

        List<DetailFileVO> deleteFileList = new ArrayList<>();
        if (request.getParameter("deleteFileList") != null) {
            JSONParser parser = new JSONParser();
            JSONArray jsonArray = (JSONArray) parser.parse(request.getParameter("deleteFileList"));
            for (Object o : jsonArray) {
                JSONObject jsonObject = (JSONObject) o;
                DetailFileVO detailFileVO = new DetailFileVO();
                detailFileVO.setFileId(jsonObject.get("fileId").toString());
                detailFileVO.setFileSn(jsonObject.get("fileSn").toString());
                deleteFileList.add(detailFileVO);
            }
        }

        FileUploadResultVO fileUploadResultVO = cmFileService.saveFileGroup(request, reportVO.getRprtFrmFileId(), deleteFileList);
        if (!fileUploadResultVO.getResultCd().equals(Constants.FILE_UPLOAD_SUCCESS_CODE)) {
            throw new EyesBoxException(ErrorCode.FILE_UPLOAD_FAIL);
        }

        if (reportVO.getRprtFrmSe().equals("S") && (reportVO.getRprtFrmSrce() == null || reportVO.getRprtFrmSrce().isEmpty())) {
            throw new EyesBoxException(ErrorCode.SOURCE_NOT_EXIST);
        }

        reportVO.setRprtFrmFileId(fileUploadResultVO.getFileId());
        reportFormMapper.updateReportForm(reportVO);

        result.put("code", Constants.SUCCESS_CODE);

        return result;
    }

    @Override
    public void deleteReportForm(ReportVO reportVO) throws Exception {
        reportFormMapper.deleteReportForm(reportVO);
    }
}
