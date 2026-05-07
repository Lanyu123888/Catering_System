package com.chao.catering_system.controller;

import com.chao.catering_system.common.Result;
import com.chao.catering_system.entity.OrderMain;
import com.chao.catering_system.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单控制器
 */
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 查询所有订单
     */
    @GetMapping("/list")
    public Result<List<OrderMain>> findAll() {
        List<OrderMain> orders = orderService.findAll();
        return Result.success(orders);
    }

    /**
     * 根据ID查询订单
     */
    @GetMapping("/{id}")
    public Result<OrderMain> findById(@PathVariable Integer id) {
        OrderMain order = orderService.findById(id);
        if (order != null) {
            return Result.success(order);
        }
        return Result.error("订单不存在");
    }

    /**
     * 根据订单编号查询订单
     */
    @GetMapping("/no/{orderNo}")
    public Result<OrderMain> findByOrderNo(@PathVariable String orderNo) {
        OrderMain order = orderService.findByOrderNo(orderNo);
        if (order != null) {
            return Result.success(order);
        }
        return Result.error("订单不存在");
    }

    /**
     * 创建订单
     */
    @PostMapping("/create")
    public Result<String> createOrder(@RequestBody OrderMain orderMain) {
        int result = orderService.createOrder(orderMain);
        if (result > 0) {
            return Result.success("创建订单成功");
        }
        return Result.error("创建订单失败");
    }

    /**
     * 更新订单状态
     */
    @PutMapping("/status/{id}/{orderStatus}")
    public Result<String> updateOrderStatus(@PathVariable Integer id, @PathVariable Integer orderStatus) {
        int result = orderService.updateOrderStatus(id, orderStatus);
        if (result > 0) {
            return Result.success("更新状态成功");
        }
        return Result.error("更新状态失败");
    }

    /**
     * 更新订单（通用）
     */
    @PutMapping("/update")
    public Result<String> updateOrder(@RequestBody OrderMain orderMain) {
        int result = orderService.updateOrder(orderMain);
        if (result > 0) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 删除订单
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteOrder(@PathVariable Integer id) {
        int result = orderService.deleteOrder(id);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
