package com.scu.mssp.gateway.service.impl;

import com.scu.mssp.common.entity.Menu;
import com.scu.mssp.common.entity.User;
import com.scu.mssp.gateway.service.UserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author FXL
 * @version 1.0
 * @date 2025/9/3-22:50
 * @description
 */
@Service
public class UserServiceImpl implements UserService {

    // 实际项目中这里应该注入Mapper或Repository访问数据库
    // 此处为了演示，使用模拟数据

    @Override
    public User getUserByUsername(String username) {
        // 模拟从数据库获取用户信息
        if ("admin".equals(username)) {
            User user = new User();
            user.setId(1);
            user.setUserName("admin");
            user.setPassword("admin123"); // 实际应该加密存储
            user.setAccountName("管理员");
            user.setUserType(1);
            return user;
        }
        return null;
    }

    @Override
    public User getUserById(Integer userId) {
        // 模拟从数据库获取用户信息
        if (userId == 1) {
            User user = new User();
            user.setId(1);
            user.setUserName("admin");
            user.setAccountName("管理员");
            user.setUserType(1);
            user.setMenuList(getUserMenus(userId));
            return user;
        }
        return null;
    }

    @Override
    public List<String> getUserPermissions(Integer userId) {
        // 模拟从数据库获取用户权限列表
        List<String> permissions = new ArrayList<>();
        if (userId == 1) {
            permissions.add("user.manage");
            permissions.add("role.manage");
            permissions.add("menu.manage");
            permissions.add("whiteList");
            permissions.add("mainUserAccount");
            permissions.add("subUserAccount");
        }
        return permissions;
    }

    @Override
    public List<Menu> getUserMenus(Integer userId) {
        // 模拟从数据库获取用户菜单列表
        List<Menu> menus = new ArrayList<>();
        if (userId == 1) {
            // 构造模拟菜单数据
            Menu menu1 = new Menu();
            menu1.setId(1);
            menu1.setName("系统管理");
            menu1.setType(0);

            Menu menu2 = new Menu();
            menu2.setId(2);
            menu2.setPid(1);
            menu2.setName("用户管理");
            menu2.setType(1);
            menu2.setPermission("user.manage");
            menu2.setVisitUrl("/user/index");

            Menu menu3 = new Menu();
            menu3.setId(3);
            menu3.setPid(1);
            menu3.setName("角色管理");
            menu3.setType(1);
            menu3.setPermission("role.manage");
            menu3.setVisitUrl("/role/index");

            menus.add(menu1);
            menu1.setChildren(new ArrayList<>());
            menu1.getChildren().add(menu2);
            menu1.getChildren().add(menu3);
        }
        return menus;
    }

    @Override
    public boolean verifyPassword(User user, String password) {
        // 实际项目中应该使用加密算法验证密码
        return user.getPassword().equals(password);
    }
}
