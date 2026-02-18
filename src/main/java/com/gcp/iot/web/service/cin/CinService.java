/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.service.cin
 * CinService.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.service.cin;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.mapper.cin.CinMapper;
import com.gcp.iot.web.vo.dvo.CinDVO;

/**
 * @author wsjeong
 *
 */
@Service("cinService")
@Transactional
public class CinService extends EgovAbstractServiceImpl{

	@Resource
	private CinMapper cinMapper;

	/**
	 * selectCinList
	 *
	 * @return resultList
	 */
	public List<CinDVO> selectCinList(){
		return cinMapper.selectCinList();
	}

	/**
	 * selectCin
	 *
	 * @param param
	 * @return result
	 */
	public CinDVO selectCin(CinDVO param) {
		return cinMapper.selectCin(param);
	}

	/**
	 * insertCin
	 *
	 * @param param
	 * @return cnt
	 */
	public int insertCin(CinDVO param) {

		int cnt = cinMapper.insertCin(param);

		return cnt;
	}

	/**
	 * updateCin
	 *
	 * @param param
	 * @return cnt
	 */
	public int updateCin(CinDVO param) {
		return cinMapper.updateCin(param);
	}

	/**
	 * deleteCin
	 *
	 * @param param
	 * @return cnt
	 */
	public int deleteCin(CinDVO param) {

		int cnt = cinMapper.deleteCin(param);

		return cnt;
	}

}
