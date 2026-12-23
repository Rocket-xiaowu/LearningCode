package com;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dao.AccountDao;
import com.pojo.Account;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;

import java.util.List;
import java.util.Map;

@SpringBootTest
class ApplicationTests {
    @Autowired
    private AccountDao accountDao;

    @Test
    void testMybatisPlus() {
        List<Account> accounts = accountDao.selectList(null);
        accounts.forEach(System.out::println);
    }

    @Test
    void testSelectByPage() {
        IPage<Account> page = new Page<>(1, 5);
        accountDao.selectPage(page, null);
//        当前页
        System.out.println(page.getCurrent());
//        总页数
        System.out.println(page.getPages());
//        每页条数
        System.out.println(page.getSize());
//        总条数
        System.out.println(page.getTotal());
//        数据
        page.getRecords().forEach(System.out::println);
    }

    @Test
    void testCondition() {
/*//        方法一：
        QueryWrapper<Account> qw = new QueryWrapper<>();
//        money < 2000
        qw.lt("money", "2000");
        List<Account> accounts = accountDao.selectList(qw);
        accounts.forEach(System.out::println);*/

//        方法二
   /*     QueryWrapper<Account> qw = new QueryWrapper<>();
        qw.lambda().lt(Account::getMoney, 2000);
        List<Account> accounts = accountDao.selectList(qw);
        accounts.forEach(System.out::println);*/

//        方法三
        LambdaQueryWrapper<Account> lqw=new LambdaQueryWrapper<>();
        lqw.lt(Account::getMoney, 2000);
        List<Account> accounts = accountDao.selectList(lqw);
        accounts.forEach(System.out::println);
    }

    @Test
    void testMaps(){
        QueryWrapper<Account> qw = new QueryWrapper<>();
        qw.select("count(*) as num");
        qw.groupBy("money");
        List<Map<String, Object>> accounts = accountDao.selectMaps(qw);
        accounts.forEach(System.out::println);
    }
}
