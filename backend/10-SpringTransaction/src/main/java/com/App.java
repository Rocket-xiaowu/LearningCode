package com;

import com.config.SpringConfig;
import com.pojo.Account;
import com.service.AccountService;
import com.service.impl.AccountServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class App {
    public static void main(String[] args) {
        ApplicationContext ctx=new AnnotationConfigApplicationContext(SpringConfig.class);

        AccountService accountService = ctx.getBean(AccountService.class);

//        List<Account> list = accountService.findAll();
//
//        for (Account account : list) {
//            System.out.println(account);
//        }

        accountService.transfer(1,2,500);
    }
}
