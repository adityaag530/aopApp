package com.aditya.aopApp.services.aspect;


/*
 * @author adityagupta
 * @date 28/07/25
 */

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@Aspect // this is one aspect let say logging
public class LoggingAspect {

    @Before("execution(* com.aditya.aopApp.services.impl.ShipmentServiceImpl.*(..))")
    public void beforeShipmentServiceMethods(JoinPoint joinPoint){
        log.info("Before method call: {}", joinPoint.getSignature());
    }
}
