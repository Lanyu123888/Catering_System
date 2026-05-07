package com.chao.catering_system.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 餐桌实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TableInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 桌号（如T1）
     */
    private String tableNum;

    /**
     * 容纳人数
     */
    private Integer capacity;

    /**
     * 状态：1-空闲，2-占用，0-维护
     */
    private Integer status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
