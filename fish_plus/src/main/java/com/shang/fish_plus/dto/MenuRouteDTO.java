package com.shang.fish_plus.dto;

import lombok.Data;

import java.util.List;

/**
 * 菜单路由DTO
 */
@Data
public class MenuRouteDTO {
    private String id;
    private String parentId;
    private String path;
    private String component;
    private String redirect;
    private String name;
    private MenuRouteMeta meta;
    private List<MenuRouteDTO> children;
}
