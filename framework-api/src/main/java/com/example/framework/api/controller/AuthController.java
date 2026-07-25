package com.example.framework.api.controller;

import com.example.framework.api.dto.JwtResponse;
import com.example.framework.api.dto.LoginRequest;
import com.example.framework.api.dto.RegisterRequest;
import com.example.framework.api.service.AuthService;
import com.example.framework.common.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 */
@Tag(name = "认证管理", description = "用户登录、注册、刷新 Token 等接口")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "用户登录", description = "使用用户名和密码登录，返回 JWT Token")
    @PostMapping("/login")
    public Result<JwtResponse> login(@Valid @RequestBody LoginRequest request) {
        JwtResponse response = authService.login(request);
        return Result.success("登录成功", response);
    }

    @Operation(summary = "用户注册", description = "注册新用户，自动登录并返回 JWT Token")
    @PostMapping("/register")
    public Result<JwtResponse> register(@Valid @RequestBody RegisterRequest request) {
        JwtResponse response = authService.register(request);
        return Result.success("注册成功", response);
    }

    @Operation(summary = "刷新 Token", description = "使用 Refresh Token 获取新的 Access Token")
    @PostMapping("/refresh")
    public Result<JwtResponse> refreshToken(@RequestParam String refreshToken) {
        JwtResponse response = authService.refreshToken(refreshToken);
        return Result.success("Token 刷新成功", response);
    }

    @Operation(summary = "用户登出", description = "登出当前用户")
    @PostMapping("/logout")
    public Result<Void> logout() {
        authService.logout();
        return Result.success("登出成功", null);
    }
}
