package com.example.framework.api.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户信息 DTO
 */
@Data
public class UserDTO {

    private Long id;
    private String username;
    private String email;
    private String phone;
    private String nickname;
    private String avatar;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
