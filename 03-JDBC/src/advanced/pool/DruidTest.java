package advanced.pool;

import com.alibaba.druid.pool.DruidDataSource;
import com.alibaba.druid.pool.DruidDataSourceFactory;
import org.junit.Test;

import javax.sql.DataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class DruidTest {
//    硬编码，直接在代码中配置，不易于修改，不建议使用
    @Test
    public void testHardCodeDruid() throws SQLException{
//        创建连接池对象
        DruidDataSource ds=new DruidDataSource();
//        必须配置
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setUrl("jdbc:mysql://localhost:3306/my");
        ds.setUsername("root");
        ds.setPassword("www258012");
//        非必须配置
        ds.setInitialSize(5);
        ds.setMaxActive(10);
//        通过连接池获取连接对象
        Connection connection=ds.getConnection();
        System.out.println(connection);

//        CRUD操作

//        回收连接对象
        connection.close();

    }
//    软编码，将连接池对象配置在properties文件中，易于修改
    @Test
    public void testSoftCodeDruid() throws Exception {
//        创建properties对象，获取存储的配置文件
        Properties properties=new Properties();
//        读取配置文件
//        使用druid的类加载器获取输入流，加载此类时即加载配置文件
        InputStream resourceAsStream = DruidTest.class.getClassLoader().getResourceAsStream("db.properties");
        properties.load(resourceAsStream);

//        基于配置文件创建连接池对象
        DataSource dataSource = DruidDataSourceFactory.createDataSource(properties);

        Connection connection = dataSource.getConnection();
        System.out.println( connection);

//        CRUD 操作

        connection.close();
    }
}
