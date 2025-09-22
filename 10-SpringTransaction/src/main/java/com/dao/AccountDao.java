package com.dao;
import com.pojo.Account;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface AccountDao {

    @Insert("insert into account values(null,#{name},#{money})")
    void add(Account account);

    @Delete("delete from account where id = #{id} ")
    void delete(Integer id);

    @Update("update account set name = #{name} , money = #{money} where id = #{id} ")
    void update(Account account);

    @Select("select * from account")
    List<Account> findAll();

    @Select("select * from account where id = #{id} ")
    Account findById(Integer id);
}