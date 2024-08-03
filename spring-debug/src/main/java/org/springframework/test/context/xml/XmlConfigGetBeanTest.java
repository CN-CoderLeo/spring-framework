package org.springframework.test.context.xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class XmlConfigGetBeanTest {


	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("xml-context.xml");
		BeanA beanA = context.getBean("beanA", BeanA.class);
		System.out.println(beanA.getBeanB());

	}



}
