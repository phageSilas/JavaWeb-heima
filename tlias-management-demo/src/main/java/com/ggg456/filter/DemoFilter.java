package com.ggg456.filter;

import com.itheima.aop.MyAspect3;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
//@WebFilter("/emps/*")
@Component
public class DemoFilter implements Filter {

    @Autowired
    private MyAspect3 myAspect3;
/*
初始化,一般不用
*/
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("DemoFilter初始化...");
    }


    /*
    * 拦截到请求之后执行doFilter
    * */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        log.info("拦截该请求");
        chain.doFilter(request, response);
       log.info("DemoFilter...完成");
        return;

    }


    /*
    * 服务器关闭时运行本方法*/
    @Override
    public void destroy() {
        log.info("DemoFilter销毁...");
    }

}
