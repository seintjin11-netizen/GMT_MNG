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
package com.gcp.iot.web.mapper.tsi;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.TsiDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface TsiMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<TsiDVO> selectTsiList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public TsiDVO selectTsi(TsiDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertTsi(TsiDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateTsi(TsiDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteTsi(TsiDVO param);

}
