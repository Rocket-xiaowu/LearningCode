package com.controller;

import com.pojo.Account;
import com.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @PostMapping
    public boolean save(@RequestBody Account account) {
        return accountService.save(account);
    }

    @PutMapping
    public boolean update(@RequestBody Account account) {
        return accountService.update(account);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id) {
        return accountService.delete(id);
    }

    @GetMapping("/{id}")
    public Account findById(@PathVariable Integer id) {
        return accountService.findById(id);
    }

    @GetMapping
    public List<Account> findAll() {
        return accountService.findAll();
    }
}
