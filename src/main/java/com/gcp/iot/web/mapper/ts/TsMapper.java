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
package com.gcp.iot.web.mapper.ts;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.TsDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface TsMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<TsDVO> selectTsList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public TsDVO selectTs(TsDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertTs(TsDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateTs(TsDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteTs(TsDVO param);

}
