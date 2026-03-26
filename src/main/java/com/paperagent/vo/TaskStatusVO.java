package com.paperagent.vo;

import lombok.Data;

/**
 * 任务状态查询返回
 */
@Data
public class TaskStatusVO {

    private String taskNo;
    private Integer status;      // 0待处理 1处理中 2完成 3失败
    private Integer progress;    // 0-100
    private String resultFileUrl;
    private String report;       // 修改报告
    private String errorMsg;
}