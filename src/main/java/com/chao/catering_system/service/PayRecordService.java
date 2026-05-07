package com.chao.catering_system.service;

import com.chao.catering_system.entity.PayRecord;

import java.util.List;

/**
 * 支付记录Service接口
 */
public interface PayRecordService {

    /**
     * 查询所有支付记录
     */
    List<PayRecord> findAll();

    /**
     * 根据订单ID查询支付记录
     */
    PayRecord findByOrderId(Integer orderId);

    /**
     * 根据ID查询支付记录
     */
    PayRecord findById(Integer id);

    /**
     * 添加支付记录
     */
    int addPayRecord(PayRecord payRecord);

    /**
     * 更新支付记录
     */
    int updatePayRecord(PayRecord payRecord);

    /**
     * 删除支付记录
     */
    int deletePayRecord(Integer id);
}
