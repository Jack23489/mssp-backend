package com.scu.mssp.gateway.service;

import com.scu.mssp.common.entity.User;

/**
 * 认证服务接口
 */
public interface AuthService {

    /**
     * 用户登录
     *
     * @param username 用户名
     * @param password 密码
     * @return Token
     */
    String login(String username, String password);

    /**
     * 用户登出
     *
     * @param userId 用户ID
     */
    void logout(Integer userId);

    /**
     * 验证Token
     *
     * @param token Token
     * @return 用户信息
     */
    User verifyToken(String token);

    /**
     * 刷新Token
     *
     * @param userId 用户ID
     * @return 新Token
     */
    String refreshToken(Integer userId);
}
