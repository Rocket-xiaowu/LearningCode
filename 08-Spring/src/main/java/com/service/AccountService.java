package com.service;

import com.pojo.Account;

import java.util.List;

public interface AccountService {
    void add(Account account);
    void update(Account account);
    void delete(Integer id);
    Account findById(Integer id);
    List<Account> findAll();
}
