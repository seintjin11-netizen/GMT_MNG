/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.service.cse
 * CseService.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 6. 28.
 */
package com.gcp.iot.web.service.cse;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.mapper.cse.CseMapper;
import com.gcp.iot.web.mapper.lookup.LookupMapper;
import com.gcp.iot.web.vo.dvo.CbDVO;
import com.gcp.iot.web.vo.dvo.LookupDVO;

@Service("cseService")
@Transactional
public class CseService extends EgovAbstractServiceImpl{

	@Resource
	private CseMapper cseMapper;

	@Resource
	private LookupMapper lookupMapper;

	/**
	 * selectCseList
	 *
	 * @return resultList
	 */
	public List<CbDVO> selectCseList(){
		return cseMapper.selectCseList();
	}

	/**
	 * selectCse
	 *
	 * @param param
	 * @return result
	 */
	public CbDVO selectCse(CbDVO param) {
		return cseMapper.selectCse(param);
	}

	/**
	 * insertCse
	 *
	 * @param lookup
	 * @param cb
	 * @return cnt
	 */
	public int insertCse(LookupDVO lookup, CbDVO cb) {

		int cnt = lookupMapper.insertLookup(lookup);
		if(cnt == 1) {
			cnt = cseMapper.insertCse(cb);
		}

		return cnt;
	}

	/**
	 * updateCse
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateCse(CbDVO param) {
		return cseMapper.updateCse(param);
	}

	/**
	 * deleteCse
	 *
	 * @param lookup
	 * @param cb
	 * @return cnt
	 */
	public int deleteCse(LookupDVO lookup, CbDVO cb) {

		int cnt = cseMapper.deleteCse(cb);
		if(cnt == 1) {
			cnt = lookupMapper.deleteLookup(lookup);
		}

		return cnt;
	}
}
