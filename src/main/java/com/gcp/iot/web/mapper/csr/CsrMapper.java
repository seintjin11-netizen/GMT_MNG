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
package com.gcp.iot.web.mapper.csr;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.CsrDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface CsrMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<CsrDVO> selectCsrList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public CsrDVO selectCsr(CsrDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertCsr(CsrDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateCsr(CsrDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteCsr(CsrDVO param);

}
