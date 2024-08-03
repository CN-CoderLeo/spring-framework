//package org.springframework.test.aop.annotation;
//
//import org.aspectj.lang.ProceedingJoinPoint;
//import org.aspectj.lang.annotation.*;
//import org.springframework.core.annotation.Order;
//import org.springframework.stereotype.Component;
//
//@Aspect
//@Order(1)
//@Component
//public class LoggingAspect {
//
//	@Before("execution(* org.springframework.test.aop.annotation.MyService.performTask(..))")
//	public void logBefore() {
//		System.out.println("LoggingAspectOrder1, Before enhance, Logging before method execution");
//	}
//
//	@After("execution(* org.springframework.test.aop.annotation.MyService.performTask(..))")
//	public void logAfter() {
//		System.out.println("LoggingAspectOrder1, After enhance, Logging after method execution");
//	}
//
//
//	@Around("execution(* org.springframework.test.aop.annotation.MyService.performTask(..))")
//	public Object aroundAdvice(ProceedingJoinPoint pjp) throws Throwable {
//		System.out.println("LoggingAspectOrder1, Around enhance before, Logging before method execution");
//		Object result = pjp.proceed(); // 调用目标方法
//		System.out.println("LoggingAspectOrder1, Around enhance after, Logging before method execution");
//		return result;
//	}
//
//
//	@AfterReturning("execution(* org.springframework.test.aop.annotation.MyService.performTask(..))")
//	public void logAfterReturn() {
//		System.out.println("LoggingAspectOrder1, AfterReturn enhance, Logging after method execution and return value");
//	}
//
//}
