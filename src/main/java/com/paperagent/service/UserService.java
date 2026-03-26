package com.paperagent.service;

import com.paperagent.dto.UserLoginDTO;
import com.paperagent.dto.UserRegisterDTO;
import com.paperagent.vo.UserLoginVO;

public interface UserService {

    /**
     * 用户注册
     */
    void register(UserRegisterDTO dto);

    /**
     * 用户登录
     */
    UserLoginVO login(UserLoginDTO dto);
}