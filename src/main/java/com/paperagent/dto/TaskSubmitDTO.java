package com.paperagent.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 提交格式化任务的请求参数
 */
@Data
public class TaskSubmitDTO {

    @NotBlank(message = "文件路径不能为空")
    private String fileUrl;

    @NotBlank(message = "文件名不能为空")
    private String fileName;

    @NotNull(message = "请选择格式模板")
    private Long templateId;
}