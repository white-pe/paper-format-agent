package com.paperagent.common.context;

/**
 * 用户上下文
 *
 * 使用ThreadLocal存储当前请求的用户ID
 * 这样在Service层可以随时获取当前登录用户，不需要层层传参
 *
 * 苍穹外卖里也用了这个模式
 */
public class UserContext {

    private static final ThreadLocal<Long> USER_ID = new ThreadLocal<>();

    public static void setUserId(Long userId) {
        USER_ID.set(userId);
    }

    public static Long getUserId() {
        return USER_ID.get();
    }

    public static void remove() {
        USER_ID.remove();
    }
}