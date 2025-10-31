package com.abcnews.controller;

import com.abcnews.dao.CategoryDAO;
import com.abcnews.entity.Category;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@WebServlet(name = "ManageCategoriesController", urlPatterns = {"/admin/manage-categories"})
public class ManageCategoriesController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        CategoryDAO categoryDAO = new CategoryDAO();
        
        // 1. Lấy danh sách tất cả loại tin
        List<Category> listCategories = categoryDAO.getAllCategories();
        
        // 2. Kiểm tra nếu có action=edit
        String action = request.getParameter("action");
        String catId = request.getParameter("id");
        
        if (action != null && action.equals("edit") && catId != null) {
            Category catToEdit = categoryDAO.getCategoryById(catId);
            request.setAttribute("catToEdit", catToEdit);
        }

        // 3. Kiểm tra nếu có action=delete
        if (action != null && action.equals("delete") && catId != null) {
            // (Thêm kiểm tra xem loại tin có đang được dùng không trước khi xóa)
            categoryDAO.deleteCategory(catId);
            response.sendRedirect(request.getContextPath() + "/admin/manage-categories");
            return; // Dừng lại sau khi xóa
        }
        
        request.setAttribute("listCategories", listCategories);
        request.setAttribute("pageTitle", "Quản lý Loại tin");
        request.getRequestDispatcher("/admin/manage_categories.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        
        CategoryDAO categoryDAO = new CategoryDAO();
        
        if (id == null || id.isEmpty()) {
            // THÊM MỚI
            String newId = UUID.randomUUID().toString().substring(0, 5); // Tạo ID 5 ký tự
            categoryDAO.insertCategory(new Category(newId, name));
        } else {
            // CẬP NHẬT
            categoryDAO.updateCategory(new Category(id, name));
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/manage-categories");
    }
}