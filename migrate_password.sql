-- ========================================
-- 密码加密迁移脚本
-- 执行此脚本前，请先备份数据库！
-- ========================================

-- 注意：由于BCrypt每次生成的哈希值都不同，
-- 无法通过SQL直接加密现有密码。
-- 需要通过Java程序重新设置所有用户的密码。

-- 方案1：手动重置管理员密码（推荐）
-- 在Java程序中生成BCrypt加密的密码，然后更新数据库

-- 示例：生成密码 "123456" 的BCrypt哈希值
-- 使用以下Java代码生成：
-- BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
-- String encoded = encoder.encode("123456");
-- System.out.println(encoded);

-- 然后将生成的哈希值更新到数据库：
-- UPDATE user SET password = '$2a$10$...' WHERE username = 'admin';
-- UPDATE user SET password = '$2a$10$...' WHERE username = 'employee';

-- 方案2：清空用户表，重新注册（仅用于测试环境）
-- DELETE FROM user;

-- 建议操作步骤：
-- 1. 运行此项目
-- 2. 使用注册功能创建新员工账号（会自动加密）
-- 3. 手动更新管理员密码为BCrypt加密后的值
-- 4. 测试登录功能
