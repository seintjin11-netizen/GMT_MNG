/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.tr
 * TrMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.tr;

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
import com.gcp.iot.web.vo.dvo.TrDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class TrMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private TrMapper trMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<TrDVO> result = trMapper.selectTrList();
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

        TrDVO insertParam = new TrDVO();
        insertParam.setRi("ri");
        insertParam.setCr("cr");
        insertParam.setTid("tid");
        insertParam.setTctl("tctl");
        insertParam.setTst("tst");
        insertParam.setTltm("tltm");
        insertParam.setText("text");
        insertParam.setTct("tct");
        insertParam.setTltp("tltp");
        insertParam.setTrqp("trqp");
        insertParam.setTrsp("trsp");

        result = trMapper.insertTr(insertParam);
        assertEquals(1, result);

        TrDVO updateParam = new TrDVO();
        updateParam.setRi("ri");
        updateParam.setCr("cr2");
        updateParam.setTid("tid2");
        updateParam.setTctl("tctl2");
        updateParam.setTst("tst2");
        updateParam.setTltm("tltm2");
        updateParam.setText("text2");
        updateParam.setTct("tct2");
        updateParam.setTltp("tltp2");
        updateParam.setTrqp("trqp2");
        updateParam.setTrsp("trsp2");

        result = trMapper.updateTr(updateParam);
        assertEquals(1, result);

        TrDVO selectResult = trMapper.selectTr(updateParam);
        assertNotNull(selectResult);

        TrDVO deleteParam = new TrDVO();
        deleteParam.setRi("ri");

        result = trMapper.deleteTr(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
