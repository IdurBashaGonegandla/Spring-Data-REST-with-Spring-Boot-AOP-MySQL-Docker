package com.rest.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class ValidationAspect {
    public static final Logger LOGGER = LoggerFactory.getLogger(ValidationAspect.class);

    @Around("execution(* com.rest.repo.studentRepo.*(..)) && args(rollno)")
    public Object validateAndUpdate(ProceedingJoinPoint jp, Integer rollno) throws Throwable {
        if (rollno < 0) {
            LOGGER.info("rollno is Negative , it is updating..");
            rollno = -rollno;
            LOGGER.info("new value : " + rollno);
        }

        Object object = jp.proceed(new Object[]{rollno});
        return object;

    }
}
