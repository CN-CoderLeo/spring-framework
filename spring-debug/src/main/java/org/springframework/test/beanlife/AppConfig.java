package org.springframework.test.beanlife;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "org.springframework.test.beanlife") // 替换为你的包名
public class AppConfig {

	@Bean(initMethod = "customInit", destroyMethod = "customDestroy")
	public MyBean myBean() {
		MyBean bean = new MyBean();
		bean.setName("testName");
		return bean;
	}
}

