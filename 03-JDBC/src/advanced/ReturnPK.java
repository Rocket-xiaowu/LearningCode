package advanced;

import advanced.pojo.Account;

import java.sql.*;

public class ReturnPK {
    public static void main(String[] args) throws Exception
    {
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/my?user=root&password=www258012&useUnicode=true&characterEncoding=utf8");

        String sql="insert into Account(name,money) values(?,?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        Account account=new Account(null, "wu", 1234);

        preparedStatement.setString(1, account.getName());
        preparedStatement.setDouble(2, account.getMoney());

        int i = preparedStatement.executeUpdate();

        if (i>0){
//            返回值是一个单行单列的结果集，表示主键
            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()){
                account.setId(generatedKeys.getInt(1));
            }
            generatedKeys.close();
            System.out.println(account);
        }else {
            System.out.println("插入失败");
        }

        preparedStatement.close();
        connection.close();
    }
}
