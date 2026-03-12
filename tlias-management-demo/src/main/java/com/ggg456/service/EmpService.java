package com.ggg456.service;

import com.ggg456.pojo.Emp;
import com.ggg456.pojo.EmpQueryParam;
import com.ggg456.pojo.LoginInfo;
import com.ggg456.pojo.PageResult;

import java.util.List;

public interface EmpService {
/*PageResult<Emp> page1(Integer page, Integer pageSize,String name, Integer gender,
                     LocalDate begin,
                      LocalDate end);*/
    PageResult<Emp> page1(EmpQueryParam empQueryParam);



    void delete1(List<Integer> ids);//批量删除

    LoginInfo login(Emp emp);
}
