package org.springframework.test.event;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class EventTest {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		MyEventPublisher bean = context.getBean(MyEventPublisher.class);
		bean.publishEvent("hello");
	}

}
