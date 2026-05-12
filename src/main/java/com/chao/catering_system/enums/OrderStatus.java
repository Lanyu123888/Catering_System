package com.chao.catering_system.enums;

/**
 * 订单状态枚举
 */
public enum OrderStatus {
    
    /**
     * 待确认 - 刚创建的订单，等待服务员确认
     */
    PENDING_CONFIRM(1, "待确认"),
    
    /**
     * 制作中 - 已确认，厨房正在制作
     */
    COOKING(2, "制作中"),
    
    /**
     * 已上菜 - 菜品已完成并上桌
     */
    SERVED(3, "已上菜"),
    
    /**
     * 已结账 - 顾客已付款
     */
    PAID(4, "已结账"),
    
    /**
     * 已取消 - 订单被取消
     */
    CANCELLED(5, "已取消");
    
    private final int code;
    private final String description;
    
    OrderStatus(int code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public int getCode() {
        return code;
    }
    
    public String getDescription() {
        return description;
    }
    
    /**
     * 根据code获取枚举
     */
    public static OrderStatus fromCode(int code) {
        for (OrderStatus status : values()) {
            if (status.getCode() == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid order status code: " + code);
    }
}
