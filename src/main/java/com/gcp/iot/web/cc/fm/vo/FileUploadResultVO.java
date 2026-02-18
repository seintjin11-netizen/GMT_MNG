/*
 * Project Name : 해상 선박 내비게이션 모바일 앱 개발
 * File Name :FileUploadResultVO.java
 * Author : wsjeong
 * Create on 24. 9. 10.
 *
 * COPYRIGHT 2024 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.fm.vo;

import lombok.Data;

/**
 * FileUploadResultVO
 */
@Data
public class FileUploadResultVO {
    private String resultCd;
    private String resultMsg;
    private String fileId;
    private int fileCount;
}
