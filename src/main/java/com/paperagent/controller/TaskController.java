package com.paperagent.controller;

import com.paperagent.common.context.UserContext;
import com.paperagent.common.result.Result;
import com.paperagent.service.FileStorageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Tag(name = "任务管理")
@RestController
@RequestMapping("/api/task")
@RequiredArgsConstructor
public class TaskController {

    private final FileStorageService fileStorageService;

    @Operation(summary = "上传论文文件")
    @PostMapping("/upload")
    public Result<String> uploadFile(@RequestParam("file") MultipartFile file) {
        // 1. 校验文件
        String fileName = file.getOriginalFilename();
        if (fileName == null || !fileName.endsWith(".docx")) {
            return Result.error("仅支持.docx格式的Word文档");
        }

        // 2. 校验大小（50MB以内）
        if (file.getSize() > 50 * 1024 * 1024) {
            return Result.error("文件大小不能超过50MB");
        }

        // 3. 上传
        try {
            String fileUrl = fileStorageService.upload(file.getInputStream(), fileName);
            log.info("用户[{}]上传文件: {} -> {}", UserContext.getUserId(), fileName, fileUrl);
            return Result.success(fileUrl);
        } catch (Exception e) {
            return Result.error("文件上传失败: " + e.getMessage());
        }
    }
}