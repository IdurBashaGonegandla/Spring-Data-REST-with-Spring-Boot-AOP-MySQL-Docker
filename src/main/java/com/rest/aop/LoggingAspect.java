package com.rest.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

//import java.util.logging.Logger;

@Component
@Aspect
public class LoggingAspect {

    public static final Logger LOGGER= LoggerFactory.getLogger(LoggingAspect.class);

//	@Before("execution (* com.telusko.springbootrest.service.JobService.getJob(..)) || execution(* com.telusko.springbootrest.service.JobService.updateJob(..))")
//  @Before("execution (returntype class-name.method-name(Parameters))")

    @Before("execution (* com.rest.repo.studentRepo.*(..) )")
    public void logMethodCall(JoinPoint jp) {
//      To get method name
        LOGGER.info("Method Called "+jp.getSignature().getName());
//      To get method Arguments
        LOGGER.info("Method Params "+ Arrays.toString(jp.getArgs()));
//      To get Class name
        LOGGER.info("Method Target "+ jp.getTarget().getClass().getSimpleName());
    }

    @After("execution (* com.rest.repo.studentRepo.*(..) )")
    public void logMethodExcecute(JoinPoint jp) {
        LOGGER.info("Method Executed "+jp.getSignature().getName());
    }

    @AfterThrowing("execution (* com.rest.repo.studentRepo.*(..) )")
    public void logMethodCrash(JoinPoint jp) {
        LOGGER.info("Method has some issues "+jp.getSignature().getName());
    }

    @AfterReturning("execution (* com.rest.repo.studentRepo.*(..) )")
    public void logMethodExecutedSuccess(JoinPoint jp) {
        LOGGER.info("Method executed successfully "+jp.getSignature().getName());
    }
}
