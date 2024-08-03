package org.springframework.test.event;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.test.context.annotation.BeanC;

@Configuration
@ComponentScan(basePackages = "org.springframework.test.event")
@EnableAspectJAutoProxy
public class AppConfig {


}

