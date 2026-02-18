/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.fcnt
 * FcntMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.fcnt;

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
import com.gcp.iot.web.vo.dvo.FcntDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class FcntMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private FcntMapper fcntMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<FcntDVO> result = fcntMapper.selectFcntList();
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

        FcntDVO insertParam = new FcntDVO();
        insertParam.setRi("ri");
        insertParam.setCnd("cnd");
        insertParam.setLock("lock");
        insertParam.setLvl("lvl");
        insertParam.setCurT0("curT0");
        insertParam.setColSn("colSn");
        insertParam.setPowerSe("powerSe");
        insertParam.setSus("sus");
        insertParam.setRed("red");
        insertParam.setGreen("green");
        insertParam.setBlue("blue");
        insertParam.setBrigs("brigs");
        insertParam.setCr("cr");

        result = fcntMapper.insertFcnt(insertParam);
        assertEquals(1, result);

        FcntDVO updateParam = new FcntDVO();
        updateParam.setRi("ri");
        updateParam.setCnd("cnd2");
        updateParam.setLock("lock2");
        updateParam.setLvl("lvl2");
        updateParam.setCurT0("curT02");
        updateParam.setColSn("colSn2");
        updateParam.setPowerSe("powerSe2");
        updateParam.setSus("sus2");
        updateParam.setRed("red2");
        updateParam.setGreen("green2");
        updateParam.setBlue("blue2");
        updateParam.setBrigs("brigs2");
        updateParam.setCr("cr2");

        result = fcntMapper.updateFcnt(updateParam);
        assertEquals(1, result);

        FcntDVO selectResult = fcntMapper.selectFcnt(updateParam);
        assertNotNull(selectResult);

        FcntDVO deleteParam = new FcntDVO();
        deleteParam.setRi("ri");

        result = fcntMapper.deleteFcnt(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
