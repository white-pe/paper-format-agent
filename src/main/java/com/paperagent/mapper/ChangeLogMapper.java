package com.paperagent.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.paperagent.entity.FormatChangeLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ChangeLogMapper extends BaseMapper<FormatChangeLog> {
}