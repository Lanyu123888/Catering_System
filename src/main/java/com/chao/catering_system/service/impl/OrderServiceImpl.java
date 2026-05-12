package com.chao.catering_system.service.impl;

import com.chao.catering_system.entity.OrderMain;
import com.chao.catering_system.entity.PayRecord;
import com.chao.catering_system.entity.TableInfo;
import com.chao.catering_system.enums.OrderStatus;
import com.chao.catering_system.enums.OrderStatusFlow;
import com.chao.catering_system.mapper.OrderMainMapper;
import com.chao.catering_system.mapper.PayRecordMapper;
import com.chao.catering_system.mapper.TableInfoMapper;
import com.chao.catering_system.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 订单Service实现类
 */
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMainMapper orderMainMapper;
    
    @Autowired
    private PayRecordMapper payRecordMapper;
    
    @Autowired
    private TableInfoMapper tableInfoMapper;

    @Override
    public List<OrderMain> findAll() {
        return orderMainMapper.findAll();
    }

    @Override
    public OrderMain findById(Integer id) {
        return orderMainMapper.findById(id);
    }

    @Override
    public OrderMain findByOrderNo(String orderNo) {
        return orderMainMapper.findByOrderNo(orderNo);
    }

    @Override
    @Transactional
    public int createOrder(OrderMain orderMain) {
        // 生成订单编号：ORD + 年月日时分秒
        String orderNo = "ORD" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        orderMain.setOrderNo(orderNo);
        
        // 设置默认值
        if (orderMain.getOrderStatus() == null) {
            orderMain.setOrderStatus(1); // 默认待支付
        }
        if (orderMain.getTotalAmount() == null) {
            orderMain.setTotalAmount(BigDecimal.ZERO);
        }
        
        // 插入订单
        int result = orderMainMapper.insert(orderMain);
        
        // 如果订单创建成功，更新餐桌状态为占用（2）
        if (result > 0 && orderMain.getTableId() != null) {
            TableInfo tableInfo = new TableInfo();
            tableInfo.setId(orderMain.getTableId());
            tableInfo.setStatus(2); // 2-占用
            tableInfoMapper.update(tableInfo);
        }
        
        // 如果订单状态是已支付（2），自动创建支付记录
        if (result > 0 && orderMain.getOrderStatus() == 2) {
            PayRecord payRecord = new PayRecord();
            payRecord.setOrderId(orderMain.getId());
            payRecord.setPayAmount(orderMain.getTotalAmount());
            payRecord.setPayMethod("现金"); // 默认现金
            payRecord.setPayStatus(1); // 支付成功
            payRecord.setPayTime(LocalDateTime.now());
            payRecordMapper.insert(payRecord);
        }
        
        return result;
    }

    @Override
    public int updateOrderStatus(Integer orderId, Integer newStatus) {
        OrderMain orderMain = new OrderMain();
        orderMain.setId(orderId);
        orderMain.setOrderStatus(newStatus);
        return orderMainMapper.update(orderMain);
    }
    
    @Override
    @Transactional
    public String updateOrderStatusWithCheck(Integer orderId, Integer newStatus) {
        // 1. 查询当前订单
        OrderMain order = orderMainMapper.findById(orderId);
        if (order == null) {
            return "订单不存在";
        }
        
        // 2. 获取当前状态和目标状态
        OrderStatus currentStatus = OrderStatus.fromCode(order.getOrderStatus());
        OrderStatus targetStatus = OrderStatus.fromCode(newStatus);
        
        // 3. 检查状态流转是否合法
        if (!OrderStatusFlow.canTransition(currentStatus, targetStatus)) {
            return OrderStatusFlow.getTransitionMessage(currentStatus, targetStatus);
        }
        
        // 4. 执行状态更新
        OrderMain updateOrder = new OrderMain();
        updateOrder.setId(orderId);
        updateOrder.setOrderStatus(newStatus);
        int result = orderMainMapper.update(updateOrder);
        
        if (result <= 0) {
            return "状态更新失败";
        }
        
        // 5. 特殊处理：如果转换为“已结账”，创建支付记录并释放餐桌
        if (targetStatus == OrderStatus.PAID) {
            // 创建支付记录
            PayRecord payRecord = new PayRecord();
            payRecord.setOrderId(orderId);
            payRecord.setPayAmount(order.getTotalAmount());
            payRecord.setPayMethod("现金"); // 默认现金，后续可扩展
            payRecord.setPayStatus(1); // 支付成功
            payRecord.setPayTime(LocalDateTime.now());
            payRecordMapper.insert(payRecord);
            
            // 释放餐桌
            if (order.getTableId() != null) {
                TableInfo tableInfo = new TableInfo();
                tableInfo.setId(order.getTableId());
                tableInfo.setStatus(1); // 1-空闲
                tableInfoMapper.update(tableInfo);
            }
        }
        
        // 6. 特殊处理：如果转换为“已取消”，释放餐桌
        if (targetStatus == OrderStatus.CANCELLED) {
            if (order.getTableId() != null) {
                TableInfo tableInfo = new TableInfo();
                tableInfo.setId(order.getTableId());
                tableInfo.setStatus(1); // 1-空闲
                tableInfoMapper.update(tableInfo);
            }
        }
        
        return OrderStatusFlow.getTransitionMessage(currentStatus, targetStatus);
    }

    @Override
    public int updateOrder(OrderMain orderMain) {
        return orderMainMapper.update(orderMain);
    }

    @Override
    public int deleteOrder(Integer id) {
        return orderMainMapper.deleteById(id);
    }
}
