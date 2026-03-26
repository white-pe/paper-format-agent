package com.paperagent.common.constant;

/**
 * 任务状态常量
 * 用接口定义常量是企业中常见写法，比用枚举更轻量
 */
public interface TaskStatus {
    int PENDING = 0;      // 待处理
    int PROCESSING = 1;   // 处理中
    int COMPLETED = 2;    // 已完成
    int FAILED = 3;       // 失败
}