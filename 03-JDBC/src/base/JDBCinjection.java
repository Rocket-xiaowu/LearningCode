package base;

import java.sql.*;

public class JDBCinjection {
    public static void main(String[] args) throws SQLException {
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/my?user=root&password=www258012&useUnicode=true&characterEncoding=utf8");
        String name = "xiaozhao' or '1'='1";
        String sql = "select * from Account where name='"+name+"'";

        Statement statement = connection.createStatement();

        ResultSet resultSet = statement.executeQuery(sql);

        while (resultSet.next()){
            int id = resultSet.getInt(1);
            String name1 = resultSet.getString(2);
            double money = resultSet.getDouble(3);
            System.out.println(id+"--"+name1+"--"+money);
        }

        resultSet.close();
        statement.close();
        connection.close();
    }
}
