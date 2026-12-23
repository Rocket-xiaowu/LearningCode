package base;

import java.sql.*;

public class JDBCPrepareStatement {
    public static void main(String[] args) throws Exception{
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/my?user=root&password=www258012&useUnicode=true&characterEncoding=utf8");

//        ?作为占位符
        PreparedStatement preparedStatement = connection.prepareStatement("select * from Account where name=?");

//        放入数据
        preparedStatement.setString(1,"xiaozhao' or '1'='1");

        ResultSet resultSet = preparedStatement.executeQuery();

        while (resultSet.next()){
            int id = resultSet.getInt(1);
            String name1 = resultSet.getString(2);
            double money = resultSet.getDouble(3);
            System.out.println(id+"--"+name1+"--"+money);
        }

        resultSet.close();
        preparedStatement.close();
        connection.close();
    }
}
