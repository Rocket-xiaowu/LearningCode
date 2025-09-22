package senior.util;

import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

/*
 * 1.维护一个连接对象，维护一个线程绑定变量ThreadLocal对象
 * 2.提供在threadLocal中获取连接对象的方法
 * 3.提供回收连接对象的方法，并在在threadLocal中移除
 *
 * 目的：保证一个线程中只有一个连接对象，可重复使用，减少资源浪费
 * */
public class JDBCutilV2 {
    private static DataSource dataSource;
    private static ThreadLocal<Connection> threadLocal = new ThreadLocal<>();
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
        Connection connection = threadLocal.get();
        if (connection == null){
            connection = dataSource.getConnection();
            threadLocal.set(connection);
        }
        return connection;
    }
    //3.提供回收连接对象的方法
    public static void close() throws SQLException {
        Connection connection = threadLocal.get();
        if(connection != null){
            threadLocal.remove();
            connection.setAutoCommit(true);
            connection.close();
        }
    }
}
