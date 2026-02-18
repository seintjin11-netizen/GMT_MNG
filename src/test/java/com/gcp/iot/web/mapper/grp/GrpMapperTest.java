/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.grp
 * GrpMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.grp;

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
import com.gcp.iot.web.vo.dvo.GrpDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class GrpMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private GrpMapper grpMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<GrpDVO> result = grpMapper.selectGrpList();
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

        GrpDVO insertParam = new GrpDVO();
        insertParam.setRi("ri");
        insertParam.setCr("cr");
        insertParam.setMt("mt");
        insertParam.setCnm("cnm");
        insertParam.setMnm("mnm");
        insertParam.setMid("mid");
        insertParam.setMacp("macp");
        insertParam.setMtv("mtv");
        insertParam.setCsy("csy");
        insertParam.setGn("gn");

        result = grpMapper.insertGrp(insertParam);
        assertEquals(1, result);

        GrpDVO updateParam = new GrpDVO();
        updateParam.setRi("ri");
        updateParam.setCr("cr2");
        updateParam.setMt("mt2");
        updateParam.setCnm("cnm2");
        updateParam.setMnm("mnm2");
        updateParam.setMid("mid2");
        updateParam.setMacp("macp2");
        updateParam.setMtv("mtv2");
        updateParam.setCsy("csy2");
        updateParam.setGn("gn2");

        result = grpMapper.updateGrp(updateParam);
        assertEquals(1, result);

        GrpDVO selectResult = grpMapper.selectGrp(updateParam);
        assertNotNull(selectResult);

        GrpDVO deleteParam = new GrpDVO();
        deleteParam.setRi("ri");

        result = grpMapper.deleteGrp(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
