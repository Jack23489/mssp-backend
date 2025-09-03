package com.scu.mssp.gateway.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import com.scu.mssp.common.entity.User;
import com.scu.mssp.gateway.service.AuthService;
import com.scu.mssp.gateway.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 认证服务实现类
 */
@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserService userService;

    @Override
    public String login(String username, String password) {
        // 根据用户名获取用户信息
        User user = userService.getUserByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 验证密码
        if (!userService.verifyPassword(user, password)) {
            throw new RuntimeException("密码错误");
        }

        // 使用Sa-Token进行登录
        StpUtil.login(user.getId());

        // 将用户信息存储到Session中
        StpUtil.getSession().set("user", user);

        // 返回Token
        return StpUtil.getTokenValue();
    }

    @Override
    public void logout(Integer userId) {
        // 登出操作
        StpUtil.logout(userId);
    }

    @Override
    public User verifyToken(String token) {
        // 验证Token是否有效
        if (StpUtil.getLoginIdByToken(token) != null) {
            // 获取用户信息
            Object userObj = StpUtil.getSessionByLoginId(StpUtil.getLoginIdAsInt()).get("user");
            if (userObj instanceof User) {
                return (User) userObj;
            }
        }
        return null;
    }

    @Override
    public String refreshToken(Integer userId) {
        // 登出旧Token
        StpUtil.logout(userId);

        // 生成新Token
        StpUtil.login(userId);
        return StpUtil.getTokenValue();
    }
}
