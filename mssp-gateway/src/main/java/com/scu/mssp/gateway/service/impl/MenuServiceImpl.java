package com.scu.mssp.gateway.service.impl;

import com.greenet.modun.common.dao.mysql.MenuMapper;
import com.scu.mssp.common.entity.Menu;
import com.scu.mssp.gateway.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 菜单服务实现类
 */
@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    private MenuMapper menuMapper;

    @Override
    public List<Menu> getAllMenus() {
        return null;
    }

    @Override
    public List<Menu> getMenusByUserId(Integer userId) {
        return null;
    }

    @Override
    public List<Menu> getMenusByRoleId(Integer roleId) {
        return null;
    }

    @Override
    public Menu getMenuByPermission(String permission) {
        return null;
    }

    /**
     * 构建菜单树结构
     *
     * @param menus 菜单列表
     * @param pid   父级ID
     * @return 树形菜单列表
     */
    private List<Menu> buildMenuTree(List<Menu> menus, int pid) {
        List<Menu> tree = new ArrayList<>();
        if (CollectionUtils.isEmpty(menus)) {
            return tree;
        }

        for (Menu menu : menus) {
            if (menu.getPid() == pid) {
                // 递归查找子菜单
                List<Menu> children = buildMenuTree(menus, menu.getId());
                menu.setChildren(children);
                tree.add(menu);
            }
        }

        return tree;
    }
}
