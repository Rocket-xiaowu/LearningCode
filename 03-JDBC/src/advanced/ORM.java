package advanced;

import advanced.pojo.Account;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ORM {
    public static void main(String[] args) throws Exception{
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/my?user=root&password=www258012&useUnicode=true&characterEncoding=utf8");

        PreparedStatement preparedStatement = connection.prepareStatement("select * from Account");

        ResultSet resultSet = preparedStatement.executeQuery();

        List<Account> accounts=new ArrayList<>();
        while (resultSet.next()){
            Account account = new Account();
            int id = resultSet.getInt(1);
            String name = resultSet.getString(2);
            double Double = resultSet.getDouble(3);

            account.setId(id);
            account.setName(name);
            account.setMoney(Double);

            accounts.add(account);
        }

        for (Account account : accounts) {
            System.out.println(account);
        }
        connection.close();
        preparedStatement.close();
        resultSet.close();
    }
}
