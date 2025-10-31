package com.abcnews.controller;

import com.abcnews.dao.CategoryDAO;
import com.abcnews.dao.NewsDAO;
import com.abcnews.entity.Category;
import com.abcnews.entity.News;
import com.abcnews.entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.UUID; // Dùng để tạo ID ngẫu nhiên

@WebServlet(name = "NewsFormController", urlPatterns = {"/admin/news-form"})
public class NewsFormController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String newsId = request.getParameter("id");
        NewsDAO newsDAO = new NewsDAO();
        CategoryDAO categoryDAO = new CategoryDAO();
        
        News news = null;
        String pageTitle;

        if (newsId != null && !newsId.isEmpty()) {
            // Chế độ Edit
            news = newsDAO.getNewsByIdForEditing(newsId);
            pageTitle = "Chỉnh sửa Bản tin";
        } else {
            // Chế độ Add
            pageTitle = "Thêm Bản tin Mới";
        }

        // Lấy danh sách Loại tin cho dropdown
        List<Category> listCategories = categoryDAO.getAllCategories();
        
        request.setAttribute("news", news); // Sẽ là null nếu ở chế độ Add
        request.setAttribute("pageTitle", pageTitle);
        request.setAttribute("listCategories", listCategories);
        
        request.getRequestDispatcher("/admin/news_form.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        // Lấy dữ liệu từ form
        String id = request.getParameter("id");
        String title = request.getParameter("title");
        String content = request.getParameter("content");
        String image = request.getParameter("image");
        String categoryId = request.getParameter("categoryId");
        boolean home = request.getParameter("home") != null; // Checkbox

        NewsDAO newsDAO = new NewsDAO();
        News news = new News();
        news.setTitle(title);
        news.setContent(content);
        news.setImage(image);
        news.setCategoryId(categoryId);
        news.setHome(home);

        if (id == null || id.isEmpty()) {
            // THÊM MỚI
            news.setId(UUID.randomUUID().toString()); // Tạo ID ngẫu nhiên
            news.setPostedDate(new Date()); // Ngày hiện tại
            news.setAuthor(user.getId());
            
            newsDAO.insertNews(news);
            session.setAttribute("adminMessage", "Đã thêm bản tin mới thành công. Chờ quản trị viên duyệt.");
            
        } else {
            // CẬP NHẬT
            news.setId(id);
            // Kiểm tra xem người sửa là Admin hay Reporter
            boolean isReporterEditing = !user.isRole();
            
            newsDAO.updateNews(news, isReporterEditing);
            if (isReporterEditing) {
                session.setAttribute("adminMessage", "Đã cập nhật bản tin. Tin của bạn đã được gửi lại để chờ duyệt.");
            } else {
                session.setAttribute("adminMessage", "Cập nhật thành công!");
            }
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/manage-news");
    }
}