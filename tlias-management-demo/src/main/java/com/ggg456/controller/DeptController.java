package com.ggg456.controller;

import com.ggg456.mapper.DeptMapper;
import com.ggg456.pojo.Dept;
import com.ggg456.pojo.Result;
import com.ggg456.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.ibatis.annotations.Insert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



import java.util.List;

@RestController//将当前类交给spring管理 并返回json数据
public class DeptController {

    @Autowired
    private DeptService deptService;

    @RequestMapping(value = "/depts",method = RequestMethod.GET)
    public Result list(){
    System.out.println("查询所有部门");
        List<Dept> deptList= deptService.findAll1();
        //调用DeptService实现类方法,并将查询结果.即Dept用户类中一系列数据按照集合存入List

        return Result.success(deptList);
        //由于前端需要返回统一的响应结果,因为本查询方法请求一定成功,所以使用success,
        //所以将查询结果deptList传入success方法中,最终,result.data=deptList将查询结果存入data,然后return result再将这一系列结果返回给Result
        //接着本方法中return Result.success将这一系列结果返回给list(),最后@RequestMapping将该返回值输出给前端
    }
    //到此为止,Controller层已经完成,接下来就是Service层,即service接口


//delete需要前端获取具体的参数,因此下面介绍三种获取链接中简单参数的方法
    //方法一:原始的HttpServletRequest
//    @DeleteMapping("/depts")
//    public Result delete(HttpServletRequest request){
//        String idStr=request.getParameter("id");
//        int id=Integer.parseInt(idStr);//将String类型转换为int类型
//        System.out.println("删除部门,id="+id);
//        return Result.success();
//        }




    //方法二:通过spring提供的@RequetParm,将前端传来的参数直接赋值给后端方法中的参数
    @DeleteMapping("/depts")
    public Result delete(@RequestParam("id") Integer id){
        //@RequestParam会接收前端传来的参数,并将获得的值绑定给后面的x形参Integer id
        //@RequestParam默认参数一定存在,若参数不存在或者没有参数,则会报错
        //除非改为@RequestParam(value = "id",required = false)
        System.out.println("删除部门,id="+id);
        deptService.deleteById1(id);
        return Result.success();
    }
    //方法三:若获得的请求参数和形参一致,则可以省略@RequestParam
    //若不一致,则必须使用@RequestParam,否则会报错
//    @DeleteMapping("/depts")
//    public Result delete(Integer id){
//        System.out.println("删除部门,id="+id);
//        return Result.success();
//    }





    @PostMapping("/depts")//@PostMapping表示前端发送的是post请求
    public Result add(@RequestBody Dept dept){
        //@RequestBody会将前端传来的json数据转换为java对象
        System.out.println("添加部门,dept=" + dept);
        deptService.add1(dept);
        return Result.success();
    }


//修改部门
    //查询回显
    @GetMapping("/depts/{id}")
    public Result getInfo(@PathVariable("id") Integer deptId){
        //依旧若形参名与@GetMapping中的相同，可以省略（“id”）
        System.out.println("根据id查询部门信息:"+deptId);
        Dept deptServiceById = deptService.getById1(deptId);
        //查询需要返回数据,增删改不需要返回
        //这里只查询一条数据，所以不用集合(其实用集合也不会报错)
        return Result.success(deptServiceById);

    }
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept){
        //1.根据id修改名字
        //2.修改操作时间
        deptService.update1(dept);
        return Result.success();

    }
  }