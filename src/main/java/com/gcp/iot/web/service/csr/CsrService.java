/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.service.csr
 * CsrService.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.service.csr;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.mapper.csr.CsrMapper;
import com.gcp.iot.web.vo.dvo.CsrDVO;

/**
 * @author wsjeong
 *
 */
@Service("csrService")
@Transactional
public class CsrService extends EgovAbstractServiceImpl{

	@Resource
	private CsrMapper csrMapper;

	/**
	 * selectCsrList
	 *
	 * @return resultList
	 */
	public List<CsrDVO> selectCsrList(){
		return csrMapper.selectCsrList();
	}

	/**
	 * selectCsr
	 *
	 * @param param
	 * @return result
	 */
	public CsrDVO selectCsr(CsrDVO param) {
		return csrMapper.selectCsr(param);
	}

	/**
	 * insertCsr
	 *
	 * @param param
	 * @return csr
	 */
	public int insertCsr(CsrDVO param) {

		int csr = csrMapper.insertCsr(param);

		return csr;
	}

	/**
	 * updateCsr
	 *
	 * @param param
	 * @return csr
	 */
	public int updateCsr(CsrDVO param) {
		return csrMapper.updateCsr(param);
	}

	/**
	 * deleteCsr
	 *
	 * @param param
	 * @return csr
	 */
	public int deleteCsr(CsrDVO param) {

		int csr = csrMapper.deleteCsr(param);

		return csr;
	}

}
