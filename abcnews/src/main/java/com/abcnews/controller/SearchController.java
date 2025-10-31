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

@WebServlet(name = "SearchController", urlPatterns = {"/search"})
public class SearchController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        String keyword = request.getParameter("keyword");

        NewsDAO newsDAO = new NewsDAO();
        CategoryDAO categoryDAO = new CategoryDAO();

        // 1. Lấy kết quả tìm kiếm
        List<News> listNewsBySearch = newsDAO.searchNewsByTitle(keyword);

        // 2. Lấy dữ liệu cho Sidebar
        List<Category> listCategories = categoryDAO.getAllCategories();
        List<News> listHotNews = newsDAO.getTop5HotNews();
        List<News> listNewestNews = newsDAO.getTop5NewestNews();
        List<News> recentlyViewedList = loadRecentlyViewed(request, newsDAO);

        // 3. Gửi dữ liệu qua JSP
        request.setAttribute("listNews", listNewsBySearch); // Dùng tên chung "listNews"
        request.setAttribute("pageTitle", "Kết quả tìm kiếm cho: '" + keyword + "'");
        request.setAttribute("keyword", keyword); // Gửi lại keyword để giữ trên ô tìm kiếm

        request.setAttribute("listCategories", listCategories);
        request.setAttribute("listHotNews", listHotNews);
        request.setAttribute("listNewestNews", listNewestNews);
        request.setAttribute("recentlyViewedList", recentlyViewedList);

        // Tái sử dụng trang category.jsp
        request.getRequestDispatcher("public/category.jsp").forward(request, response);
    }
    
    // (Copy hàm loadRecentlyViewed từ CategoryController)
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