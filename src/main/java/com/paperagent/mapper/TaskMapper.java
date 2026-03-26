package com.paperagent.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.paperagent.entity.FormatTask;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TaskMapper extends BaseMapper<FormatTask> {
}