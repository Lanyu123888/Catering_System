package com.chao.catering_system.controller;

import com.chao.catering_system.common.Result;
import com.chao.catering_system.entity.User;
import com.chao.catering_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户注册（公开接口，不需要登录）
     */
    @PostMapping("/register")
    public Result<String> register(@RequestBody User user) {
        // 验证用户名
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return Result.error("用户名不能为空");
        }
        if (user.getUsername().length() < 4 || user.getUsername().length() > 20) {
            return Result.error("用户名长度必须在4-20位之间");
        }
        
        // 验证密码
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            return Result.error("密码不能为空");
        }
        if (user.getPassword().length() < 6) {
            return Result.error("密码长度不能少于6位");
        }
        
        // 设置默认值：员工角色，正常状态
        user.setRole(2);
        user.setStatus(1);
        
        int result = userService.addUser(user);
        if (result > 0) {
            return Result.success("注册成功");
        } else if (result == -1) {
            return Result.error("用户名已存在，请使用其他用户名");
        } else {
            return Result.error("注册失败，请稍后重试");
        }
    }

    /**
     * 用户登录（POST方式，正式使用）
     */
    @PostMapping("/login")
    public Result<User> login(@RequestBody User user, jakarta.servlet.http.HttpSession session) {
        User loginUser = userService.login(user.getUsername(), user.getPassword());
        if (loginUser != null) {
            // 将用户信息存入Session
            session.setAttribute("currentUser", loginUser);
            return Result.success(loginUser);
        }
        return Result.error("用户名或密码错误");
    }

    /**
     * 用户登录（GET方式，仅用于测试）
     * 测试方法1: http://localhost:8080/user/doLogin?username=admin&password=123456
     * 测试方法2: 先访问 /user/1 查看数据库中的实际密码，然后复制该密码进行测试
     */
    @GetMapping("/doLogin")
    public Result<User> loginTest(@RequestParam(required = false) String username, 
                                   @RequestParam(required = false) String password) {
        if (username == null || username.trim().isEmpty()) {
            return Result.error("用户名不能为空");
        }
        if (password == null || password.trim().isEmpty()) {
            return Result.error("密码不能为空");
        }
        
        User loginUser = userService.login(username.trim(), password.trim());
        if (loginUser != null) {
            // 为了安全，不返回密码字段
            loginUser.setPassword(null);
            return Result.success(loginUser);
        }
        return Result.error("用户名或密码错误，请检查数据库中存储的实际密码");
    }

    /**
     * 根据ID查询用户
     */
    @GetMapping("/{id:\\d+}")
    public Result<User> findById(@PathVariable Integer id) {
        User user = userService.findById(id);
        if (user != null) {
            return Result.success(user);
        }
        return Result.error("用户不存在");
    }

    /**
     * 查询所有用户
     */
    @GetMapping("/list")
    public Result<List<User>> findAll() {
        List<User> users = userService.findAll();
        return Result.success(users);
    }

    /**
     * 添加用户
     */
    @PostMapping("/add")
    public Result<String> addUser(@RequestBody User user) {
        int result = userService.addUser(user);
        if (result > 0) {
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    /**
     * 更新用户
     */
    @PutMapping("/update")
    public Result<String> updateUser(@RequestBody User user) {
        int result = userService.updateUser(user);
        if (result > 0) {
            return Result.success("更新成功");
        }
        return Result.error("更新失败");
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id:\\d+}")
    public Result<String> deleteUser(@PathVariable Integer id) {
        int result = userService.deleteUser(id);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
