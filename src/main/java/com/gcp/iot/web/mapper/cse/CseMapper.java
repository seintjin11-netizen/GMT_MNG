/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.mapper.cse
 * CseMapper.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 6. 28.
 */
package com.gcp.iot.web.mapper.cse;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.CbDVO;

@Mapper
public interface CseMapper {

	/**
	 * selectCseList
	 *
	 * @return resultList
	 */
	public List<CbDVO> selectCseList();

	/**
	 * selectCse
	 *
	 * @param param
	 * @return result
	 */
	public CbDVO selectCse(CbDVO param);

	/**
	 * insertCse
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertCse(CbDVO param);

	/**
	 * updateCse
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateCse(CbDVO param);

	/**
	 * deleteCse
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteCse(CbDVO param);

}
