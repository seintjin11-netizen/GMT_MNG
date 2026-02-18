/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.service.acp
 * AcpService.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.service.acp;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.mapper.acp.AcpMapper;
import com.gcp.iot.web.vo.dvo.AcpDVO;

/**
 * @author wsjeong
 *
 */
@Service("acpService")
@Transactional
public class AcpService extends EgovAbstractServiceImpl{

	@Resource
	private AcpMapper acpMapper;

	/**
	 * selectAcpList
	 *
	 * @return resultList
	 */
	public List<AcpDVO> selectAcpList(){
		return acpMapper.selectAcpList();
	}

	/**
	 * selectAcp
	 *
	 * @param param
	 * @return result
	 */
	public AcpDVO selectAcp(AcpDVO param) {
		return acpMapper.selectAcp(param);
	}

	/**
	 * insertAcp
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertAcp(AcpDVO param) {

		int cnt = acpMapper.insertAcp(param);

		return cnt;
	}

	/**
	 * updateAcp
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateAcp(AcpDVO param) {
		return acpMapper.updateAcp(param);
	}

	/**
	 * deleteAcp
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteAcp(AcpDVO param) {

		int cnt = acpMapper.deleteAcp(param);

		return cnt;
	}

}
