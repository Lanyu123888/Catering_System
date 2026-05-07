package com.chao.catering_system.service;

import com.chao.catering_system.entity.OrderMain;

import java.util.List;

/**
 * 订单Service接口
 */
public interface OrderService {

    /**
     * 查询所有订单
     */
    List<OrderMain> findAll();

    /**
     * 根据ID查询订单
     */
    OrderMain findById(Integer id);

    /**
     * 根据订单编号查询订单
     */
    OrderMain findByOrderNo(String orderNo);

    /**
     * 创建订单
     */
    int createOrder(OrderMain orderMain);

    /**
     * 更新订单状态
     */
    int updateOrderStatus(Integer id, Integer orderStatus);

    /**
     * 更新订单（通用）
     */
    int updateOrder(OrderMain orderMain);

    /**
     * 删除订单
     */
    int deleteOrder(Integer id);
}
