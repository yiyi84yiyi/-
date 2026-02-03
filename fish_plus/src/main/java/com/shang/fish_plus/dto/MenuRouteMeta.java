package com.shang.fish_plus.dto;

import lombok.Data;

/**
 * 菜单路由元数据
 */
@Data
public class MenuRouteMeta {
    private String title;
    private String icon;
    private String antIcon;
    private Boolean hidden;
    private Boolean hideInMenu;
    private Boolean keepAlive;
    private String href;
    private Integer order;
}
