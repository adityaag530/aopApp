package com.aditya.aopApp.services.aspect;


/*
 * @author adityagupta
 * @date 28/07/25
 */

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class ValidationAspect {

    @Around("allServiceMethodsPointCut()")
    public Object validateOrderId(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        Object args[] = proceedingJoinPoint.getArgs();
        Long orderId = (Long) args[0];

        if(orderId>0) return proceedingJoinPoint.proceed();
        return "Cannot call with negative order Id";
    }

    @Pointcut("execution(* com.aditya.aopApp.services.impl.*.*(..))")
    public void allServiceMethodsPointCut(){
    }
}
