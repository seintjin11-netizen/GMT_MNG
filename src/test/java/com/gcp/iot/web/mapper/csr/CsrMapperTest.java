/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.csr
 * CsrMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.csr;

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
import com.gcp.iot.web.vo.dvo.CsrDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class CsrMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private CsrMapper csrMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<CsrDVO> result = csrMapper.selectCsrList();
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

        CsrDVO insertParam = new CsrDVO();
        insertParam.setRi("ri");
        insertParam.setCst("cst");
        insertParam.setPoa("poa");
        insertParam.setCb("cb");
        insertParam.setCsi("csi");
        insertParam.setMei("mei");
        insertParam.setTri("tri");
        insertParam.setRr("rr");
        insertParam.setNl("nl");
        insertParam.setSrv("srv");

        result = csrMapper.insertCsr(insertParam);
        assertEquals(1, result);

        CsrDVO updateParam = new CsrDVO();
        updateParam.setRi("ri");
        updateParam.setCst("cst2");
        updateParam.setPoa("poa2");
        updateParam.setCb("cb2");
        updateParam.setCsi("csi2");
        updateParam.setMei("mei2");
        updateParam.setTri("tri2");
        updateParam.setRr("rr2");
        updateParam.setNl("nl2");
        updateParam.setSrv("srv2");

        result = csrMapper.updateCsr(updateParam);
        assertEquals(1, result);

        CsrDVO selectResult = csrMapper.selectCsr(updateParam);
        assertNotNull(selectResult);

        CsrDVO deleteParam = new CsrDVO();
        deleteParam.setRi("ri");

        result = csrMapper.deleteCsr(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
