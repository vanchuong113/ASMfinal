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

@WebServlet(name = "DetailController", urlPatterns = {"/detail"})
public class DetailController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String newsId = request.getParameter("id");

        NewsDAO newsDAO = new NewsDAO();
        CategoryDAO categoryDAO = new CategoryDAO();

        // 1. Tăng lượt xem
        newsDAO.increaseViewCount(newsId);

        // 2. Lấy nội dung chi tiết bản tin
        News news = newsDAO.getNewsById(newsId);
        
        // 3. Xử lý Cookie "Tin đã xem"
        handleRecentlyViewedCookie(request, response, newsId);

        // 4. Lấy 5 tin liên quan
        List<News> relatedNews = Collections.emptyList();
        if (news != null) {
            relatedNews = newsDAO.getTop5RelatedNews(news.getCategoryId(), news.getId());
        }

        // 5. Lấy dữ liệu cho Sidebar (Categories, Hot, Newest, Recently Viewed)
        List<Category> listCategories = categoryDAO.getAllCategories();
        List<News> listHotNews = newsDAO.getTop5HotNews();
        List<News> listNewestNews = newsDAO.getTop5NewestNews();
        List<News> recentlyViewedList = loadRecentlyViewed(request, newsDAO);

        // 6. Gửi dữ liệu qua JSP
        request.setAttribute("newsDetail", news);
        request.setAttribute("relatedNews", relatedNews);
        
        request.setAttribute("listCategories", listCategories);
        request.setAttribute("listHotNews", listHotNews);
        request.setAttribute("listNewestNews", listNewestNews);
        request.setAttribute("recentlyViewedList", recentlyViewedList);

        request.getRequestDispatcher("public/detail.jsp").forward(request, response);
    }

    /**
     * Xử lý lưu ID tin đã xem vào cookie
     */
    private void handleRecentlyViewedCookie(HttpServletRequest request, HttpServletResponse response, String newsId) {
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

        // Chuyển "id3-id2-id1" -> List [id3, id2, id1]
        List<String> viewedIds = Arrays.stream(cookieValue.split("-"))
                                     .filter(s -> !s.isEmpty())
                                     .collect(Collectors.toList());

        // Xóa id này nếu đã tồn tại (để đưa lên đầu)
        viewedIds.remove(newsId);

        // Thêm id mới vào đầu danh sách
        viewedIds.add(0, newsId);

        // Giới hạn 5 tin đã xem
        if (viewedIds.size() > 5) {
            viewedIds = viewedIds.subList(0, 5);
        }

        // Chuyển List [id1, id2, id3] -> "id1-id2-id3"
        String newCookieValue = String.join("-", viewedIds);

        // Tạo cookie mới
        Cookie viewedCookie = new Cookie(cookieName, newCookieValue);
        viewedCookie.setMaxAge(60 * 60 * 24 * 30); // 30 ngày
        viewedCookie.setPath("/");
        response.addCookie(viewedCookie);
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