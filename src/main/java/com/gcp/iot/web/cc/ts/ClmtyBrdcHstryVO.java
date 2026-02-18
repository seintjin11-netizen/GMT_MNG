package com.gcp.iot.web.cc.ts;

import com.gcp.iot.web.cc.ComDefaultVO;
import lombok.Data;

import java.io.Serializable;

@Data
public class ClmtyBrdcHstryVO extends ComDefaultVO implements Serializable {

    /**
     * 번호
     */
    private int rnum = 0;

    private String clmtyBrdcHstryId;
    private String dvcId;
    private String brdcRgrdsNm;
    private String brdcRgrdsCn;
    private String brdcRslt;
    private String RspnsRcptnDt;
    private String regDt;
    private String mdfcnDt;
    private String alertId;
}
