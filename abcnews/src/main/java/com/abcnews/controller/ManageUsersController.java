package com.abcnews.controller;

import com.abcnews.dao.UserDAO;
import com.abcnews.entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ManageUsersController", urlPatterns = {"/admin/manage-users"})
public class ManageUsersController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        UserDAO userDAO = new UserDAO();
        List<User> listUsers = userDAO.getAllUsers();
        
        request.setAttribute("listUsers", listUsers);
        request.setAttribute("pageTitle", "Quản lý Người dùng");
        request.getRequestDispatcher("/admin/manage_users.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Chỉ xử lý action DELETE
        String action = request.getParameter("action");
        String userId = request.getParameter("id");

        if (action != null && action.equals("delete") && userId != null) {
            // (Nên thêm kiểm tra: không cho xóa nếu user còn bài đăng)
            UserDAO userDAO = new UserDAO();
            userDAO.deleteUser(userId);
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/manage-users");
    }
}