package senior.dao;

import senior.pojo.Account;

import java.sql.SQLException;
import java.util.List;

public class AccountDaoImp extends BaseDao implements AccountDao{
    @Override
    public List<Account> selectAll() {
        try {
            String sql = "select * from account";
            return executeQuery(Account.class, sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Account selectById(Integer id) {
        try {
            String sql="select * from account where id=?";
            return executeQueryBean(Account.class,sql,id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int insert(Account account) {
        try {
            String sql = "insert into account values(?,?,?)";
            return executeUpdate(sql, account.getId(), account.getName(), account.getMoney());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int update(Account account) {
        try {
            String sql = "update account set name = ?, money = ? where id = ?";
            return executeUpdate(sql, account.getName(), account.getMoney(), account.getId());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int delete(Integer id) {
        try {
            String sql = "delete from account where id = ?";
            return executeUpdate(sql, id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
