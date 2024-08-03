package org.springframework.test.context.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class AnnotationConfigGetBeanTest {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		BeanA beanA = (BeanA) context.getBean("beanA");
		System.out.println(beanA.getBeanB());
	}

}
