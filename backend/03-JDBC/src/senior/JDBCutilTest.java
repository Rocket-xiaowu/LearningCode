package senior;

import senior.bankDemo.bankDao;
import senior.bankDemo.bankDaoimp;
import org.junit.Test;
import senior.dao.AccountDao;
import senior.dao.AccountDaoImp;
import senior.pojo.Account;
import senior.util.JDBCutil;
import senior.util.JDBCutilV2;

import java.sql.Connection;
import java.util.List;

public class JDBCutilTest {
    public static void main(String[] args) throws Exception {
//        三个不同的连接对象
        Connection connection1 = JDBCutil.getConnection();
        Connection connection2 = JDBCutil.getConnection();
        Connection connection3 = JDBCutil.getConnection();
        System.out.println(connection1);
        System.out.println(connection2);
        System.out.println(connection3);

        JDBCutil.close(connection1);
        JDBCutil.close(connection2);
        JDBCutil.close(connection3);
    }

    @Test
    public void testJDBCutilV2() throws Exception{
        Connection connection1 = JDBCutilV2.getConnection();
        Connection connection2 = JDBCutilV2.getConnection();
        Connection connection3 = JDBCutilV2.getConnection();

        System.out.println(connection1);
        System.out.println(connection2);
        System.out.println(connection3);

        JDBCutilV2.close();
        JDBCutilV2.close();
        JDBCutilV2.close();
    }

    @Test
    public void testJDBCDao() throws Exception{
        AccountDao accountDao = new AccountDaoImp();

        List<Account> accounts = accountDao.selectAll();
        accounts.forEach(System.out::println);

    }

    @Test
    public void testTransaction() throws Exception{
        bankDao accountDao = new bankDaoimp();
        Connection connection=null;
        try {
            connection = JDBCutilV2.getConnection();
            connection.setAutoCommit(false);

//        减钱
            accountDao.reduceMoney(1, 500);

            int i=10/0;
//        加钱
            accountDao.addMoney(2, 500);

//            手动提交事务
            connection.commit();
        }catch (Exception e){
//       有异常，先回滚，在释放资源
         connection.rollback();
        }finally {
            JDBCutilV2.close();
        }
    }
}
