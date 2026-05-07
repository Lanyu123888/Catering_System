package com.chao.catering_system.service.impl;

import com.chao.catering_system.entity.OrderMain;
import com.chao.catering_system.entity.PayRecord;
import com.chao.catering_system.entity.TableInfo;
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
    public int updateOrderStatus(Integer id, Integer orderStatus) {
        OrderMain orderMain = new OrderMain();
        orderMain.setId(id);
        orderMain.setOrderStatus(orderStatus);
        return orderMainMapper.update(orderMain);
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
