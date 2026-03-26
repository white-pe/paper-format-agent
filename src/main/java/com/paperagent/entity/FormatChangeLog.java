package com.paperagent.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("format_change_log")
public class FormatChangeLog {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long taskId;

    private Integer paragraphIndex;

    private String changeType;

    private String originalValue;

    private String targetValue;

    private String contentPreview;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}