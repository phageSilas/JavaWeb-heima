package com.ggg456.service;

import com.ggg456.pojo.Dept;

import java.util.List;

public interface DeptService {

    List<Dept> findAll1();
    //接口仅提供方法名，具体实现在接口实现类中
    //由此接着转向该接口的实现类

     void deleteById1(Integer id);

    void add1(Dept dept);

    Dept getById1(Integer deptId);

    void update1(Dept dept);

}
