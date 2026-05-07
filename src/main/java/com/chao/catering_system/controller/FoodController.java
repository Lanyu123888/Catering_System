package com.chao.catering_system.controller;

import com.chao.catering_system.common.Result;
import com.chao.catering_system.entity.Food;
import com.chao.catering_system.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜品控制器
 */
@RestController
@RequestMapping("/food")
public class FoodController {

    @Autowired
    private FoodService foodService;

    /**
     * 查询所有菜品
     */
    @GetMapping("/list")
    public Result<List<Food>> findAll() {
        List<Food> foods = foodService.findAll();
        return Result.success(foods);
    }

    /**
     * 根据分类ID查询菜品
     */
    @GetMapping("/category/{categoryId}")
    public Result<List<Food>> findByCategoryId(@PathVariable Integer categoryId) {
        List<Food> foods = foodService.findByCategoryId(categoryId);
        return Result.success(foods);
    }

    /**
     * 根据ID查询菜品
     */
    @GetMapping("/{id}")
    public Result<Food> findById(@PathVariable Integer id) {
        Food food = foodService.findById(id);
        if (food != null) {
            return Result.success(food);
        }
        return Result.error("菜品不存在");
    }

    /**
     * 添加菜品
     */
    @PostMapping("/add")
    public Result<String> addFood(@RequestBody Food food) {
        int result = foodService.addFood(food);
        if (result > 0) {
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    /**
     * 更新菜品
     */
    @PutMapping("/update")
    public Result<String> updateFood(@RequestBody Food food) {
        int result = foodService.updateFood(food);
        if (result > 0) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 删除菜品
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteFood(@PathVariable Integer id) {
        int result = foodService.deleteFood(id);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
