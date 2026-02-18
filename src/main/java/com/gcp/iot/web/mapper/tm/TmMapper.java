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
package com.gcp.iot.web.mapper.tm;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.TmDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface TmMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<TmDVO> selectTmList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public TmDVO selectTm(TmDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertTm(TmDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateTm(TmDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteTm(TmDVO param);

}
