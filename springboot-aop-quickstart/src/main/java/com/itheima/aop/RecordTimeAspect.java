package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class RecordTimeAspect {

    @Around("execution(* com.itheima.controller.*.*(..))")//匹配所有controller包下的所有方法
    public Object recordTime(ProceedingJoinPoint pjp) throws Throwable {
        //1.获取方法执行前的时间
        long begin = System.currentTimeMillis();//获取当前时间

        //2.执行原始方法
        Object result = pjp.proceed();//Object是因为原始方法可能有返回值,但返回值不确定类型,所以返回Object


        //3.获取方法执行后的时间
        long end = System.currentTimeMillis();//获取当前时间
        log.info("方法执行耗时: {}ms", end - begin);

        return result;

    }
}