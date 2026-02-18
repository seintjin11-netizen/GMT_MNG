/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.cin
 * CinMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.cin;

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
import com.gcp.iot.web.vo.dvo.CinDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class CinMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private CinMapper cinMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<CinDVO> result = cinMapper.selectCinList();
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

        CinDVO insertParam = new CinDVO();
        insertParam.setPi("pi");
        insertParam.setRi("ri");
        insertParam.setCs(0);
        insertParam.setCr("cr");
        insertParam.setCnf("cnf");
        insertParam.setVor("or");
        insertParam.setCon("con");

        result = cinMapper.insertCin(insertParam);
        assertEquals(1, result);

        CinDVO updateParam = new CinDVO();
        updateParam.setPi("pi");
        updateParam.setRi("ri");
        updateParam.setCs(1);
        updateParam.setCr("cr2");
        updateParam.setCnf("cnf2");
        updateParam.setVor("or2");
        updateParam.setCon("con2");

        result = cinMapper.updateCin(updateParam);
        assertEquals(1, result);

        CinDVO selectResult = cinMapper.selectCin(updateParam);
        assertNotNull(selectResult);

        CinDVO deleteParam = new CinDVO();
        deleteParam.setPi("pi");
        deleteParam.setRi("ri");

        result = cinMapper.deleteCin(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
