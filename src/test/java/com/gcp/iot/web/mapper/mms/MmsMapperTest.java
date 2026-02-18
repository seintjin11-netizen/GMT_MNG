/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.mms
 * MmsMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.mms;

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
import com.gcp.iot.web.vo.dvo.MmsDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class MmsMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private MmsMapper mmsMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<MmsDVO> result = mmsMapper.selectMmsList();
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

        MmsDVO insertParam = new MmsDVO();
        insertParam.setRi("ri");
        insertParam.setSid("sid");
        insertParam.setSoid("soid");
        insertParam.setStid("stid");
        insertParam.setAsd("asd");
        insertParam.setOsd("osd");
        insertParam.setSst("sst");
        insertParam.setCr("cr");

        result = mmsMapper.insertMms(insertParam);
        assertEquals(1, result);

        MmsDVO updateParam = new MmsDVO();
        updateParam.setRi("ri");
        updateParam.setSid("sid2");
        updateParam.setSoid("soid2");
        updateParam.setStid("stid2");
        updateParam.setAsd("asd2");
        updateParam.setOsd("osd2");
        updateParam.setSst("sst2");
        updateParam.setCr("cr2");

        result = mmsMapper.updateMms(updateParam);
        assertEquals(1, result);

        MmsDVO selectResult = mmsMapper.selectMms(updateParam);
        assertNotNull(selectResult);

        MmsDVO deleteParam = new MmsDVO();
        deleteParam.setRi("ri");

        result = mmsMapper.deleteMms(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
