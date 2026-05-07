package com.chao.catering_system.mapper;

import com.chao.catering_system.entity.OrderMain;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单主表Mapper接口
 */
@Mapper
public interface OrderMainMapper {

    /**
     * 查询所有订单
     */
    List<OrderMain> findAll();

    /**
     * 根据ID查询订单
     */
    OrderMain findById(@Param("id") Integer id);

    /**
     * 根据订单编号查询订单
     */
    OrderMain findByOrderNo(@Param("orderNo") String orderNo);

    /**
     * 插入订单
     */
    int insert(OrderMain orderMain);

    /**
     * 更新订单
     */
    int update(OrderMain orderMain);

    /**
     * 删除订单
     */
    int deleteById(@Param("id") Integer id);
}
