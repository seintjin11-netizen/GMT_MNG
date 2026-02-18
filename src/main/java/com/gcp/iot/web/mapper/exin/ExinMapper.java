/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.platform.mapper.acp
 * Mapper.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.mapper.exin;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;

import com.gcp.iot.web.vo.dvo.ExinDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface ExinMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<ExinDVO> selectExinList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public EgovMap selectExin(EgovMap param);

	/**
	 * selectForGet
	 *
	 * @param param
	 * @return result
	 */
	public EgovMap selectForGet(EgovMap param);

	/**
	 * selectLatest
	 *
	 * @param param
	 * @return result
	 */
	public EgovMap selectLatest(EgovMap param);

	/**
	 * selectOldest
	 *
	 * @param param
	 * @return result
	 */
	public EgovMap selectOldest(EgovMap param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertExin(ExinDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateExin(ExinDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteExin(ExinDVO param);

}
