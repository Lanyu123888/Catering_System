package com.chao.catering_system.mapper;

import com.chao.catering_system.entity.PayRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 支付记录Mapper接口
 */
@Mapper
public interface PayRecordMapper {

    /**
     * 查询所有支付记录
     */
    List<PayRecord> findAll();

    /**
     * 根据订单ID查询支付记录
     */
    PayRecord findByOrderId(@Param("orderId") Integer orderId);

    /**
     * 根据ID查询支付记录
     */
    PayRecord findById(@Param("id") Integer id);

    /**
     * 插入支付记录
     */
    int insert(PayRecord payRecord);

    /**
     * 更新支付记录
     */
    int update(PayRecord payRecord);

    /**
     * 删除支付记录
     */
    int deleteById(@Param("id") Integer id);
}
