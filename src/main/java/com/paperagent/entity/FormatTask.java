package com.paperagent.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("format_task")
public class FormatTask {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 任务编号 - 对外暴露的唯一标识 */
    private String taskNo;

    private Long userId;

    private Long templateId;

    private String originalFileName;

    private String originalFileUrl;

    private String resultFileUrl;

    /** 0待处理 1处理中 2完成 3失败 */
    private Integer status;

    /** 处理进度 0-100 */
    private Integer progress;

    /** 修改报告 */
    private String report;

    private String errorMsg;

    private Integer tokenUsed;

    private LocalDateTime startTime;

    private LocalDateTime finishTime;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}