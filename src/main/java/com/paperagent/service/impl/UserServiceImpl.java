package com.paperagent.service.impl;

import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.paperagent.common.exception.BusinessException;
import com.paperagent.common.utils.JwtUtil;
import com.paperagent.dto.UserLoginDTO;
import com.paperagent.dto.UserRegisterDTO;
import com.paperagent.entity.User;
import com.paperagent.mapper.UserMapper;
import com.paperagent.service.UserService;
import com.paperagent.vo.UserLoginVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;

    @Override
    public void register(UserRegisterDTO dto) {
        // 1. 检查用户名是否已存在
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, dto.getUsername());
        if (userMapper.selectCount(wrapper) > 0) {
            throw new BusinessException("用户名已存在");
        }

        // 2. 密码加密
        String encryptedPassword = BCrypt.hashpw(dto.getPassword());

        // 3. 保存用户
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(encryptedPassword);
        user.setEmail(dto.getEmail());
        user.setStatus(1);
        userMapper.insert(user);

        log.info("用户注册成功: {}", dto.getUsername());
    }

    @Override
    public UserLoginVO login(UserLoginDTO dto) {
        // 1. 查询用户
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, dto.getUsername());
        User user = userMapper.selectOne(wrapper);

        if (user == null) {
            throw new BusinessException("用户名或密码错误");
        }

        // 2. 校验密码
        if (!BCrypt.checkpw(dto.getPassword(), user.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }

        // 3. 检查账号状态
        if (user.getStatus() == 0) {
            throw new BusinessException("账号已被禁用");
        }

        // 4. 生成JWT
        String token = jwtUtil.generateToken(user.getId(), user.getUsername());

        // 5. 封装返回
        UserLoginVO vo = new UserLoginVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setToken(token);

        log.info("用户登录成功: {}", user.getUsername());
        return vo;
    }
}