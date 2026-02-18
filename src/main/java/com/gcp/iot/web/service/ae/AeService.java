/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.service.ae
 * AeService.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.service.ae;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.mapper.ae.AeMapper;
import com.gcp.iot.web.vo.dvo.AeDVO;

/**
 * @author wsjeong
 *
 */
@Service("aeService")
@Transactional
public class AeService extends EgovAbstractServiceImpl{

	@Resource
	private AeMapper aeMapper;

	/**
	 * selectAeList
	 *
	 * @return resultList
	 */
	public List<AeDVO> selectAeList(){
		return aeMapper.selectAeList();
	}

	/**
	 * selectAe
	 *
	 * @param param
	 * @return result
	 */
	public AeDVO selectAe(AeDVO param) {
		return aeMapper.selectAe(param);
	}

	/**
	 * insertAe
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertAe(AeDVO param) {

		int cnt = aeMapper.insertAe(param);

		return cnt;
	}

	/**
	 * updateAe
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateAe(AeDVO param) {
		return aeMapper.updateAe(param);
	}

	/**
	 * deleteAe
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteAe(AeDVO param) {

		int cnt = aeMapper.deleteAe(param);

		return cnt;
	}

}
