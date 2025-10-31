package com.abcnews.filter;

import com.abcnews.entity.User;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(filterName = "AuthFilter", urlPatterns = {"/admin/*"}) 
public class AuthFilter implements Filter {
    
    // Danh sách các URL chỉ Admin mới được vào
    private static final String[] ADMIN_ONLY_URLS = {
        "/admin/manage-users",
        "/admin/user-form",
        "/admin/manage-categories",
        "/admin/manage-newsletter"
    };

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws ServletException, IOException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;
        HttpSession session = request.getSession(false);

        User user = null;
        if (session != null) {
            user = (User) session.getAttribute("user");
        }

        if (user == null) {
            // 1. Chưa đăng nhập
            response.sendRedirect(request.getContextPath() + "/login");
        } else if (!user.isRole()) {
            // 2. Đã đăng nhập, nhưng là PHÓNG VIÊN
            String requestURI = request.getRequestURI();
            String contextPath = request.getContextPath();
            
            boolean isAccessingAdminPage = false;
            for (String url : ADMIN_ONLY_URLS) {
                if (requestURI.startsWith(contextPath + url)) {
                    isAccessingAdminPage = true;
                    break;
                }
            }
            
            if (isAccessingAdminPage) {
                // Phóng viên cố truy cập trang của Admin -> Chặn
                response.sendRedirect(contextPath + "/admin"); // Chuyển về dashboard
            } else {
                // Phóng viên truy cập trang được phép (VD: /admin/manage-news)
                chain.doFilter(req, resp);
            }
        } else {
            // 3. Đã đăng nhập và là ADMIN
            chain.doFilter(req, resp);
        }
    }

    @Override
    public void init(FilterConfig config) throws ServletException {
        // Không cần init
    }
    
    @Override
    public void destroy() {
        // Không cần destroy
    }
}