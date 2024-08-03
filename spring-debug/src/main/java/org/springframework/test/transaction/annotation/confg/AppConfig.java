package org.springframework.test.transaction.annotation.confg;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

import static org.springframework.context.annotation.AdviceMode.ASPECTJ;
import static org.springframework.context.annotation.AdviceMode.PROXY;

@EnableTransactionManagement(mode = PROXY)
@Configuration
@ComponentScan(basePackages = "org.springframework.test.transaction.annotation")
public class AppConfig {

	// 配置数据源
	@Bean("dataSource")
	public DataSource dataSource() {
		DriverManagerDataSource ds = new DriverManagerDataSource();
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ds.setUrl("jdbc:mysql://localhost:3306/exercise?useSSL=false&serverTimezone=Asia/Shanghai");
		ds.setUsername("root");
		ds.setPassword("123456");
		return ds;
	}

	@Bean
	@Primary
	public PlatformTransactionManager transactionManager(@Qualifier("dataSource") DataSource dataSource) {
		return new DataSourceTransactionManager(dataSource);
	}

	// 配置 JdbcTemplate
	@Bean
	public JdbcTemplate jdbcTemplate(DataSource dataSource) {
		return new JdbcTemplate(dataSource);
	}
}
