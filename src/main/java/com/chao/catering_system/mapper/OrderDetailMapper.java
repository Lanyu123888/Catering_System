package com.chao.catering_system.mapper;

import com.chao.catering_system.entity.OrderDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单明细Mapper接口
 */
@Mapper
public interface OrderDetailMapper {

    /**
     * 根据订单ID查询明细
     */
    List<OrderDetail> findByOrderId(@Param("orderId") Integer orderId);

    /**
     * 根据ID查询明细
     */
    OrderDetail findById(@Param("id") Integer id);

    /**
     * 插入明细
     */
    int insert(OrderDetail orderDetail);

    /**
     * 批量插入明细
     */
    int batchInsert(List<OrderDetail> orderDetails);

    /**
     * 更新明细
     */
    int update(OrderDetail orderDetail);

    /**
     * 删除明细
     */
    int deleteById(@Param("id") Integer id);
}
