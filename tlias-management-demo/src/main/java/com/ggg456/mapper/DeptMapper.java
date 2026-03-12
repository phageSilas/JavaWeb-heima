package com.ggg456.mapper;

import com.ggg456.pojo.Dept;
import org.apache.ibatis.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper//将UserMapper接口交给MyBatis管理,运行时MyBatis会自动为该接口生成实现类,并注入到SpringIOC容器中
//在调用该接口的实现类对象时,MyBatis会自动为该接口的实现类创建对象
public interface DeptMapper {
//方法一:
////由于createTime,updateTime是数据库中的字段名,而create_time,update_time是实体类中的字段名,不相同无法直接封装,因此需要使用@Results注解进行映射
    /*@Results({
            @Result(column = "create_time", property = "createTime"),
            @Result(column = "update_time", property = "updateTime"),
    })*/
    //方法二:
    //起别名:sql语句中直接  SELECT id ,name,create_time createTime,update_time updateTime FROM dept order by update_time desc

    //方法三:
    //在application.yml中开启驼峰命名规则:如果字段名和属性名满足驼峰命名(sql中两单词间用下划线_,java中第二个单词首字母大写)
    //则mybatis可以自动映射,无需使用@Results注解
//@Select("select * from dept")
List<Dept> findAll2();

void deleteById2(Integer id);

//@Insert("insert into dept(name,create_time,update_time) values(#{name},#{createTime},#{updateTime})")
void insert2(Dept dept);



@Select("select id, name, create_time, update_time from dept where id=#{deptId}")
Dept getById2(Integer deptId);


@Update("update dept set name=#{name},update_time=#{updateTime} where id=#{id}")
    void update2(Dept dept);
}


