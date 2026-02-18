/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.lcp
 * LcpMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.lcp;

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
import com.gcp.iot.web.vo.dvo.LcpDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class LcpMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private LcpMapper lcpMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<LcpDVO> result = lcpMapper.selectLcpList();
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

        LcpDVO insertParam = new LcpDVO();
        insertParam.setRi("ri");
        insertParam.setLos("los");
        insertParam.setLou("lou");
        insertParam.setLot("lot");
        insertParam.setLor("lor");
        insertParam.setLoi("loi");
        insertParam.setLon("lon");
        insertParam.setLost("lost");
        insertParam.setCr("cr");

        result = lcpMapper.insertLcp(insertParam);
        assertEquals(1, result);

        LcpDVO updateParam = new LcpDVO();
        updateParam.setRi("ri");
        updateParam.setLos("los2");
        updateParam.setLou("lou2");
        updateParam.setLot("lot2");
        updateParam.setLor("lor2");
        updateParam.setLoi("loi2");
        updateParam.setLon("lon2");
        updateParam.setLost("lost2");
        updateParam.setCr("cr2");

        result = lcpMapper.updateLcp(updateParam);
        assertEquals(1, result);

        LcpDVO selectResult = lcpMapper.selectLcp(updateParam);
        assertNotNull(selectResult);

        LcpDVO deleteParam = new LcpDVO();
        deleteParam.setRi("ri");

        result = lcpMapper.deleteLcp(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
