package org.springframework.test.aop.annotation;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan(basePackages = "org.springframework.test.aop.annotation")
@EnableAspectJAutoProxy
public class AppConfig {





}

