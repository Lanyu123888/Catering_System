package com.chao.catering_system.service;

import com.chao.catering_system.entity.User;

import java.util.List;

/**
 * 用户Service接口
 */
public interface UserService {

    /**
     * 用户登录
     */
    User login(String username, String password);

    /**
     * 根据ID查询用户
     */
    User findById(Integer id);

    /**
     * 查询所有用户
     */
    List<User> findAll();

    /**
     * 添加用户
     */
    int addUser(User user);

    /**
     * 更新用户
     */
    int updateUser(User user);

    /**
     * 删除用户
     */
    int deleteUser(Integer id);
}
