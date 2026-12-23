package com.service.impl;

import com.dao.AccountDao;
import com.pojo.Account;
import com.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {
    @Autowired
    private AccountDao accountDao;
    @Override
    public void add(Account account) {
        accountDao.add(account);
    }

    @Override
    public void update(Account account) {
        accountDao.update(account);
    }

    @Override
    public void delete(Integer id) {
        accountDao.delete(id);
    }

    @Override
    public Account findById(Integer id) { return accountDao.findById(id);}

    @Override
    public List<Account> findAll() { return accountDao.findAll();}

    @Override
    public void transfer(int sourceId, int targetId, double money) {
        Account sourceAccount = this.findById(sourceId);
        this.update(new Account(sourceId, sourceAccount.getName(), sourceAccount.getMoney() - money));

//        模拟报错
        int i = 10 / 0;

        Account targetAccount = this.findById(targetId);
        this.update(new Account(targetId, targetAccount.getName(), targetAccount.getMoney() + money));
    }
}
