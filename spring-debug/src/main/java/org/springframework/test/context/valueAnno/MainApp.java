package org.springframework.test.context.valueAnno;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		ServiceBean bean = context.getBean(ServiceBean.class);
		bean.getConfig();
	}
}
