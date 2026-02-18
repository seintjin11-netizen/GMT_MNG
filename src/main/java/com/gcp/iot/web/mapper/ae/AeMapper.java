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
package com.gcp.iot.web.mapper.ae;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.AeDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface AeMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<AeDVO> selectAeList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public AeDVO selectAe(AeDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertAe(AeDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateAe(AeDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteAe(AeDVO param);

}
