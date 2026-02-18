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
package com.gcp.iot.web.mapper.cin;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.CinDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface CinMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<CinDVO> selectCinList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public CinDVO selectCin(CinDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertCin(CinDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateCin(CinDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteCin(CinDVO param);

}
