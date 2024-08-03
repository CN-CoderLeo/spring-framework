package org.springframework.test.beanlife;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class MyBeanPostProcessor implements BeanPostProcessor {
	@Override
	public Object postProcessBeforeInitialization(Object bean, String beanName) {
		if (bean instanceof MyBean) {
			System.out.println("BeanPostProcessor：初始化前处理 -> " + beanName);
		}
		return bean;
	}

	@Override
	public Object postProcessAfterInitialization(Object bean, String beanName) {
		if (bean instanceof MyBean) {
			System.out.println("BeanPostProcessor：初始化后处理 -> " + beanName);
		}
		return bean;
	}
}

