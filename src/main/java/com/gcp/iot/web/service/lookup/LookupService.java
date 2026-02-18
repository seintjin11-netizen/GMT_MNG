/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.service.lookup
 * LookupService.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 29.
 */
package com.gcp.iot.web.service.lookup;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.psl.dataaccess.util.EgovMap;
import org.springframework.stereotype.Service;

import com.gcp.iot.web.mapper.lookup.LookupMapper;

/**
 * @author wsjeong
 *
 */
@Service("lookupService")
public class LookupService {

	@Resource
	private LookupMapper lookupMapper;

	public List<EgovMap> selectNodeGroup(EgovMap param){
		return lookupMapper.selectNodeGroup(param);
	}

}
