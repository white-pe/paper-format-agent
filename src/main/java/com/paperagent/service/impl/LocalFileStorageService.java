package com.paperagent.service.impl;

import com.paperagent.common.exception.BusinessException;
import com.paperagent.service.FileStorageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * 本地文件存储实现
 *
 * 文件按日期分目录存储，如：
 * ./uploads/2025/03/26/abc123.docx
 */
@Slf4j
@Service
public class LocalFileStorageService implements FileStorageService {

    @Value("${file.storage.path}")
    private String storagePath;

    @Override
    public String upload(InputStream inputStream, String originalFileName) {
        try {
            // 1. 按日期创建子目录
            String datePath = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
            String dirPath = storagePath + "/" + datePath;
            Files.createDirectories(Paths.get(dirPath));

            // 2. 生成唯一文件名（防止重名覆盖）
            String ext = "";
            if (originalFileName != null && originalFileName.contains(".")) {
                ext = originalFileName.substring(originalFileName.lastIndexOf("."));
            }
            String newFileName = UUID.randomUUID().toString().replace("-", "") + ext;
            String fullPath = dirPath + "/" + newFileName;

            // 3. 写入磁盘
            try (FileOutputStream fos = new FileOutputStream(fullPath)) {
                inputStream.transferTo(fos);
            }

            log.info("文件上传成功: {} -> {}", originalFileName, fullPath);
            return fullPath;

        } catch (IOException e) {
            log.error("文件上传失败", e);
            throw new BusinessException("文件上传失败: " + e.getMessage());
        }
    }

    @Override
    public InputStream download(String fileUrl) {
        try {
            Path path = Paths.get(fileUrl);
            if (!Files.exists(path)) {
                throw new BusinessException("文件不存在: " + fileUrl);
            }
            return new FileInputStream(fileUrl);
        } catch (FileNotFoundException e) {
            throw new BusinessException("文件不存在: " + fileUrl);
        }
    }
}