/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ResourceCompositionDiagramService.java
 * Author       : 송백호
 * Created on 2025. 02. 27.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.sm.rc.service;

import com.gcp.iot.web.vo.dvo.PlfDefaultVO;

/**
 * [서비스관리]자원 구성도 서비스 인터페이스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 27.</li>
 */
public interface ResourceCompositionDiagramService {

    /**
     * 자원 구성도 목록 조회
     * @return PlfDefaultVO
     * @exception Exception
     */
    public PlfDefaultVO selectResourceCompositionRootTree() throws Exception;

    /**
     * 자원 구성도 상세 조회
     * @param ri
     * @return T (타입에 맞는 IoT_Platform VO)
     * @exception Exception
     */
    public <T extends PlfDefaultVO> T selectResourceDetail(String ri) throws Exception;
}
