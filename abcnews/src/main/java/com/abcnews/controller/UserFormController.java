package com.abcnews.controller;

import com.abcnews.dao.UserDAO;
import com.abcnews.entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet(name = "UserFormController", urlPatterns = {"/admin/user-form"})
public class UserFormController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String userId = request.getParameter("id");
        UserDAO userDAO = new UserDAO();
        User user = null;
        String pageTitle;

        if (userId != null && !userId.isEmpty()) {
            user = userDAO.getUserById(userId);
            pageTitle = "Chỉnh sửa Người dùng";
        } else {
            pageTitle = "Thêm Người dùng Mới";
        }

        request.setAttribute("userToEdit", user);
        request.setAttribute("pageTitle", pageTitle);
        request.getRequestDispatcher("/admin/user_form.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        String id = request.getParameter("id");
        String password = request.getParameter("password");
        String fullname = request.getParameter("fullname");
        String birthdayStr = request.getParameter("birthday");
        boolean gender = request.getParameter("gender").equals("male");
        String mobile = request.getParameter("mobile");
        String email = request.getParameter("email");
        boolean role = request.getParameter("role").equals("admin");
        
        UserDAO userDAO = new UserDAO();
        User user = new User();
        user.setId(id);
        user.setPassword(password);
        user.setFullname(fullname);
        user.setGender(gender);
        user.setMobile(mobile);
        user.setEmail(email);
        user.setRole(role);
        
        // Chuyển đổi String Date (yyyy-MM-dd) sang java.util.Date
        try {
            Date birthday = new SimpleDateFormat("yyyy-MM-dd").parse(birthdayStr);
            user.setBirthday(birthday);
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (id == null || id.isEmpty() || userDAO.getUserById(id) == null) {
            // THÊM MỚI (phải set ID)
            user.setId(request.getParameter("newId")); // Lấy ID từ form thêm mới
            userDAO.insertUser(user);
        } else {
            // CẬP NHẬT
            userDAO.updateUser(user);
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/manage-users");
    }
}