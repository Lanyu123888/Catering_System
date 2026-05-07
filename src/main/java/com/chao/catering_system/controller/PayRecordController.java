package com.chao.catering_system.controller;

import com.chao.catering_system.common.Result;
import com.chao.catering_system.entity.PayRecord;
import com.chao.catering_system.service.PayRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 支付记录控制器
 */
@RestController
@RequestMapping("/payRecord")
public class PayRecordController {

    @Autowired
    private PayRecordService payRecordService;

    /**
     * 查询所有支付记录
     */
    @GetMapping("/list")
    public Result<List<PayRecord>> findAll() {
        List<PayRecord> records = payRecordService.findAll();
        return Result.success(records);
    }

    /**
     * 根据订单ID查询支付记录
     */
    @GetMapping("/order/{orderId}")
    public Result<PayRecord> findByOrderId(@PathVariable Integer orderId) {
        PayRecord record = payRecordService.findByOrderId(orderId);
        if (record != null) {
            return Result.success(record);
        }
        return Result.error("支付记录不存在");
    }

    /**
     * 根据ID查询支付记录
     */
    @GetMapping("/{id}")
    public Result<PayRecord> findById(@PathVariable Integer id) {
        PayRecord record = payRecordService.findById(id);
        if (record != null) {
            return Result.success(record);
        }
        return Result.error("支付记录不存在");
    }

    /**
     * 添加支付记录
     */
    @PostMapping("/add")
    public Result<String> addPayRecord(@RequestBody PayRecord payRecord) {
        int result = payRecordService.addPayRecord(payRecord);
        if (result > 0) {
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    /**
     * 更新支付记录
     */
    @PutMapping("/update")
    public Result<String> updatePayRecord(@RequestBody PayRecord payRecord) {
        int result = payRecordService.updatePayRecord(payRecord);
        if (result > 0) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 删除支付记录
     */
    @DeleteMapping("/{id}")
    public Result<String> deletePayRecord(@PathVariable Integer id) {
        int result = payRecordService.deletePayRecord(id);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
