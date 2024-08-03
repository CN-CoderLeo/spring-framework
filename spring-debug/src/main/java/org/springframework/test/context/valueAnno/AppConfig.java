package org.springframework.test.context.valueAnno;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@PropertySource("classpath:valueAnno/application.properties")
@ComponentScan("org.springframework.test.context.valueAnno")
@Configuration
public class AppConfig {

	@Value("${name}")
	private  String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
