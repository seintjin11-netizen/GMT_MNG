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
package com.gcp.iot.web.mapper.sri;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.SriDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface SriMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<SriDVO> selectSriList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public SriDVO selectSri(SriDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertSri(SriDVO param);


	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteSri(SriDVO param);

}
