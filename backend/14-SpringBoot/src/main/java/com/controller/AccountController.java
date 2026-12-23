package com.controller;

import com.pojo.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
public class AccountController {
    @Value("${topic}")
    private String topic;

    @Value("${likes[0]}")
    private String like;

    @Autowired
    private Environment env;

    @Autowired
    private Account account;

    @Value("${age}")
    private Integer age;

    @GetMapping("/{id}")
    public String getAccountById(@PathVariable("id") String id) {
        System.out.println("age: "+age);
        System.out.println("account: "+ account);
        System.out.println("like: "+ like);
        System.out.println("topic: " + env.getProperty("topic"));
        System.out.println("topic: " + topic);
        System.out.println("Get account by id " + id);
        return "Account " + id;
    }
}
