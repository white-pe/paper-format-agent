package com.paperagent.controller;

import com.paperagent.common.result.Result;
import com.paperagent.entity.FormatTemplate;
import com.paperagent.mapper.TemplateMapper;
import dev.langchain4j.model.chat.ChatLanguageModel;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Tag(name = "健康检查")
@RestController
@RequiredArgsConstructor
public class HealthController {

    private final TemplateMapper templateMapper;

    private final ChatLanguageModel chatLanguageModel;

    @Operation(summary = "健康检查")
    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        Map<String, Object> info = new HashMap<>();
        info.put("status", "UP");
        info.put("application", "Paper Format Agent");
        info.put("java", System.getProperty("java.version"));
        return Result.success(info);
    }

    @Operation(summary = "测试数据库连接")
    @GetMapping("/health/db")
    public Result<List<FormatTemplate>> testDb() {
        // 查询格式模板，验证数据库连接正常
        List<FormatTemplate> templates = templateMapper.selectList(null);
        return Result.success(templates);
    }

    @Operation(summary = "测试AI大模型连接")
    @GetMapping("/health/ai")
    public Result<String> testAi() {
        // 发一个简单的问题给AI，验证连接是否正常
        String response = chatLanguageModel.generate("你好，请用一句话介绍你自己");
        return Result.success(response);
    }
}