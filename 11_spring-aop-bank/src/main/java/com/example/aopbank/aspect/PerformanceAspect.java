package com.example.aopbank.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

	@Around("execution(* com.example.aopbank.service.*.*(..))")
	public Object monitorPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
		
		long start =System.nanoTime();
		
		try {
			return joinPoint.proceed();
		} finally {
			
			long end = System.nanoTime();
			
			double duration = (end-start)/1_000_000;
			
			if(duration > 2000) {
				log.warn("Slow method: {} took {} ms",
						joinPoint.getSignature().getName(),
						duration);
			}
		}
	}
}
