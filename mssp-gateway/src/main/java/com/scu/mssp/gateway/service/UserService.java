package com.scu.mssp.gateway.service;

import com.scu.mssp.common.entity.Menu;
import com.scu.mssp.common.entity.User;

import java.util.List;

/**
 * @author FXL
 * @version 1.0
 * @date 2025/9/3-22:45
 * @description
 */
public interface UserService {
    /**
     * 根据用户名查找用户
     *
     * @param username 用户名
     * @return 用户信息
     */
    User getUserByUsername(String username);

    /**
     * 根据用户ID查找用户
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    User getUserById(Integer userId);

    /**
     * 获取用户权限列表
     *
     * @param userId 用户ID
     * @return 权限列表
     */
    List<String> getUserPermissions(Integer userId);

    /**
     * 获取用户菜单列表
     *
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<Menu> getUserMenus(Integer userId);

    /**
     * 验证用户密码
     *
     * @param user     用户信息
     * @param password 密码
     * @return 是否验证成功
     */
    boolean verifyPassword(User user, String password);
}
