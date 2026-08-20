package com.rest.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceMonitorAspect {
    public static final Logger LOGGER= LoggerFactory.getLogger(PerformanceMonitorAspect.class);
    @Around("execution (* com.rest.repo.studentRepo.*(..) )")
    public Object monitorTime(ProceedingJoinPoint jp) throws Throwable {
        long start = System.currentTimeMillis();

        Object object = jp.proceed();
        long end = System.currentTimeMillis();

        long timeTaken = end - start;
        LOGGER.info("Time taken : "+jp.getSignature().getName() +" "+ timeTaken +" ms");
        return object;

    }

}
