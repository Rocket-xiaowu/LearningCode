package advanced;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class BatchTest {
//    正常循环方式
/*    public static void main(String[] args) throws Exception{
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/my?user=root&password=www258012&useUnicode=true&characterEncoding=utf8");

        PreparedStatement preparedStatement = connection.prepareStatement("delete from account where id = ?;");

        long start = System.currentTimeMillis();
        for (int i = 22; i < 10021; i++){
            preparedStatement.setInt(1, i);
            preparedStatement.executeUpdate();
        }
        long end = System.currentTimeMillis();
        System.out.println("耗时："+(end-start));
        preparedStatement.close();
        connection.close();
    }*/
//    批处理
    public static void main(String[] args) throws Exception
    {
        String url = "jdbc:mysql://localhost:3306/my?rewriteBatchedStatements=true";
        String user = "root";
        String password = "www258012";
        Connection connection = DriverManager.getConnection(url, user, password);

        String sql = "insert into account(name,money) values(?,?)";

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        long start = System.currentTimeMillis();

        for (int i = 1; i <10000 ; i++) {
            preparedStatement.setString(1, "marry"+i);
            preparedStatement.setDouble(2, i);

            preparedStatement.addBatch();
        }
        preparedStatement.executeBatch();

        long end = System.currentTimeMillis();
        System.out.println("耗时："+(end-start));

        preparedStatement.clearBatch();
        preparedStatement.close();
        connection.close();

    }
}
