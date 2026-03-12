package com.ggg456.controller;

import com.ggg456.pojo.Result;
import com.ggg456.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOError;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

    /*
     * 本地磁盘存储
     * */
/*    @PostMapping("/upload")
    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
        log.info("就收参数: { } { }",name,age,file);

        // 获取原始文件名
        String orginalFilename = file.getOriginalFilename();

        //新的文件名
        String extension = orginalFilename.substring(orginalFilename.lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString() + extension;

        //将文件保存到本地
        file.transferTo(new File("D:\\images\\" + newFileName));
        return Result.success();

    }*/

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("就收参数: { }", file.getOriginalFilename());

        // 将文件交给阿里云OSS
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("阿里云url: { }", url);

        return Result.success(url);
    }

}