package com.service;

import com.pojo.Account;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface AccountService {
    void add(Account account);

    void update(Account account);

    void delete(Integer id);

    Account findById(Integer id);

    List<Account> findAll();

//    默认只有Error和RuntimeException才会回滚，其他异常不会回滚，通过rollbackFor指定
//    例如IOException默认不会回滚，需要指定
//    @Transactional(propagation = Propagation.REQUIRES_NEW)//开启新事务，可以指定事物传播行为，让事务协调员自己决定是否加入事务管理员的事务（写在事务协调员上）
    @Transactional(timeout = -1,readOnly = true,rollbackFor = {Exception.class})
    void transfer(int sourceId, int targetId, double money);
}
