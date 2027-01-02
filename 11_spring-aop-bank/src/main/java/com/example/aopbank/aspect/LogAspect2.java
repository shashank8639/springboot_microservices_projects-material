package com.example.aopbank.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class LogAspect2 {

	//PointCut expression for all advices just to share common signature
	@Pointcut("execution(* com.example.aopbank.service..*.*(..))")
	public void serviceMethods() { }
	
	
//	@Before("serviceMethods()")
//	public void beforeMethod(JoinPoint joinPoint) {
//		
//		log.info("log2 Method started: {}", 
//				joinPoint.getSignature().getName());
//	}
//	
//	//executes in success as well as failure
//	@After("serviceMethods()")
//	public void afterMethod(JoinPoint joinPoint) {
//
//		log.info("log2 Method finished: {}", 
//				joinPoint.getSignature().getName());
//	}
	
	//executes upon success
	@AfterReturning(pointcut = "serviceMethods()",
					returning = "result")
	private void afterReturning(
						JoinPoint joinPoint,
						Object result) {

		log.info("log2 Method executed successfully: {}", 
				joinPoint.getSignature().getName());
		
		log.debug("Returned value: {}", result);
	}
	
	
	//execute only in case of failure
	@AfterThrowing(
			pointcut="serviceMethods()"
			,throwing = "exception")
	public void afterThrowing(
							JoinPoint joinPoint
							, Throwable exception) {
		
		log.error("Method failed: {}",
				joinPoint.getSignature().getName());
		
		log.error("Reason: {}", exception.getMessage());
	}
	
	
	@Around("serviceMethods()")
	public Object monitorMethodTime(ProceedingJoinPoint joinPoint) throws Throwable {

		long start = System.nanoTime();
		
			try {
				return joinPoint.proceed();
				
			} finally {
				
				long end = System.nanoTime();
				
				double duration = (end-start)/1_000_000;
				
				log.info("log2 Execution time of {}: {} ms",
						joinPoint.getSignature().getName(),
						duration);
			}
		
	}
}

