package com.chao.catering_system.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单主表实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderMain implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 订单ID
     */
    private Integer id;

    /**
     * 订单编号（唯一）
     */
    private String orderNo;

    /**
     * 关联餐桌ID
     */
    private Integer tableId;

    /**
     * 下单员工ID
     */
    private Integer userId;

    /**
     * 订单总金额
     */
    private BigDecimal totalAmount;

    /**
     * 订单状态：1-待支付，2-已支付，3-已完成，4-已取消
     */
    private Integer orderStatus;

    /**
     * 支付时间
     */
    private LocalDateTime payTime;

    /**
     * 下单时间
     */
    private LocalDateTime createTime;
}
