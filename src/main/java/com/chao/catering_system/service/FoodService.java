package com.chao.catering_system.service;

import com.chao.catering_system.entity.Food;

import java.util.List;

/**
 * 菜品Service接口
 */
public interface FoodService {

    /**
     * 查询所有菜品
     */
    List<Food> findAll();

    /**
     * 根据分类ID查询菜品
     */
    List<Food> findByCategoryId(Integer categoryId);

    /**
     * 根据ID查询菜品
     */
    Food findById(Integer id);

    /**
     * 添加菜品
     */
    int addFood(Food food);

    /**
     * 更新菜品
     */
    int updateFood(Food food);

    /**
     * 删除菜品
     */
    int deleteFood(Integer id);
}
