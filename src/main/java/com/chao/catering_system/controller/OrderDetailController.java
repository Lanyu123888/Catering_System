package com.chao.catering_system.controller;

import com.chao.catering_system.common.Result;
import com.chao.catering_system.entity.OrderDetail;
import com.chao.catering_system.service.OrderDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单明细控制器
 */
@RestController
@RequestMapping("/orderDetail")
public class OrderDetailController {

    @Autowired
    private OrderDetailService orderDetailService;

    /**
     * 根据订单ID查询明细
     */
    @GetMapping("/order/{orderId}")
    public Result<List<OrderDetail>> findByOrderId(@PathVariable Integer orderId) {
        List<OrderDetail> details = orderDetailService.findByOrderId(orderId);
        return Result.success(details);
    }

    /**
     * 根据ID查询明细
     */
    @GetMapping("/{id}")
    public Result<OrderDetail> findById(@PathVariable Integer id) {
        OrderDetail detail = orderDetailService.findById(id);
        if (detail != null) {
            return Result.success(detail);
        }
        return Result.error("明细不存在");
    }

    /**
     * 添加明细
     */
    @PostMapping("/add")
    public Result<String> addDetail(@RequestBody OrderDetail orderDetail) {
        int result = orderDetailService.addDetail(orderDetail);
        if (result > 0) {
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    /**
     * 批量添加明细
     */
    @PostMapping("/batchAdd")
    public Result<String> batchAddDetail(@RequestBody List<OrderDetail> orderDetails) {
        int result = orderDetailService.batchAddDetail(orderDetails);
        if (result > 0) {
            return Result.success("批量添加成功");
        }
        return Result.error("批量添加失败");
    }

    /**
     * 更新明细
     */
    @PutMapping("/update")
    public Result<String> updateDetail(@RequestBody OrderDetail orderDetail) {
        int result = orderDetailService.updateDetail(orderDetail);
        if (result > 0) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 删除明细
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteDetail(@PathVariable Integer id) {
        int result = orderDetailService.deleteDetail(id);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
