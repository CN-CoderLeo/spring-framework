package org.springframework.test.aop.xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class XmlConfigAopTest {


	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("xml-aop.xml");
		MyService myService = (MyService) context.getBean("myService");
		myService.performTask();

	}


}
