package com.gcp.iot.web.config.tiles;

import com.gcp.iot.web.ss.mm.service.CmmnMenuService;
import com.gcp.iot.web.ss.mm.vo.MenuVO;
import com.gcp.iot.web.ua.ul.vo.LoginVO;
import org.apache.tiles.Attribute;
import org.apache.tiles.AttributeContext;
import org.apache.tiles.preparer.ViewPreparer;
import org.apache.tiles.request.Request;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class MenuPreparer implements ViewPreparer {

    private static final Logger LOGGER = LoggerFactory.getLogger(MenuPreparer.class);

    @Autowired
    private CmmnMenuService cmmnMenuService;

    @Override
    public void execute(Request tilesContext, AttributeContext attributeContext) {
        SecurityContext securityContext = SecurityContextHolder.getContext();
        Authentication authentication = securityContext.getAuthentication();

        LoginVO loginVO = (LoginVO)authentication.getDetails();
        List<MenuVO> tilesMenuList = new ArrayList<MenuVO>();
        try {
            tilesMenuList = cmmnMenuService.setMenuListAtTiles(loginVO);
        } catch (Exception e) {
            LOGGER.info("MenuPreparer.execute ERROR");
            LOGGER.info("Error = {}", e.getMessage());
//            e.printStackTrace();
        }
        attributeContext.putAttribute("tilesMenuList", new Attribute(tilesMenuList), true);
    }
}
