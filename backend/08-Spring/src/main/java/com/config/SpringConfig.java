package com.config;

import org.springframework.context.annotation.*;

@Configuration
@ComponentScan("com")
@PropertySource("classpath:db.properties")
@Import({JDBCConfig.class,MybatisConfig.class})
public class SpringConfig {
}
