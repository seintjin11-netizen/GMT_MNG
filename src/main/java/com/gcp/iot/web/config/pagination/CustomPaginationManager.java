/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : CustomPaginationManager.java
 * Author       : 송백호
 * Created on 2025. 02. 15.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.config.pagination;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationManager;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationRenderer;

/**
 * [공통]커스텀 페이지네이션 관리 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 15.</li>
 */
public class CustomPaginationManager implements PaginationManager {

    @Override
    public PaginationRenderer getRendererType(String type) {
        return new CustomPaginationRenderer();
    }
}
