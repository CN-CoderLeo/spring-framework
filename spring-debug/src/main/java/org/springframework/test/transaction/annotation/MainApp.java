package org.springframework.test.transaction.annotation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.test.transaction.annotation.confg.AppConfig;

public class MainApp {

	public static void main(String[] args) {
		// 创建 Spring 容器
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		// 获取 UserDao bean
		UserService userService = context.getBean(UserService.class);
		userService.updateUserName(1, "xxxxx");
		context.close();
	}
}
