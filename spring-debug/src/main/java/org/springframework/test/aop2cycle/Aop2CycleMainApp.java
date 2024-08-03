package org.springframework.test.aop2cycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Aop2CycleMainApp {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		BizAService bizAService = context.getBean("bizAService", BizAService.class);
		bizAService.doSomething();
	}
}
