package base;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBCInsert {
    public static void main(String[] args) throws Exception {
        //        链接对象
        String url = "jdbc:mysql://localhost:3306/my";
        String user = "root";
        String password = "www258012";
        Connection connection = DriverManager.getConnection(url, user, password);

        PreparedStatement preparedStatement = connection.prepareStatement("insert into Account(name,money) values(?,?)");

        preparedStatement.setString(1, "jean");
        preparedStatement.setDouble(2, 10000);

        int i = preparedStatement.executeUpdate();

        System.out.println(i);

        preparedStatement.close();
        connection.close();
    }
}
