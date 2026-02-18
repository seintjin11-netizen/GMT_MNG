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
package com.gcp.iot.web.mapper.smd;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.SmdDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface SmdMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<SmdDVO> selectSmdList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public SmdDVO selectSmd(SmdDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertSmd(SmdDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateSmd(SmdDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteSmd(SmdDVO param);

}
