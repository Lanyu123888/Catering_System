package com.chao.catering_system.mapper;

import com.chao.catering_system.entity.TableInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 餐桌Mapper接口
 */
@Mapper
public interface TableInfoMapper {

    /**
     * 查询所有餐桌
     */
    List<TableInfo> findAll();

    /**
     * 根据ID查询餐桌
     */
    TableInfo findById(@Param("id") Integer id);

    /**
     * 根据桌号查询餐桌
     */
    TableInfo findByTableNum(@Param("tableNum") String tableNum);

    /**
     * 插入餐桌
     */
    int insert(TableInfo tableInfo);

    /**
     * 更新餐桌
     */
    int update(TableInfo tableInfo);

    /**
     * 删除餐桌
     */
    int deleteById(@Param("id") Integer id);
}
