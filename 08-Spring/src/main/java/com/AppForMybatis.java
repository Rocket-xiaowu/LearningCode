package com;

import com.config.SpringConfig;
import com.pojo.Account;
import com.service.AccountService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class AppForMybatis {
    public static void main(String[] args) {
        ApplicationContext ctx=new AnnotationConfigApplicationContext(SpringConfig.class);

        AccountService accountService = ctx.getBean(AccountService.class);

        List<Account> list = accountService.findAll();

        for (Account account : list) {
            System.out.println(account);
        }
    }
}
