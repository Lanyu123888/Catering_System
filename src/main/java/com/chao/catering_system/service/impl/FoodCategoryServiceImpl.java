package com.chao.catering_system.service.impl;

import com.chao.catering_system.entity.FoodCategory;
import com.chao.catering_system.mapper.FoodCategoryMapper;
import com.chao.catering_system.service.FoodCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 菜品分类Service实现类
 */
@Service
public class FoodCategoryServiceImpl implements FoodCategoryService {

    @Autowired
    private FoodCategoryMapper foodCategoryMapper;

    @Override
    public List<FoodCategory> findAll() {
        return foodCategoryMapper.findAll();
    }

    @Override
    public FoodCategory findById(Integer id) {
        return foodCategoryMapper.findById(id);
    }

    @Override
    public int addCategory(FoodCategory foodCategory) {
        return foodCategoryMapper.insert(foodCategory);
    }

    @Override
    public int updateCategory(FoodCategory foodCategory) {
        return foodCategoryMapper.update(foodCategory);
    }

    @Override
    public int deleteCategory(Integer id) {
        return foodCategoryMapper.deleteById(id);
    }
}
