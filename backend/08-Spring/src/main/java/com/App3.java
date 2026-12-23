package com;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.sql.DataSource;

public class App3 {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml.bak");
        DataSource dataSource =(DataSource) ctx.getBean("datasource");
        System.out.println(dataSource);
    }
}
