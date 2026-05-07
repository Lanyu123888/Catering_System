package com.chao.catering_system.controller;

import com.chao.catering_system.common.Result;
import com.chao.catering_system.entity.TableInfo;
import com.chao.catering_system.service.TableInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 餐桌控制器
 */
@RestController
@RequestMapping("/table")
public class TableInfoController {

    @Autowired
    private TableInfoService tableInfoService;

    /**
     * 查询所有餐桌
     */
    @GetMapping("/list")
    public Result<List<TableInfo>> findAll() {
        List<TableInfo> tables = tableInfoService.findAll();
        return Result.success(tables);
    }

    /**
     * 根据ID查询餐桌
     */
    @GetMapping("/{id}")
    public Result<TableInfo> findById(@PathVariable Integer id) {
        TableInfo table = tableInfoService.findById(id);
        if (table != null) {
            return Result.success(table);
        }
        return Result.error("餐桌不存在");
    }

    /**
     * 根据桌号查询餐桌
     */
    @GetMapping("/num/{tableNum}")
    public Result<TableInfo> findByTableNum(@PathVariable String tableNum) {
        TableInfo table = tableInfoService.findByTableNum(tableNum);
        if (table != null) {
            return Result.success(table);
        }
        return Result.error("餐桌不存在");
    }

    /**
     * 添加餐桌
     */
    @PostMapping("/add")
    public Result<String> addTable(@RequestBody TableInfo tableInfo) {
        int result = tableInfoService.addTable(tableInfo);
        if (result > 0) {
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    /**
     * 更新餐桌
     */
    @PutMapping("/update")
    public Result<String> updateTable(@RequestBody TableInfo tableInfo) {
        int result = tableInfoService.updateTable(tableInfo);
        if (result > 0) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 删除餐桌
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteTable(@PathVariable Integer id) {
        int result = tableInfoService.deleteTable(id);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
