/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : DataModelManageMapper.java
 * Author       : 송백호
 * Created on 2025. 02. 12.
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.dm.mm.mapper;

import com.gcp.iot.web.dm.dm.vo.DeviceManageVO;
import com.gcp.iot.web.dm.mm.vo.DataModelFieldVO;
import com.gcp.iot.web.dm.mm.vo.DataModelManageVO;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * [데이터모델관리]데이터 모델 관리 매퍼 인터페이스<br>
 * <br>
 * <li>@author SBH</li>
 * <li>@date 2025. 02. 12.</li>
 */
@Mapper
public interface DataModelManageMapper {

    /**
     * 데이터 모델 목록 조회
     * @param searchVO
     * @return List<DataModelManageVO>
     * @exception SQLException
     */
    List<DataModelManageVO> selectDataModelList(DataModelManageVO searchVO) throws SQLException;


    /**
     * 데이터 모델 엑셀 다운로드
     * @return List<DataModelManageVO>
     * @exception SQLException
     */
    List<Map<String, Object>> selectDataModelListExcel() throws SQLException;

    /**
     * 기기 아이디로 기기 데이터 모델 테이블과 매핑된 데이터 모델 목록을 조회한다.
     * @param searchVO
     * @return List<DataModelManageVO>
     * @throws SQLException
     */
    List<DataModelManageVO> selectDvcDataModelList(DataModelManageVO searchVO) throws SQLException;

    /**
     * 데이터 모델, 데이터 모델 필드 리스트 추가/수정
     * @param dataModelManageVO
     * @exception SQLException
     */
    void processDataModelAndFieldList(DataModelManageVO dataModelManageVO) throws SQLException;

    /**
     * 데이터 모델 리스트 삭제 (srvcDataMdlId)
     * @param delDataMdlIdList
     * @exception SQLException
     */
    void deleteDataModelListById(List<String> delDataMdlIdList) throws SQLException;

    /**
     * 기기 데이터 모델을 기기 데이터 모델 아이디 리스트로 삭제한다.
     * @param delDataMdlIdList
     * @throws SQLException
     */
    void deleteDvcDataModelListById(List<String> delDataMdlIdList) throws SQLException;

    /**
     * 기기의 모든 기기 데이터 모델을 기기 아이디로 삭제한다.
     * @param deviceManageVO
     * @throws SQLException
     */
    void deleteDvcDataModelListByDvcId(DeviceManageVO deviceManageVO) throws SQLException;

    /**
     * 데이터 필드 리스트 삭제 (dataMdlFldId)
     * @param delDataFldIdList
     * @exception SQLException
     */
    void deleteDataModelFieldListById(List<String> delDataFldIdList) throws SQLException;

    /**
     * 기기 데이터 모델을 등록한다.
     * @param dataModelManageVO 데이터 모델 VO
     * @throws SQLException
     */
    void createDvcDataModel(DataModelManageVO dataModelManageVO) throws SQLException;


    /**
     * 기기 데이터 모델 필드 수정,등록,삭제
     * @param modelFieldVOList
     * @throws SQLException
     */
    void processDataModelFldAjax(List<DataModelFieldVO> modelFieldVOList) throws SQLException;

    /**
     * 기기데이터모델아이디로 기기 데이터 모델 상세조회 및 데이터필드 목록조회
     * @param searchVO
     * @return DataModelManageVO
     * @throws SQLException
     */
    DataModelManageVO selectDvcDataModelByDvcDataMdlId(DataModelManageVO searchVO) throws SQLException;


}
