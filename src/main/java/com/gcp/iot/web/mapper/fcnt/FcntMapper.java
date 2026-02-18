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
package com.gcp.iot.web.mapper.fcnt;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.FcntDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface FcntMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<FcntDVO> selectFcntList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public FcntDVO selectFcnt(FcntDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertFcnt(FcntDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateFcnt(FcntDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteFcnt(FcntDVO param);

}
