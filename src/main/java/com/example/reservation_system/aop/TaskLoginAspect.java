package com.example.reservation_system.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class TaskLoginAspect {

    @AfterReturning(
            pointcut = "execution(* com.example.reservation_system.service.TaskService.*(..))",
            returning = "result"
    )
    public void logTask(JoinPoint joinPoint, Object result){
        String methodName = joinPoint.getSignature().getName();
        String methodArguments = Arrays.toString(joinPoint.getArgs());
        System.out.println(methodName + " called : " + methodArguments);
    }
    @AfterThrowing(
            pointcut = "execution (* com.example.reservation_system.service.TaskService.*(..))",
            throwing = "thow"
    )
    public void logTask(JoinPoint joinPoint, Throwable thow){
        String methodName = joinPoint.getSignature().getName();
        String methodArguments = Arrays.toString(joinPoint.getArgs());
        System.out.println(methodName + " called with arguments : " + methodArguments +
                " : " + thow);
    }
}
