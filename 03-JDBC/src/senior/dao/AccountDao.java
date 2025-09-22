package senior.dao;

import senior.pojo.Account;

import java.util.List;

public interface AccountDao {
//    查询全部
    List<Account> selectAll();
//    查询指定ID的账号
    Account selectById(Integer id);
//    新增
    int insert(Account account);
//    修改
    int update(Account account);
//    删除
    int delete(Integer id);
}
