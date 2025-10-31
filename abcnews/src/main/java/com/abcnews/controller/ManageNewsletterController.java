package com.abcnews.controller;

import com.abcnews.dao.NewsletterDAO;
import com.abcnews.entity.Newsletter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ManageNewsletterController", urlPatterns = {"/admin/manage-newsletter"})
public class ManageNewsletterController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        NewsletterDAO newsletterDAO = new NewsletterDAO();
        List<Newsletter> listSubscribers = newsletterDAO.getAllSubscribers();
        
        request.setAttribute("listSubscribers", listSubscribers);
        request.setAttribute("pageTitle", "Quản lý Đăng ký tin");
        request.getRequestDispatcher("/admin/manage_newsletter.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Chỉ xử lý action DELETE
        String action = request.getParameter("action");
        String email = request.getParameter("email");

        if (action != null && action.equals("delete") && email != null) {
            NewsletterDAO newsletterDAO = new NewsletterDAO();
            newsletterDAO.deleteSubscriber(email);
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/manage-newsletter");
    }
}