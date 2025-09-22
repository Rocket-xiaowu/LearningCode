package com.controller;

import com.pojo.Account;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

//@Controller
//@ResponseBody
@RestController//代替上面两个注解
@RequestMapping("/user")//前缀
public class UserController {
    @RequestMapping("/index")
    public String index(@RequestParam("name") String name) {
        System.out.println("name= "+name);
        return "index: "+name;
    }

    @RequestMapping("/pojoParams")
    public String pojoParams(Account account) {
        System.out.println("user= "+account);
        return "pojoParams: "+account.toString();
    }

    @RequestMapping("/arrayParams")
    public String arrayParams(String[] likes) {
        for (String like : likes) {
            System.out.println("like= "+like);
        }
        return "arrayParams: "+likes;
    }

    @RequestMapping("/listParams")
    public String listParams(@RequestParam List<String> likes) {
        for (String like : likes) {
            System.out.println("like= "+like);
        }
        return "listParams: "+likes;
    }

//    json数据使用@RequestBody代替@RequestParam

//    传时间
    @RequestMapping("/date")
    public String date(Date date,
                       @DateTimeFormat(pattern = "yyyy-mm-dd")Date date1,
                       @DateTimeFormat(pattern = "yyyy-mm-dd HH:mm:ss") Date date2
                       ) {
        System.out.println("date= "+date);
        System.out.println("date1= "+date1);
        System.out.println("date2= "+date2);
        return "date: "+date;
    }

//    Rest风格,通过请求方法来区分
    @RequestMapping(value = "/users/{id}",method = RequestMethod.GET)
    public String getUsers(@PathVariable Integer id) {
        return "getUsers"+id;
    }
}
