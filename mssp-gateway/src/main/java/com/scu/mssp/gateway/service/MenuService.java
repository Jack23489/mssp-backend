package com.scu.mssp.gateway.service;

import com.scu.mssp.common.entity.Menu;

import java.util.List;

/**
 * @author FXL
 * @version 1.0
 * @date 2025/9/3-22:46
 * @description
 */
public interface MenuService {
    /**
     * 获取所有菜单列表
     *
     * @return 菜单列表
     */
    List<Menu> getAllMenus();

    /**
     * 根据用户ID获取菜单列表
     *
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<Menu> getMenusByUserId(Integer userId);

    /**
     * 根据角色ID获取菜单列表
     *
     * @param roleId 角色ID
     * @return 菜单列表
     */
    List<Menu> getMenusByRoleId(Integer roleId);

    /**
     * 根据权限标识获取菜单
     *
     * @param permission 权限标识
     * @return 菜单信息
     */
    Menu getMenuByPermission(String permission);
}

