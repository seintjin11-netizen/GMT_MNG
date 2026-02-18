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
package com.gcp.iot.web.mapper.mgc;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.egovframe.rte.psl.dataaccess.util.EgovMap;

import com.gcp.iot.web.vo.dvo.MgcDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface MgcMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<MgcDVO> selectMgcList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public EgovMap selectMgc(EgovMap param);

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
	public int insertMgc(MgcDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateMgc(MgcDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteMgc(MgcDVO param);

}
