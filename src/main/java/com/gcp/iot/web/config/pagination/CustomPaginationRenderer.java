/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : CustomPaginationRenderer.java
 * Author       : 송백호
 * Created on 2025. 02. 15.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.config.pagination;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.AbstractPaginationRenderer;

/**
 * [공통]커스텀 페이지네이션 렌더링 클래스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 15.</li>
 */
public class CustomPaginationRenderer extends AbstractPaginationRenderer {

    public CustomPaginationRenderer() {
        firstPageLabel 		= "<a href=\"#\" class=\"first\" onclick=\"{0}({1}); return false;\">처음 페이지로 이동</a>";
        previousPageLabel 	= "<a href=\"#\" class=\"prev\" onclick=\"{0}({1}); return false;\">이전 페이지로 이동</a>";
        currentPageLabel 	= "<a href=\"#\" class=\"on\">{0}</a>";
        otherPageLabel 		= "<a href=\"#\" onclick=\"{0}({1}); return false;\">{2}</a>";
        nextPageLabel	 	= "<a href=\"#\" class=\"next\" onclick=\"{0}({1}); return false;\">다음 페이지로 이동</a>";
        lastPageLabel 		= "<a href=\"#\" class=\"last\" onclick=\"{0}({1}); return false;\">마지막 페이지로 이동</a>";
    }
}
