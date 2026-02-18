package com.gcp.iot.web.ss.mm.vo;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

/**
 * [시스템관리] 메뉴관리 VO 클래스<br>
 * <br>
 * <li>@author 정수지</li>
 * <li>@date 2025. 02. 11.</li>
 */

@Data
@Getter
@Setter
public class MenuVO {
    /**
     * 메뉴아이디
     */
    private String menuId;
    /**
     * 상위메뉴아이디
     */
    private String upMenuId;
    /**
     * 메뉴명
     */
    private String menuNm;
    /**
     * 메뉴순번
     */
    private int menuSn;
    /**
     * 메뉴URL
     */
    private String menuUrl;
    /**
     * 메뉴표시여부
     */
    private String menuIndctYn;

    /**
     * 사용여부
     */
    private String useYn;
    /**
     * 등록일시
     */
    private String regDt;

    /**
     * 등록아이디
     */
    private String regId;

    /**
     * 수정일시
     */
    private String mdfcnDt;

    /**
     * 수정아이디
     */
    private String mdfcnId;

    /**
     * 하위 메뉴 리스트
     */
    private List<MenuVO> children = new ArrayList<>();
}
