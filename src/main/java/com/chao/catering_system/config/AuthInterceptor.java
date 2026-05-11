package com.chao.catering_system.config;

import com.chao.catering_system.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 权限拦截器 - 根据用户角色限制访问
 */
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        
        // 获取当前登录用户
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("currentUser");
        
        // 未登录，跳转到登录页
        if (currentUser == null) {
            response.sendRedirect("/login");
            return false;
        }
        
        // 获取用户角色（1-管理员，2-员工）
        Integer role = currentUser.getRole();
        
        // 定义需要管理员权限的路径
        String[] adminPaths = {
            "/user/add",
            "/user/update",
            "/user/delete",
            "/page/user/list"
        };
        
        // 检查是否是管理员专属操作
        for (String adminPath : adminPaths) {
            if (uri.contains(adminPath)) {
                if (role == null || role != 1) {
                    // 非管理员访问管理员功能，返回403
                    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    response.setContentType("application/json;charset=UTF-8");
                    response.getWriter().write("{\"code\":403,\"msg\":\"权限不足，仅管理员可操作\",\"data\":null}");
                    return false;
                }
            }
        }
        
        // 放行
        return true;
    }
}
