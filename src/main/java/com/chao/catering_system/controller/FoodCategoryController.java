package com.chao.catering_system.controller;

import com.chao.catering_system.common.Result;
import com.chao.catering_system.entity.FoodCategory;
import com.chao.catering_system.service.FoodCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜品分类控制器
 */
@RestController
@RequestMapping("/category")
public class FoodCategoryController {

    @Autowired
    private FoodCategoryService foodCategoryService;

    /**
     * 查询所有分类
     */
    @GetMapping("/list")
    public Result<List<FoodCategory>> findAll() {
        List<FoodCategory> categories = foodCategoryService.findAll();
        return Result.success(categories);
    }

    /**
     * 根据ID查询分类
     */
    @GetMapping("/{id}")
    public Result<FoodCategory> findById(@PathVariable Integer id) {
        FoodCategory category = foodCategoryService.findById(id);
        if (category != null) {
            return Result.success(category);
        }
        return Result.error("分类不存在");
    }

    /**
     * 添加分类
     */
    @PostMapping("/add")
    public Result<String> addCategory(@RequestBody FoodCategory foodCategory) {
        int result = foodCategoryService.addCategory(foodCategory);
        if (result > 0) {
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    /**
     * 更新分类
     */
    @PutMapping("/update")
    public Result<String> updateCategory(@RequestBody FoodCategory foodCategory) {
        int result = foodCategoryService.updateCategory(foodCategory);
        if (result > 0) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 删除分类
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteCategory(@PathVariable Integer id) {
        int result = foodCategoryService.deleteCategory(id);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
