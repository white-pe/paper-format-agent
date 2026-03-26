package com.paperagent.vo;

import lombok.Data;

/**
 * 登录成功后返回给前端的数据
 */
@Data
public class UserLoginVO {

    private Long id;
    private String username;
    private String token;    // JWT令牌
}