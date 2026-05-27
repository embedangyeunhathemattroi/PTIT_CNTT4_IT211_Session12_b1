package com.example.javawebservice_ss12_b1s.aspect;

import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.slf4j.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.javawebservice_ss12_b1s.controller..*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        log.info("[BEFORE] Method: {}", joinPoint.getSignature().getName());
        log.info("[BEFORE] Args: {}", Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(
            pointcut = "execution(* com.example.javawebservice_ss12_b1s.service..*(..))",
            returning = "result"
    )
    public void logAfterService(JoinPoint joinPoint, Object result) {
        log.info("[AFTER RETURNING] Method: {}", joinPoint.getSignature().getName());
        log.info("[AFTER RETURNING] Result: {}", result);
    }
    @Around("execution(* com.example.javawebservice_ss12_b1s.controller..*(..))")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        log.info("[AROUND] Method: {} executed in {} ms",
                joinPoint.getSignature().getName(),
                (end - start));

        return result;
    }
}