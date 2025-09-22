package com.mybatisDemo;

import com.Mapper.AccountMapper;
import com.pojo.Account;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class MybatisDemo {
    public static void main(String[] args) throws IOException {
//        加载mybatis的配置文件，创建SqlSessionFactory对象
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

//        获取SqlSession对象
        SqlSession sqlSession = sqlSessionFactory.openSession();

//        执行sql语句
//        List<Account> Accounts = sqlSession.selectList("test.selectAll");
        AccountMapper mapper = sqlSession.getMapper(AccountMapper.class);

        List<Account> Accounts = mapper.selectAll();

        System.out.println(Accounts);

//        释放资源
        sqlSession.close();
    }
}
