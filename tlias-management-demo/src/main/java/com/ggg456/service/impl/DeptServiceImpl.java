package com.ggg456.service.impl;

import com.ggg456.mapper.DeptMapper;
import com.ggg456.pojo.Dept;
import com.ggg456.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

//Service中的接口相当于mapper层接口的接口,Service中的各方法相当于Controller层和Mapper层的中介

@Service//将当前类交给spring管理
public class DeptServiceImpl implements DeptService {
    //接口DeptService的实现类即本类,已由@Service代管,相当于在本类中省略了创建新对象等操作
    @Autowired
    private DeptMapper deptMapper;
    //接口DeotMapper由@Mapper代管,因此这里使用@Autowired将DeptMapper接口的实现类对象注入到本类中

    @Override
    public List<Dept> findAll1() {
        return deptMapper.findAll2();
        //public List<Dept> findAll1中的findAll1对应的是DeptController中的findAll1方法
        // return deptMapper.findAll();中的findAll2对应DeptMapper中的findAll2方法
    }

    @Override
    public void deleteById1(Integer id) {
        deptMapper.deleteById2(id);
    }

    @Override
    public void add1(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        //由于数据库中部门还有两个时间字段,所以使用set方法将当前时间赋值给这两个字段

        deptMapper.insert2(dept);

    }

    @Override
    public Dept getById1(Integer deptId) {
        return deptMapper.getById2(deptId);
    }


    @Override
    public void update1(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update2(dept);
    }
}