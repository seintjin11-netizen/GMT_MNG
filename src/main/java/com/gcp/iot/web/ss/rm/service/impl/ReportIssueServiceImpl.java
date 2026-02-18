package com.gcp.iot.web.ss.rm.service.impl;

import com.gcp.iot.web.cc.Constants;
import com.gcp.iot.web.cc.FileUtil;
import com.gcp.iot.web.cc.exception.ErrorCode;
import com.gcp.iot.web.cc.exception.EyesBoxException;
import com.gcp.iot.web.cc.fm.mapper.CmFileMapper;
import com.gcp.iot.web.cc.fm.vo.DetailFileVO;
import com.gcp.iot.web.ss.rm.mapper.ReportFormMapper;
import com.gcp.iot.web.ss.rm.mapper.ReportIssueMapper;
import com.gcp.iot.web.ss.rm.service.ReportIssueService;
import com.gcp.iot.web.ss.rm.vo.ReportIssueVO;
import com.gcp.iot.web.ss.rm.vo.ReportVO;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kr.dogfoot.hwplib.object.HWPFile;
import kr.dogfoot.hwplib.object.bodytext.control.ControlType;
import kr.dogfoot.hwplib.object.bodytext.control.table.Cell;
import kr.dogfoot.hwplib.object.bodytext.paragraph.Paragraph;
import kr.dogfoot.hwplib.object.bodytext.paragraph.text.ParaText;
import kr.dogfoot.hwplib.reader.HWPReader;
import kr.dogfoot.hwplib.tool.objectfinder.CellFinder;
import kr.dogfoot.hwplib.tool.objectfinder.FieldFinder;
import kr.dogfoot.hwplib.writer.HWPWriter;
import lombok.RequiredArgsConstructor;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReportIssueServiceImpl implements ReportIssueService {

    @Value("${save.file.folder.root.path}")
    private String SAVE_FILE_FOLDER_ROOT_PATH;

    private final ReportIssueMapper reportIssueMapper;
    private final ReportFormMapper reportFormMapper;
    private final CmFileMapper cmFileMapper;

    @Override
    public void insertReportIssueWithFile(ReportVO reportId, String userId) throws Exception {
        ReportVO reportVO = reportFormMapper.selectReportForm(reportId);

        HWPFile hwpFile = readReportFormToHWP(reportVO);
        populateDataInHWP(hwpFile, userId);

        File file = saveHWPToServer(hwpFile);

        DetailFileVO detailFileVO = saveReportInfo(file, userId);

        ReportIssueVO reportIssueVO = ReportIssueVO.builder()
                .rprtFrmId(reportVO.getRprtFrmId())
                .rprtIssuSe(reportVO.getRprtFrmSe())
                .rprtIssuFileId(detailFileVO.getFileId())
                .rprtPrtYn("N")
                .useYn("Y")
                .regId(detailFileVO.getRegId())
                .build();

        reportIssueMapper.insertReportIssue(reportIssueVO);
    }

    private HWPFile readReportFormToHWP(ReportVO reportVO) throws Exception {
        DetailFileVO detailFileVO = new DetailFileVO();
        detailFileVO.setFileId(reportVO.getRprtFrmFileId());

        DetailFileVO reportFormFile = cmFileMapper.selectFileInfo(detailFileVO);
        return HWPReader.fromFile(SAVE_FILE_FOLDER_ROOT_PATH + reportFormFile.getFilePath());
    }

    // TODO: 데이터 필드를 동적으로 받을 방법 생각해보기
    private void populateDataInHWP(HWPFile hwpFile, String userId) throws Exception {
        ArrayList<String> textList = new ArrayList<>();

        LocalDate now = LocalDate.now();
        textList.add(now.toString());
        FieldFinder.setFieldText(hwpFile, ControlType.FIELD_CLICKHERE, "#REPORT_DATETIME#", textList);
        setCellTextByField(hwpFile, "#MANAGER#", userId);
        setCellTextByField(hwpFile, "#REPORT_NAME#", "정기보고서");
        setCellTextByField(hwpFile, "#REPORT_DEPT#", "INNO");
        setCellTextByField(hwpFile, "#REPORT_PLACE#", "아이스박스");
        setCellTextByField(hwpFile, "#REPORT_SOURCE#", "센서121212");
        setCellTextByField(hwpFile, "#REPORT_CONTENT#", "보고서내요요용\n요요요요요요요요요요 맘모스커피 달고나 주세\n요");
    }

    private void setCellTextByField(HWPFile hwpFile, String fieldName, String fieldText) throws UnsupportedEncodingException {
        ArrayList<Cell> cellList = CellFinder.findAll(hwpFile, fieldName);
        for (Cell c : cellList) {
            Paragraph firstPara = c.getParagraphList().getParagraph(0);
            ParaText paraText = firstPara.getText();
            if (paraText == null) {
                firstPara.createText();
                paraText = firstPara.getText();
            }

            paraText.addString(fieldText);
        }
    }

    private File saveHWPToServer(HWPFile hwpFile) throws Exception {
        String fileFolder = UUID.randomUUID().toString();
        String fileId = UUID.randomUUID().toString();

        StringBuilder sb = new StringBuilder();
        sb.append(SAVE_FILE_FOLDER_ROOT_PATH)
                .append(File.separator)
                .append(Constants.UPLOAD_ROOT_PATH)
                .append(File.separator)
                .append(fileFolder)
                .append(File.separator)
                .append(fileId);

        if (FileUtil.makeDirGenerator(SAVE_FILE_FOLDER_ROOT_PATH, Constants.UPLOAD_ROOT_PATH + File.separator + fileFolder)) {
            HWPWriter.toFile(hwpFile, sb.toString());
        }

        return new File(sb.toString());
    }

    // TODO: 동적으로 받을 수 있는 필드들에 대해 생각해보기
    private DetailFileVO saveReportInfo(File file, String userId) throws Exception {
        String extension = "hwp";
        LocalDate now = LocalDate.now();

        int pathStartIndex = file.getPath().indexOf(File.separator + Constants.UPLOAD_ROOT_PATH);

        DetailFileVO detailFileVO = new DetailFileVO();
        detailFileVO.setFileId(file.getParentFile().getName());
        detailFileVO.setFileSz(file.length());
        detailFileVO.setFileSn("1");
        detailFileVO.setAtchFileNm("정기보고서_" + now + "." + extension);
        detailFileVO.setFilePath(file.getPath().substring(pathStartIndex));
        detailFileVO.setFileExtn(extension);
        detailFileVO.setUseYn("Y");
        detailFileVO.setRegId(userId);
        detailFileVO.setMdfcnId(userId);

        int uploadResult = cmFileMapper.insertFileUpload(detailFileVO);
        int uploadDetailResult = cmFileMapper.insertFileUploadDetail(detailFileVO);

        if (uploadResult != 1 || uploadDetailResult != 1) {
            throw new EyesBoxException(ErrorCode.REPORT_ISSUE_FAIL);
        }

        return detailFileVO;
    }

    @Override
    public void insertReportIssueWithSource(ReportVO reportVO, String userId) throws Exception {
        ReportIssueVO reportIssueVO = ReportIssueVO.builder()
                .rprtFrmId(reportVO.getRprtFrmId())
                .rprtIssuSe(reportVO.getRprtFrmSe())
                .rprtIssuSrce(StringEscapeUtils.escapeHtml4(reportVO.getRprtFrmSrce()))
                .rprtPrtYn("N")
                .useYn("Y")
                .regId(userId)
                .build();

        reportIssueMapper.insertReportIssue(reportIssueVO);
    }

    @Override
    public List<ReportIssueVO> selectReportIssueList(ReportIssueVO reportIssueVO) throws Exception {
        return reportIssueMapper.selectReportIssueList(reportIssueVO);
    }

    @Override
    public ReportIssueVO selectReportIssue(ReportIssueVO reportIssueVO) throws Exception {
        ReportIssueVO result = reportIssueMapper.selectReportIssue(reportIssueVO);

        if (result.getRprtIssuSe().equals("S")) {
            result.setRprtIssuSrce(StringEscapeUtils.unescapeHtml4(result.getRprtIssuSrce()));
        }

        return result;
    }
}
