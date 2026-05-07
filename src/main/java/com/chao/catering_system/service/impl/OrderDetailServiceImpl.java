package com.chao.catering_system.service.impl;

import com.chao.catering_system.entity.OrderDetail;
import com.chao.catering_system.mapper.OrderDetailMapper;
import com.chao.catering_system.service.OrderDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 订单明细Service实现类
 */
@Service
public class OrderDetailServiceImpl implements OrderDetailService {

    @Autowired
    private OrderDetailMapper orderDetailMapper;

    @Override
    public List<OrderDetail> findByOrderId(Integer orderId) {
        return orderDetailMapper.findByOrderId(orderId);
    }

    @Override
    public OrderDetail findById(Integer id) {
        return orderDetailMapper.findById(id);
    }

    @Override
    public int addDetail(OrderDetail orderDetail) {
        return orderDetailMapper.insert(orderDetail);
    }

    @Override
    public int batchAddDetail(List<OrderDetail> orderDetails) {
        return orderDetailMapper.batchInsert(orderDetails);
    }

    @Override
    public int updateDetail(OrderDetail orderDetail) {
        return orderDetailMapper.update(orderDetail);
    }

    @Override
    public int deleteDetail(Integer id) {
        return orderDetailMapper.deleteById(id);
    }
}
