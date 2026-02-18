/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.lookup
 * LookupMapper.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 6. 28.
 */
package com.gcp.iot.web.mapper.lookup;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.util.EgovMap;

import com.gcp.iot.web.vo.dvo.LookupDVO;

/**
 * @author wsjeong
 *
 */
public interface LookupMapper {

	/**
	 * selectLookupList
	 *
	 * @return resultList
	 */
	public List<LookupDVO> selectLookupList();

	/**
	 * selectLookup
	 *
	 * @param param
	 * @return result
	 */
	public LookupDVO selectLookup(LookupDVO param);

	/**
	 * selectNodeGroup
	 *
	 * @param param
	 * @return nodeList
	 */
	public List<EgovMap> selectNodeGroup(EgovMap param);

	/**
	 * insertLookup
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertLookup(LookupDVO param);

	/**
	 * updateLookup
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateLookup(LookupDVO param);

	/**
	 * deleteLookup
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteLookup(LookupDVO param);

}
