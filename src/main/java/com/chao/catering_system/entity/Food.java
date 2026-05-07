package com.chao.catering_system.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 菜品信息实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Food implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 关联分类ID
     */
    private Integer categoryId;

    /**
     * 菜品名称
     */
    private String name;

    /**
     * 菜品价格
     */
    private BigDecimal price;

    /**
     * 菜品图片路径
     */
    private String image;

    /**
     * 菜品描述
     */
    private String description;

    /**
     * 状态：1-上架，0-下架
     */
    private Integer status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
