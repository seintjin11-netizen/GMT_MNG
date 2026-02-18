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
package com.gcp.iot.web.mapper.acp;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.AcpDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface AcpMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<AcpDVO> selectAcpList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public AcpDVO selectAcp(AcpDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertAcp(AcpDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateAcp(AcpDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteAcp(AcpDVO param);

}
