package com.example.framework.common.constant;

/**
 * 通用常量定义
 */
public class CommonConstant {

    /**
     * JWT 相关常量
     */
    public static final String TOKEN_HEADER = "Authorization";
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String TOKEN_TYPE = "JWT";

    /**
     * 用户相关常量
     */
    public static final String DEFAULT_PASSWORD = "123456";
    public static final Integer DEFAULT_PAGE_SIZE = 10;
    public static final Integer MAX_PAGE_SIZE = 100;

    /**
     * Redis Key 前缀
     */
    public static final String REDIS_KEY_USER_TOKEN = "user:token:";
    public static final String REDIS_KEY_USER_INFO = "user:info:";

    /**
     * 日期时间格式
     */
    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String TIME_FORMAT = "HH:mm:ss";

    /**
     * 文件上传相关
     */
    public static final long MAX_FILE_SIZE = 10 * 1024 * 1024; // 10MB
    public static final String[] ALLOWED_FILE_TYPES = {"jpg", "jpeg", "png", "gif", "pdf", "doc", "docx"};
}
