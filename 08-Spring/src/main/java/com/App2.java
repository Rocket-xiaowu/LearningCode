package com;

import com.service.BookService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App2 {
    public static void main(String[] args) {
//        获取IOC容器
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");

//        获取bean
//        BookService bookService = (BookService) applicationContext.getBean("bookService");
//        BookService bookService = (BookService) applicationContext.getBean("service");
//        BookService bookService =applicationContext.getBean("service",BookService.class);
        BookService bookService =applicationContext.getBean(BookService.class);

        bookService.save();
    }
}
