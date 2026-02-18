/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.tm
 * TmMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.tm;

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
import com.gcp.iot.web.vo.dvo.TmDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class TmMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private TmMapper tmMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<TmDVO> result = tmMapper.selectTmList();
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

        TmDVO insertParam = new TmDVO();
        insertParam.setRi("ri");
        insertParam.setTltm("tltm");
        insertParam.setText("text");
        insertParam.setTct("tct");
        insertParam.setTept("tept");
        insertParam.setTmd("tmd");
        insertParam.setTltp("tltp");
        insertParam.setTctl("tctl");
        insertParam.setTst("tst");
        insertParam.setTmr("tmr");
        insertParam.setTmh("tmh");
        insertParam.setRqps("rqps");
        insertParam.setRsps("rsps");
        insertParam.setCr("cr");

        result = tmMapper.insertTm(insertParam);
        assertEquals(1, result);

        TmDVO updateParam = new TmDVO();
        updateParam.setRi("ri");
        updateParam.setTltm("tltm2");
        updateParam.setText("text2");
        updateParam.setTct("tct2");
        updateParam.setTept("tept2");
        updateParam.setTmd("tmd2");
        updateParam.setTltp("tltp2");
        updateParam.setTctl("tctl2");
        updateParam.setTst("tst2");
        updateParam.setTmr("tmr2");
        updateParam.setTmh("tmh2");
        updateParam.setRqps("rqps2");
        updateParam.setRsps("rsps2");
        updateParam.setCr("cr2");

        result = tmMapper.updateTm(updateParam);
        assertEquals(1, result);

        TmDVO selectResult = tmMapper.selectTm(updateParam);
        assertNotNull(selectResult);

        TmDVO deleteParam = new TmDVO();
        deleteParam.setRi("ri");

        result = tmMapper.deleteTm(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
