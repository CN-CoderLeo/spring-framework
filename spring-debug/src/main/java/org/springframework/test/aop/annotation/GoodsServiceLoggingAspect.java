package org.springframework.test.aop.annotation;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Order(1)
@Component
public class GoodsServiceLoggingAspect {

	@Before("execution(* org.springframework.test.aop.annotation.GoodServiceI.getName(..))")
	public void logBefore() {
		System.out.println("GoodsServiceLoggingAspect, Before enhance, Logging before method execution");
	}

	@After("execution(* org.springframework.test.aop.annotation.GoodServiceI.getName(..))")
	public void logAfter() {
		System.out.println("GoodsServiceLoggingAspect, After enhance, Logging after method execution");
	}


	@Around("execution(* org.springframework.test.aop.annotation.GoodServiceI.getName(..))")
	public Object aroundAdvice(ProceedingJoinPoint pjp) throws Throwable {
		System.out.println("GoodsServiceLoggingAspect, Around enhance before, Logging before method execution");
		Object result = pjp.proceed(); // 调用目标方法
		System.out.println("GoodsServiceLoggingAspect, Around enhance after, Logging before method execution");
		return result;
	}
//
//
//	@AfterReturning("execution(* org.springframework.test.aop.annotation.GoodServiceI.getName(..))")
//	public void logAfterReturn() {
//		System.out.println("GoodsServiceLoggingAspect, AfterReturn enhance, Logging after method execution and return value");
//	}

}
