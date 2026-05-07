package com.chao.catering_system.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 支付记录实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PayRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 支付ID
     */
    private Integer id;

    /**
     * 关联订单ID
     */
    private Integer orderId;

    /**
     * 支付金额
     */
    private BigDecimal payAmount;

    /**
     * 支付方式：微信/支付宝/现金
     */
    private String payMethod;

    /**
     * 第三方交易号（模拟）
     */
    private String transactionId;

    /**
     * 支付状态：1-成功
     */
    private Integer payStatus;

    /**
     * 支付时间
     */
    private LocalDateTime payTime;
}
