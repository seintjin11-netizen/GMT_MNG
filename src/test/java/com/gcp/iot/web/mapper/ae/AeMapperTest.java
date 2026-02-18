/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.ae
 * AeMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.ae;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import com.gcp.iot.web.mapper.lookup.LookupMapper;
import com.gcp.iot.web.vo.dvo.AeDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class AeMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private AeMapper aeMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<AeDVO> result = aeMapper.selectAeList();
        assertNotNull(result);

        logger.debug("result:"+result.toString());
    }

    @Test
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

        AeDVO insertParam = new AeDVO();
        insertParam.setRi("ri");
        insertParam.setApn("apn");
        insertParam.setApi("api");
        insertParam.setAei("aei");
        insertParam.setPoa("poa");
        insertParam.setVor("or");
        insertParam.setRr("rr");
        insertParam.setNl("nl");
        insertParam.setCsz("csz");
        insertParam.setSrv("srv");

        result = aeMapper.insertAe(insertParam);
        assertEquals(1, result);

        AeDVO updateParam = new AeDVO();
        updateParam.setRi("ri");
        updateParam.setApn("apn2");
        updateParam.setApi("api2");
        updateParam.setAei("aei2");
        updateParam.setPoa("poa2");
        updateParam.setVor("or2");
        updateParam.setRr("rr2");
        updateParam.setNl("nl2");
        updateParam.setCsz("csz2");
        updateParam.setSrv("srv2");

        result = aeMapper.updateAe(updateParam);
        assertEquals(1, result);

        AeDVO selectResult = aeMapper.selectAe(updateParam);
        assertNotNull(selectResult);

        AeDVO deleteParam = new AeDVO();
        deleteParam.setRi("ri");

        result = aeMapper.deleteAe(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
