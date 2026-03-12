package com.ggg456.filter;

import com.ggg456.utils.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
//@WebFilter("/*")
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //1.获取请求路径判断是否需要放行,比如是登录和注册请求,就需要放行
        if (request.getServletPath().contains("login"))
        //getServletPath()返回ervlet 映射路径,比如/emps
        //getRequestURI()返回完整请求的URI,比如http://localhost:8080/app/emps
        //所以若只查看具体请求,则使用两个都可以
        {
            log.info("登录请求,放行");
            filterChain.doFilter(request, response);
            return;
        }


        //2.如果不是登录注册请求,则每一次网络请求都要获取令牌,验证令牌
        String token = request.getHeader("token");//getHeader方法获取请求头中的令牌

        //2.1 判断令牌是否为空
        if (token == null || token.isEmpty())//令牌为字节长度为0
        {
            log.info("令牌为空,响应401状态码");
            response.setStatus(401);//setStatus方法是response中设置响应状态码的方法
            return;
        }


        //2.2验证令牌,若令牌有效,则放行,否则返回错误信息
        //2.2.1令牌错误
        try {
            JwtUtils.parseJwt(token);
        }
        catch (Exception e) //若出现异常,则证明令牌无效
        {
            log.info("令牌无效,响应401状态码");
            response.setStatus(401);
            return;
        }

        //2.2.2 令牌有效
        log.info("令牌有效,放行");
        filterChain.doFilter(request, response);




    }
}
