package org.springframework.test.aop.xml;

public class LoggingAspect {

	public void logBefore() {
		System.out.println("Logging before method execution");
	}

	public void logAfter() {
		System.out.println("Logging after method execution");
	}
}
