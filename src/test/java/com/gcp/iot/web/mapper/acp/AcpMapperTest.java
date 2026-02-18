/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.acp
 * AcpMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.acp;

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
import com.gcp.iot.web.vo.dvo.AcpDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class AcpMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private AcpMapper acpMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<AcpDVO> result = acpMapper.selectAcpList();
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

        AcpDVO insertParam = new AcpDVO();
        insertParam.setRi("ri");
        insertParam.setPv("pv");
        insertParam.setPvs("pvs");

        result = acpMapper.insertAcp(insertParam);
        assertEquals(1, result);

        AcpDVO updateParam = new AcpDVO();
        updateParam.setRi("ri");
        updateParam.setPv("pv2");
        updateParam.setPvs("pvs2");

        result = acpMapper.updateAcp(updateParam);
        assertEquals(1, result);

        AcpDVO selectResult = acpMapper.selectAcp(updateParam);
        assertNotNull(selectResult);

        AcpDVO deleteParam = new AcpDVO();
        deleteParam.setRi("ri");

        result = acpMapper.deleteAcp(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
