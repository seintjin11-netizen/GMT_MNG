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
package com.gcp.iot.web.mapper.cnt;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.CntDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface CntMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<CntDVO> selectCntList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public CntDVO selectCnt(CntDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertCnt(CntDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateCnt(CntDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteCnt(CntDVO param);

}
