package com.ggg456.service.impl;


import com.ggg456.mapper.EmpMapper;
import com.ggg456.pojo.*;
import com.ggg456.mapper.EmpExprMapper;
import com.ggg456.utils.JwtUtils;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
 public class EmpServiceImpl implements com.ggg456.service.EmpService{

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;





    @Override
    public PageResult<Emp> page1(EmpQueryParam empQueryParam) {
        /*//原始分页查询
        //1.调用Mapper 接口查询总记录数
        long total = empMapper.count();

        //2.调用Mapper 接口查询结果列表
        Integer start = (page - 1) * pageSize;
        List<Emp> rows = empMapper.list(start, pageSize);


        //3.封装PageResult 对象并返回

        return new PageResult<Emp>(total,rows);
         */

        //使用PageHelper插件分页查询
        //1.设置pagehelper的参数
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());

        //2.调用Mapper 接口查询结果列表
        List<Emp> empList=empMapper.list(empQueryParam);

        //3.解析查询结果,封装PageResult 对象并返回

        Page<Emp> p = (Page<Emp>) empList;//Page是List的子接口,所以可以强转
        return new PageResult<Emp>(p.getTotal(),p.getResult());


    }






    @Transactional(rollbackFor = {Exception.class})//事务回滚
    @Override
    public void delete1(List<Integer> ids) {
        empMapper.delete2(ids);//删除基本信息
        empExprMapper.delete3(ids);//删除工作经历

    }

    @Override
    public LoginInfo login(Emp emp) {
        //1.根据用户名和密码查询员工
        Emp e =  empMapper.selectByUsernameAndPassword(emp);

        //2.判断员工是否存在
        if(e!=null){
            log.info("登录成功");

            Map<String, Object> claims = new HashMap<>();
            claims.put("id",e.getId());
            claims.put("username",e.getUsername());

            String token = JwtUtils.generateToken(claims);

            return new LoginInfo(e.getId(),e.getUsername(),e.getName(),token);
        }

        log.info("登录失败");
        return null;

    }




}

