package com.paperagent.common.interceptor;

import com.paperagent.common.context.UserContext;
import com.paperagent.common.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * JWT登录拦截器
 *
 * 拦截需要登录的接口，验证token
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class JwtInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        // 1. 从请求头获取token
        String token = request.getHeader("Authorization");

        if (token == null || token.isEmpty()) {
            log.warn("请求未携带token: {}", request.getRequestURI());
            response.setStatus(401);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"code\":401,\"message\":\"请先登录\"}");
            return false;
        }

        // 2. 去掉 "Bearer " 前缀（如果有的话）
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        // 3. 解析token
        try {
            Long userId = jwtUtil.getUserId(token);
            // 4. 存入上下文，后续Service层可以直接获取
            UserContext.setUserId(userId);
            return true;
        } catch (Exception e) {
            log.warn("token解析失败: {}", e.getMessage());
            response.setStatus(401);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"code\":401,\"message\":\"登录已过期，请重新登录\"}");
            return false;
        }
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler, Exception ex) {
        // 请求结束后清除ThreadLocal，防止内存泄漏
        UserContext.remove();
    }
}