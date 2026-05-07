package com.chao.catering_system.service.impl;

import com.chao.catering_system.entity.TableInfo;
import com.chao.catering_system.mapper.TableInfoMapper;
import com.chao.catering_system.service.TableInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 餐桌Service实现类
 */
@Service
public class TableInfoServiceImpl implements TableInfoService {

    @Autowired
    private TableInfoMapper tableInfoMapper;

    @Override
    public List<TableInfo> findAll() {
        return tableInfoMapper.findAll();
    }

    @Override
    public TableInfo findById(Integer id) {
        return tableInfoMapper.findById(id);
    }

    @Override
    public TableInfo findByTableNum(String tableNum) {
        return tableInfoMapper.findByTableNum(tableNum);
    }

    @Override
    public int addTable(TableInfo tableInfo) {
        return tableInfoMapper.insert(tableInfo);
    }

    @Override
    public int updateTable(TableInfo tableInfo) {
        return tableInfoMapper.update(tableInfo);
    }

    @Override
    public int deleteTable(Integer id) {
        return tableInfoMapper.deleteById(id);
    }
}
