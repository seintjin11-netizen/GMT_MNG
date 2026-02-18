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
package com.gcp.iot.web.mapper.hit;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.HitDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface HitMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<HitDVO> selectHitList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public HitDVO selectHit(HitDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertHit(HitDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateHit(HitDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteHit(HitDVO param);

}
