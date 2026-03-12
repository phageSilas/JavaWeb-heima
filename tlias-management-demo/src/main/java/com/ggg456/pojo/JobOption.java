package com.ggg456.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

//统计分析图
public class JobOption {

    private List jobList;
    private List dataList;

}
