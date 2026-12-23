package senior.util;

import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

/*
* 1.维护一个连接对象
* 2.提供获取连接对象的方法
* 3.提供回收连接对象的方法
* */
public class JDBCutil {
    private static DataSource dataSource;
//    1.维护一个连接对象
    static {
        try {
            Properties properties = new Properties();
            InputStream resourceAsStream = JDBCutil.class.getClassLoader().getResourceAsStream("db.properties");
            properties.load(resourceAsStream);

            dataSource = DruidDataSourceFactory.createDataSource(properties);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
//2.提供获取连接对象的方法
    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
//3.提供回收连接对象的方法
    public static void close(Connection connection) throws SQLException {
        connection.close();
    }
}
