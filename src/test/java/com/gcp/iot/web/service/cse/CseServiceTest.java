package com.gcp.iot.web.service.cse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.gcp.iot.web.vo.dvo.CbDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

@SpringBootTest
public class CseServiceTest {

	Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private CseService cseService;

	@Test
	void selectCseListTest() {

		List<CbDVO> result = cseService.selectCseList();

		assertNotNull(result);
		assertTrue(result.size()>0);

		logger.debug("result:"+result.toString());

	}

	@Test
	void selectCseTest() {

		CbDVO param = new CbDVO();
		param.setRi("/Mobius");

		CbDVO result = cseService.selectCse(param);

		assertNotNull(result);

		logger.debug("result:"+result.toString());

	}

	@Test
	void modifyCseTest() {
		logger.debug(">>CseServiceTest.modifyCseTest start");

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


		CbDVO insertCbParam = new CbDVO();
		insertCbParam.setRi("TestRi");
		insertCbParam.setCst("1");
		insertCbParam.setCsi("/TestCsi");
		insertCbParam.setSrt("[\"1\",\"2\",\"3\",\"4\",\"5\",\"9\",\"10\",\"13\",\"14\",\"16\",\"17\",\"23\"]");
		insertCbParam.setPoa("[\"http://172.168.1.56:7579\"]");
		insertCbParam.setNl("nl");
		insertCbParam.setNcp("ncp");
		insertCbParam.setSrv("[\"1\",\"2\",\"2a\"]");

		int result = cseService.insertCse(insertLookupParam, insertCbParam);

		CbDVO selectParam = new CbDVO();
		selectParam.setRi(insertCbParam.getRi());
		CbDVO insertResult = cseService.selectCse(selectParam);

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

		result = cseService.updateCse(updateCbParam);

		CbDVO updateResult = cseService.selectCse(selectParam);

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

		result = cseService.deleteCse(insertLookupParam, deleteCbParam);

		CbDVO deleteResult = cseService.selectCse(selectParam);

		assertTrue(result>0);
		assertNull(deleteResult);

		logger.debug(">>CseServiceTest.modifyCseTest end");
	}

}
