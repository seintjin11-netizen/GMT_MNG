/**
 *
 *
 * IoT_Manager
 * com.gcp.iot.web.service.ts
 * TsService.java
 *
 * @author wsjeong
 * @version 1.0
 * @since 2024. 7. 1.
 */
package com.gcp.iot.web.service.ts;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gcp.iot.web.mapper.ts.TsMapper;
import com.gcp.iot.web.vo.dvo.TsDVO;

/**
 * @author wsjeong
 *
 */
@Service("tsService")
@Transactional
public class TsService extends EgovAbstractServiceImpl{

	@Resource
	private TsMapper tsMapper;

	/**
	 * selectTsList
	 *
	 * @return resultList
	 */
	public List<TsDVO> selectTsList(){
		return tsMapper.selectTsList();
	}

	/**
	 * selectTs
	 *
	 * @param param
	 * @return result
	 */
	public TsDVO selectTs(TsDVO param) {
		return tsMapper.selectTs(param);
	}

	/**
	 * insertTs
	 *
	 * @param param
	 * @return ts
	 */
	public int insertTs(TsDVO param) {

		int ts = tsMapper.insertTs(param);

		return ts;
	}

	/**
	 * updateTs
	 *
	 * @param param
	 * @return ts
	 */
	public int updateTs(TsDVO param) {
		return tsMapper.updateTs(param);
	}

	/**
	 * deleteTs
	 *
	 * @param param
	 * @return ts
	 */
	public int deleteTs(TsDVO param) {

		int ts = tsMapper.deleteTs(param);

		return ts;
	}

}
