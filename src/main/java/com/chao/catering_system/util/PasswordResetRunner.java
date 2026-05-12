package com.chao.catering_system.util;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * 密码重置工具
 * 首次运行时自动将测试账号密码加密
 * 运行一次后即可删除或注释掉此类
 * 
 * 注意：密码已加密完成，此类已禁用
 */
// @Component  // 已禁用，不再执行密码重置
public class PasswordResetRunner implements CommandLineRunner {
    
    private final com.chao.catering_system.mapper.UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    
    public PasswordResetRunner(com.chao.catering_system.mapper.UserMapper userMapper, 
                               PasswordEncoder passwordEncoder) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("========== 开始检查并加密用户密码 ==========");
        
        // 查找admin用户
        com.chao.catering_system.entity.User admin = userMapper.findByUsername("admin");
        if (admin != null && !admin.getPassword().startsWith("$2a$")) {
            String encodedPassword = passwordEncoder.encode("123456");
            admin.setPassword(encodedPassword);
            userMapper.update(admin);
            System.out.println("✓ admin用户密码已加密");
            System.out.println("  新密码哈希: " + encodedPassword);
        } else if (admin != null) {
            System.out.println("✓ admin用户密码已是加密状态");
        }
        
        // 查找employee用户
        com.chao.catering_system.entity.User employee = userMapper.findByUsername("employee");
        if (employee != null && !employee.getPassword().startsWith("$2a$")) {
            String encodedPassword = passwordEncoder.encode("123456");
            employee.setPassword(encodedPassword);
            userMapper.update(employee);
            System.out.println("✓ employee用户密码已加密");
            System.out.println("  新密码哈希: " + encodedPassword);
        } else if (employee != null) {
            System.out.println("✓ employee用户密码已是加密状态");
        }
        
        System.out.println("========== 密码检查完成 ==========");
        System.out.println("提示：现在可以安全地注释或删除 PasswordResetRunner 类");
    }
}
