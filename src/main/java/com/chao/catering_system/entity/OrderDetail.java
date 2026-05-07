package com.chao.catering_system.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单明细实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 明细ID
     */
    private Integer id;

    /**
     * 关联订单主表ID
     */
    private Integer orderId;

    /**
     * 关联菜品ID
     */
    private Integer foodId;

    /**
     * 菜品名称（冗余）
     */
    private String foodName;

    /**
     * 菜品单价
     */
    private BigDecimal price;

    /**
     * 购买数量
     */
    private Integer quantity;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
