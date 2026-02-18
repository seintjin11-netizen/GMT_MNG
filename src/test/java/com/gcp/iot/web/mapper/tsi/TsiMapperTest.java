/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.tsi
 * TsiMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.tsi;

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
import com.gcp.iot.web.vo.dvo.TsiDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class TsiMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private TsiMapper tsiMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<TsiDVO> result = tsiMapper.selectTsiList();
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

        TsiDVO insertParam = new TsiDVO();
        insertParam.setPi("pi");
        insertParam.setRi("ri");
        insertParam.setCs(0);
        insertParam.setDgt("dgt");
        insertParam.setCon("con");
        insertParam.setSqn("sqn");
        insertParam.setCr("cr");

        result = tsiMapper.insertTsi(insertParam);
        assertEquals(1, result);

        TsiDVO updateParam = new TsiDVO();
        updateParam.setPi("pi");
        updateParam.setRi("ri");
        updateParam.setCs(1);
        updateParam.setDgt("dgt2");
        updateParam.setCon("con2");
        updateParam.setSqn("sqn2");
        updateParam.setCr("cr2");

        result = tsiMapper.updateTsi(updateParam);
        assertEquals(1, result);

        TsiDVO selectResult = tsiMapper.selectTsi(updateParam);
        assertNotNull(selectResult);

        TsiDVO deleteParam = new TsiDVO();
        deleteParam.setPi("pi");
        deleteParam.setRi("ri");

        result = tsiMapper.deleteTsi(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
