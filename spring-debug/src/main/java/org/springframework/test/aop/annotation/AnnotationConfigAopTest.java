package org.springframework.test.aop.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

public class AnnotationConfigAopTest {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//		MyService myService = (MyService) context.getBean("myService");
//		myService.performTask();

		MyService myService = context.getBean("myService", MyService.class);
		myService.getGoodName("apple");
	}

}
