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
package com.gcp.iot.web.mapper.req;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.gcp.iot.web.vo.dvo.ReqDVO;

/**
 * @author wsjeong
 *
 */
@Mapper
public interface ReqMapper {

	/**
	 * selectList
	 *
	 * @return resultList
	 */
	public List<ReqDVO> selectReqList();

	/**
	 * select
	 *
	 * @param param
	 * @return result
	 */
	public ReqDVO selectReq(ReqDVO param);

	/**
	 * insert
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertReq(ReqDVO param);

	/**
	 * update
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateReq(ReqDVO param);

	/**
	 * delete
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteReq(ReqDVO param);

}
