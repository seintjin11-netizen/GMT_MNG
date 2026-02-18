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
package com.gcp.iot.web.mapper.sub;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.SubDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface SubMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<SubDVO> selectSubList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public SubDVO selectSub(SubDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertSub(SubDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateSub(SubDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteSub(SubDVO param);

}
