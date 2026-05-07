package com.chao.catering_system.service;

import com.chao.catering_system.entity.FoodCategory;

import java.util.List;

/**
 * 菜品分类Service接口
 */
public interface FoodCategoryService {

    /**
     * 查询所有分类
     */
    List<FoodCategory> findAll();

    /**
     * 根据ID查询分类
     */
    FoodCategory findById(Integer id);

    /**
     * 添加分类
     */
    int addCategory(FoodCategory foodCategory);

    /**
     * 更新分类
     */
    int updateCategory(FoodCategory foodCategory);

    /**
     * 删除分类
     */
    int deleteCategory(Integer id);
}
