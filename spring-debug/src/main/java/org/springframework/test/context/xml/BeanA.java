package org.springframework.test.context.xml;

public class BeanA {

	private BeanB beanB;


	public BeanB getBeanB() {
		return beanB;
	}

	public void setBeanB(BeanB beanB) {
		this.beanB = beanB;
	}
}
