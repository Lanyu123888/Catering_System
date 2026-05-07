package com.chao.catering_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 页面跳转控制器
 */
@Controller
public class PageController {

    /**
     * 登录页面
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    /**
     * 主页
     */
    @GetMapping("/index")
    public String index() {
        return "index";
    }

    /**
     * 系统首页（Dashboard）
     */
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    /**
     * 系统首页（Dashboard）- page路径
     */
    @GetMapping("/page/dashboard")
    public String pageDashboard() {
        return "dashboard";
    }

    /**
     * 用户列表页面
     */
    @GetMapping("/page/user/list")
    public String userList() {
        return "user/user_list";
    }

    /**
     * 菜品分类页面
     */
    @GetMapping("/page/food/category/list")
    public String foodCategory() {
        return "food/category_list";
    }

    /**
     * 菜品列表页面
     */
    @GetMapping("/page/food/list")
    public String foodList() {
        return "food/food_list";
    }

    /**
     * 餐桌列表页面
     */
    @GetMapping("/page/table/list")
    public String tableList() {
        return "table/table_list";
    }

    /**
     * 订单列表页面
     */
    @GetMapping("/page/order/list")
    public String orderList() {
        return "order/order_list";
    }

    /**
     * 支付记录页面
     */
    @GetMapping("/page/payRecord/list")
    public String payRecordList() {
        return "payRecord/pay_record_list";
    }
}
