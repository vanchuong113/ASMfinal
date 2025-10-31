package com.abcnews.controller;

import com.abcnews.dao.NewsDAO;
import com.abcnews.entity.News;
import com.abcnews.entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ManageNewsController", urlPatterns = {"/admin/manage-news"})
public class ManageNewsController extends HttpServlet {

    /**
     * === HÀM NÀY ĐÃ ĐƯỢC CẬP NHẬT CHO PHÂN TRANG (GIAI ĐOẠN 5) ===
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // --- Bắt đầu logic Phân trang ---
        final int PAGE_SIZE = 5; // Đặt số tin mỗi trang (bạn có thể đổi thành 10)
        
        String pageStr = request.getParameter("page");
        int currentPage;
        try {
            currentPage = Integer.parseInt(pageStr);
        } catch (NumberFormatException e) {
            currentPage = 1; // Trang mặc định
        }
        // --- Kết thúc logic Phân trang ---
        
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        NewsDAO newsDAO = new NewsDAO();
        List<News> listNews;
        int totalNews;
        
        // Kiểm tra vai trò
        if (user.isRole()) {
            // Admin: Lấy tất cả tin tức (có phân trang)
            totalNews = newsDAO.getTotalNewsCountForAdmin();
            listNews = newsDAO.getNewsPagingForAdmin(currentPage, PAGE_SIZE);
            request.setAttribute("pageTitle", "Quản lý Tất cả Tin tức");
        } else {
            // Reporter: Chỉ lấy tin của mình (có phân trang)
            totalNews = newsDAO.getTotalNewsCountForReporter(user.getId());
            listNews = newsDAO.getNewsPagingForReporter(user.getId(), currentPage, PAGE_SIZE);
            request.setAttribute("pageTitle", "Quản lý Tin tức của bạn");
        }
        
        // Tính tổng số trang
        int totalPage = (totalNews + PAGE_SIZE - 1) / PAGE_SIZE;
        
        // Gửi dữ liệu qua JSP
        request.setAttribute("listNews", listNews);
        request.setAttribute("totalPage", totalPage);
        request.setAttribute("currentPage", currentPage);
        
        request.getRequestDispatcher("/admin/manage_news.jsp").forward(request, response);
    }

    /**
     * === HÀM NÀY GIỮ NGUYÊN (KHÔNG THAY ĐỔI) ===
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        String newsId = request.getParameter("id");
        NewsDAO newsDAO = new NewsDAO();

        if (action != null && newsId != null) {
            switch (action) {
                case "delete":
                    newsDAO.deleteNews(newsId);
                    break;
                case "approve":
                    newsDAO.updateApprovalStatus(newsId, true);
                    break;
                case "unapprove":
                    newsDAO.updateApprovalStatus(newsId, false);
                    break;
            }
        }
        
        // Quay lại trang quản lý (sẽ tự động về trang 1)
        response.sendRedirect(request.getContextPath() + "/admin/manage-news");
    }
}