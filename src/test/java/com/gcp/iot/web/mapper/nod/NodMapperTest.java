/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.nod
 * NodMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.nod;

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
import com.gcp.iot.web.vo.dvo.NodDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class NodMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private NodMapper nodMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<NodDVO> result = nodMapper.selectNodList();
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

        NodDVO insertParam = new NodDVO();
        insertParam.setRi("ri");
        insertParam.setNi("ni");
        insertParam.setHcl("hcl");
        insertParam.setMgca("mgca");
        insertParam.setCr("cr");

        result = nodMapper.insertNod(insertParam);
        assertEquals(1, result);

        NodDVO updateParam = new NodDVO();
        updateParam.setRi("ri");
        updateParam.setNi("ni2");
        updateParam.setHcl("hcl2");
        updateParam.setMgca("mgca2");
        updateParam.setCr("cr2");

        result = nodMapper.updateNod(updateParam);
        assertEquals(1, result);

        NodDVO selectResult = nodMapper.selectNod(updateParam);
        assertNotNull(selectResult);

        NodDVO deleteParam = new NodDVO();
        deleteParam.setRi("ri");

        result = nodMapper.deleteNod(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
