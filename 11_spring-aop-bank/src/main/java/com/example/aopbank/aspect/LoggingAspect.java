package com.example.aopbank.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Slf4j
public class LoggingAspect {

	@Before("execution(* com.example.aopbank.service.*.*(..))")
	public void beforeMethod(JoinPoint joinPoint) {
		
		log.info("Method started: {}", 
				joinPoint.getSignature().getName());
	}
	
	@After("execution(* com.example.aopbank.service.*.*(..))")
	public void afterMethod(JoinPoint joinPoint) {

		log.info("Method finished: {}", 
				joinPoint.getSignature().getName());
	}
	
	@AfterThrowing(
			pointcut="execution(* com.example.aopbank.service.*.*(..))"
			,throwing = "exception")
	public void afterThrowing(
							JoinPoint joinPoint
							, Throwable exception) {
		
		log.error("Method failed: {}",
				joinPoint.getSignature().getName());
		
		log.error("Reason: {}", exception.getMessage());
	}
	
	
	@Around("execution(* com.example.aopbank.service.*.*(..))")
	public Object monitorMethodTime(ProceedingJoinPoint joinPoint) throws Throwable {

		long start = System.nanoTime();
		
			try {
				return joinPoint.proceed();
				
			} finally {
				
				long end = System.nanoTime();
				
				double duration = (end-start)/1_000_000;
				
				log.info("Execution time of {}: {} ms",
						joinPoint.getSignature().getName(),
						duration);
			}
		
	}
}
