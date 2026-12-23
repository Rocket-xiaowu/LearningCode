package com.dao;

import com.pojo.Account;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface AccountDao {
    @Insert("insert into account(name,money) values(#{name},#{money})")
    public void save(Account account);

    @Update("update account set name=#{name},money=#{money} where id=#{id}")
    public void update(Account account);

    @Delete("delete from account where id=#{id}")
    public void delete(Integer id);

    @Select("select * from account where id=#{id}")
    public Account findById(Integer id);

    @Select("select * from account")
    public List<Account> findAll();
}
