package com.chao.catering_system.service;

import com.chao.catering_system.entity.OrderDetail;

import java.util.List;

/**
 * 订单明细Service接口
 */
public interface OrderDetailService {

    /**
     * 根据订单ID查询明细
     */
    List<OrderDetail> findByOrderId(Integer orderId);

    /**
     * 根据ID查询明细
     */
    OrderDetail findById(Integer id);

    /**
     * 添加明细
     */
    int addDetail(OrderDetail orderDetail);

    /**
     * 批量添加明细
     */
    int batchAddDetail(List<OrderDetail> orderDetails);

    /**
     * 更新明细
     */
    int updateDetail(OrderDetail orderDetail);

    /**
     * 删除明细
     */
    int deleteDetail(Integer id);
}
