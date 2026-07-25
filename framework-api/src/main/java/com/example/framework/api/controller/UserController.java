package com.example.framework.api.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.framework.api.dto.UserDTO;
import com.example.framework.api.service.UserService;
import com.example.framework.common.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理控制器
 */
@Tag(name = "用户管理", description = "用户 CRUD 操作接口")
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "获取用户列表（分页）", description = "需要认证，支持分页查询")
    @GetMapping
    public Result<Page<UserDTO>> getUserList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<UserDTO> page = userService.getUserList(pageNum, pageSize);
        return Result.success(page);
    }

    @Operation(summary = "获取用户详情", description = "根据 ID 查询用户详细信息")
    @GetMapping("/{id}")
    public Result<UserDTO> getUserById(@PathVariable Long id) {
        UserDTO user = userService.getUserById(id);
        return Result.success(user);
    }

    @Operation(summary = "更新用户信息", description = "更新用户的邮箱、手机、昵称等信息")
    @PutMapping("/{id}")
    public Result<Void> updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO) {
        userService.updateUser(id, userDTO);
        return Result.success("更新成功", null);
    }

    @Operation(summary = "删除用户", description = "逻辑删除用户，需要 ADMIN 权限")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return Result.success("删除成功", null);
    }
}
