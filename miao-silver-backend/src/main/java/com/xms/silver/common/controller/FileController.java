package com.xms.silver.common.controller;

import com.xms.silver.common.Result;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/file")
@CrossOrigin
public class FileController {


    // 比如：C:/Miao/uploads/
    private static final String UPLOAD_PATH = "C:/Miao/uploads/";

    @PostMapping("/upload")
    public Result<String> upload(@RequestParam MultipartFile file) throws IOException {
        // 1. 获取原文件名
        String originalFilename = file.getOriginalFilename();

        // 2. 生成一个唯一的新文件名 (防止文件名冲突)
        // 例如：a.jpg -> 123e4567-e89b...jpg
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString() + suffix;

        // 3. 创建文件夹 (如果不存在)
        File dir = new File(UPLOAD_PATH);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // 4. 保存文件到本地硬盘
        file.transferTo(new File(UPLOAD_PATH + newFileName));

        // 5. 返回图片的访问链接 (前端用这个链接显示图片)
        // 格式：http://localhost:8080/files/xxx.jpg
        String url = "http://localhost:8080/files/" + newFileName;
        return Result.success(url);
    }
}