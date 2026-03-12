package com.ggg456.mapper;

import com.ggg456.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


//员工工作经历
@Mapper
public interface EmpExprMapper {



    void  delete3(List<Integer> empIds);
}
