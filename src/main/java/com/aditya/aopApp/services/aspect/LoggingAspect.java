package com.aditya.aopApp.services.aspect;


/*
 * @author adityagupta
 * @date 28/07/25
 */

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Slf4j
//@Aspect // this is one aspect let say logging
public class LoggingAspect {

//    @Before("execution(* orderPackage(..))")
//    @Before("execution(* com.aditya.aopApp.services.impl.ShipmentServiceImpl.orderPackage(..))")
//    @Before("execution(* com.aditya.aopApp.services.impl.ShipmentServiceImpl.*(..))")
    @Before("execution(* com.aditya.aopApp.services.impl.*.*(..))")// expression is the point cut and we get the JoinPoint in argument of the below method
    public void beforeOrderPackage(JoinPoint joinPoint){
        log.info("Before method call: {}", joinPoint.getKind());
        log.info("Before method call: {}", joinPoint.getSignature());
    }

    @After("within(com.aditya.aopApp.services.impl.*)")
    public void beforeServiceImplCalls(){
        log.info("Service Impl calls");
    }

//    @Before("@annotation(com.aditya.aopApp.services.aspect.MyLogging) && within(com.aditya.aopApp.services.impl.*)")
//    public void beforeMyLoggingAnnotation(){
//        log.info("Before MyLogging Annotation calls");
//    }

    @Before("myLogginAndAopMethodsPointCut")
    public void beforeMyLoggingAnnotation(){
        log.info("Before MyLogging Annotation calls");
    }

    @After("myLogginAndAopMethodsPointCut")
    public void afterMyLoggingAnnotation(){
        log.info("After MyLogging Annotation calls");
    }

    @Pointcut("@annotation(com.aditya.aopApp.services.aspect.MyLogging) && within(com.aditya.aopApp.services.impl.*)")
    public void myLogginAndAopMethodsPointCut(){
        log.info("Common pointcut for different advices");
    }


}
