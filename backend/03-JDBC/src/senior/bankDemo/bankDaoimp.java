package senior.bankDemo;

import senior.dao.BaseDao;
import senior.util.JDBCutilV2;

import java.sql.SQLException;

public class bankDaoimp extends BaseDao implements bankDao{
    @Override
    public int reduceMoney(int id, double money) {
        try {
            String sql="update account set money=money-? where id=?";
            return executeUpdate(sql,money,id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int addMoney(int id, double money) {
        try {
            String sql="update account set money=money+? where id=?";
            return executeUpdate(sql,money,id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            try {
                JDBCutilV2.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
