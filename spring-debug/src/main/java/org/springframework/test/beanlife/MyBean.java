package org.springframework.test.beanlife;


import org.springframework.beans.factory.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class MyBean implements InitializingBean, DisposableBean, BeanNameAware, ApplicationContextAware {

	private String name;

	public MyBean() {
		System.out.println("构造方法：MyBean 实例化");
	}

	public void setName(String name) {
		this.name = name;
		System.out.println("属性注入：setName");
	}

	@Override
	public void setBeanName(String name) {
		System.out.println("BeanNameAware：bean name = " + name);
	}

	@Override
	public void setApplicationContext(ApplicationContext applicationContext) {
		System.out.println("ApplicationContextAware：注入 ApplicationContext");
	}

	@PostConstruct
	public void postConstruct() {
		System.out.println("@PostConstruct：执行初始化");
	}

	@Override
	public void afterPropertiesSet() {
		System.out.println("InitializingBean：afterPropertiesSet");
	}

	public void customInit() {
		System.out.println("init-method：自定义初始化方法");
	}

	@PreDestroy
	public void preDestroy() {
		System.out.println("@PreDestroy：执行销毁");
	}

	@Override
	public void destroy() {
		System.out.println("DisposableBean：destroy");
	}

	public void customDestroy() {
		System.out.println("destroy-method：自定义销毁方法");
	}
}

