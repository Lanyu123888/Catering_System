package com.chao.catering_system.enums;

import java.util.*;

/**
 * 订单状态流转规则
 * 定义哪些状态转换是合法的
 */
public class OrderStatusFlow {
    
    // 状态流转规则：key=当前状态, value=允许转换到的下一个状态列表
    private static final Map<OrderStatus, List<OrderStatus>> ALLOWED_TRANSITIONS = new HashMap<>();
    
    static {
        // 待确认 -> 制作中、已取消
        ALLOWED_TRANSITIONS.put(OrderStatus.PENDING_CONFIRM, 
            Arrays.asList(OrderStatus.COOKING, OrderStatus.CANCELLED));
        
        // 制作中 -> 已上菜、已取消
        ALLOWED_TRANSITIONS.put(OrderStatus.COOKING, 
            Arrays.asList(OrderStatus.SERVED, OrderStatus.CANCELLED));
        
        // 已上菜 -> 已结账
        ALLOWED_TRANSITIONS.put(OrderStatus.SERVED, 
            Arrays.asList(OrderStatus.PAID));
        
        // 已结账 -> 无（终态）
        ALLOWED_TRANSITIONS.put(OrderStatus.PAID, 
            Collections.emptyList());
        
        // 已取消 -> 无（终态）
        ALLOWED_TRANSITIONS.put(OrderStatus.CANCELLED, 
            Collections.emptyList());
    }
    
    /**
     * 检查状态转换是否合法
     * @param fromStatus 当前状态
     * @param toStatus 目标状态
     * @return 是否允许转换
     */
    public static boolean canTransition(OrderStatus fromStatus, OrderStatus toStatus) {
        if (fromStatus == null || toStatus == null) {
            return false;
        }
        
        List<OrderStatus> allowedNextStates = ALLOWED_TRANSITIONS.get(fromStatus);
        return allowedNextStates != null && allowedNextStates.contains(toStatus);
    }
    
    /**
     * 获取当前状态允许的所有下一个状态
     * @param currentStatus 当前状态
     * @return 允许的下一个状态列表
     */
    public static List<OrderStatus> getAllowedNextStates(OrderStatus currentStatus) {
        return ALLOWED_TRANSITIONS.getOrDefault(currentStatus, Collections.emptyList());
    }
    
    /**
     * 获取状态转换的提示信息
     * @param fromStatus 当前状态
     * @param toStatus 目标状态
     * @return 提示信息
     */
    public static String getTransitionMessage(OrderStatus fromStatus, OrderStatus toStatus) {
        if (!canTransition(fromStatus, toStatus)) {
            return String.format("不允许从【%s】转换到【%s】", 
                fromStatus.getDescription(), toStatus.getDescription());
        }
        
        switch (toStatus) {
            case COOKING:
                return "订单已确认，开始制作";
            case SERVED:
                return "菜品已完成，已上菜";
            case PAID:
                return "订单已结账";
            case CANCELLED:
                return "订单已取消";
            default:
                return "状态更新成功";
        }
    }
}
