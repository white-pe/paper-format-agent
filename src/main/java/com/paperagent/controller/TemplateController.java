package com.paperagent.controller;

import com.paperagent.common.result.Result;
import com.paperagent.entity.FormatTemplate;
import com.paperagent.mapper.TemplateMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "格式模板")
@RestController
@RequestMapping("/api/template")
@RequiredArgsConstructor
public class TemplateController {

    private final TemplateMapper templateMapper;

    @Operation(summary = "获取所有格式模板")
    @GetMapping("/list")
    public Result<List<FormatTemplate>> list() {
        List<FormatTemplate> templates = templateMapper.selectList(null);
        return Result.success(templates);
    }

    @Operation(summary = "获取模板详情")
    @GetMapping("/{id}")
    public Result<FormatTemplate> getById(@PathVariable Long id) {
        FormatTemplate template = templateMapper.selectById(id);
        return Result.success(template);
    }
}