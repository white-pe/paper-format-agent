package com.paperagent.service;

import java.io.InputStream;

/**
 * 文件存储服务接口
 *
 * 为什么要用接口？
 * 现在用本地存储实现，将来想换成MinIO/阿里云OSS，
 * 只需要写一个新的实现类，不影响其他代码。
 * 这就是"面向接口编程"的好处，面试也爱问这个。
 */
public interface FileStorageService {

    /**
     * 上传文件
     * @param inputStream 文件输入流
     * @param originalFileName 原始文件名
     * @return 文件存储路径
     */
    String upload(InputStream inputStream, String originalFileName);

    /**
     * 下载文件
     * @param fileUrl 文件路径
     * @return 文件输入流
     */
    InputStream download(String fileUrl);
}