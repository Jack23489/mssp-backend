package com.scu.mssp.gateway.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.scu.mssp.common.entity.User;
import com.scu.mssp.gateway.service.AuthService;
import com.scu.mssp.gateway.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 认证控制器
 */
@RestController
@RequestMapping ("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    /**
     * 用户登录
     *
     * @param params 登录参数
     * @return 登录结果
     */
    @PostMapping ("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            String username = params.get("username");
            String password = params.get("password");

            // 执行登录
            String token = authService.login(username, password);

            // 获取用户信息
            User user = userService.getUserByUsername(username);

            result.put("code", 0);
            result.put("message", "登录成功");
            result.put("data", token);
            result.put("user", user);
        } catch (Exception e) {
            result.put("code", 1);
            result.put("message", e.getMessage());
        }
        return result;
    }

    /**
     * 用户登出
     *
     * @return 登出结果
     */
    @PostMapping ("/logout")
    public Map<String, Object> logout() {
        Map<String, Object> result = new HashMap<>();
        try {
            // 获取当前登录用户ID
            int userId = StpUtil.getLoginIdAsInt();

            // 执行登出
            authService.logout(userId);

            result.put("code", 0);
            result.put("message", "登出成功");
        } catch (Exception e) {
            result.put("code", 1);
            result.put("message", e.getMessage());
        }
        return result;
    }

    /**
     * 获取用户信息
     *
     * @return 用户信息
     */
    @GetMapping ("/userInfo")
    public Map<String, Object> getUserInfo() {
        Map<String, Object> result = new HashMap<>();
        try {
            // 获取当前登录用户ID
            int userId = StpUtil.getLoginIdAsInt();

            // 获取用户信息
            User user = userService.getUserById(userId);

            result.put("code", 0);
            result.put("message", "获取成功");
            result.put("data", user);
        } catch (Exception e) {
            result.put("code", 1);
            result.put("message", e.getMessage());
        }
        return result;
    }

    /**
     * 验证Token
     *
     * @param token Token
     * @return 验证结果
     */
    @PostMapping ("/verifyToken")
    public Map<String, Object> verifyToken(@RequestParam String token) {
        Map<String, Object> result = new HashMap<>();
        try {
            User user = authService.verifyToken(token);
            if (user != null) {
                result.put("code", 0);
                result.put("message", "Token有效");
                result.put("data", user);
            } else {
                result.put("code", 1);
                result.put("message", "Token无效");
            }
        } catch (Exception e) {
            result.put("code", 1);
            result.put("message", e.getMessage());
        }
        return result;
    }

    /**
     * 获取用户权限列表
     *
     * @return 权限列表
     */
    @GetMapping ("/permissions")
    public Map<String, Object> getUserPermissions() {
        Map<String, Object> result = new HashMap<>();
        try {
            // 获取当前登录用户ID
            int userId = StpUtil.getLoginIdAsInt();

            // 获取用户权限列表
            List<String> permissions = userService.getUserPermissions(userId);

            result.put("code", 0);
            result.put("message", "获取成功");
            result.put("data", permissions);
        } catch (Exception e) {
            result.put("code", 1);
            result.put("message", e.getMessage());
        }
        return result;
    }
}
