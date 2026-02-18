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
package com.gcp.iot.web.mapper.tr;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.TrDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface TrMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<TrDVO> selectTrList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public TrDVO selectTr(TrDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertTr(TrDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateTr(TrDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteTr(TrDVO param);

}
