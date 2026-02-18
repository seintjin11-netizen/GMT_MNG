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
package com.gcp.iot.web.mapper.grp;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.GrpDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface GrpMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<GrpDVO> selectGrpList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public GrpDVO selectGrp(GrpDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertGrp(GrpDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateGrp(GrpDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteGrp(GrpDVO param);

}
