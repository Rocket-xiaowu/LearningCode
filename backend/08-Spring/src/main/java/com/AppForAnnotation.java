package com;

import com.config.SpringConfig;
import com.service.BookService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.sql.DataSource;

public class AppForAnnotation {
    public static void main(String[] args) {
        ApplicationContext ctx=new AnnotationConfigApplicationContext(SpringConfig.class);
        BookService bookService = ctx.getBean(BookService.class);

        DataSource datasoure = ctx.getBean(DataSource.class);

        System.out.println(datasoure);

        bookService.save();
    }
}
