package com.chao.catering_system.service.impl;

import com.chao.catering_system.entity.Food;
import com.chao.catering_system.mapper.FoodMapper;
import com.chao.catering_system.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 菜品Service实现类
 */
@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    private FoodMapper foodMapper;

    @Override
    public List<Food> findAll() {
        return foodMapper.findAll();
    }

    @Override
    public List<Food> findByCategoryId(Integer categoryId) {
        return foodMapper.findByCategoryId(categoryId);
    }

    @Override
    public Food findById(Integer id) {
        return foodMapper.findById(id);
    }

    @Override
    public int addFood(Food food) {
        return foodMapper.insert(food);
    }

    @Override
    public int updateFood(Food food) {
        return foodMapper.update(food);
    }

    @Override
    public int deleteFood(Integer id) {
        return foodMapper.deleteById(id);
    }
}
