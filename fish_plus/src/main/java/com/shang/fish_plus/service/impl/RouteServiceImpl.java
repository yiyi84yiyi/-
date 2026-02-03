package com.shang.fish_plus.service.impl;

import com.shang.fish_plus.controller.AuthController;
import com.shang.fish_plus.dto.MenuRouteDTO;
import com.shang.fish_plus.dto.MenuRouteMeta;
import com.shang.fish_plus.service.RouteService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RouteServiceImpl implements RouteService {
    @Override
    public Map<String, Object> getUserRoutes() {
        Map<String, Object> data = new HashMap<>();
        data.put("home", "home");
        data.put("routes", buildUserRoutesTree());
        return data;
    }

    /**
     * 按当前登录用户返回菜单：zntw -> 智农投喂(smartweb/smartpool/smartTask/smarthistory)；lida -> 立达(smartweb1/...)
     */
    private List<MenuRouteDTO> buildUserRoutesTree() {
        String currentUser = AuthController.getCurrentUserId();
        List<MenuRouteDTO> root = new ArrayList<>();

        MenuRouteDTO aquaculture = new MenuRouteDTO();
        aquaculture.setName("aquaculture");
        aquaculture.setParentId("0");
        aquaculture.setPath("");
        MenuRouteMeta aquacultureMeta = new MenuRouteMeta();
        aquacultureMeta.setTitle("水产养殖");
        aquacultureMeta.setAntIcon("ApartmentOutlined");
        aquacultureMeta.setHideInMenu(false);
        aquacultureMeta.setOrder(1);
        aquaculture.setMeta(aquacultureMeta);

        if ("zntw".equals(currentUser)) {
            // zntw 账号：智农投喂 -> smartweb / smartpool / smartTask / smarthistory
            MenuRouteDTO zntw = new MenuRouteDTO();
            zntw.setName("zntw");
            zntw.setParentId("aquaculture");
            zntw.setPath("");
            MenuRouteMeta zntwMeta = new MenuRouteMeta();
            zntwMeta.setTitle("智农投喂");
            zntwMeta.setAntIcon("ThunderboltOutlined");
            zntwMeta.setHideInMenu(false);
            zntwMeta.setOrder(1);
            zntw.setMeta(zntwMeta);

            List<MenuRouteDTO> zntwChildren = new ArrayList<>();
            zntwChildren.add(buildLeaf("smartweb", "zntw", "SmartWeb", "/smart0/smartweb", "智能投喂", "ThunderboltOutlined", 1));
            zntwChildren.add(buildLeaf("smartpool", "zntw", "PoolHistory", "/smart0/smartpool", "鱼塘信息", "DatabaseOutlined", 2));
            zntwChildren.add(buildLeaf("smartTask", "zntw", "SmartTask", "/smart0/smartTask", "任务", "UnorderedListOutlined", 3));
            zntwChildren.add(buildLeaf("smarthistory", "zntw", "History", "/smart0/smarthistory", "历史投喂", "HistoryOutlined", 4));
            zntw.setChildren(zntwChildren);
            aquaculture.setChildren(Collections.singletonList(zntw));
        } else {
            // lida 或默认：立达 -> smartweb1 / smartpool1 / smartTask1 / smarthistory1
            MenuRouteDTO lida = new MenuRouteDTO();
            lida.setName("lida");
            lida.setParentId("aquaculture");
            lida.setPath("");
            MenuRouteMeta lidaMeta = new MenuRouteMeta();
            lidaMeta.setTitle("立达");
            lidaMeta.setAntIcon("TeamOutlined");
            lidaMeta.setHideInMenu(false);
            lidaMeta.setOrder(1);
            lida.setMeta(lidaMeta);

            List<MenuRouteDTO> lidaChildren = new ArrayList<>();
            lidaChildren.add(buildLeaf("smartweb1", "lida", "SmartWeb1", "/smart0/smartweb1", "智能投喂", "ThunderboltOutlined", 1));
            lidaChildren.add(buildLeaf("smartpool1", "lida", "PoolHistory1", "/smart0/smartpool1", "鱼塘信息", "DatabaseOutlined", 2));
            lidaChildren.add(buildLeaf("smartTask1", "lida", "SmartTask1", "/smart0/smartTask1", "任务", "UnorderedListOutlined", 3));
            lidaChildren.add(buildLeaf("smarthistory1", "lida", "History1", "/smart0/smarthistory1", "历史投喂", "HistoryOutlined", 4));
            lida.setChildren(lidaChildren);
            aquaculture.setChildren(Collections.singletonList(lida));
        }

        root.add(aquaculture);
        return root;
    }

    private MenuRouteDTO buildLeaf(String id, String parentId, String name, String path, String title, String antIcon, int order) {
        MenuRouteDTO dto = new MenuRouteDTO();
        dto.setId(id);
        dto.setParentId(parentId);
        dto.setName(name);
        dto.setPath(path);
        MenuRouteMeta meta = new MenuRouteMeta();
        meta.setTitle(title);
        meta.setAntIcon(antIcon);
        meta.setHideInMenu(false);
        meta.setKeepAlive(true);
        meta.setOrder(order);
        dto.setMeta(meta);
        return dto;
    }
}
