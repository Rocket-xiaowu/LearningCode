package com.service;

import com.pojo.Account;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface AccountService {
    boolean save(Account account);
    boolean update(Account account);
    boolean delete(Integer id);
    Account findById(Integer id);
    List<Account> findAll();
}
