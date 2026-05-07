package com.chao.catering_system.mapper;

import com.chao.catering_system.entity.Food;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 菜品Mapper接口
 */
@Mapper
public interface FoodMapper {

    /**
     * 查询所有菜品
     */
    List<Food> findAll();

    /**
     * 根据分类ID查询菜品
     */
    List<Food> findByCategoryId(@Param("categoryId") Integer categoryId);

    /**
     * 根据ID查询菜品
     */
    Food findById(@Param("id") Integer id);

    /**
     * 插入菜品
     */
    int insert(Food food);

    /**
     * 更新菜品
     */
    int update(Food food);

    /**
     * 删除菜品
     */
    int deleteById(@Param("id") Integer id);
}
