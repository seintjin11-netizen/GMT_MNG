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
package com.gcp.iot.web.mapper.nod;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.NodDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface NodMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<NodDVO> selectNodList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public NodDVO selectNod(NodDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertNod(NodDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateNod(NodDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteNod(NodDVO param);

}
