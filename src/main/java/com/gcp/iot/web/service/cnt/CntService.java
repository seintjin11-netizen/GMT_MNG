/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.service.cnt
 * CntService.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.service.cnt;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.mapper.cnt.CntMapper;
import com.gcp.iot.web.vo.dvo.CntDVO;

/**
 * @author wsjeong
 *
 */
@Service("cntService")
@Transactional
public class CntService extends EgovAbstractServiceImpl{

	@Resource
	private CntMapper cntMapper;

	/**
	 * selectCntList
	 *
	 * @return resultList
	 */
	public List<CntDVO> selectCntList(){
		return cntMapper.selectCntList();
	}

	/**
	 * selectCnt
	 *
	 * @param param
	 * @return result
	 */
	public CntDVO selectCnt(CntDVO param) {
		return cntMapper.selectCnt(param);
	}

	/**
	 * insertCnt
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertCnt(CntDVO param) {

		int cnt = cntMapper.insertCnt(param);

		return cnt;
	}

	/**
	 * updateCnt
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateCnt(CntDVO param) {
		return cntMapper.updateCnt(param);
	}

	/**
	 * deleteCnt
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteCnt(CntDVO param) {

		int cnt = cntMapper.deleteCnt(param);

		return cnt;
	}

}
