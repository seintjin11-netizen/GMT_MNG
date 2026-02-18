/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.acp
 * Mapper.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.lcp;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.LcpDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface LcpMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<LcpDVO> selectLcpList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public LcpDVO selectLcp(LcpDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertLcp(LcpDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateLcp(LcpDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteLcp(LcpDVO param);

}
