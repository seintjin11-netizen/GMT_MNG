package com.gcp.iot.web;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
public class JdbcConnectionTest {

	Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Test
	public void testJdbcConnection() {

		List<Map<String,Object>> result = jdbcTemplate.queryForList("DESC CB");

		assertTrue(result.size()>0);

		logger.debug(result.toString());

	}

	@Test
	public void crudMake() {

		String[] tables = new String[] {
				"acp",
				"ae",
//				"cb",
				"cin",
				"cnt",
				"csr",
				"fcnt",
				"grp",
				"hit",
				"lcp",
//				"lookup",
				"mgo",
				"mms",
				"nod",
				"req",
				"smd",
				"sri",
				"sub",
				"tm",
				"tr",
				"ts",
				"tsi"
		};

	}
}
