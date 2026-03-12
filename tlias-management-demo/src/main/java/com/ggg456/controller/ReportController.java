package com.ggg456.controller;

import com.ggg456.pojo.JobOption;
import com.ggg456.pojo.Result;
import com.ggg456.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {

    @Autowired
    private ReportService reportService;



    @GetMapping("/empJobData")
    public Result getEmpJobData(){
        log.info("获取员工职位统计数据");
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }


}
