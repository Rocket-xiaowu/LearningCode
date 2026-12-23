package com.MybatisTest;

import com.Mapper.BrandMapper;
import com.pojo.Brand;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.IOException;
import java.util.List;

public class MybatisTest {
    @Test
    public void testSelectAll() throws IOException{
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(Resources.getResourceAsReader("mybatis-config.xml"));
        SqlSession sqlSession = sqlSessionFactory.openSession();
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);
        List<Brand> brands = mapper.selectAll();
        for (Brand brand : brands)
        {
            System.out.println(brand);
        }
        sqlSession.close();
    }

    @Test
    public void testSelectById() throws IOException{
        int id = 1;

        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(Resources.getResourceAsReader("mybatis-config.xml"));
        SqlSession sqlSession = sqlSessionFactory.openSession();
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);

        Brand brand = mapper.selectById(id);

        System.out.println(brand);
        sqlSession.close();
    }

    @Test
    public void testSelectByCondition() throws IOException{
        int status= 1;
        String companyName = "华为";
        String brandName = "华为";
//        处理参数
        companyName = "%" + companyName + "%";
        brandName = "%" + brandName + "%";

//        封装Brand
        Brand brand = new Brand();
//        brand.setStatus(status);
        brand.setCompanyName(companyName);
        brand.setBrandName(brandName);

        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(Resources.getResourceAsReader("mybatis-config.xml"));
        SqlSession sqlSession = sqlSessionFactory.openSession();
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);

//        List<Brand> brands = mapper.selectByCondition(status, companyName, brandName);

        List<Brand> brands = mapper.selectByCondition(brand);
        brands.forEach(System.out::println);

        sqlSession.close();
    }

    @Test
    public void testSelectByConditionSingle() throws IOException{
        int status= 1;
        String companyName = "华为";
        String brandName = "华为";
//        处理参数
        companyName = "%" + companyName + "%";
        brandName = "%" + brandName + "%";

//        封装Brand
        Brand brand = new Brand();
//        brand.setStatus(status);
//        brand.setCompanyName(companyName);
//        brand.setBrandName(brandName);

        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(Resources.getResourceAsReader("mybatis-config.xml"));
        SqlSession sqlSession = sqlSessionFactory.openSession();
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);

        List<Brand> brands = mapper.selectByConditionSingle(brand);
        brands.forEach(System.out::println);

        sqlSession.close();
    }

    @Test
    public void testAdd() throws IOException{
        int status= 1;
        String companyName = "菠萝手机";
        String brandName = "菠萝";
        String description = "美国有苹果，中国有菠萝";
        int ordered = 100;

//        封装Brand
        Brand brand = new Brand();
        brand.setStatus(status);
        brand.setCompanyName(companyName);
        brand.setBrandName(brandName);
        brand.setDescription(description);
        brand.setOrdered(ordered);

        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(Resources.getResourceAsReader("mybatis-config.xml"));
        SqlSession sqlSession = sqlSessionFactory.openSession();
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);

        int add = mapper.add(brand);
//        提交事务
        sqlSession.commit();
        System.out.println(brand.getId());

        System.out.println(add);
        sqlSession.close();
    }

    @Test
    public void testUpdate() throws IOException{
        int status= 0;
        String companyName = "香蕉手机";
        String brandName = "香蕉";
        String description = "美国有苹果，中国有香蕉";
        int ordered = 100;
        int id = 6;

//        封装Brand
        Brand brand = new Brand();
        brand.setStatus(status);
//        brand.setCompanyName(companyName);
//        brand.setBrandName(brandName);
//        brand.setDescription(description);
//        brand.setOrdered(ordered);
        brand.setId(id);

        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(Resources.getResourceAsReader("mybatis-config.xml"));
        SqlSession sqlSession = sqlSessionFactory.openSession();
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);

        int update = mapper.update(brand);
//        提交事务
        sqlSession.commit();

        System.out.println(update);
        sqlSession.close();
    }

    @Test
    public void testDelete() throws IOException{
        int id = 6;

        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(Resources.getResourceAsReader("mybatis-config.xml"));
        SqlSession sqlSession = sqlSessionFactory.openSession();
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);

        int delete = mapper.delete(id);
//        提交事务
        sqlSession.commit();

        System.out.println(delete);
        sqlSession.close();
    }

    @Test
    public void testDeleteByIds() throws IOException{
        int[] ids = {4,7};

        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(Resources.getResourceAsReader("mybatis-config.xml"));
        SqlSession sqlSession = sqlSessionFactory.openSession();
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);

        int delete = mapper.deleteByIds(ids);
//        提交事务
        sqlSession.commit();

        System.out.println(delete);
        sqlSession.close();
    }
}
