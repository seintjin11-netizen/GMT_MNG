/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.mgo
 * MgoMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.mgo;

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
import com.gcp.iot.web.vo.dvo.MgoDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class MgoMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private MgoMapper mgoMapper;

    @Autowired
    private LookupMapper lookupMapper;

    @Test
    void selectListTest() {
        List<MgoDVO> result = mgoMapper.selectMgoList();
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

        MgoDVO insertParam = new MgoDVO();
        insertParam.setRi("ri");
        insertParam.setMgd("mgd");
        insertParam.setObjs("objs");
        insertParam.setObps("obps");
        insertParam.setDc("dc");
        insertParam.setVr("vr");
        insertParam.setFwnnam("fwnnam");
        insertParam.setUrl("url");
        insertParam.setUd("ud");
        insertParam.setUds("uds");
        insertParam.setBtl("btl");
        insertParam.setBts("bts");
        insertParam.setDlb("dlb");
        insertParam.setMan("man");
        insertParam.setMod("mod");
        insertParam.setDty("dty");
        insertParam.setFwv("fwv");
        insertParam.setSwv("swv");
        insertParam.setHwv("hwv");
        insertParam.setCan("can");
        insertParam.setAtt("att");
        insertParam.setCas("cas");
        insertParam.setCus("cus");
        insertParam.setEna("ena");
        insertParam.setDis("dis");
        insertParam.setRbo("rbo");
        insertParam.setFar("far");
        insertParam.setCr("cr");

        result = mgoMapper.insertMgo(insertParam);
        assertEquals(1, result);

        MgoDVO updateParam = new MgoDVO();
        updateParam.setRi("ri");
        updateParam.setMgd("mgd2");
        updateParam.setObjs("objs2");
        updateParam.setObps("obps2");
        updateParam.setDc("dc2");
        updateParam.setVr("vr2");
        updateParam.setFwnnam("fwnnam2");
        updateParam.setUrl("url2");
        updateParam.setUd("ud2");
        updateParam.setUds("uds2");
        updateParam.setBtl("btl2");
        updateParam.setBts("bts2");
        updateParam.setDlb("dlb2");
        updateParam.setMan("man2");
        updateParam.setMod("mod2");
        updateParam.setDty("dty2");
        updateParam.setFwv("fwv2");
        updateParam.setSwv("swv2");
        updateParam.setHwv("hwv2");
        updateParam.setCan("can2");
        updateParam.setAtt("att2");
        updateParam.setCas("cas2");
        updateParam.setCus("cus2");
        updateParam.setEna("ena2");
        updateParam.setDis("dis2");
        updateParam.setRbo("rbo2");
        updateParam.setFar("far2");
        updateParam.setCr("cr2");

        result = mgoMapper.updateMgo(updateParam);
        assertEquals(1, result);

        MgoDVO selectResult = mgoMapper.selectMgo(updateParam);
        assertNotNull(selectResult);

        MgoDVO deleteParam = new MgoDVO();
        deleteParam.setRi("ri");

        result = mgoMapper.deleteMgo(deleteParam);
        assertEquals(1, result);

        lookupMapper.deleteLookup(insertLookupParam);
    }

}
