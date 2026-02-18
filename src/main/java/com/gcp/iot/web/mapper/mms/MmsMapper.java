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
package com.gcp.iot.web.mapper.mms;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.MmsDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface MmsMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<MmsDVO> selectMmsList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public MmsDVO selectMms(MmsDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertMms(MmsDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateMms(MmsDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteMms(MmsDVO param);

}
