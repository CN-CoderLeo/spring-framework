package org.springframework.test.aop2cycle;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan(basePackages = "org.springframework.test.aop2cycle")
@EnableAspectJAutoProxy
public class AppConfig {

}

