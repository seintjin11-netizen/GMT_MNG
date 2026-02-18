/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.sub
 * SubMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.sub;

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
import com.gcp.iot.web.vo.dvo.SubDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class SubMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private SubMapper subMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<SubDVO> result = subMapper.selectSubList();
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

        SubDVO insertParam = new SubDVO();
        insertParam.setRi("ri");
        insertParam.setPi("pi");
        insertParam.setEnc("enc");
        insertParam.setExc("exc");
        insertParam.setNu("nu");
        insertParam.setGpi("gpi");
        insertParam.setNfu("nfu");
        insertParam.setBn("bn");
        insertParam.setRl("rl");
        insertParam.setPsn("psn");
        insertParam.setPn("pn");
        insertParam.setNsp("nsp");
        insertParam.setLn("ln");
        insertParam.setNct("nct");
        insertParam.setNec("nec");
        insertParam.setCr("cr");
        insertParam.setSu("su");

        result = subMapper.insertSub(insertParam);
        assertEquals(1, result);

        SubDVO updateParam = new SubDVO();
        updateParam.setRi("ri");
        updateParam.setPi("pi2");
        updateParam.setEnc("enc2");
        updateParam.setExc("exc2");
        updateParam.setNu("nu2");
        updateParam.setGpi("gpi2");
        updateParam.setNfu("nfu2");
        updateParam.setBn("bn2");
        updateParam.setRl("rl2");
        updateParam.setPsn("psn2");
        updateParam.setPn("pn2");
        updateParam.setNsp("nsp2");
        updateParam.setLn("ln2");
        updateParam.setNct("nct2");
        updateParam.setNec("nec2");
        updateParam.setCr("cr2");
        updateParam.setSu("su2");

        result = subMapper.updateSub(updateParam);
        assertEquals(1, result);

        SubDVO selectResult = subMapper.selectSub(updateParam);
        assertNotNull(selectResult);

        SubDVO deleteParam = new SubDVO();
        deleteParam.setRi("ri");

        result = subMapper.deleteSub(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
