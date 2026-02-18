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
package com.gcp.iot.web.mapper.mgo;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.MgoDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface MgoMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<MgoDVO> selectMgoList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public MgoDVO selectMgo(MgoDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertMgo(MgoDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateMgo(MgoDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteMgo(MgoDVO param);

}
