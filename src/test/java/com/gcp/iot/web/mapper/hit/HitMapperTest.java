/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.hit
 * HitMapperTest.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.hit;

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

import com.gcp.iot.web.vo.dvo.HitDVO;

/**
 * @author wsjeong
 *
 */
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class HitMapperTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private HitMapper hitMapper;


    @Test
    void selectListTest() {
        List<HitDVO> result = hitMapper.selectHitList();
        assertNotNull(result);

        logger.debug("result:"+result.toString());
    }

    @Test
    @Transactional
    void modifyTest() {


        HitDVO insertParam = new HitDVO();
        insertParam.setCt("ct");
        insertParam.setHttp(0);
        insertParam.setMqtt(0);
        insertParam.setCoap(0);
        insertParam.setWs(0);

        int result = hitMapper.insertHit(insertParam);
        assertEquals(1, result);

        HitDVO updateParam = new HitDVO();
        updateParam.setCt("ct");
        updateParam.setHttp(1);
        updateParam.setMqtt(1);
        updateParam.setCoap(1);
        updateParam.setWs(1);

        result = hitMapper.updateHit(updateParam);
        assertEquals(1, result);

        HitDVO selectResult = hitMapper.selectHit(updateParam);
        assertNotNull(selectResult);

        HitDVO deleteParam = new HitDVO();
        deleteParam.setCt("ct");

        result = hitMapper.deleteHit(deleteParam);
        assertEquals(1, result);

    }

}
