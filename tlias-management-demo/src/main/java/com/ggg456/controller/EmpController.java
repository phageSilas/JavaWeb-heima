package com.ggg456.controller;

import com.ggg456.pojo.Emp;
import com.ggg456.pojo.EmpQueryParam;
import com.ggg456.pojo.PageResult;
import com.ggg456.pojo.Result;
import com.ggg456.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;


@Slf4j
@RequestMapping("/emps")//类上添加请求路径,每个请求都有emp前缀

@RestController
public class EmpController {


    //EmpService empService= new EmpService();
    @Autowired
    private EmpService empService;

    /*@GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10")Integer pageSize,
                       String name, Integer gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end){
        log.info("page={},pageSize={},LocalDate begin={},LocalDate end={} ", page, pageSize,name,gender,begin,end);
        PageResult<Emp> pageResult =empService.page1(page, pageSize ,name, gender, begin, end);
        return Result.success(pageResult);

    }*/

    @GetMapping("/list")
    public Result page(EmpQueryParam empQueryParam){
        log.info("使用实体类的分页查询: {}", empQueryParam);
        PageResult<Emp> pageResult =empService.page1(empQueryParam);
        return Result.success(pageResult);

    }


    //批量删除
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
    //public Result delete1(Integer[] ids){
        //log.info("批量删除: {}", Arrays.toString(ids));
        log.info("批量删除: {}", ids);
        empService.delete1(ids);
        return Result.success();
    }





}
