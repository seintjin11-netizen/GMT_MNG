/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.cnt
 * CntMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.cnt;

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
import com.gcp.iot.web.vo.dvo.CntDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class CntMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private CntMapper cntMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<CntDVO> result = cntMapper.selectCntList();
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

        CntDVO insertParam = new CntDVO();
        insertParam.setRi("ri");
        insertParam.setCr("cr");
        insertParam.setMni(0);
        insertParam.setMbs(0);
        insertParam.setMia(0);
        insertParam.setCni(0);
        insertParam.setCbs(0);
        insertParam.setLi("li");
        insertParam.setVor("or");
        insertParam.setDisr("disr");

        result = cntMapper.insertCnt(insertParam);
        assertEquals(1, result);

        CntDVO updateParam = new CntDVO();
        updateParam.setRi("ri");
        updateParam.setCr("cr2");
        updateParam.setMni(1);
        updateParam.setMbs(1);
        updateParam.setMia(1);
        updateParam.setCni(1);
        updateParam.setCbs(1);
        updateParam.setLi("li2");
        updateParam.setVor("or2");
        updateParam.setDisr("disr2");

        result = cntMapper.updateCnt(updateParam);
        assertEquals(1, result);

        CntDVO selectResult = cntMapper.selectCnt(updateParam);
        assertNotNull(selectResult);

        CntDVO deleteParam = new CntDVO();
        deleteParam.setRi("ri");

        result = cntMapper.deleteCnt(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
