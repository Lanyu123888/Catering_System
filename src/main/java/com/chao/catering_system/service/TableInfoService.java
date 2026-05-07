package com.chao.catering_system.service;

import com.chao.catering_system.entity.TableInfo;

import java.util.List;

/**
 * 餐桌Service接口
 */
public interface TableInfoService {

    /**
     * 查询所有餐桌
     */
    List<TableInfo> findAll();

    /**
     * 根据ID查询餐桌
     */
    TableInfo findById(Integer id);

    /**
     * 根据桌号查询餐桌
     */
    TableInfo findByTableNum(String tableNum);

    /**
     * 添加餐桌
     */
    int addTable(TableInfo tableInfo);

    /**
     * 更新餐桌
     */
    int updateTable(TableInfo tableInfo);

    /**
     * 删除餐桌
     */
    int deleteTable(Integer id);
}
