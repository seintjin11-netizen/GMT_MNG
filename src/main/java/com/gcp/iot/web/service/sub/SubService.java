/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.service.sub
 * SubService.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.service.sub;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.mapper.sub.SubMapper;
import com.gcp.iot.web.vo.dvo.SubDVO;

/**
 * @author wsjeong
 *
 */
@Service("subService")
@Transactional
public class SubService extends EgovAbstractServiceImpl{

	@Resource
	private SubMapper subMapper;

	/**
	 * selectSubList
	 *
	 * @return resultList
	 */
	public List<SubDVO> selectSubList(){
		return subMapper.selectSubList();
	}

	/**
	 * selectSub
	 *
	 * @param param
	 * @return result
	 */
	public SubDVO selectSub(SubDVO param) {
		return subMapper.selectSub(param);
	}

	/**
	 * insertSub
	 *
	 * @param param
	 * @return sub
	 */
	public int insertSub(SubDVO param) {

		int sub = subMapper.insertSub(param);

		return sub;
	}

	/**
	 * updateSub
	 *
	 * @param param
	 * @return sub
	 */
	public int updateSub(SubDVO param) {
		return subMapper.updateSub(param);
	}

	/**
	 * deleteSub
	 *
	 * @param param
	 * @return sub
	 */
	public int deleteSub(SubDVO param) {

		int sub = subMapper.deleteSub(param);

		return sub;
	}

}
