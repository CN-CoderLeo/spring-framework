package org.springframework.test.context.annotation;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BeanA implements BeanNameAware {

	@Autowired
	private BeanB beanB;

	private String beanName;


	public BeanB getBeanB() {
		return beanB;
	}

	public void setBeanB(BeanB beanB) {
		this.beanB = beanB;
	}

	@Override
	public void setBeanName(String name) {
		this.beanName = name;
	}
}
