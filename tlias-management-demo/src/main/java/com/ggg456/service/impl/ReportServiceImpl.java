package com.ggg456.service.impl;

import com.ggg456.mapper.EmpMapper;
import com.ggg456.pojo.JobOption;
import com.ggg456.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;


    @Override
    public JobOption getEmpJobData(){

        List<Map<String, Object>> List = empMapper.countEmpJobData();//Object实际就是Integer,使用Object是方便框架
      List<Object> jobList = List.stream().map(dataMap -> dataMap.get("pos")).toList();
      List<Object> dataList = List.stream().map(dataMap -> dataMap.get("num")).toList();

        return new JobOption(jobList,dataList);
    }
}
