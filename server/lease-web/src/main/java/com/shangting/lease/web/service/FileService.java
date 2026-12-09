package com.shangting.lease.web.service;

import com.shangting.lease.common.config.MinioConfig;
import com.shangting.lease.common.exception.LeaseException;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.Set;
import java.util.UUID;

@Slf4j
@Service
public class FileService {

    private static final Set<String> ALLOWED = Set.of("jpg", "jpeg", "png", "webp", "gif");
    private static final long MAX_SIZE = 5 * 1024 * 1024;

    private final MinioClient minioClient;
    private final MinioConfig minioConfig;

    public FileService(MinioClient minioClient, MinioConfig minioConfig) {
        this.minioClient = minioClient;
        this.minioConfig = minioConfig;
    }

    public String upload(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new LeaseException("上传文件不能为空");
        }
        if (file.getSize() > MAX_SIZE) {
            throw new LeaseException("图片大小不能超过 5MB");
        }
        String original = file.getOriginalFilename();
        String ext = "jpg";
        if (original != null && original.contains(".")) {
            ext = original.substring(original.lastIndexOf('.') + 1).toLowerCase();
        }
        if (!ALLOWED.contains(ext)) {
            throw new LeaseException("仅支持 jpg/jpeg/png/webp/gif 格式的图片");
        }
        String objectName = "lease/" + UUID.randomUUID().toString().replace("-", "") + "." + ext;
        try (InputStream in = file.getInputStream()) {
            minioClient.putObject(PutObjectArgs.builder()
                    .bucket(minioConfig.getBucketName())
                    .object(objectName)
                    .stream(in, file.getSize(), -1)
                    .contentType(file.getContentType())
                    .build());
        } catch (Exception e) {
            log.error("文件上传失败", e);
            throw new LeaseException("文件上传失败，请检查 MinIO 配置");
        }
        String endpoint = minioConfig.getEndpoint();
        if (endpoint.endsWith("/")) {
            endpoint = endpoint.substring(0, endpoint.length() - 1);
        }
        return endpoint + "/" + minioConfig.getBucketName() + "/" + objectName;
    }
}
