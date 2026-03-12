package com.ggg456.controller;

import com.ggg456.pojo.Emp;
import com.ggg456.pojo.LoginInfo;
import com.ggg456.pojo.Result;
import com.ggg456.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping()
public class LoginController {

    @Autowired private EmpService empService;

    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
            log.info("登录成功: {}",emp);

            LoginInfo info = empService.login(emp);
            if (info != null){
                return Result.success(info);

                }else {
                return Result.error("用户名或密码错误");
                }
            }





    }



