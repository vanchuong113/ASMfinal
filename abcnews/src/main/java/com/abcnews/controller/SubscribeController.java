package com.abcnews.controller;

import com.abcnews.dao.NewsletterDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "SubscribeController", urlPatterns = {"/subscribe"})
public class SubscribeController extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String referer = request.getHeader("Referer"); // Lấy URL trang trước đó
        
        NewsletterDAO newsletterDAO = new NewsletterDAO();
        HttpSession session = request.getSession();

        if (email == null || email.trim().isEmpty() || !email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            session.setAttribute("subscribeMessage", "Email không hợp lệ. Vui lòng thử lại!");
            session.setAttribute("subscribeStatus", "error");
        } else {
            if (newsletterDAO.checkEmailExists(email)) {
                session.setAttribute("subscribeMessage", "Email này đã được đăng ký từ trước!");
                session.setAttribute("subscribeStatus", "info");
            } else {
                boolean success = newsletterDAO.addEmail(email);
                if (success) {
                    session.setAttribute("subscribeMessage", "Đăng ký nhận tin thành công. Cảm ơn bạn!");
                    session.setAttribute("subscribeStatus", "success");
                    
                    // (Logic gửi mail chào mừng... nếu có)
                    
                } else {
                    session.setAttribute("subscribeMessage", "Đã có lỗi xảy ra. Vui lòng thử lại sau!");
                    session.setAttribute("subscribeStatus", "error");
                }
            }
        }
        
        // Quay lại trang mà người dùng vừa gửi form
        response.sendRedirect(referer != null ? referer : "home");
    }
}