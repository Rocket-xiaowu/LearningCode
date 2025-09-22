package com.Mapper;

import com.pojo.Brand;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface BrandMapper {
//    查询所有品牌信息
    List<Brand> selectAll();

//    Id查询
    Brand selectById(int id);

//    条件查询
    List<Brand> selectByCondition(@Param("status") int status,@Param("companyName") String companyName,@Param("brandName") String brandName);

    List<Brand> selectByCondition(Brand brand);

    List<Brand> selectByCondition(Map map);

//    单条件
    List<Brand> selectByConditionSingle(Brand brand);

//    添加
    int add(Brand brand);

//    更新
    int update(Brand brand);

//    删除
    int delete(int id);

    int deleteByIds(@Param("ids") int[] ids);
}
