package org.springframework.test.context.xml;

public class BeanB {

	private BeanA beanA;


	public BeanA getBeanA() {
		return beanA;
	}

	public void setBeanA(BeanA beanA) {
		this.beanA = beanA;
	}
}
