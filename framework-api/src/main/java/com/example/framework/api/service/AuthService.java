package com.example.framework.api.service;

import com.example.framework.api.dto.JwtResponse;
import com.example.framework.api.dto.LoginRequest;
import com.example.framework.api.dto.RegisterRequest;
import com.example.framework.common.enums.ResultCode;
import com.example.framework.common.exception.BusinessException;
import com.example.framework.common.utils.JwtUtils;
import com.example.framework.data.entity.User;
import com.example.framework.data.repository.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 认证服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final UserMapper userMapper;

    /**
     * 用户登录
     */
    public JwtResponse login(LoginRequest request) {
        try {
            // 验证用户名和密码
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.getUsername(),
                    request.getPassword()
                )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            // 生成 Token
            String accessToken = jwtUtils.generateAccessToken(request.getUsername());
            String refreshToken = jwtUtils.generateRefreshToken(request.getUsername());

            log.info("用户 {} 登录成功", request.getUsername());

            return JwtResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .username(request.getUsername())
                .expiresIn(7200L) // 2 小时
                .build();

        } catch (Exception e) {
            log.warn("用户 {} 登录失败: {}", request.getUsername(), e.getMessage());
            throw BusinessException.of(ResultCode.PASSWORD_ERROR, "用户名或密码错误");
        }
    }

    /**
     * 用户注册
     */
    public JwtResponse register(RegisterRequest request) {
        // 检查用户名是否已存在
        User existingUser = userMapper.selectByUsername(request.getUsername());
        if (existingUser != null) {
            throw BusinessException.of(ResultCode.USER_ALREADY_EXISTS, "用户名已存在");
        }

        // 检查邮箱是否已存在
        if (request.getEmail() != null) {
            User existingEmail = userMapper.selectByEmail(request.getEmail());
            if (existingEmail != null) {
                throw BusinessException.of(ResultCode.USER_ALREADY_EXISTS, "邮箱已被注册");
            }
        }

        // 创建新用户
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setNickname(request.getNickname() != null ? request.getNickname() : request.getUsername());
        user.setStatus(1); // 正常状态
        user.setDeleted(0); // 未删除

        int result = userMapper.insert(user);
        if (result <= 0) {
            throw BusinessException.of(ResultCode.DATABASE_ERROR, "注册失败");
        }

        log.info("用户 {} 注册成功", request.getUsername());

        // 自动生成 Token
        String accessToken = jwtUtils.generateAccessToken(user.getUsername());
        String refreshToken = jwtUtils.generateRefreshToken(user.getUsername());

        return JwtResponse.builder()
            .accessToken(accessToken)
            .refreshToken(refreshToken)
            .username(user.getUsername())
            .expiresIn(7200L)
            .build();
    }

    /**
     * 刷新 Token
     */
    public JwtResponse refreshToken(String refreshToken) {
        if (!jwtUtils.validateToken(refreshToken)) {
            throw BusinessException.of(ResultCode.REFRESH_TOKEN_INVALID, "Refresh Token 无效");
        }

        String username = jwtUtils.getUsernameFromToken(refreshToken);
        String newAccessToken = jwtUtils.generateAccessToken(username);

        return JwtResponse.builder()
            .accessToken(newAccessToken)
            .refreshToken(refreshToken)
            .username(username)
            .expiresIn(7200L)
            .build();
    }

    /**
     * 登出
     */
    public void logout() {
        // JWT 是无状态的，客户端只需删除 Token 即可
        // 如果需要实现黑名单机制，可以将 Token 存入 Redis
        log.info("用户登出");
    }
}
