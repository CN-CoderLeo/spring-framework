package org.springframework.test.context.annotation;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan(basePackages = "org.springframework.test.context.annotation")
@EnableAspectJAutoProxy
public class AppConfig {


	@Bean(name="beanC")
	public BeanC beanC(){
		BeanC beanC = new BeanC();
		beanC.setName("hello");
		return beanC;
	}


}

