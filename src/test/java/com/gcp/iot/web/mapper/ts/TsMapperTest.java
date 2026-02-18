/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.ts
 * TsMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.ts;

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
import com.gcp.iot.web.vo.dvo.TsDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class TsMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private TsMapper tsMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<TsDVO> result = tsMapper.selectTsList();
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

        TsDVO insertParam = new TsDVO();
        insertParam.setRi("ri");
        insertParam.setCr("cr");
        insertParam.setMni(0l);
        insertParam.setMbs(0l);
        insertParam.setMia(0l);
        insertParam.setCni("cni");
        insertParam.setCbs("cbs");
        insertParam.setVor("or");
        insertParam.setPei(0l);
        insertParam.setMdd("mdd");
        insertParam.setMdn("mdn");
        insertParam.setMdl("mdl");
        insertParam.setMdc("mdc");
        insertParam.setMdt("mdt");

        result = tsMapper.insertTs(insertParam);
        assertEquals(1, result);

        TsDVO updateParam = new TsDVO();
        updateParam.setRi("ri");
        updateParam.setCr("cr2");
        updateParam.setMni(0l);
        updateParam.setMbs(0l);
        updateParam.setMia(0l);
        updateParam.setCni("cni2");
        updateParam.setCbs("cbs2");
        updateParam.setVor("or2");
        updateParam.setPei(0l);
        updateParam.setMdd("mdd2");
        updateParam.setMdn("mdn2");
        updateParam.setMdl("mdl2");
        updateParam.setMdc("mdc2");
        updateParam.setMdt("mdt2");

        result = tsMapper.updateTs(updateParam);
        assertEquals(1, result);

        TsDVO selectResult = tsMapper.selectTs(updateParam);
        assertNotNull(selectResult);

        TsDVO deleteParam = new TsDVO();
        deleteParam.setRi("ri");

        result = tsMapper.deleteTs(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
