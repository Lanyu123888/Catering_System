package com.chao.catering_system.service.impl;

import com.chao.catering_system.entity.PayRecord;
import com.chao.catering_system.mapper.PayRecordMapper;
import com.chao.catering_system.service.PayRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 支付记录Service实现类
 */
@Service
public class PayRecordServiceImpl implements PayRecordService {

    @Autowired
    private PayRecordMapper payRecordMapper;

    @Override
    public List<PayRecord> findAll() {
        return payRecordMapper.findAll();
    }

    @Override
    public PayRecord findByOrderId(Integer orderId) {
        return payRecordMapper.findByOrderId(orderId);
    }

    @Override
    public PayRecord findById(Integer id) {
        return payRecordMapper.findById(id);
    }

    @Override
    public int addPayRecord(PayRecord payRecord) {
        return payRecordMapper.insert(payRecord);
    }

    @Override
    public int updatePayRecord(PayRecord payRecord) {
        return payRecordMapper.update(payRecord);
    }

    @Override
    public int deletePayRecord(Integer id) {
        return payRecordMapper.deleteById(id);
    }
}
