package org.springframework.test.beanlife;

import org.springframework.beans.PropertyValues;
import org.springframework.beans.factory.config.InstantiationAwareBeanPostProcessor;
import org.springframework.stereotype.Component;

import java.beans.PropertyDescriptor;

@Component
public class MyInstantiationAwareProcessor implements InstantiationAwareBeanPostProcessor {
	@Override
	public Object postProcessBeforeInstantiation(Class<?> beanClass, String beanName) {
		if (beanClass == MyBean.class) {
			System.out.println("InstantiationAwareBeanPostProcessor：实例化前处理 -> " + beanName);
		}
		return null; // 返回 null 表示继续默认流程
	}

	@Override
	public boolean postProcessAfterInstantiation(Object bean, String beanName) {
		if (bean instanceof MyBean) {
			System.out.println("InstantiationAwareBeanPostProcessor：实例化后处理 -> " + beanName);
		}
		return true;
	}

	@Override
	public PropertyValues postProcessProperties(PropertyValues pvs, Object bean, String beanName) {
		return pvs;
	}
}

