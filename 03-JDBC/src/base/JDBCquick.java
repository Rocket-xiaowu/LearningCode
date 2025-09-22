package base;

import java.sql.*;

public class JDBCquick {
    public static void main(String[] args) throws SQLException {
//        注册驱动
//        jdk6之后不需要注册驱动，java会自动注册
//        Class.forName("com.mysql.cj.jdbc.Driver");

//        链接对象
        String url = "jdbc:mysql://localhost:3306/my";
        String user = "root";
        String password = "www258012";
        Connection connection = DriverManager.getConnection(url, user, password);

//        获取SQL语句对象
        Statement statement = connection.createStatement();

        String sql = "select * from Account;";

//        返回值是一个结果集
        ResultSet resultSet = statement.executeQuery(sql);

        while (resultSet.next()){
//          参数可以是索引或者列名
            int id = resultSet.getInt("id");
            String name = resultSet.getString(2);
            double money = resultSet.getDouble(3);
            System.out.println(id+"--"+name+"--"+money);
        }

//        释放资源
        resultSet.close();
        statement.close();
        connection.close();
    }
}
