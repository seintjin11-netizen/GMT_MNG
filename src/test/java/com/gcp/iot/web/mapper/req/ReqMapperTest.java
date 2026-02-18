/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.req
 * ReqMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.req;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.mapper.lookup.LookupMapper;
import com.gcp.iot.web.vo.dvo.ReqDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class ReqMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private ReqMapper reqMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<ReqDVO> result = reqMapper.selectReqList();
        assertNotNull(result);

        logger.debug("result:"+result.toString());
    }

    @Test
    @Transactional
    void modifyTest() {

        LookupDVO insertLookupParam = new LookupDVO();
        insertLookupParam.setPi("pi");
        insertLookupParam.setRi("ri");
        insertLookupParam.setTy(0);
        insertLookupParam.setCt("ct");
        insertLookupParam.setSt(0);
        insertLookupParam.setRn("rn");
        insertLookupParam.setLt("lt");
        insertLookupParam.setEt("et");
        insertLookupParam.setAcpi("acpi");
        insertLookupParam.setLbl("lbl");
        insertLookupParam.setAt("at");
        insertLookupParam.setAa("aa");
        insertLookupParam.setSri("sri");
        insertLookupParam.setSpi("spi");
        insertLookupParam.setSubl("subl");

        int result = lookupMapper.insertLookup(insertLookupParam);

        ReqDVO insertParam = new ReqDVO();
        insertParam.setRi("ri");
        insertParam.setOp("op");
        insertParam.setTg("tg");
        insertParam.setOrg("org");
        insertParam.setRid("rid");
        insertParam.setMi("mi");
        insertParam.setPc("pc");
        insertParam.setRs("rs");
        insertParam.setOrs("ors");
        insertParam.setCr("cr");

        result = reqMapper.insertReq(insertParam);
        assertEquals(1, result);

        ReqDVO updateParam = new ReqDVO();
        updateParam.setRi("ri");
        updateParam.setOp("op2");
        updateParam.setTg("tg2");
        updateParam.setOrg("org2");
        updateParam.setRid("rid2");
        updateParam.setMi("mi2");
        updateParam.setPc("pc2");
        updateParam.setRs("rs2");
        updateParam.setOrs("ors2");
        updateParam.setCr("cr2");

        result = reqMapper.updateReq(updateParam);
        assertEquals(1, result);

        ReqDVO selectResult = reqMapper.selectReq(updateParam);
        assertNotNull(selectResult);

        ReqDVO deleteParam = new ReqDVO();
        deleteParam.setRi("ri");

        result = reqMapper.deleteReq(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
