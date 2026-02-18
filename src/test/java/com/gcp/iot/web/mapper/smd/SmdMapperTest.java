/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.smd
 * SmdMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.smd;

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
import com.gcp.iot.web.vo.dvo.SmdDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class SmdMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private SmdMapper smdMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<SmdDVO> result = smdMapper.selectSmdList();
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

        SmdDVO insertParam = new SmdDVO();
        insertParam.setRi("ri");
        insertParam.setCr("cr");
        insertParam.setDsp("dsp");
        insertParam.setVor("or");
        insertParam.setSoe("soe");
        insertParam.setRels("rels");
        insertParam.setDcrp("dcrp");

        result = smdMapper.insertSmd(insertParam);
        assertEquals(1, result);

        SmdDVO updateParam = new SmdDVO();
        updateParam.setRi("ri");
        updateParam.setCr("cr2");
        updateParam.setDsp("dsp2");
        updateParam.setVor("or2");
        updateParam.setSoe("soe2");
        updateParam.setRels("rels2");
        updateParam.setDcrp("dcrp2");

        result = smdMapper.updateSmd(updateParam);
        assertEquals(1, result);

        SmdDVO selectResult = smdMapper.selectSmd(updateParam);
        assertNotNull(selectResult);

        SmdDVO deleteParam = new SmdDVO();
        deleteParam.setRi("ri");

        result = smdMapper.deleteSmd(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
