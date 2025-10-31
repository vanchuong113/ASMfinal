package com.abcnews.controller;

import com.abcnews.dao.CategoryDAO;
import com.abcnews.dao.NewsDAO;
import com.abcnews.entity.Category;
import com.abcnews.entity.News;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet(name = "CategoryController", urlPatterns = {"/category"})
public class CategoryController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String categoryId = request.getParameter("cid");

        NewsDAO newsDAO = new NewsDAO();
        CategoryDAO categoryDAO = new CategoryDAO();

        // 1. Lấy tất cả tin tức thuộc loại
        List<News> listNewsByCat = newsDAO.getNewsByCategoryId(categoryId);
        
        // 2. Lấy tên loại tin để hiển thị
        Category category = categoryDAO.getCategoryById(categoryId);

        // 3. Lấy dữ liệu cho Sidebar (Categories, Hot, Newest, Recently Viewed)
        List<Category> listCategories = categoryDAO.getAllCategories();
        List<News> listHotNews = newsDAO.getTop5HotNews();
        List<News> listNewestNews = newsDAO.getTop5NewestNews();
        List<News> recentlyViewedList = loadRecentlyViewed(request, newsDAO);

        // 4. Gửi dữ liệu qua JSP
        request.setAttribute("listNews", listNewsByCat); // Dùng tên chung "listNews"
        request.setAttribute("pageTitle", "Chuyên mục: " + (category != null ? category.getName() : "Không tìm thấy")); // Tiêu đề trang
        
        request.setAttribute("listCategories", listCategories);
        request.setAttribute("listHotNews", listHotNews);
        request.setAttribute("listNewestNews", listNewestNews);
        request.setAttribute("recentlyViewedList", recentlyViewedList);

        // Dùng chung trang category.jsp cho cả trang loại tin và trang tìm kiếm
        request.getRequestDispatcher("public/category.jsp").forward(request, response);
    }
    
    /**
     * Tải danh sách tin đã xem từ cookie
     */
    private List<News> loadRecentlyViewed(HttpServletRequest request, NewsDAO newsDAO) {
        Cookie[] cookies = request.getCookies();
        String cookieName = "viewed";
        String cookieValue = "";

        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals(cookieName)) {
                    cookieValue = c.getValue();
                    break;
                }
            }
        }
        
        List<String> viewedIds = Arrays.stream(cookieValue.split("-"))
                                     .filter(s -> !s.isEmpty())
                                     .collect(Collectors.toList());

        if (!viewedIds.isEmpty()) {
            return newsDAO.getNewsByIdList(viewedIds);
        }
        
        return Collections.emptyList();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}