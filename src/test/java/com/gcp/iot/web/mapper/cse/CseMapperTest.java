package com.gcp.iot.web.mapper.cse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.mapper.lookup.LookupMapper;
import com.gcp.iot.web.vo.dvo.CbDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class CseMapperTest {

	Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private CseMapper cseMapper;

	@Autowired
	private LookupMapper lookupMapper;

	@Test
	void selectCseListTest() {

		List<CbDVO> result = cseMapper.selectCseList();
		assertNotNull(result);
		assertNotEquals(0, result.size());

		logger.debug("result:"+result.toString());
	}

	@Test
	void selectCseTest() {
		CbDVO param = new CbDVO();
		param.setRi("/Mobius");
		CbDVO result = cseMapper.selectCse(param);

		assertNotNull(result);

		logger.debug("result:"+result.toString());
	}

	@Test
	@Transactional
	void modifyCseTest() {

		LookupDVO insertLookupParam = new LookupDVO();
		insertLookupParam.setPi("pi");
		insertLookupParam.setRi("TestRi");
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


		CbDVO insertCbParam = new CbDVO();
		insertCbParam.setRi("TestRi");
		insertCbParam.setCst("1");
		insertCbParam.setCsi("/TestCsi");
		insertCbParam.setSrt("[\"1\",\"2\",\"3\",\"4\",\"5\",\"9\",\"10\",\"13\",\"14\",\"16\",\"17\",\"23\"]");
		insertCbParam.setPoa("[\"http://172.168.1.56:7579\"]");
		insertCbParam.setNl("nl");
		insertCbParam.setNcp("ncp");
		insertCbParam.setSrv("[\"1\",\"2\",\"2a\"]");

		result = cseMapper.insertCse(insertCbParam);

		CbDVO selectParam = new CbDVO();
		selectParam.setRi(insertCbParam.getRi());
		CbDVO insertResult = cseMapper.selectCse(selectParam);

		assertTrue(result>0);
		assertEquals(insertCbParam.getRi(), insertResult.getRi());
		assertEquals(insertCbParam.getCst(), insertResult.getCst());
		assertEquals(insertCbParam.getCsi(), insertResult.getCsi());
		assertEquals(insertCbParam.getSrt(), insertResult.getSrt());
		assertEquals(insertCbParam.getPoa(), insertResult.getPoa());
		assertEquals(insertCbParam.getNl(), insertResult.getNl());
		assertEquals(insertCbParam.getNcp(), insertResult.getNcp());
		assertEquals(insertCbParam.getSrv(), insertResult.getSrv());

		CbDVO updateCbParam = new CbDVO();
		updateCbParam.setRi(insertCbParam.getRi());
		updateCbParam.setCst("2");
		updateCbParam.setCsi("/TestCsi2");
		updateCbParam.setSrt("[]");
		updateCbParam.setPoa("[\"http://172.168.1.56:9999\"]");
		updateCbParam.setNl("nl2");
		updateCbParam.setNcp("ncp2");
		updateCbParam.setSrv("[]");

		result = cseMapper.updateCse(updateCbParam);

		CbDVO updateResult = cseMapper.selectCse(selectParam);

		assertTrue(result>0);
		assertEquals(updateCbParam.getRi(), updateResult.getRi());
		assertEquals(updateCbParam.getCst(), updateResult.getCst());
		assertEquals(updateCbParam.getCsi(), updateResult.getCsi());
		assertEquals(updateCbParam.getSrt(), updateResult.getSrt());
		assertEquals(updateCbParam.getPoa(), updateResult.getPoa());
		assertEquals(updateCbParam.getNl(), updateResult.getNl());
		assertEquals(updateCbParam.getNcp(), updateResult.getNcp());
		assertEquals(updateCbParam.getSrv(), updateResult.getSrv());

		CbDVO deleteCbParam = new CbDVO();
		deleteCbParam.setRi(insertCbParam.getRi());

		result = cseMapper.deleteCse(deleteCbParam);

		CbDVO deleteResult = cseMapper.selectCse(selectParam);

		assertTrue(result>0);
		assertNull(deleteResult);

		lookupMapper.deleteLookup(insertLookupParam);

	}
}
