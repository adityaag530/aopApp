package com.aditya.aopApp.services.aspect;


/*
 * @author adityagupta
 * @date 28/07/25
 */

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Slf4j
@Component
public class LogginAspectV2 {

    @Before("allServiceMethodsPointCut()")
    public void beforeServiceMethodCalls(JoinPoint joinPoint){
        log.info("Before advice method call, {}", joinPoint.getSignature());
    }

//    @AfterReturning("allServiceMethodsPointCut()")// only run after a successful run e.g track is deliberately throwing exception
//    @AfterReturning(value = "allServiceMethodsPointCut()", returning = "returnedObj")
    public void afterServiceMethodCalls(JoinPoint joinPoint, Object returnedObj){
        log.info("returned value: {}", returnedObj);
        log.info("After returning advice method call, {}", joinPoint.getSignature());
    }

    @AfterThrowing(value = "allServiceMethodsPointCut()")
    public void afterServiceMethodCalls(JoinPoint joinPoint){
        log.info("After returning advice method call, {}", joinPoint.getSignature());
    }

    // around can be used for validation , execution time etc.
    @Around("allServiceMethodsPointCut()")
    public void logExectionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        Long startTime = System.currentTimeMillis();
        proceedingJoinPoint.proceed();
        Long endTime = System.currentTimeMillis();

        Long diff = endTime - startTime;
        log.info("Time taken for {} is {}", proceedingJoinPoint.getSignature(), diff);

    }

    @Pointcut("execution(* com.aditya.aopApp.services.impl.*.*(..))")
    public void allServiceMethodsPointCut(){

    }
}
