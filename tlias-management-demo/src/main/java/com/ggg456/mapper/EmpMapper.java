package com.ggg456.mapper;

import com.ggg456.pojo.Emp;
import com.ggg456.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
   /* //原始分页查询

    @Select("select count(*) from emp e left join dept d on e.id= d.id")
    public long count();


@Select("select e.*, d.name deptName from emp e left join dept d on e.id= d.id order by update_time desc" +
        " limit #{start},#{pageSize}")
    public List<Emp> list(Integer start, Integer pageSize);
    */

    // -----
    //使用PageHelper插件分页查询
    //@Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id= d.id order by update_time desc")
    //使用PageHelper时,sql语句结尾不能加分号;

    /*public List<Emp> list(String name, Integer gender,
                          LocalDate begin,
                          LocalDate end); */


    List<Emp> list(EmpQueryParam empQueryParam);//分页查询


    void delete2(List<Integer> ids);//批量删除


    List<Map<String, Object>> countEmpJobData();//统计员工职位人数
    //"MapKeyp is required"为myabits X 插件误报
    //Map: pos="职位", num="人数"

    @Select("select id, username,name from emp where username=#{username} and password=#{password}")
    Emp selectByUsernameAndPassword(Emp emp);



}




