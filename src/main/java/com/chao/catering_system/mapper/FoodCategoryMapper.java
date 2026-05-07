package com.chao.catering_system.mapper;

import com.chao.catering_system.entity.FoodCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 菜品分类Mapper接口
 */
@Mapper
public interface FoodCategoryMapper {

    /**
     * 查询所有分类
     */
    List<FoodCategory> findAll();

    /**
     * 根据ID查询分类
     */
    FoodCategory findById(@Param("id") Integer id);

    /**
     * 插入分类
     */
    int insert(FoodCategory foodCategory);

    /**
     * 更新分类
     */
    int update(FoodCategory foodCategory);

    /**
     * 删除分类
     */
    int deleteById(@Param("id") Integer id);
}
